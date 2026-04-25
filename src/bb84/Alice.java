package bb84;

import common.random.Random;
import quantum.Basis;
import quantum.Photon;

import java.util.ArrayList;
import java.util.List;

public class Alice
{
    public static List<Photon> generatePhotons(int bitLen)
    {
        List<Photon> photons = new ArrayList<>();

        String randomBasis = Random.generateBits(bitLen);
        String randomBits = Random.generateBits(bitLen);

        for (int i = 0; i < bitLen; i++)
        {
            Basis basis = randomBasis.charAt(i) == '0' ? Basis.RECTILINEAR : Basis.DIAGONAL;
            int bit = Integer.parseInt(randomBits.substring(i, i + 1));

            photons.add(new Photon(bit, basis));
        }

        return photons;
    }
}
