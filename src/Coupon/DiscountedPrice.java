package Coupon;

public class DiscountedPrice {

    public static void main(String[] args) {
        ProductPrice price = new RegularDisc(new ProductBasePrice(),5);
        System.out.println(price.getProductPrice());
    }
}

interface ProductPrice {
    double getProductPrice();
}

class ProductBasePrice implements ProductPrice{
    @Override
    public double getProductPrice() {
        return 100;
    }
}

abstract class DiscDecorator implements ProductPrice{

    ProductPrice productPrice;
    DiscDecorator(ProductPrice productPrice){
        this.productPrice=productPrice;
    }

    @Override
    public double getProductPrice() {
        return productPrice.getProductPrice();
    }
}

class RegularDisc extends DiscDecorator{
    double n;
    RegularDisc(ProductPrice price,double n){
        super(price);
        this.n = n;
    }

    @Override
    public double getProductPrice() {
        return (productPrice.getProductPrice())*(1-(n /100));
    }

}
