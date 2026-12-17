package lotto.view;

public enum OutputMessage {
    ASK_PURCHASE_AMOUNT_COMMENT("구입금액을 입력해 주세요."),
    ASK_WINNING_NUMBER_COMMENT("당첨 번호를 입력해 주세요."),
    ASK_BONUS_NUMBER_COMMENT("보너스 번호를 입력해 주세요."),
    PRINT_RETURN_RATE("총 수익률은 %.1f%%입니다."),
    PRINT_LOTTO_COUNT("%d개를 구매했습니다.")
    ;

    private final String message;

    OutputMessage(String message) {
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
    public String format(Object... args){
        return String.format(message, args);
    }
}
