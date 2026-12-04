package lld.bookMyShow.services;

public interface PaymentService {
    boolean pay(String userId, int amount);
    void refund(String userId, int amount);
}
