package main.state_machine;

import java.util.List;
import java.util.ArrayList;


public class StateMachine<S, E> {
  private S currentState;
  private final List<Transition<S, E>> transitions = new ArrayList<>();
  private final List<S> history = new ArrayList<>();

  public StateMachine(S currentState) {
    this.currentState = currentState;
  }

  public void AddTransition(S from, E event, S to) {
    transitions.add(new Transition<>(from, event, to));
  }

  public void Fire(E event) {
    for(Transition<S, E> transition : transitions) {
      if (transition.GetFrom().equals(currentState) && transition.GetEvent().equals(event)) {
        history.add(currentState);
        currentState = transition.GetTo();
        return;
      }
    }
    throw new IllegalStateException(
      "Invalid transition from state " + currentState + " with event " + event
    );
  }

  public S GetCurrentState() {
    return currentState;
  }

  public List<S> GetHistory() {
    return new ArrayList<>(history);
  }
}
