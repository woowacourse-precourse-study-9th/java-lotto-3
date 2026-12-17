package lotto.view.util;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class InputValidator {

    private InputValidator() {
    }

    public static void validateNullOrEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new LottoException(LottoErrorMessage.INPUT_NULL_OR_EMPTY);
        }
    }

    public static void validateIsNumeric(String input) {
        for (char c : input.toCharArray()) {
            if (c < '0' || '9' < c) {
                throw new LottoException(LottoErrorMessage.INPUT_NOT_NUMERIC);
            }
        }
    }
}
