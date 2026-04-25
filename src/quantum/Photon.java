package quantum;

public class Photon
{
    public final int bit;
    public final Basis basis;
    public final int polarization;

    public Photon(int bit, Basis basis) {
        this.bit = bit;
        this.basis = basis;

        switch (basis)
        {
            case RECTILINEAR -> polarization = (bit == 0)? 0 : 90;
            default -> polarization = (bit == 0)? 45 : 135;
        }
    }
}
