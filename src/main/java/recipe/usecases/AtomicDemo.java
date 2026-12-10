package recipe.usecases;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class AtomicDemo {

    public static void main(String[] args) {
        // AtomicBoolean
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        boolean expectedValue = true;
        boolean newValue = false;
        boolean result = atomicBoolean.weakCompareAndSetPlain(expectedValue, newValue);
        System.out.println("AtomicBoolean weakCompareAndSet: " + result);

        // AtomicInteger
        AtomicInteger atomicInteger = new AtomicInteger(10);
        int expectedIntValue = 10;
        int newIntValue = 20;
        boolean intResult = atomicInteger.weakCompareAndSetPlain(expectedIntValue, newIntValue);
        System.out.println("AtomicInteger weakCompareAndSet: " + intResult);

        // AtomicIntegerArray
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(3);
        int index = 0;
        int expectedIntArrayValue = 0;
        int newIntArrayValue = 5;
        boolean intArrayResult = atomicIntegerArray.weakCompareAndSetPlain(index, expectedIntArrayValue, newIntArrayValue);
        System.out.println("AtomicIntegerArray weakCompareAndSet: " + intArrayResult);

        // AtomicLong
        AtomicLong atomicLong = new AtomicLong(100L);
        long expectedLongValue = 100L;
        long newLongValue = 200L;
        boolean longResult = atomicLong.weakCompareAndSetPlain(expectedLongValue, newLongValue);
        System.out.println("AtomicLong weakCompareAndSet: " + longResult);

        atomicLongArrayDemo();
		atomicReferenceDemo();
		atomicReferenceArrayDemo();

	}

	private static void atomicLongArrayDemo() {
		long[] array = { 100L, 200L, 300L };
		AtomicLongArray atomicLongArray = new AtomicLongArray(array);
		System.out.println("Before weakCompareAndSet: " + atomicLongArray.get(0));
		int index = 0;
		long expected = 100L;
		long update = 1000L;
		boolean result = atomicLongArray.weakCompareAndSetPlain(index, expected, update);
		System.out.println("After weakCompareAndSet: " + atomicLongArray.get(0) + ", Result: " + result);
	}

	private static void atomicReferenceDemo() {
		AtomicReference<String> atomicReference = new AtomicReference<>("Hello");
		System.out.println("Before weakCompareAndSet: " + atomicReference.get());
		String expected = "Hello";
		String update = "World";
		boolean result = atomicReference.weakCompareAndSetPlain(expected, update);
		System.out.println("After weakCompareAndSet: " + atomicReference.get() + ", Result: " + result);
	}

	private static void atomicReferenceArrayDemo() {
		String[] array = { "One", "Two", "Three" };
		AtomicReferenceArray<String> atomicReferenceArray = new AtomicReferenceArray<>(array);
		System.out.println("Before weakCompareAndSet: " + atomicReferenceArray.get(0));
		int index = 0;
		String expected = "One";
		String update = "First";
		boolean result = atomicReferenceArray.weakCompareAndSetPlain(index, expected, update);
		System.out.println("After weakCompareAndSet: " + atomicReferenceArray.get(0) + ", Result: " + result);
	}
}
