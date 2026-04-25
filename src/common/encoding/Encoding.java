package common.encoding;

public class Encoding
{
    public static String byteToBin(byte bytes)
    {
        return Integer.toBinaryString(bytes & 0xFF);
    }

    public static String byteArrToBin(byte[] bytes)
    {
        StringBuilder bits = new StringBuilder();

        for (byte b : bytes)
        {
            bits.append(byteToBin(b));
        }

        return bits.toString();
    }
}
