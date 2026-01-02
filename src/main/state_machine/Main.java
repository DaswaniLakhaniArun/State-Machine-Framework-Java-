package main.state_machine;


public class Main {
  enum OrderState {
    CREATED,
    PAID,
    SHIPPED
  }
  
  enum OrderEvent {
    PAY,
    SHIP
  }

  public static void main(String[] args) {
    StateMachine<OrderState, OrderEvent> machine = new StateMachine<>(OrderState.CREATED);
    machine.AddTransition(OrderState.CREATED, OrderEvent.PAY, OrderState.PAID);
    machine.AddTransition(OrderState.PAID, OrderEvent.SHIP, OrderState.SHIPPED);

    System.out.println(machine.GetCurrentState()); // CREATED
    machine.Fire(OrderEvent.PAY);
    System.out.println(machine.GetCurrentState()); // PAID

    machine.Fire(OrderEvent.SHIP);
    System.out.println(machine.GetCurrentState()); // SHIPPED

    System.out.println("Current state: " + machine.GetCurrentState()); // SHIPPED
    System.out.println("History: " + machine.GetHistory()); // [CREATED, PAID]
  }
}
