package bb84;

import quantum.Basis;

import java.util.ArrayList;
import java.util.Random;

public class BB84
{
    private static final boolean EVE_ENABLED = false;
    private static final int BIT_LENGTH = 1000;
    private static final double CHECK_VAL_NUM = 0.15;
    private static final double ERROR_THRESHOLD = 0.11;

    public static boolean action()
    {
        /*
            Initialization
         */
        Alice.generatePhotons(BIT_LENGTH);

        if (EVE_ENABLED)
        {
            Eve.intercept(Alice.photons);
            Bob.measurePhotons(Eve.newPhotons);
        }
        else
        {
            Bob.measurePhotons(Alice.photons);
        }


        /*
            Creating Sifted
         */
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
        int siftedLen = indexes.size();
        boolean[] indexMap = new boolean[siftedLen];

        int totalChecked = 0;
        int mismatch = 0;

        while (totalChecked < siftedLen * CHECK_VAL_NUM)
        {
            int randomIndex = new Random().nextInt(0, siftedLen);

            if (indexMap[randomIndex])
            {
                continue;
            }

            if (aliceSifted.get(randomIndex) != bobSifted.get(randomIndex))
            {
                mismatch++;
            }

            indexMap[randomIndex] = true;
            totalChecked++;
        }


        /*
            Deleting publicised bits
         */
        ArrayList<Integer> aliceCheckedSifted = new ArrayList<>();
        ArrayList<Integer> bobCheckedSifted = new ArrayList<>();

        for (int i = 0; i < siftedLen; i++)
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
        if ((double) (mismatch) / totalChecked > ERROR_THRESHOLD)
        {
            System.out.println("Aborting...");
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

        if (!aliceResult.equals(bobResult))
        {
            return false;
        }


        return true;
    }
}
