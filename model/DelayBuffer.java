import java.util.Arrays;

/**
* The buffer remembers the last values of A, which is 1,500 at dt = 0.01, instead of all 144,000 values
* Each slot in the buffer is read and overwritten. The written value comes back at exactly n + d steps (delaySteps value)
*/
public final class DelayBuffer {
    private final double[] buffer;
    private int index;

    public DelayBuffer(int delaySteps, double initialValue) {
        buffer = new double[delaySteps];
        Arrays.fill(buffer, initialValue); // history before t = 0
    }

    /** Stores the current value and returns the value from delaySteps ago. */
    public double exchange(double current) {
        if (buffer.length == 0) {
            return current; // t = 0, no delay
        }
        double delayed = buffer[index];
        buffer[index] = current;

        index = (index + 1) % buffer.length;

        return delayed;
    }
}
