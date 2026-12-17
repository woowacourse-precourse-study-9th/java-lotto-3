package lotto.exception;

public enum LottoErrorMessage {
    INPUT_NULL_OR_EMPTY("입력값이 null이거나 빈값입니다."),
    INPUT_NOT_NUMERIC("입력값이 숫자가 아닙니다."),
    INPUT_NUMBER_OVER_INT("입력한 숫자가 int형 범위를 초과했습니다."),
    INPUT_MONEY_FAIL_VALIDATE("로또 구입 금액은 1,000원 단위로 1장 이상부터 가능합니다."),
    LOTTO_NUMBER_OUT_OF_RANGE("로또 번호가 허용범위 밖에 있습니다."),
    LOTTO_NUMBER_OUT_OF_SIZE("로또 번호는 6개의 숫자만 가능합니다."),
    LOTTO_NUMBER_DUPLICATE("로또 번호는 중복되지 않아야 합니다."),
    INPUT_LIST_PARSE_ERROR("당첨 번호는 ',' 기준으로 구분되어야 합니다."),
    LOTTO_BONUS_NUMBER_DUPLICATE("당첨 번호에 보너스 번호가 포함되어있습니다.")
    ;

    private static final String ERROR = "[ERORR] ";
    private final String message;

    LottoErrorMessage(String message) {
        this.message = message;
    }

    public String getErrorMessage(){
        return ERROR + message;
    }
}
