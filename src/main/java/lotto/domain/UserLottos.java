package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class UserLottos {
    private final List<Lotto> userLottoList;
    private final LottoPurchaseAmount userPurchaseAmount;

    public UserLottos(LottoPurchaseAmount userPurchaseAmount) {
        this.userPurchaseAmount = userPurchaseAmount;
        userLottoList = new ArrayList<>();
    }
}
