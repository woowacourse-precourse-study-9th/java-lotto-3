package lotto.view;

import lotto.exception.LottoErrorMessage;

public class OutputView {
    public void printAskPurchaseAmount(){
        printlnOutputMessage(OutputMessage.ASK_PURCHASE_AMOUNT_COMMENT);
    }

    public void printAskWinningNumber(){
        printlnOutputMessage(OutputMessage.ASK_WINNING_NUMBER_COMMENT);
    }

    public void printAskBonusNumber(){
        printlnOutputMessage(OutputMessage.ASK_BONUS_NUMBER_COMMENT);
    }

    public void printReturnRate(double rate){
        printlnFormatMessage(OutputMessage.PRINT_RETURN_RATE, rate);
    }

    public void printErrorMessage(LottoErrorMessage errorMessage){
        System.out.println(errorMessage.getErrorMessage());
    }

    private void printlnOutputMessage(OutputMessage message){
        System.out.println(message.getMessage());
    }

    private void printlnFormatMessage(OutputMessage message, Object... orgs){
        System.out.println(message.format(orgs));
    }
}
