package br.com.wellyson.orders.application.commands;

import java.util.List;

public record CreateOrderCommand(Long clientId, List<OrderItemCommand> items) {}
