import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
        // 1/2 / 6/4
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
                String input = s.nextLine();
                String[] parts = input.split(" ");
                Rational a = Rational.fromString(parts[0]);
                Rational b = Rational.fromString(parts[2]);
                String operation = parts[1];

                String output = "result is ";
                if (operation.equals("+")) {
                    output += a.add(b);
                } else if (operation.equals("-")) {
                    output += a.add(b.neg());
                } else if (operation.equals("*")) {
                    output += a.mul(b);
                } else if (operation.equals("/")) {
                    output += a.mul(b.inv());
                }
                System.out.println(output);
			}
		}

	}

}
