package br.com.wellyson.clients.adapters.in.rest.dtos;

import org.eclipse.microprofile.openapi.annotations.media.Schema;

import jakarta.validation.constraints.NotBlank;

public class UpdateClientRequest {

    @Schema(description = "Nome do cliente", examples = {"João Silva"})
    @NotBlank(message = "Nome é obrigatório")
    private String name;

    @Schema(description = "Telefone do cliente", examples = {"11999999999"})
    private String phone;

    @Schema(description = "Endereço do cliente", examples = {"Rua Exemplo, 123"})
    private String adress;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAdress() { return adress; }
    public void setAdress(String adress) { this.adress = adress; }
}
