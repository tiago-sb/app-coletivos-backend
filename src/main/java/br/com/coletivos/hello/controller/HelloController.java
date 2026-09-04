package br.com.coletivos.hello.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
// import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/teste")
@Tag(name = "Hello World", description = "Endpoints de teste da API e verificação de segurança")
public class HelloController {
    @GetMapping("/publico")
    @Operation(summary = "Endpoint público", description = "Disponível para qualquer usuário sem autenticação")
    public ResponseEntity<String> helloPublico() {
        return ResponseEntity.ok("Hello World Público! A API está no ar e funcionando.");
    }
}