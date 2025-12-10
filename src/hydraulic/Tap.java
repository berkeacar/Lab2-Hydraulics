package hydraulic;

public class Tap extends Element {

    private boolean open;

    public Tap(String name) {
        super(name);
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    @Override
    // Tap.java
	void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck) {
		if (enableMaxFlowCheck && inFlow > getMaxFlow()) {
			observer.notifyFlowError("Tap", getName(), inFlow, getMaxFlow());
		}
		double outFlow = open ? inFlow : 0.0;
		observer.notifyFlow("Tap", getName(), inFlow, outFlow);
		getOutput().simulate(observer, outFlow, enableMaxFlowCheck);
	}

    }

