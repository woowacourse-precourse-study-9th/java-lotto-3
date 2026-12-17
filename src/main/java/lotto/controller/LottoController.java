package lotto.controller;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.domain.dto.LottoResultDto;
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
        WinningLotto winningLotto = getWinningLotto();

        printResult(winningLotto, userLottos, lottoPurchaseAmount);
    }

    private void printResult(WinningLotto winningLotto, UserLottos userLottos, LottoPurchaseAmount lottoPurchaseAmount) {
        LottoResultDto resultDto = getLottoResultDto(winningLotto, userLottos, lottoPurchaseAmount);
        outputView.printResult(resultDto);
    }

    private static LottoResultDto getLottoResultDto(WinningLotto winningLotto, UserLottos userLottos,
                                                    LottoPurchaseAmount lottoPurchaseAmount) {
        return LottoResult.of(matchLotto(winningLotto, userLottos), lottoPurchaseAmount)
                .getLottoResultDto();
    }

    private static List<LottoRank> matchLotto(WinningLotto winningLotto, UserLottos userLottos) {
        return winningLotto.match(userLottos.getUserLottoDto());
    }

    private WinningLotto getWinningLotto() {
        Lotto winning = readWinningLottoNumber();
        int bonusNumber = readBonusNumber();

        return WinningLotto.from(winning, bonusNumber);
    }

    private int readBonusNumber() {
        outputView.printlnBlank();
        outputView.printAskBonusNumber();

        return inputView.readUserNumber();
    }

    private Lotto readWinningLottoNumber() {
        outputView.printlnBlank();
        outputView.printAskWinningNumber();

        return Lotto.from(inputView.readUserList());
    }

    private void printUserLottos(UserLottos userLottos) {
        outputView.printlnBlank();
        outputView.printUserParchasedLotto(userLottos.getUserLottoDto());
    }

    private LottoPurchaseAmount readUserLottoAmount() {
        outputView.printAskPurchaseAmount();
        int userMoney = inputView.readUserNumber();
        return LottoPurchaseAmount.from(userMoney);
    }
}
