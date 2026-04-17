package iuh.fit;

public class Constexrt {
    private State state;
    public void setState(State state) {
        this.state = state;
    }
    public void request(){
        state.handle();
    }
}
