package lotto.domain;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class LottoPurchaseAmount {
    private static final int LOTTO_PRICE = 1_000;
    private final int UserMoney;
    private final int purchaseAmount;

    private LottoPurchaseAmount(int userMoney) {
        UserMoney = userMoney;
        purchaseAmount = userMoney / LOTTO_PRICE;
    }

    public static LottoPurchaseAmount from(int userMoney){
        validateAmount(userMoney);
        return new LottoPurchaseAmount(userMoney);
    }

    private static void validateAmount(int money){
        if(money < LOTTO_PRICE || money % LOTTO_PRICE != 0){
            throw new LottoException(LottoErrorMessage.INPUT_MONEY_FAIL_VALIDATE);
        }

    }
}
