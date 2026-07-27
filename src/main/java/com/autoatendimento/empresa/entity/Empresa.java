package com.autoatendimento.empresa.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "empresas")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 14)
    private String cnpj;

    @Column(nullable = false)
    private String nomeFantasia;

    @Column(nullable = false)
    private String status = "ATIVO";

    @Embedded
    private EnderecoComercial endereco;
    
 // NOVO: Guarda a lista de IDs das Atividades/Categorias autorizadas para este CNPJ
    @ElementCollection
    @CollectionTable(name = "empresas_atividades", joinColumns = @JoinColumn(name = "empresa_id"))
    @Column(name = "categoria_id")
    private Set<Long> atividadesIds = new HashSet<>();

    @Column(nullable = false)
    private LocalDateTime dataCadastro = LocalDateTime.now();

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public String getNomeFantasia() { return nomeFantasia; }
    public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public EnderecoComercial getEndereco() { return endereco; }
    public void setEndereco(EnderecoComercial endereco) { this.endereco = endereco; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
	public Set<Long> getAtividadesIds() {
		return atividadesIds;
	}
	public void setAtividadesIds(Set<Long> atividadesIds) {
		this.atividadesIds = atividadesIds;
	}


}
