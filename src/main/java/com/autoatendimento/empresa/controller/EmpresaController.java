package com.autoatendimento.empresa.controller;

import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.autoatendimento.empresa.dto.EmpresaCadastroDTO;
import com.autoatendimento.empresa.entity.Empresa;
import com.autoatendimento.empresa.service.EmpresaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaService service;

    // O Spring faz a injeção automática do seu EmpresaService pelo construtor
    public EmpresaController(EmpresaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Empresa> cadastrarEmpresa(@RequestBody @Valid EmpresaCadastroDTO dto) {
        // Aciona o serviço inteligente que gerencia os cenários de novos/antigos usuários e cria os vínculos
        Empresa novaEmpresa = service.cadastrarEmpresaParceira(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaEmpresa);
    }
    
 // NOVO ENDPOINT: Usado pelo FeignClient do servico-produto para validar as atividades permitidas
    @GetMapping("/{id}/atividades")
    public ResponseEntity<Set<Long>> obterAtividadesAutorizadas(@PathVariable Long id) {
        Set<Long> atividades = service.buscarAtividadesPorEmpresa(id);
        return ResponseEntity.ok(atividades);
    }
}
