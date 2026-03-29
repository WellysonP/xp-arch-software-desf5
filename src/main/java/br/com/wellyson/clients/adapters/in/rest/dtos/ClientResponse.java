package br.com.wellyson.clients.adapters.in.rest.dtos;

import java.time.ZonedDateTime;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import br.com.wellyson.clients.adapters.in.rest.enums.ClientStatusResponse;

public class ClientResponse {
    @Schema(description = "ID do cliente", examples = {"1"})
    private Long id;
    
    @Schema(description = "Nome do cliente", examples = {"João Silva"})
    private String name;
    
    @Schema(description = "Email do cliente", examples = {"joao.silva@example.com"})
    private String email;
    
    @Schema(description = "CPF do cliente", examples = {"000.000.00-00"})
    private String cpf;
    
    @Schema(description = "Telefone do cliente", examples = {"11999999999"})
    private String phone;
    
    @Schema(description = "Endereço do cliente", examples = {"Rua Exemplo, 123"})
    private String adress;

    @Schema(description = "Status do cliente", examples = {"ATIVO"})
    private ClientStatusResponse status;

    @Schema(description = "Data de criação do cliente")
    private ZonedDateTime createdAt;

    @Schema(description = "Data de atualização do cliente")
    private ZonedDateTime updatedAt;

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getCpf() {return cpf;}
    public void setCpf(String cpf) {this.cpf = cpf;}
    
    public String getPhone() {return phone;}
    public void setPhone(String phone) {this.phone = phone;}
    
    public String getAdress() {return adress;}
    public void setAdress(String adress) {this.adress = adress;}

    public ClientStatusResponse getStatus() {return status;}
    public void setStatus(ClientStatusResponse status) {this.status = status;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}
    
    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
