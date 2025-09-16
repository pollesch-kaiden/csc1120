/*
 * Course: CSC1120
 * Spring 2024
 * Lab 11
 * Name: Kaiden Pollesch
 * Created: 4/3/24
 */
package polleschk.model;

/**
 * AutoCompleter interface;
 */
public interface AutoCompleter {
    /**
     * add a word to an array list
     * @param word word being added
     * @return true if added false if not added
     */
    boolean add(String word);

    /**
     * find an exact match in array list
     * @param target target to be matched with
     * @return true if there is a match false if not
     */

    boolean exactMatch(String target);

    /**
     * get size, length of the array list
     * @return the size
     */

    int size();

    /**
     * get the type of list that is being used
     * @return a string displaying the backing class.
     */
    String getBackingClass();

    /**
     * method that has an all match a certain prefix
     * @param prefix that each word should match
     * @return a string array of all words that fit the prefix
     */
    String[] allMatches(String prefix);

    /**
     * method format that formats a certain time in nanoseconds to
     * days, hours, minutes, seconds, milliseconds, microseconds, and nanoseconds
     * @param nanoseconds the time in nanoseconds given to me
     * @return the string of how long in regular time that the given nanoseconds is
     */
    static String format(long nanoseconds) {
        int hoursInDay = 24;
        int minutesInHour = 60;
        int secondsInMinute = 60;
        double secInNanoDouble = 1000000000.0;
        double milliInNano = 1000000.0;
        double microInNano = 1000.0;
        long microseconds = nanoseconds / 1000;
        long milliseconds = nanoseconds / 1000000;
        long seconds = nanoseconds / 1000000000;
        long minutes = seconds / secondsInMinute;
        long hours = minutes/ minutesInHour;
        long days = hours / hoursInDay;

        if (days > 0) {
            hours %= hoursInDay;
            minutes %= minutesInHour;
            return days + " day(s) " + hours + " hour(s) " + minutes + " minute(s)";
        } else if (hours > 0) {
            seconds %= secondsInMinute;
            minutes %= minutesInHour;
            return hours + " hour(s) " + minutes + " minute(s) " + seconds + " second(s)";
        } else if (minutes > 0) {
            return String.format("%d minute(s) %.1f second(s)", minutes,
                    (nanoseconds / secInNanoDouble) - (minutes * minutesInHour));
        } else if (seconds > 0) {
            return String.format("%.1f second(s)", nanoseconds / secInNanoDouble);
        } else if (milliseconds > 0) {
            return String.format("%.1f millisecond(s)", nanoseconds / milliInNano);
        } else if (microseconds > 0) {
            return String.format("%.1f microsecond(s)", nanoseconds / microInNano);
        } else {
            return nanoseconds + " nanosecond(s)";
        }
    }

    /**
     * This method will be used to generate word lists to be used in your benchmarking activities
     * @param length of string
     * @return the created string
     * @throws IllegalArgumentException if length is less than or equal to zero
     */
    static String getString(int length) throws IllegalArgumentException {
        String lowercaseLetters = "abcdefghijklmnopqrstuvwxyz";
        if (length <= 0) {
            throw new IllegalArgumentException("Length must be a positive integer");
        }
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(lowercaseLetters);
        }
        return sb.toString();
    }

    /**
     * random method reset
     */
    void reset();
}
