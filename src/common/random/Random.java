package common.random;

import common.encoding.Encoding;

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

    public static byte[] generateBytes(int bitLen)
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

    public static String generateBits(int bitLen)
    {
        byte[] bytes = Random.generateBytes(bitLen);

        return Encoding.byteArrToBin(bytes).substring(0, bitLen);
    }
}