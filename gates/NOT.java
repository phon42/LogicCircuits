package gates;

import circuit.circuitComponents.Pin;
import circuit.circuitComponents.Wire;

public class NOT extends Gate {
    public NOT() {
        super(1, 1);
        Wire wire;

        this.inputs = new Pin[] {
            new Pin("Input 1") {
                public void setValue(boolean value) {
                    this.value = value;
                    if (outputConnection != null) {
                        outputConnection.setValue(! this.value);
                    }
                }
            }
        };
        wire = new Wire();
        this.inputs[0].addOutputConnection(wire);
        wire.connectOutput(this.outputs[0]);
    }

    public void addInputConnection(Wire connection) {
        super.addInputConnection(0, connection);
    }
    public void addOutputConnection(Wire connection) {
        super.addOutputConnection(0, connection);
    }
}
