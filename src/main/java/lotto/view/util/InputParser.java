package lotto.view.util;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class InputParser {
    private InputParser() {
    }

    public static int parseStringToInt(String number){
        try {
            return Integer.parseInt(number);
        } catch (NumberFormatException e) {
            throw new LottoException(LottoErrorMessage.INPUT_NUMBER_OVER_INT);
        }
    }
}
