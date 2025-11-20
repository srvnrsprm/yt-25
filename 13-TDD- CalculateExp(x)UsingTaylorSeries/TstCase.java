import junit.framework.TestCase;
import static junit.framework.Assert.assertEquals;

public class TstCase extends TestCase {
    public void testExpToOne() {
        float actual = (float) Math.exp(1);
        float expected = Exponent.expToPower( 1 );//2.7183f;
        assertEquals( "Exponent of One fails", expected, actual, 0.00001f );
    }

     public void testExpToMinusOne() {
        float actual = (float) Math.exp(-1);
        float expected = Exponent.expToPower( -1 );
        assertEquals( "Exponent of minus one fails", expected, actual, 0.0001f );
    }
}
