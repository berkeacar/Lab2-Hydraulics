package hydraulic;

public class Split extends Element {

    public Split(String name) {
        super(name, 2);
    }

    Split(String name, int numOutput) {
        super(name, numOutput);
    }

    @Override
    // Split.java
	void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck) {
		if (enableMaxFlowCheck && inFlow > getMaxFlow()) {
			observer.notifyFlowError("Split", getName(), inFlow, getMaxFlow());
		}
		observer.notifyFlow("Split", getName(), inFlow, inFlow / 2, inFlow / 2);
		for (Element e : getOutputs()) {
			e.simulate(observer, inFlow / 2, enableMaxFlowCheck);
		}
	}

    }

