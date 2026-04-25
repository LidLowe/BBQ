package common.random;

import common.encoding.Encoding;

import java.util.ArrayList;
import java.util.List;

public class Random
{
    private static long seed;

    static {
        long seedN1 = System.nanoTime();
        long seedN2 = Thread.currentThread().getId();
        long seedN3 = Runtime.getRuntime().freeMemory();
        seed = seedN1 ^ seedN2 ^ seedN3;

        for (int i = 0; i < 99; i++)
        {
            seed ^= (seed << 13);
            seed ^= (seed >>> 17);
            seed ^= (seed << 5);
        }
    }

    private static byte[] generateBytes(int bitLen)
    {
        byte[] result;

        switch (bitLen % 8)
        {
            case 0 -> result = new byte[bitLen / 8];
            default -> result = new byte[bitLen / 8 + 1];
        }

        for (int i = 0; i < result.length; i++)
        {
            seed ^= (seed << 13);
            seed ^= (seed >>> 17);
            seed ^= (seed << 5);

            result[i] = (byte) (seed & 0xFF);
        }

        return result;
    }

    public static int[] generateBits(int bitLen)
    {
        int[] result = new int[bitLen];

        byte[] bytes = Random.generateBytes(bitLen);
        String bits = Encoding.byteArrToBin(bytes).substring(0, bitLen);

        for (int i = 0; i < bitLen; i++)
        {
            result[i] = Integer.parseInt(bits.substring(i, i + 1));
        }

        return result;
    }

    public static int generateBit()
    {
        return generateBits(1)[0];
    }
}