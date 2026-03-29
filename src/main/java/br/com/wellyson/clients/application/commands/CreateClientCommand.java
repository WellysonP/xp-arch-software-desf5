package br.com.wellyson.clients.application.commands;

public record CreateClientCommand(String name, String email, String cpf, String phone, String adress) {
}
