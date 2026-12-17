package lotto.view.util;

import java.util.Arrays;
import java.util.List;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class InputParser {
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
            return Arrays.stream(numbers.split(","))
                    .mapToInt(InputParser::parseStringToInt)
                    .boxed()
                    .toList();
        } catch (RuntimeException e) {
            throw new LottoException(LottoErrorMessage.INPUT_LIST_PARSE_ERROR);
        }
    }
}
