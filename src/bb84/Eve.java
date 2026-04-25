package bb84;

import common.random.Random;
import quantum.Basis;
import quantum.Photon;

public class Eve
{
    public static Photon[] newPhotons;

    public static void intercept(Photon[] photons)
    {
        int bitLen = photons.length;
        newPhotons = new Photon[bitLen];

        int[] measuredBits = new int[bitLen];
        int[] bases = Random.generateBits(bitLen);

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

        for (int i = 0; i < bitLen; i++)
        {
            newPhotons[i] = new Photon(measuredBits[i], (bases[i] == 0) ? Basis.RECTILINEAR : Basis.DIAGONAL);
        }
    }
}
