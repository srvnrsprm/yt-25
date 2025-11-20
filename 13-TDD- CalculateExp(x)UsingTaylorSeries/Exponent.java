public class Exponent {
    public static float expToPower( int x ) {
        float sum = 1 + x;
        float nmrtr = x;
        float dnmntr = 1;

        for( int i=2; i<=10; i++ ) {
            nmrtr *= x;
            dnmntr *= i;
            sum += (float)nmrtr / dnmntr;
        }
        return sum;
    }
}
