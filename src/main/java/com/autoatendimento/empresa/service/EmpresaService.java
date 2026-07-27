package com.autoatendimento.empresa.service;

import com.autoatendimento.empresa.dto.EmpresaCadastroDTO;
import com.autoatendimento.empresa.entity.Empresa;
import com.autoatendimento.empresa.entity.EnderecoComercial;
import com.autoatendimento.empresa.repository.EmpresaRepository;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@Service
public class EmpresaService {

    private final EmpresaRepository repository;
    private final RestTemplate restTemplate;

    private final String AUTH_CADASTRO_URL = "http://localhost:8081/auth/cadastro";
    private final String AUTH_VINCULO_URL = "http://localhost:8081/auth/vinculos";

    public EmpresaService(EmpresaRepository repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Transactional
    public Empresa cadastrarEmpresaParceira(EmpresaCadastroDTO dto) {
        String cnpjLimpo = dto.getCnpj().replaceAll("\\D", "");
        if (repository.findByCnpj(cnpjLimpo).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este CNPJ já está cadastrado.");
        }

        Long idUsuarioAdmin = dto.getUsuarioId();

        if (idUsuarioAdmin == null) {
            idUsuarioAdmin = criarUsuarioGlobalObterId(dto);
        }
        
     
        Empresa empresa = new Empresa();
        empresa.setCnpj(cnpjLimpo);
        empresa.setNomeFantasia(dto.getNomeFantasia());
        empresa.setStatus("ATIVO");

        EnderecoComercial end = new EnderecoComercial();
        end.setCep(dto.getCep().replaceAll("\\D", ""));
        end.setLogradouro(dto.getLogradouro());
        end.setNumero(dto.getNumero());
        end.setComplemento(dto.getComplemento());
        end.setBairro(dto.getBairro());
        end.setCidade(dto.getCidade());
        end.setUf(dto.getUf());
        empresa.setEndereco(end);
        
        if (dto.getAtividadesIds() != null) {
            empresa.setAtividadesIds(dto.getAtividadesIds());
        }


        Empresa empresaSalva = repository.save(empresa);

        criarVinculoMultiTenant(idUsuarioAdmin, empresaSalva.getId());

        return empresaSalva;
    }

    private Long criarUsuarioGlobalObterId(EmpresaCadastroDTO dto) {
        Map<String, String> payload = new HashMap<>();
        payload.put("login", dto.getAdministradorLogin().toLowerCase());
        payload.put("senha", dto.getAdministradorSenha());
        payload.put("nomeCompleto", dto.getAdministradorNome());
        payload.put("cpf", dto.getAdministradorCpf().replaceAll("\\D", ""));

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(AUTH_CADASTRO_URL, request, Map.class);
            
            if (response.getBody() != null && response.getBody().containsKey("id")) {
                return Long.valueOf(response.getBody().get("id").toString());
            }
            throw new RuntimeException("ID do usuário não foi retornado pelo serviço de Autenticação.");

        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Erro ao registrar administrador global do lojista: " + e.getMessage());
        }
    }

    private void criarVinculoMultiTenant(Long usuarioId, Long empresaId) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("usuarioId", usuarioId);
        payload.put("empresaId", empresaId);
        payload.put("perfil", "ADMIN");

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> request = new HttpEntity<>(payload, headers);

            restTemplate.postForEntity(AUTH_VINCULO_URL, request, Object.class);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Empresa criada, mas falhou ao gerar vínculo de acesso: " + e.getMessage());
        }
    }
    
    public java.util.Set<Long> buscarAtividadesPorEmpresa(Long empresaId) {
        Empresa empresa = repository.findById(empresaId)
                .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Empresa não encontrada com o ID informado."));
        return empresa.getAtividadesIds();
    }

}
