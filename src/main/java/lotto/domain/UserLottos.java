package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.generator.NumberGenerator;
import lotto.domain.generator.NumberGenerator;

public class UserLottos {
    private final List<Lotto> lottoList;
    private final NumberGenerator numberGenerator;

    private UserLottos(int lottoCount, NumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
        lottoList = generateLottoAsAmount(lottoCount);
    }

    public static UserLottos issue(int lottoCount, NumberGenerator numberGenerator){
        return new UserLottos(lottoCount, numberGenerator);
    }

    private List<Lotto> generateLottoAsAmount(int count){
        List<Lotto> lottos = new ArrayList<>();

        for(int i = 0 ; i < count; i++){
            lottos.add(Lotto.from(numberGenerator.generate()));
        }

        return lottos;
    }

    /*public List<Lotto> getLottoList() {
        return List.copyOf(lottoList);
    }*/

}
