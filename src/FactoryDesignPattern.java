public class FactoryDesignPattern {

    public static void main(String[] args) {
        Discount disc = DiscountFactory.getDiscount(500);
        System.out.println(disc.getFinalPrice(500));
    }

}

class DiscountProperFactory{
}
class DiscountFactory{

    public static Discount getDiscount(int money) {

        if (money <= 100) {
            return new DiwaliDiscount();
        } else {
            return new RegularDiscount();
        }
    }
}

interface Discount {
    int getFinalPrice(int money);
}

class DiwaliDiscount implements Discount {
    @Override
    public int getFinalPrice(int money) {
        return 4*money;
    }
}

class RegularDiscount implements Discount {
    @Override
    public int getFinalPrice(int money) {
        return 9*money;
    }


}



