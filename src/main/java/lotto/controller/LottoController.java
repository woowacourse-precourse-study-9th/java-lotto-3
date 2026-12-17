package lotto.controller;

import lotto.domain.Lotto;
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

        printUserLottos(userLottos);
        Lotto winning = readWinningLotto();


    }

    private Lotto readWinningLotto() {
        outputView.printAskWinningNumber();
        return Lotto.from(inputView.readUserList());
    }

    private void printUserLottos(UserLottos userLottos) {
        outputView.printlnBlank();
        outputView.printUserParchasedLotto(userLottos.getUserLottoDto());
        outputView.printlnBlank();
    }

    private LottoPurchaseAmount readUserLottoAmount() {
        outputView.printAskPurchaseAmount();
        int userMoney = inputView.readUserNumber();
        return LottoPurchaseAmount.from(userMoney);
    }
}
