package ge.bo.virtual.threads.virtualthreads.util;

public class Util {

    private Util() {}

    public static int percentage(long obtained, long total) {
        return (int) Math.round(((double) obtained / total) * 100);
    }

    public static double efficiency(long systemTime, long virtualTime) {
        return Math.round((double) systemTime / virtualTime * 10.0) / 10.0;
    }
}
