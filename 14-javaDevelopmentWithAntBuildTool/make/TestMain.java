import junit.framework.TestCase;
import static junit.framework.Assert.assertEquals;

public class TestMain extends TestCase {
	public void testSquare( ) {
		int expected = 4;
		int actual = Main.square(2);

		assertEquals( "square of 2 is not equal to 4", expected, actual );
	}

	public void testCube( ) {
		int expected = 8;
		int actual = Main.cube(2);

		assertEquals( "square of 2 is not equal to 4", expected, actual );
	}
}
