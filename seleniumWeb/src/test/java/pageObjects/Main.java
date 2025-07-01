package pageObjects;

class Main {
    public static void main(String[] args) {
        int number = 58246;
        int result=0;
        int a=1;
        for (int digit = 0; digit <= 9; digit++) 
        {
            int temp = number;    
            while (temp > 0)
            {
                int currentDigit = temp % 10;
                if (currentDigit == digit) 
                {
                	result=result*10+currentDigit;
                	
                    //System.out.print(currentDigit);
                }
                temp = temp / 10;
            }
        }
        
        System.out.print(result);
    }
}
