import bb84.BB84;

import java.util.Scanner;

public class Main
{
    private static final Scanner scanner = new Scanner(System.in);

    private static boolean EVE_ENABLED = false;
    private static int BIT_LENGTH = 1000;
    private static double CHECK_RATE = 0.15;
    private static double ERROR_THRESHOLD = 0.11;

    public static void main(String[] args)
    {
        heroUI();

        while (true)
        {
            menuUI();

            try
            {
                System.out.print("%COM: ");
                int option = Integer.parseInt(scanner.next());

                switch (option)
                {
                    case 1 -> setBitLengthUI();
                    case 2 -> setErrorThresholdUI();
                    case 3 -> setCheckingRateUI();
                    case 4 -> EVE_ENABLED = !EVE_ENABLED;
                    case 5 -> BB84.action(EVE_ENABLED, BIT_LENGTH, CHECK_RATE, ERROR_THRESHOLD);
                    case 6 -> System.out.println("BBQ BB84, LidLowe, 2026\n");
                    case 7 -> { System.out.println("Goodbye..."); System.exit(0); }
                }
            }
            catch (Exception ignored) {}
        }
    }

    private static void heroUI()
    {
        System.out.print("""
                
                |----------------------|
                |                      |
                |  | Welcome to BBQ |  |
                |                      |
                |----------------------|
                
                """);
    }

    private static void menuUI()
    {
        System.out.printf("""
                
                |------------------------------|
                |             Menu             |
                |---|--------------------------|
                | 1 | Set bit length           | %d
                | 2 | Set error rate threshold | %.2f
                | 3 | Set checking rate        | %.2f
                | 4 | Enable/Disable Eve       | %s
                |---|--------------------------|
                | 5 | Launch                   |
                |---|--------------------------|
                | 6 | About                    |
                | 7 | Exit                     |
                |---|--------------------------|
                
                """,
                BIT_LENGTH, ERROR_THRESHOLD, CHECK_RATE, EVE_ENABLED? "Enabled" : "Disabled");
    }

    private static void setBitLengthUI()
    {
        while (true)
        {
            System.out.print("%BIT_LENGTH: ");

            try
            {
                int num = Integer.parseInt(scanner.next());

                if (num > 0)
                {
                    BIT_LENGTH = num;
                    break;
                }
            }
            catch (Exception ignored) {}
        }
    }

    private static void setErrorThresholdUI()
    {
        while (true)
        {
            System.out.print("%ERROR_THRESHOLD: ");

            try
            {
                double num = Double.parseDouble(scanner.next());

                if (num <= 1)
                {
                    ERROR_THRESHOLD = num;
                    break;
                }
            }
            catch (Exception ignored) {}
        }
    }

    private static void setCheckingRateUI()
    {
        while (true)
        {
            System.out.print("%CHECK_RATE: ");

            try
            {
                double num = Double.parseDouble(scanner.next());

                if (num <= 1)
                {
                    CHECK_RATE = num;
                    break;
                }
            }
            catch (Exception ignored) {}
        }
    }
}