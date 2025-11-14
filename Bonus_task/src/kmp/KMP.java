package kmp;

/**
 * Реализация алгоритма Кнута–Морриса–Пратта (KMP)
 * Ищет все вхождения шаблона (pattern) в строке (text)
 */
public class KMP {

    /**
     * Основной метод поиска подстроки с помощью KMP
     * @param text — исходная строка
     * @param pattern — подстрока, которую ищем
     * @return индекс первого вхождения или -1
     */
    public static int search(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        if (pattern.length() > text.length()) return -1;

        int[] lps = buildLPS(pattern);

        int i = 0; // индекс в text
        int j = 0; // индекс в pattern

        while (i < text.length()) {

            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;

                // если дошли до конца шаблона — нашли вхождение
                if (j == pattern.length()) {
                    return i - j; // возвращаем индекс начала совпадения
                }
            } else {
                // откатываемся по lps
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++; // двигаемся дальше по тексту
                }
            }
        }

        return -1;
    }

    /**
     * Строим массив LPS — longest prefix that is also suffix.
     * lps[i] хранит длину максимального совпадающего префикса/суффикса
     * для подстроки pattern[0..i]
     */
    private static int[] buildLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0; // длина текущего совпадающего префикса
        int i = 1;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}
