package recipe.usecases;

import com.google.common.math.IntMath;
import com.google.common.primitives.Chars;
import com.google.common.primitives.Doubles;
import com.google.common.primitives.Floats;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import com.google.common.primitives.Shorts;
import com.google.common.primitives.UnsignedInts;
import com.google.common.primitives.UnsignedLongs;

public class GuavaPrimitiveDemo {

    public static void main(String[] args) {
        char char1 = 'a';
        char char2 = 'b';
        int int1 = 10;
        int int2 = 20;
        long long1 = 100L;
        long long2 = 200L;
        short short1 = 1000;
        short short2 = 2000;

        // Chars
        System.out.println("Chars compare: " + Chars.compare(char1, char2));

        // Ints
        System.out.println("Ints compare: " + Ints.compare(int1, int2));

        // Longs
        System.out.println("Longs compare: " + Longs.compare(long1, long2));

        // Shorts
        System.out.println("Shorts compare: " + Shorts.compare(short1, short2));

        // UnsignedInts
        System.out.println("UnsignedInts compare: " + UnsignedInts.compare(int1, int2));
        System.out.println("UnsignedInts divide: " + UnsignedInts.divide(int1, int2));

        // UnsignedLongs
        System.out.println("UnsignedLongs compare: " + UnsignedLongs.compare(long1, long2));
        System.out.println("UnsignedLongs divide: " + UnsignedLongs.divide(int1, int2));

        // IntMath
        try {
            System.out.println("IntMath checkedAdd: " + IntMath.checkedAdd(int1, int2));
            System.out.println("IntMath checkedSubtract: " + IntMath.checkedSubtract(int1, int2));
            System.out.println("IntMath checkedMultiply: " + IntMath.checkedMultiply(int1, int2));
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        // Doubles
        System.out.println("Doubles constrainToRange: " + Doubles.constrainToRange(5.0, 1.0, 10.0));

        // Floats
        System.out.println("Floats constrainToRange: " + Floats.constrainToRange(5.0f, 1.0f, 10.0f));

        // Longs
        System.out.println("Longs constrainToRange: " + Longs.constrainToRange(5L, 1L, 10L));
    }
}
