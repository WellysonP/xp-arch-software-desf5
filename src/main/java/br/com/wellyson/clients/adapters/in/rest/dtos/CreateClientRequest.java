package br.com.wellyson.clients.adapters.in.rest.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

public class CreateClientRequest {

    @Schema(description = "Nome do cliente", examples = {"João Silva"})
    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @Schema(description = "Email do cliente", examples = {"joao.silva@example.com"})
    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String email;

    @Schema(description = "CPF do cliente (somente números)", examples = {"12345678901"})
    @NotBlank(message = "CPF é obrigatório")
    @Size(min = 11, max = 11, message = "CPF deve ter 11 dígitos")
    private String cpf;
    
    @Schema(description = "Telefone do cliente", examples = {"11999999999"})
    private String phone;
    
    @Schema(description = "Endereço do cliente", examples = {"Rua Exemplo, 123"})
    private String adress;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    
    public String getAdress() { return adress; }
    public void setAdress(String adress) { this.adress = adress; }
}
