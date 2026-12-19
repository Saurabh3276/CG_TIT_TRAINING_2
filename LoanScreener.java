class LoanScreener{
    public static void main(String[] args){
        int score = 730;
        int inc   = 500000;
        int debtRatio = 32;

        if(score >= 750 &&  debtRatio <= 40){
            System.out.println("Approved (Prime 9.0%)");
        }

        else if(score>=600 && score < 750 && debtRatio <= 35 && inc >= 400000){
            System.out.println("Approved (Standard 11.5%)");
        }

        else{
            System.out.println("Loan Rejected");
        }
    }
}