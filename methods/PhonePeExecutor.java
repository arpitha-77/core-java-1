class PhonePeExecutor {

    public static void main(String[] arg) {

        double price = PhonePe.searchInsurancePremium("Hdfc Ergo");
        System.out.println(price);

        price = PhonePe.searchInsurancePremium("Star");
        System.out.println(price);

        price = PhonePe.searchInsurancePremium("Icici Lombard");
        System.out.println(price);

        price = PhonePe.searchInsurancePremium("Aqua");
        System.out.println(price);

        price = PhonePe.searchInsurancePremium("Care Health");
        System.out.println(price);

    }

}