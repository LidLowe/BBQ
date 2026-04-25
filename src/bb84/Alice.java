package bb84;

import common.random.Random;
import quantum.Basis;
import quantum.Photon;

public class Alice
{
    public static Photon[] photons;

    public static void generatePhotons(int bitLen)
    {
        photons = new Photon[bitLen];

        int[] bases = Random.generateBits(bitLen);
        int[] bits = Random.generateBits(bitLen);

        for (int i = 0; i < bitLen; i++)
        {
            Photon photon = new Photon(bits[i], bases[i] == 0? Basis.RECTILINEAR : Basis.DIAGONAL);
            photons[i] = photon;
        }
    }
}
