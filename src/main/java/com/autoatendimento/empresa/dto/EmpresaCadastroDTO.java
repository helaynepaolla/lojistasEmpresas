package com.autoatendimento.empresa.dto;

import jakarta.validation.constraints.NotBlank;

public class EmpresaCadastroDTO {
	
	// NOVO: Lista de IDs das atividades selecionadas no checkbox do Frontend
    private java.util.Set<Long> atividadesIds;	
 
    // --- DADOS DA EMPRESA (Obrigatórios em ambos os cenários) ---
    @NotBlank(message = "CNPJ é obrigatório") 
    private String cnpj;
    
    @NotBlank(message = "Nome fantasia é obrigatório") 
    private String nomeFantasia;

    // --- ENDEREÇO DA EMPRESA (Obrigatórios em ambos os cenários) ---
    @NotBlank private String cep;
    @NotBlank private String logradouro;
    @NotBlank private String numero;
    private String complemento;
    @NotBlank private String bairro;
    @NotBlank private String cidade;
    @NotBlank private String uf;

    // --- CENÁRIO 1: Se o usuário já existe, o frontend envia apenas o ID dele ---
    private Long usuarioId;

    // --- CENÁRIO 2: Se o usuário NÃO existe, o frontend envia os dados para criar o login global ---
    private String administradorNome;
    private String administradorCpf;
    private String administradorLogin; // E-mail
    private String administradorSenha;

    // --- Getters e Setters para todos os campos ---
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public String getNomeFantasia() { return nomeFantasia; }
    public void setNomeFantasia(String nomeFantasia) { this.nomeFantasia = nomeFantasia; }
    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }
    public String getLogradouro() { return logradouro; }
    public void setLogradouro(String logradouro) { this.logradouro = logradouro; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getComplemento() { return complemento; }
    public void setComplemento(String complemento) { this.complemento = complemento; }
    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }
    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }
    public String getUf() { return uf; }
    public void setUf(String uf) { this.uf = uf; }
    
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    
    public String getAdministradorNome() { return administradorNome; }
    public void setAdministradorNome(String administradorNome) { this.administradorNome = administradorNome; }
    public String getAdministradorCpf() { return administradorCpf; }
    public void setAdministradorCpf(String administradorCpf) { this.administradorCpf = administradorCpf; }
    public String getAdministradorLogin() { return administradorLogin; }
    public void setAdministradorLogin(String administradorLogin) { this.administradorLogin = administradorLogin; }
    public String getAdministradorSenha() { return administradorSenha; }
    public void setAdministradorSenha(String administradorSenha) { this.administradorSenha = administradorSenha; }
    
    // Getter e Setter para este campo:
    public java.util.Set<Long> getAtividadesIds() { return atividadesIds; }
    public void setAtividadesIds(java.util.Set<Long> atividadesIds) { this.atividadesIds = atividadesIds; }
    

}
