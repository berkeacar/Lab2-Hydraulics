package hydraulic;

public class Source extends Element {

    private double flow;

    public Source(String name) {
        super(name);
    }

    public void setFlow(double flow) {
        this.flow = flow;
    }

    @Override
    void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck) {
        observer.notifyFlow("Source", getName(), SimulationObserver.NO_FLOW, flow);
        Element out = getOutput();
        if (out != null) {
            out.simulate(observer, flow, enableMaxFlowCheck);
        }
    }
}
