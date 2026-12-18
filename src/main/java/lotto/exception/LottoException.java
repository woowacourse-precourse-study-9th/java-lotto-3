package lotto.exception;

public class LottoException extends IllegalArgumentException {
    public LottoException(LottoErrorMessage errorMessage) {
        super(errorMessage.getErrorMessage());
    }
}
