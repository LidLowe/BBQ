package bb84;

import bb84.statistics.Statistics;
import quantum.Basis;

import java.util.ArrayList;
import java.util.Random;

public class BB84
{
    private static int stat_sifted_len;
    private static int stat_total_bits_checked;
    private static double stat_error_rate;
    private static int stat_final_len;

    public static boolean action(boolean EVE_ENABLED, int BIT_LENGTH, double CHECK_VAL_NUM, double ERROR_THRESHOLD)
    {
        long initTime = System.nanoTime();
        System.out.printf("[%.1f ms] Program initialized\n", (System.nanoTime() - initTime) / 1_000_000.0);


        /*
            Initialization
         */
        Alice.generatePhotons(BIT_LENGTH);
        System.out.printf("[%.1f ms] Alice generated photons\n", (System.nanoTime() - initTime) / 1_000_000.0);

        if (EVE_ENABLED)
        {
            Eve.intercept(Alice.photons);
            System.out.printf("[%.1f ms] Eve intercepted and regenerated photons\n", (System.nanoTime() - initTime) / 1_000_000.0);

            Bob.measurePhotons(Eve.newPhotons);
            System.out.printf("[%.1f ms] Bob measured photons\n", (System.nanoTime() - initTime) / 1_000_000.0);
        }
        else
        {
            Bob.measurePhotons(Alice.photons);
            System.out.printf("[%.1f ms] Bob measured photons\n", (System.nanoTime() - initTime) / 1_000_000.0);
        }


        /*
            Creating Sifted
         */
        System.out.printf("[%.1f ms] Creating sifted...\n", (System.nanoTime() - initTime) / 1_000_000.0);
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

        System.out.printf("[%.1f ms] Sifted has been created\n", (System.nanoTime() - initTime) / 1_000_000.0);



        /*
            Taking random 15% bits from sifted
         */
        System.out.printf("[%.1f ms] Taking random %d bits from sifted\n", (System.nanoTime() - initTime) / 1_000_000.0, (int) (CHECK_VAL_NUM * 100));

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
        System.out.printf("[%.1f ms] Cleaning sifted\n", (System.nanoTime() - initTime) / 1_000_000.0);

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
        System.out.printf("[%.1f ms] Checking error rate\n", (System.nanoTime() - initTime) / 1_000_000.0);

        stat_error_rate = (double) (stat_mismatch_bits) / stat_total_bits_checked;
        if (stat_error_rate > ERROR_THRESHOLD)
        {
            System.out.printf("[%.1f ms] Too many errors. Aborting...\n", (System.nanoTime() - initTime) / 1_000_000.0);
            sendStatistics();
            Statistics.showStatistics();

            return false;
        }


        /*
            Privacy amplification
         */
        System.out.printf("[%.1f ms] Amplifying\n", (System.nanoTime() - initTime) / 1_000_000.0);

        int checkedSiftedLen = aliceCheckedSifted.size();
        ArrayList<Integer> aliceResult = new ArrayList<>();
        ArrayList<Integer> bobResult = new ArrayList<>();

        for (int i = 0; i < checkedSiftedLen - 1; i += 2)
        {
            aliceResult.add(aliceCheckedSifted.get(i) ^ aliceCheckedSifted.get(i + 1));
            bobResult.add(bobCheckedSifted.get(i) ^ bobCheckedSifted.get(i + 1));
        }

        stat_final_len = aliceResult.size();

        Statistics.setTotalPhotons(BIT_LENGTH);
        sendStatistics();
        Statistics.showStatistics();

        return true;
    }

    private static void sendStatistics()
    {
        Statistics.setSiftedLen(stat_sifted_len);
        Statistics.setTotalBitsChecked(stat_total_bits_checked);
        Statistics.setErrorRate(stat_error_rate);
        Statistics.setFinalLen(stat_final_len);
    }
}
