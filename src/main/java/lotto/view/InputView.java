package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.view.util.InputParser;
import lotto.view.util.InputValidator;

public class InputView {

    public String readUserString() {
        String userInput = getUserInput();
        InputValidator.validateNullOrEmpty(userInput);

        return userInput;
    }

    public int readUserNumber() {
        String number = readUserString();
        InputValidator.validateIsNumeric(number);

        return InputParser.parseStringToInt(number);
    }

    private String getUserInput() {
        return Console.readLine();
    }


}
