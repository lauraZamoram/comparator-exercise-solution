package edu.epam.fop.lambdas;

import static java.lang.Math.PI;
import java.util.Comparator;

public final class RadianComparator {

  /*
   * Compares 2 angles (passed in radians). The angle counts from 0 up to 2π, the
   * period must
   * be ignored, i.e. if angle is greater than 2π, then it must be converted to
   * the range [0; 2π).
   * Precision must be 0.001 (delta), so if |a - b| < 0.001, then a == b.
   * 0 == 2π
   */
  public static Comparator<Double> get() {
    // TODO write your code here
    return (a, b) -> {

      if (a == null || b == null) {
        if (a == null && b == null)
          return 0;
        return (a == null) ? -1 : 1;
      }

      double period = 2 * Math.PI;
      a = a % period;
      b = b % period;
      if (a < 0)
        a += period;
      if (b < 0)
        b += period;

      double diff = Math.abs(a - b);
      diff = Math.min(diff, period - diff);

      if (diff < 0.001) {
        return 0;
      }

      return Double.compare(a, b);

    };

  }
}
