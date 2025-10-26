import gates.NOT;
import circuit.circuitComponents.Button;
import circuit.circuitComponents.Light;
import circuit.circuitComponents.Wire;

public class Main {
    public static void main(String[] args) {
        Button myButton = new Button("button1");
        Light myLight = new Light("light1");
        NOT notGate = new NOT();
        Wire wire1 = new Wire();
        Wire wire2 = new Wire();

        myButton.addOutputConnection(wire1);
        notGate.addInputConnection(wire1);
        wire2.connectOutput(myLight);
        notGate.addOutputConnection(wire2);
        myButton.setValue(true);
        System.out.println(myLight.getValue());
    }
}