public class HotelPrice {
    public static void main(String[] args) {
        char roomType = 'D'; 
        int nights = 3;
        boolean isWeekend = true;
        boolean isPeakSeason = true;
        boolean hasBreakfast = true;
        int basePrice = 0;

        switch(roomType){
            case 'S':
                basePrice = 2500;
                break;
            case 'D':
                basePrice = 4000;
                break;
            case 'U':
                basePrice = 7000;
                break;
        }

        if(isPeakSeason){
            basePrice = basePrice + (int)(basePrice * 0.25);
        }

        if(isWeekend){
            basePrice = basePrice + 500;
        }

        if(hasBreakfast){
            basePrice = basePrice + 350;
        }
        System.out.println("Nightly Rate: " + basePrice);
        int totalPrice = basePrice * nights;
        System.out.println(nights + " nights - total: " + totalPrice);
    }
}
