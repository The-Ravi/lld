package lld.bookMyShow.services;

public class FakePaymentService implements PaymentService{
    @Override
    public boolean pay(String userId, int amount) {
        System.out.println("Payment charged + " +userId +" Rs " + amount);
        return  true;
    }

    @Override
    public void refund(String userId, int amount) {
        System.out.println("Payment refunded + " +userId +" Rs " + amount);
    }
}
