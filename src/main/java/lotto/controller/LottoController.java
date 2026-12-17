package lotto.controller;

import java.util.List;
import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.LottoResult;
import lotto.domain.WinningLotto;
import lotto.domain.dto.LottoResultDto;
import lotto.domain.generator.LottoNumberGenerator;
import lotto.domain.LottoPurchaseAmount;
import lotto.domain.UserLottos;
import lotto.exception.LottoException;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;

    public LottoController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void run() {
        LottoPurchaseAmount lottoPurchaseAmount = readPurchaseAmount();
        UserLottos userLottos = generateLottos(lottoPurchaseAmount);
        printUserLottos(userLottos);

        WinningLotto winningLotto = getWinningLotto();

        printResult(winningLotto, userLottos, lottoPurchaseAmount);
    }

    private LottoPurchaseAmount readPurchaseAmount() {
        return retryUntilPass(this::readUserLottoAmount);
    }

    private LottoPurchaseAmount readUserLottoAmount() {
        outputView.printAskPurchaseAmount();
        int userMoney = inputView.readUserNumber();
        return LottoPurchaseAmount.from(userMoney);
    }

    private static UserLottos generateLottos(LottoPurchaseAmount lottoPurchaseAmount) {
        return UserLottos.issue(lottoPurchaseAmount.getLottoCount(), new LottoNumberGenerator());
    }

    private WinningLotto getWinningLotto() {
        Lotto winning = retryUntilPass(this::readWinningLottoNumber);
        return retryUntilPass(() -> WinningLotto.from(winning, readBonusNumber()));
    }

    private Lotto readWinningLottoNumber() {
        outputView.printlnBlank();
        outputView.printAskWinningNumber();

        return Lotto.from(inputView.readUserList());
    }

    private int readBonusNumber() {
        outputView.printlnBlank();
        outputView.printAskBonusNumber();

        return inputView.readUserNumber();
    }

    private void printUserLottos(UserLottos userLottos) {
        outputView.printlnBlank();
        outputView.printUserPurchasedLotto(userLottos.getUserLottoDto());
    }

    private void printResult(WinningLotto winningLotto, UserLottos userLottos,
                             LottoPurchaseAmount lottoPurchaseAmount) {
        LottoResultDto resultDto = getLottoResultDto(winningLotto, userLottos, lottoPurchaseAmount);
        outputView.printResult(resultDto);
    }

    private LottoResultDto getLottoResultDto(WinningLotto winningLotto, UserLottos userLottos,
                                             LottoPurchaseAmount lottoPurchaseAmount) {
        return LottoResult.of(matchLotto(winningLotto, userLottos), lottoPurchaseAmount)
                .getLottoResultDto();
    }

    private List<LottoRank> matchLotto(WinningLotto winningLotto, UserLottos userLottos) {
        return winningLotto.match(userLottos.getUserLottoDto());
    }

    private <T> T retryUntilPass(Supplier<T> method) {
        while (true) {
            try {
                return method.get();
            } catch (LottoException e) {
                outputView.printErrorMessage(e.getMessage());
            }
        }
    }
}
