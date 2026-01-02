package main.state_machine;

public class Transition<S, E> {
  // private attributes
  private final S fromState;
  private final E event;
  private final S toState;
  
  // constructor
  public Transition(S fromState, E event, S toState) {
    this.fromState = fromState;
    this.event = event;
    this.toState = toState;
  }
  // getters
  public S GetFrom() { return fromState; }
  public E GetEvent() { return event; }
  public S GetTo() { return toState; }
}