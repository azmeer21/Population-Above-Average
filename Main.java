
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] populations = new int[196];
        float total = 0;
        int count = 0, index = 0;
        
        System.out.print("Enter population values: ");
        int pop = input.nextInt();

        while (pop > 0) {
            populations[index++] = pop;
            total += pop;
            count++;
            pop = input.nextInt();
        }
        
        if (count > 0) {
            float avg = (total / count); 
            System.out.println("Total population: " + total);
            System.out.println("Number of countries: " + count);
            System.out.println("Average population: " + avg);
            
            System.out.print("Above average population values are: ");
            for (int i = 0; i < count; i++) {
                if(populations[i] > avg) {
                   System.out.println(populations[i]);
                }
            }
        } else {
            System.out.println("No valid population data entered.");
        }
    }

}
