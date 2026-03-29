package br.com.wellyson.orders.application.commands;

import java.math.BigDecimal;

public record OrderItemCommand(Long productId, Integer quantity, BigDecimal unitPrice) {}
