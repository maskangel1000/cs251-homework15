package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the 
 * numerator and denominator are 32 bit integers, 
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

    /** The denominator and numerator for this Rational number */
	private final int den, num;
	// Data Structure invariant:
	// den must be positive and if num is zero, must be 1.
	// If num is not zero than the gcd of the two
	// must be one.

	/**
	 * Create the rational number n/1.
	 * @param n integer value
	 */
	public Rational(int n) {
		num = n;
		den = 1;
	}

	/**
	 * Return the (positive) greatest common divisor
	 * of two non-negative integers.
	 * If one (or both) are 0, return the largest of the absolute
	 * values of the two numbers.
	 * In other words, return the largest positive number n
	 * such that n divides both a and b.  
	 * For example the GCD of -12 and 18 is 6.
	 * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
	 * @param a first number
	 * @param b second number
	 * @return GCD of the two arguments
	 */
	public static long gcd(long a, long b) {
        if (a == Long.MIN_VALUE && b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return Math.abs(a);
	}

	/**
	 * Create the representation of m/n as a rational number.
	 * @param m numerator
	 * @param n denominator, must not be zero
	 * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
	 * where the denominator is positive.  For example, if n is zero, or if m is 1, and
	 * n is Integer.MIN_VALUE.
	 * 
	 */
	public Rational(int m, int n) {
		this((long)m, (long)n); // let the private constructor handle all the work.
	}

	// Internal constructor so that intermediate computatiosn can get bigger than
	// the size of an int.
	private Rational (long m, long n) {
        if (n == 0) {
            throw new ArithmeticException("n cannot be 0");
        }

        long gcd = gcd(m, n);
        m /= gcd;
        n /= gcd;

        if (n < 0) {
            m = Math.negateExact(m);
            n = Math.negateExact(n);
        }

		num = Math.toIntExact(m); // will throw ArithmeticException if out of range
		den = Math.toIntExact(n);
	}

    /** The rational number zero */
	public static final Rational ZERO = new Rational(0,1);
    /** The rational number one */
	public static final Rational ONE = new Rational(1, 1);
    /** The rational number two */
	public static final Rational TWO = new Rational(2, 1);
    /** The rational number one half */
	public static final Rational HALF = new Rational(1, 2);

	@Override
	public String toString() {
		return num + "/" + den;
	}

	/**
	 * Return the rational with the given output.
	 * This method should accept strings of the form m/n
	 * so that <code>r.equals(fromString(r.toString()))</code> returns true
	 * @param s string, must not be null
	 * @exception IllegalArgumentException if there is no '/' in the string
	 * @exception NumberFormatException if either number is badly formatted
	 * @return rational described by the string
	 * @exception ArithmeticException if the rational number cannot be represented
	 */
	public static Rational fromString(String s) {
        int index = s.indexOf("/");

        if (index == -1) {
            throw new IllegalArgumentException("input must be in the form m/n");
        }

        String first = s.substring(0, index);
        String second = s.substring(index+1);
        long m = Long.parseLong(first);
        long n = Long.parseLong(second);

        if (n == 0) {
            throw new ArithmeticException("denominator must not be zero");
        }

        return new Rational(m, n);
	}

	/**
	 * Convert this rational to its closest double approximation.
	 * @return the closest double approximation
	 */
	public double asDouble() {
		return (double) num / (double) den;
	}

	@Override
	public boolean equals(Object x) {
		if (!(x instanceof Rational)) {
            return false;
        }

        Rational r = (Rational) x;
        return num == r.num && den == r.den;
	}

	@Override
	public int hashCode() {
		return Double.hashCode(asDouble());
	}

	@Override
	public int compareTo(Rational r) {
		long a = (long) num * r.den;
        long b = (long) den * r.num;
        return Long.compare(a, b);
	}

	/**
	 * Return the sum of this rational and the argument.
	 * @param r rational to add, must not be null
	 * @return the sum of this rational and r
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational add(Rational r) {
		return new Rational(
            (long) num * r.den + (long) r.num * den,
            (long) den * r.den
        );
	}

    /**
     * Return the arithmetic negation of this rational: −m/n.
     * If one wishes to subtract two rational numbers
     * r1 and r2, one can use r1.add(r2.neg()).
     * @return the arithmetic negation of this rational: -m/n
     * @exception ArithmeticException if the negation cannot be represented
     */
	public Rational neg() {
        return new Rational(-(long) num, (long) den);
	}

    /**
     * Return the product of this and the argument rational numbers.
     * @param r the number to be multiplied by this rational
     * @return the product of this and the argument rational numbers
     * @exception ArithmeticException if the product cannot be represented
     * @exception NullPointerException if r is null
     */
	public Rational mul(Rational r) {
		if (r == null) {
            throw new NullPointerException("r must not be null");
        }

        return new Rational(
            (long) num * r.num,
            (long) den * r.den
        );
	}

    /**
     * Return the multiplicative inverse of this rational n/m. This operation will throw an
     * ArithmeticException if the inverse cannot be represented, for example if this rational
     * is zero. This operation can be used to implement division.
     * @return the multiplicative inverse of this rational n/m
     * @exception ArithmeticException if the inverse cannot be represented
     */
	public Rational inv() {
		return new Rational((long) den, (long) num);
	}
}
