package models;

import enums.State;

public class TextRecognizer {

    public State process(String str) {
        if (str == null)
            return State.S;

        State currentState = State.S;

        for (char c : str.toCharArray()) {
            if (currentState == State.F)
                return State.F;

            currentState = switch (currentState) {
                case S -> nextState(c, 'T', State.ONE);
                case ONE -> nextState(c, 'E', State.TWO);
                case TWO -> nextState(c, 'S', State.THREE);
                case THREE -> nextState(c, 'T', State.F);
                case F -> State.F;
            };
        }

        return currentState;
    }

    private State nextState(char current, char expected, State targetState) {
        if (current == expected)
            return targetState;

        return current == 'T'
                ? State.ONE
                : State.S;
    }
}
