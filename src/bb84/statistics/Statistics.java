package bb84.statistics;

public class Statistics
{
    private static int totalPhotons;
    private static double basisMatchRate;
    private static int siftedLen;
    private static int totalBitsChecked;
    private static double errorRate;
    private static int finalLen;
    private static double efficiency;

    /* Receiving from BB84 */
    public static void setTotalPhotons(int value)
    {
        totalPhotons = value;
    }

    /* Receiving from Bob */
    public static void setBasisMatchRate(double value)
    {
        basisMatchRate = value * 100;
    }

    /* Receiving from BB84 */
    public static void setSiftedLen(int value)
    {
        siftedLen = value;
    }

    /* Receiving from BB84 */
    public static void setTotalBitsChecked(int value)
    {
        totalBitsChecked = value;
    }

    /* Receiving from BB84 */
    public static void setErrorRate(double value)
    {
        errorRate = value * 100;
    }

    /* Receiving from BB84 */
    public static void setFinalLen(int value)
    {
        finalLen = value;
        setEfficiency();
    }

    private static void setEfficiency()
    {
        efficiency = ((double) finalLen / totalPhotons) * 100;
    }

    public static void showStatistics()
    {
        System.out.printf("""
                
                |------------------------------|
                |          Statistics          |
                |------------------------------|
                | Total photons transmitted    | %s
                | Basis match rate             | %.1f%%
                | Sifted Length                | %s
                | Bits used for error checking | %s
                | Error rate                   | %.1f%%
                | Final key length             | %s
                | Efficiency                   | %.1f%%
                |------------------------------|
                | Status                       | %s
                |------------------------------|
                
                """,
                totalPhotons,
                basisMatchRate,
                siftedLen,
                totalBitsChecked,
                errorRate,
                finalLen,
                efficiency,
                finalLen != 0? "Completed" : "Aborted on action"
        );
    }
}
