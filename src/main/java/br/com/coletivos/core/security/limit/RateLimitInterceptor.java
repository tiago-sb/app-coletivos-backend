package br.com.coletivos.core.security.limit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

@Component
public class RateLimitInterceptor implements HandlerInterceptor {
  
  // armazenamos no cache os IPs por um limite de uma hora
  // armazena no máximo 10.000 IPs para não estourar
  private final Cache<String, Bucket> cache = Caffeine.newBuilder()
    .expireAfterAccess(1, TimeUnit.HOURS)
    .maximumSize(10_000)
    .build();

  @Override
  public boolean preHandle(
    HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

    String clientIp = getClientIp(request);
    String path = request.getRequestURI();

    String cacheKey = clientIp + ":" + getRouteType(path);

    Bucket bucket = cache.get(cacheKey, k -> createNewBucket(path));

    if (bucket.tryConsume(1)) {
      return true;
    } else {
      response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
      response.setContentType("application/json");
      response.getWriter().write("{\"error\": \"Muitas requisições. Tente novamente mais tarde.\"}");
      return false;
    }
  }

  private Bucket createNewBucket(String path) {
    Bandwidth limit;

    if (path.contains("/api/enrollment/externos") || path.contains("/api/auth/login")) {
      // Rota pública de Inscrição Externa e Autenticação -> Proteção rigorosa anti-spam (5 req/min)
      limit = Bandwidth.builder()
        .capacity(5)
        .refillGreedy(5, Duration.ofMinutes(1))
        .build();
    } else {
      // Rotas de leitura ou rotas autenticadas -> Nível moderado (60 req/min)
      limit = Bandwidth.builder()
        .capacity(60)
        .refillGreedy(60, Duration.ofMinutes(1))
        .build();
    }

    return Bucket.builder()
      .addLimit(limit)
      .build();
  }

  private String getRouteType(String path) {
    if (path.contains("/api/enrollment/externos") || path.contains("/api/auth/login")) {
      return "PUBLIC_SENSITIVE";
    }
    return "STANDARD";
  }

  private String getClientIp(HttpServletRequest request) {
    String xfHeader = request.getHeader("X-Forwarded-For");
    if (xfHeader == null) {
      return request.getRemoteAddr();
    }
    return xfHeader.split(",")[0].trim();
  }
}