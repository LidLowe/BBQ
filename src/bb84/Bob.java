package bb84;

import common.random.Random;
import quantum.Basis;
import quantum.Photon;

public class Bob
{
    public static int[] measuredBits;
    public static int[] bases;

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
                continue;
            }

            measuredBits[i] = Random.generateBit();
        }
    }
}
