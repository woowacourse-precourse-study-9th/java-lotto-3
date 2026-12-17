package lotto.domain;

import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class LottoPurchaseAmount {
    private static final int LOTTO_PRICE = 1_000;
    private final int userMoney;
    private final int purchaseLottoCount;

    private LottoPurchaseAmount(int userMoney) {
        this.userMoney = userMoney;
        purchaseLottoCount = userMoney / LOTTO_PRICE;
    }

    public static LottoPurchaseAmount from(int userMoney) {
        validateAmount(userMoney);
        return new LottoPurchaseAmount(userMoney);
    }

    public int getLottoCount() {
        return purchaseLottoCount;
    }

    public int getuserMoney() {
        return userMoney;
    }

    private static void validateAmount(int money) {
        if (money < LOTTO_PRICE || money % LOTTO_PRICE != 0) {
            throw new LottoException(LottoErrorMessage.INPUT_MONEY_FAIL_VALIDATE);
        }
    }
}
