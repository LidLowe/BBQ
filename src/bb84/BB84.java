package bb84;

import bb84.statistics.Statistics;
import quantum.Basis;

import java.util.ArrayList;
import java.util.Random;
import java.util.Timer;

public class BB84
{
    private static final boolean EVE_ENABLED = false;
    private static final int BIT_LENGTH = 1000;
    private static final double CHECK_VAL_NUM = 0.15;
    private static final double ERROR_THRESHOLD = 0.11;

    private static int stat_sifted_len;
    private static int stat_total_bits_checked;
    private static double stat_error_rate;
    private static int stat_final_len;

    public static boolean action()
    {
        long initTime = System.nanoTime();
        System.out.printf("[%s] Alice is transmitting photons\n", initTime - System.nanoTime());

        /*
            Initialization
         */


        Alice.generatePhotons(BIT_LENGTH);
        System.out.printf("[%s] Alice is generated photons\n", System.nanoTime());

        if (EVE_ENABLED)
        {
            System.out.print("""
                Eve is ENABLED
                Initializing: Eve
                Eve is intercepting Alice's photons
                
                Initializing: Bob
                Bob is receiving Eve's photons
                
                """);
            Eve.intercept(Alice.photons);
            Bob.measurePhotons(Eve.newPhotons);
        }
        else
        {
            System.out.print("""
                Eve is DISABLED
                
                Initializing: Bob
                Bob is receiving Alice's photons
                
                """);
            Bob.measurePhotons(Alice.photons);
        }


        /*
            Creating Sifted
         */
        System.out.print("""
            Eve is ENABLED
            Eve is intercepting Alice's photons
                
            Bob is receiving Eve's photons
                
            """);
        ArrayList<Integer> indexes = new ArrayList<>();

        for (int i = 0; i < BIT_LENGTH; i++)
        {
            int aliceBasis = Alice.photons[i].basis == Basis.RECTILINEAR? 0 : 1;

            if (aliceBasis == Bob.bases[i])
            {
                indexes.add(i);
            }
        }

        ArrayList<Integer> aliceSifted = new ArrayList<>();
        ArrayList<Integer> bobSifted = new ArrayList<>();

        for (int index : indexes)
        {
            aliceSifted.add(Alice.photons[index].bit);
            bobSifted.add(Bob.measuredBits[index]);
        }


        /*
            Taking random 15% bits from sifted
         */
        stat_sifted_len = indexes.size();
        boolean[] indexMap = new boolean[stat_sifted_len];

        stat_total_bits_checked = 0;
        int stat_mismatch_bits = 0;

        while (stat_total_bits_checked < stat_sifted_len * CHECK_VAL_NUM)
        {
            int randomIndex = new Random().nextInt(0, stat_sifted_len);

            if (indexMap[randomIndex])
            {
                continue;
            }

            if (!aliceSifted.get(randomIndex).equals(bobSifted.get(randomIndex)))
            {
                stat_mismatch_bits++;
            }

            indexMap[randomIndex] = true;
            stat_total_bits_checked++;
        }


        /*
            Deleting publicised bits
         */
        ArrayList<Integer> aliceCheckedSifted = new ArrayList<>();
        ArrayList<Integer> bobCheckedSifted = new ArrayList<>();

        for (int i = 0; i < stat_sifted_len; i++)
        {
            if (!indexMap[i])
            {
                aliceCheckedSifted.add(aliceSifted.get(i));
                bobCheckedSifted.add(bobSifted.get(i));
            }
        }


        /*
            Error checking
         */
        System.out.printf("\nstat_mismatch_bits: %s\n", stat_mismatch_bits);
        stat_error_rate = (double) (stat_mismatch_bits) / stat_total_bits_checked;
        if (stat_error_rate > ERROR_THRESHOLD)
        {
            System.out.println("Aborting...");
            sendStatistics();
            return false;
        }


        /*
            Privacy amplification
         */
        int checkedSiftedLen = aliceCheckedSifted.size();
        ArrayList<Integer> aliceResult = new ArrayList<>();
        ArrayList<Integer> bobResult = new ArrayList<>();

        for (int i = 0; i < checkedSiftedLen - 1; i += 2)
        {
            aliceResult.add(aliceCheckedSifted.get(i) ^ aliceCheckedSifted.get(i + 1));
            bobResult.add(bobCheckedSifted.get(i) ^ bobCheckedSifted.get(i + 1));
        }

        stat_final_len = aliceResult.size();
        sendStatistics();

        return true;
    }

    private static void sendStatistics()
    {
        Statistics.setTotalPhotons(BIT_LENGTH);
        Statistics.setSiftedLen(stat_sifted_len);
        Statistics.setTotalBitsChecked(stat_total_bits_checked);
        Statistics.setErrorRate(stat_error_rate);
        Statistics.setFinalLen(stat_final_len);
    }
}
