package br.com.coletivos.core.security.limit;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.Refill;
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
    HttpServletRequest request, HttpServletResponse response, 
    Object handler) throws Exception {
    
    // pegamos o Ip do solicitante
    String clientIp = getClientIp(request);
      
    Bucket bucket = cache.get(clientIp, k -> createNewBucket());

    // Tenta consumir 1 token do balde
    if (bucket.tryConsume(1)) {
      // Requisição permitida  
      return true; 
    } else {
        response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
        response.setContentType("application/json");
        
        response
          .getWriter()
          .write("{\"error\": \"Muitas requisições. Tente novamente mais tarde.\"}");
        
        // Bloqueia a requisição
        return false; 
    }
  }

  private Bucket createNewBucket() {
    // Nossa regra de negócio
    
    // Permitir no máximo 20 requisições por minuto por IP
    //  com reabastecimento do usando estratégia greedy
    Bandwidth limit = Bandwidth
      .classic(20, Refill.greedy(20, Duration.ofMinutes(1)));
    
    return Bucket.builder()
      .addLimit(limit)
      .build();
  }

  private String getClientIp(HttpServletRequest request) {
    String xfHeader = request.getHeader("X-Forwarded-For");
    
    if (xfHeader == null) {
      return request.getRemoteAddr();
    }
    
    // Pega o IP real caso esteja atrás de um proxy/Nginx/Cloudflare
    return xfHeader.split(",")[0]; 
  }
}