package circuit.circuitComponents;

public class Wire {
    // Connections
    private Pin input;
    private Pin output;
    // Value
    private boolean value;

    public Wire() {
        this.value = false;
    }

    /**
     * Package private.
     */
    void connectInput(Pin input) {
        if (input == null) {
            throw new IllegalArgumentException();
        }
        if (this.input != null) {
            throw new IllegalArgumentException();
        }
        this.input = input;
    }
    public void connectOutput(Pin output) {
        if (output == null) {
            throw new IllegalArgumentException();
        }
        if (this.output != null) {
            throw new IllegalArgumentException();
        }
        this.output = output;
        output.addInputConnection(this);
    }
    public void setValue(boolean value) {
        this.value = value;
        if (output != null) {
            output.passOnValue(this.value);
        }
    }
    public boolean getValue() {
        return value;
    }
}
