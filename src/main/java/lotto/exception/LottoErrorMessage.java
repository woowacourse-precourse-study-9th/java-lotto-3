package lotto.exception;

public enum LottoErrorMessage {
    INPUT_NULL_OR_EMPTY("입력값이 null이거나 빈값입니다."),
    INPUT_NOT_NUMERIC("입력값이 숫자가 아닙니다."),
    INPUT_NUMBER_OVER_INT("입력한 숫자가 int형 범위를 초과했습니다."),
    INPUT_MONEY_FAIL_VALIDATE("로또 구입 금액은 1,000원 단위로 1장 이상부터 가능합니다.");

    private static final String ERROR = "[ERORR] ";
    private String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getErrorMessage(){
        return ERROR + message;
    }
}
