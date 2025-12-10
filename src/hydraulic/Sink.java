package hydraulic;

public class Sink extends Element {

    public Sink(String name) {
        super(name);
    }

    @Override
    public void connect(Element elem) {
    }

    @Override
		
	void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck) {
		if (enableMaxFlowCheck && inFlow > getMaxFlow()) {
			observer.notifyFlowError("Sink", getName(), inFlow, getMaxFlow());
		}
		observer.notifyFlow("Sink", getName(), inFlow, SimulationObserver.NO_FLOW);
	}


    @Override
    public String toString() {
        return "[%s]".formatted(getName());
    }
}
