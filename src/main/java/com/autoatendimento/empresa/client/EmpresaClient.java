package com.autoatendimento.empresa.client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Set;

@FeignClient(name = "servico-lojistas-empresas", url = "http://localhost:8082") // Use o nome do serviço no Discovery ou URL direta
public interface EmpresaClient {

	// Endpoint que busca apenas a lista de IDs de atividades que a empresa possui cadastrada
	@GetMapping("/api/empresas/{id}/atividades")
	Set<Long> buscarAtividadesAutorizadas(@PathVariable("id") Long empresaId);
}


