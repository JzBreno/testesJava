package simples;

public class MegaStore {

    public enum DiscountType {
        Standard,
        Seasonal,
        Weight;
    }

    public static double getDiscountedPrice(double cartWeight,
                                            double totalPrice,
                                            DiscountType discountType) {
        if(discountType.equals(DiscountType.Weight)) {
            return cartWeight > 10 ? (totalPrice - (totalPrice * 0.06)) : (totalPrice - (totalPrice * 0.18));
        }else if(discountType.equals(DiscountType.Seasonal)) {
            return totalPrice - (totalPrice * 0.12);
        }else{
            return totalPrice - (totalPrice * 0.06);
        }

    }

    public static void main(String[] args) {
        System.out.println(getDiscountedPrice(12, 100, DiscountType.Weight));
    }
}
//standard -> 6%
//seasonal -> 12%
//weight -> weight <= 10 -> 6%
//weight -> weight > 10 -> 18%