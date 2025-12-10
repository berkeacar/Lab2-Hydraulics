package hydraulic;

public class Multisplit extends Split {

    private double[] proportions;

    public Multisplit(String name, int numOutput) {
        super(name, numOutput);
    }

    public void setProportions(double... proportions) {
        this.proportions = proportions;
    }

    @Override
    
	void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck) {
		if (enableMaxFlowCheck && inFlow > getMaxFlow()) {
			observer.notifyFlowError("MultiSplit", getName(), inFlow, getMaxFlow());
		}
		double[] outFlows = new double[proportions.length];
		for (int i = 0; i < proportions.length; ++i) {
			outFlows[i] = inFlow * proportions[i];
		}
		observer.notifyFlow("MultiSplit", getName(), inFlow, outFlows);
		for (int i = 0; i < proportions.length; ++i) {
			getOutputs()[i].simulate(observer, outFlows[i], enableMaxFlowCheck);
		}
	}

    }

