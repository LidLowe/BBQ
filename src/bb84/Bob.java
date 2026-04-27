package bb84;

import bb84.statistics.Statistics;
import common.random.Random;
import quantum.Basis;
import quantum.Photon;

public class Bob
{
    public static int[] measuredBits;
    public static int[] bases;

    /* BASIS MATCH RATE STATISTICS */
    private static int stat_total_bases = 0;
    private static int stat_matched_bases = 0;

    public static void measurePhotons(Photon[] photons)
    {
        int bitLen = photons.length;

        measuredBits = new int[bitLen];
        bases = Random.generateBits(bitLen);

        for (int i = 0; i < bitLen; i++)
        {
            Basis basis = (bases[i] == 0) ? Basis.RECTILINEAR : Basis.DIAGONAL;

            if (basis == photons[i].basis)
            {
                measuredBits[i] = photons[i].bit;

                stat_matched_bases++;
            }
            else
            {
                measuredBits[i] = Random.generateBit();
            }

            stat_total_bases++;

        }

        sendStatistics();
    }

    private static void sendStatistics()
    {
        Statistics.setBasisMatchRate((double) stat_matched_bases / stat_total_bases);
    }
}
