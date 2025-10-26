package circuit.circuitComponents;

public class Button extends Pin {
    public Button(String name) {
        super(name);
    }

    @Override
    public boolean getValue() {
        return value;
    }
    public void setValue(boolean value) {
        this.value = value;
        if (outputConnection != null) {
            outputConnection.setValue(this.value);
        }
    }
}
