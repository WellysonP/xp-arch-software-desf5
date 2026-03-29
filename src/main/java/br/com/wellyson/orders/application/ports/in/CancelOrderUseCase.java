package br.com.wellyson.orders.application.ports.in;

public interface CancelOrderUseCase {
    void execute(Long id);
}
