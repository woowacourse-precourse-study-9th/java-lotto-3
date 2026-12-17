package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.dto.LottoDto;
import lotto.domain.dto.UserLottoDto;
import lotto.domain.generator.NumberGenerator;

public class UserLottos {
    private final List<Lotto> lottoList;

    private UserLottos(int lottoCount, NumberGenerator numberGenerator) {
        lottoList = generateLottoAsAmount(lottoCount, numberGenerator);
    }

    public static UserLottos issue(int lottoCount, NumberGenerator numberGenerator){
        return new UserLottos(lottoCount, numberGenerator);
    }

    public List<LottoRank> match(WinningLotto winningLotto) {
        return lottoList.stream()
                .map(winningLotto::match)
                .toList();
    }

    public UserLottoDto getUserLottoDto(){
        List<LottoDto> lottoDtos = lottoList.stream()
                .map(Lotto::getLottoDto)
                .toList();

        return new UserLottoDto(lottoDtos, lottoDtos.size());
    }

    private List<Lotto> generateLottoAsAmount(int count, NumberGenerator numberGenerator){
        List<Lotto> lottos = new ArrayList<>();

        for(int i = 0 ; i < count; i++){
            lottos.add(Lotto.from(numberGenerator.generate()));
        }

        return lottos;
    }
}
