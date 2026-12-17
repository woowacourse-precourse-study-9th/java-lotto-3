package lotto.view;

import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.LottoRank;
import lotto.domain.dto.LottoDto;
import lotto.domain.dto.LottoResultDto;
import lotto.domain.dto.UserLottoDto;
import lotto.exception.LottoErrorMessage;

public class OutputView {
    public void printAskPurchaseAmount() {
        printlnOutputMessage(OutputMessage.ASK_PURCHASE_AMOUNT_COMMENT);
    }

    public void printAskWinningNumber() {
        printlnOutputMessage(OutputMessage.ASK_WINNING_NUMBER_COMMENT);
    }

    public void printAskBonusNumber() {
        printlnOutputMessage(OutputMessage.ASK_BONUS_NUMBER_COMMENT);
    }

    public void printReturnRate(double rate) {
        printlnFormatMessage(OutputMessage.PRINT_RETURN_RATE_FORMAT, rate);
    }

    public void printUserParchasedLotto(UserLottoDto dto) {
        printlnFormatMessage(OutputMessage.PRINT_LOTTO_COUNT_FORMAT, dto.count());
        printlnLottos(dto);
    }

    public void printResult(LottoResultDto resultDto){
        printlnBlank();
        printlnOutputMessage(OutputMessage.PRINT_WINNING_STATS_COMMENT);
        printlnOutputMessage(OutputMessage.PRINT_THREE_DASH);
        printlnRankResult(resultDto);
        printlnFormatMessage(OutputMessage.PRINT_RETURN_RATE_FORMAT, resultDto.returnRate());
    }

    private void printlnRankResult(LottoResultDto resultDto) {
        for(Map.Entry<LottoRank, Integer> rank : resultDto.rankMap().entrySet()){
            int rankMatchCount = rank.getKey().getMatchCount();
            int rankWinningAmount = rank.getKey().getWinningAmount();
            int rankCount = rank.getValue();

            printlnFormatMessage(OutputMessage.PRINT_LOTTO_RANK_FORMAT, rankMatchCount, rankWinningAmount, rankCount);
        }
    }

    public void printlnBlank(){
        System.out.println();
    }

    public void printErrorMessage(LottoErrorMessage errorMessage) {
        System.out.println(errorMessage.getErrorMessage());
    }

    private void printlnLottos(UserLottoDto dto) {
        for (LottoDto lottoDto : dto.lottos()) {
            String lotto = dtoToLottoPrintFormat(lottoDto);
            printlnString(lotto);
        }
    }

    private String dtoToLottoPrintFormat(LottoDto lottoDto) {
        return lottoDto.lotto().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));
    }

    private void printlnString(String message){
        System.out.println(message);
    }

    private void printlnOutputMessage(OutputMessage message) {
        System.out.println(message.getMessage());
    }

    private void printlnFormatMessage(OutputMessage message, Object... orgs) {
        System.out.println(message.format(orgs));
    }
}
