package br.com.wellyson.clients.domain.models;

import java.time.ZonedDateTime;

import br.com.wellyson.clients.domain.enums.ClientStatus;

public class Client {
    private Long id;
    private String name;
    private String email;
    private String cpf;
    private String phone;
    private String adress;
    private ClientStatus status;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    public Client() {}

    public Client(String name, String email, String cpf, String phone, String adress) {
        validate(name, email, cpf);
        this.name = name;
        this.email = email;
        this.cpf = cpf;
        this.phone = phone;
        this.adress = adress;
    }

    public Client create(String name, String email, String cpf, String phone, String adress) {
        Client client = new Client(name, email, cpf, phone, adress);
        client.status = ClientStatus.ATIVO;
        client.createdAt = ZonedDateTime.now();
        client.updatedAt = ZonedDateTime.now();
        return client;
    }

    public void deactivate() {
        this.status = ClientStatus.INATIVO;
        this.updatedAt = ZonedDateTime.now();
    }

    public void update(String name, String phone, String adress) {
        validate(name, this.email, this.cpf);
        this.name = name;
        this.phone = phone;
        this.adress = adress;
        this.updatedAt = ZonedDateTime.now();
    }

    private void validate(String name, String email, String cpf) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Nome é obrigatório");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Email inválido");
        }

        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF é obrigatório");
        }

        if (cpf.length() != 11) {
            throw new IllegalArgumentException("CPF inválido");
        }
    }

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

    public ClientStatus getStatus() {return status;}
    public void setStatus(ClientStatus status) {this.status = status;}

    public ZonedDateTime getCreatedAt() {return createdAt;}
    public void setCreatedAt(ZonedDateTime createdAt) {this.createdAt = createdAt;}

    public ZonedDateTime getUpdatedAt() {return updatedAt;}
    public void setUpdatedAt(ZonedDateTime updatedAt) {this.updatedAt = updatedAt;}
}
