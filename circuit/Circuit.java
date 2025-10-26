package circuit;

import circuit.circuitComponents.Pin;
import circuit.circuitComponents.Wire;

public class Circuit {
    protected Pin[] inputs;
    protected Pin[] outputs;

    protected Circuit(int numInputs, int numOutputs) {
        this.inputs = new Pin[numInputs];
        this.outputs = new Pin[numOutputs];
        for (int i = 0; i < numInputs; i++) {
            this.inputs[i] = new Pin("Input " + i);
            this.outputs[i] = new Pin("Output " + i);
        }
    }

    protected void addInputConnection(int inputPinNum, Wire connection) {
        connection.connectOutput(this.inputs[inputPinNum]);
    }
    protected void addOutputConnection(int outputPinNum, Wire connection) {
        this.outputs[outputPinNum].addOutputConnection(connection);
    }
}
