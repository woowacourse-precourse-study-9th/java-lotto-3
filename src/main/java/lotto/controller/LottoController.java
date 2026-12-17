package lotto.controller;

import lotto.domain.generator.LottoNumberGenerator;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.UserLottos;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }
    
    public void run(){
        LottoPurchaseAmount lottoPurchaseAmount = readUserLottoAmount();
        UserLottos userLottos = UserLottos.issue(lottoPurchaseAmount.getLottoCount(), new LottoNumberGenerator());
    }

    private LottoPurchaseAmount readUserLottoAmount() {
        outputView.printAskPurchaseAmount();
        int userMoney = inputView.readUserNumber();
        return LottoPurchaseAmount.from(userMoney);
    }
}
