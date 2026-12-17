package lotto.domain;

import java.util.HashSet;
import java.util.List;
import lotto.domain.dto.LottoDto;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class Lotto {
    public static final int LOTTO_MIN_NUMBER = 1;
    public static final int LOTTO_MAX_NUMBER = 45;
    public static final int LOTTO_SIZE = 6;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = sortAndCopyList(numbers);
    }

    public LottoDto getLottoDto(){
        return new LottoDto(List.copyOf(numbers));
    }

    private List<Integer> sortAndCopyList(List<Integer> numbers) {
        return List.copyOf(numbers)
                .stream()
                .sorted()
                .toList();
    }

    public static Lotto from(List<Integer> numbers) {
        return new Lotto(numbers);
    }

    public int matchLotto(Lotto lotto) {
        return (int) lotto.numbers.stream()
                .filter(this::isContain)
                .count();
    }

    public boolean isContain(int number){
        return numbers.contains(number);
    }

    private static void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        validateNumbersRange(numbers);
    }

    private static void validateSize(List<Integer> numbers) {
        if (numbers.size() != LOTTO_SIZE) {
            throw new LottoException(LottoErrorMessage.LOTTO_NUMBER_OUT_OF_SIZE);
        }
    }

    private static void validateDuplicate(List<Integer> numbers) {
        if (new HashSet<>(numbers).size() != numbers.size()) {
            throw new LottoException(LottoErrorMessage.LOTTO_NUMBER_DUPLICATE);
        }
    }

    private static void validateNumbersRange(List<Integer> numbers) {
        numbers.forEach(Lotto::validateNumberInRange);
    }

    private static void validateNumberInRange(int number) {
        if (number < LOTTO_MIN_NUMBER || LOTTO_MAX_NUMBER < number) {
            throw new LottoException(LottoErrorMessage.LOTTO_NUMBER_OUT_OF_RANGE);
        }
    }
}
