package lotto.view.util;

import java.util.Arrays;
import java.util.List;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class InputParser {

    public static final String LIST_DELIMETER = ",";
    public static final int LIST_SPLIT_LIMIT = -1;

    private InputParser() {
    }

    public static int parseStringToInt(String number) {
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new LottoException(LottoErrorMessage.INPUT_NUMBER_OVER_INT);
        }
    }

    public static List<Integer> parseIntegerList(String numbers) {
        try {
            return Arrays.stream(numbers.split(LIST_DELIMETER, LIST_SPLIT_LIMIT))
                    .mapToInt(InputParser::parseStringToInt)
                    .boxed()
                    .toList();
        } catch (RuntimeException e) {
            throw new LottoException(LottoErrorMessage.INPUT_LIST_PARSE_ERROR);
        }
    }
}
