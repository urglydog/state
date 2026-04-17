package iuh.fit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Constexrt constexrt = new Constexrt();
        constexrt.setState(new State_A());
        constexrt.request();

        constexrt.setState(new State_B());
        constexrt.request();
    }
}