package lotto.view;

public class OutputView {
    public void printAskPurchaseAmount(){
        println(OutputMessage.ASK_PURCHASE_AMOUNT_COMMENT);
    }

    public void printAskWinningNumber(){
        println(OutputMessage.ASK_WINNING_NUMBER_COMMENT);
    }

    public void printAskBonusNumber(){
        println(OutputMessage.ASK_BONUS_NUMBER_COMMENT);
    }

    public void printReturnRate(double rate){
        printlnFormatMessage(OutputMessage.PRINT_RETURN_RATE, rate);
    }

    private void println(OutputMessage message){
        System.out.println(message.getMessage());
    }

    private void printlnFormatMessage(OutputMessage message, Object... orgs){
        System.out.println(message.format(orgs));
    }
}
