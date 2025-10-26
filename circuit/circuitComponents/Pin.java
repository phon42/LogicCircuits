package circuit.circuitComponents;

public class Pin {
    // Identifying information
    private static int numPinsCreated = 0;
    protected int id;
    public String name;
    // Connections
    protected Wire inputConnection;
    protected Wire outputConnection;
    // Value
    protected boolean value;

    public Pin(String name) {
        this.name = name;
        this.id = Pin.numPinsCreated;
        Pin.numPinsCreated++;
    }

    public boolean getValue() {
        if (inputConnection != null) {
            this.value = inputConnection.getValue();
        }

        return value;
    }
    /**
     * Package private.
     */
    void passOnValue(boolean value) {
        this.value = value;
        if (outputConnection != null) {
            outputConnection.setValue(this.value);
        }
    }

    @Override
    public String toString() {
        String output;
    
        output = "\"" + this.name + "\"";
        output += " -- " + hasInput() + " -- " + hasOutput();
        output += " -- VALUE: " + this.value;

        return output;
    }
    /**
     * Package private.
     */
    void addInputConnection(Wire connection) {
        if (connection == null) {
            throw new IllegalArgumentException();
        }
        if (this.inputConnection != null) {
            throw new IllegalArgumentException();
        }
        this.inputConnection = connection;
    }
    public void addOutputConnection(Wire connection) {
        if (connection == null) {
            throw new IllegalArgumentException();
        }
        if (this.outputConnection != null) {
            throw new IllegalArgumentException();
        }
        this.outputConnection = connection;
        connection.connectInput(this);
    }
    private boolean hasInput() {
        return inputConnection != null;
    }
    private boolean hasOutput() {
        return outputConnection != null;
    }
}
