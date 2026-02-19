public class Main {
    public static void main(String[] args)
    {
        // declarations
        double fallMaintenance;
        double winterMaintenance;
        double springMaintenance;
        double summerMaintenance;
        double totalCost;

        // prompt user
        System.out.println("Enter Fall maintenance cost.");
        // Simulate user input
        fallMaintenance = 20;
        System.out.println("Fall maintenance cost is " + fallMaintenance + ".");

        System.out.println("Enter Winter maintenance cost.");
        winterMaintenance = 50;
        System.out.println("Winter maintenance cost is " + winterMaintenance + ".");

        System.out.println("Enter Spring maintenance cost");
        springMaintenance = 55;
        System.out.println("Spring maintenance cost is " + springMaintenance + ".");

        System.out.println("Enter Summer maintenance cost");
        summerMaintenance = 80;
        System.out.println("Summer maintenance cost is " + summerMaintenance + ".");

        totalCost = summerMaintenance = fallMaintenance + winterMaintenance + springMaintenance + summerMaintenance;
        System.out.println("The total maintenance cost is " + totalCost + ".");
    }
}


