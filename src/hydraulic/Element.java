package hydraulic;

import java.util.Arrays;

public abstract class Element {

    private final String name;
    private final Element[] outputs;
    private Element input;
    private double maxFlow = Double.POSITIVE_INFINITY;


    protected Element(String name) {
        this(name, 1);
    }

    protected Element(String name, int outputCount) {
        this.name = name;
        this.outputs = new Element[outputCount];
    }

    public String getName() {
        return name;
    }

    public void connect(Element elem) {
        connect(elem, 0);
    }

    public void connect(Element elem, int index) {
        outputs[index] = elem;
        if (elem != null) {
            elem.input = this;
        }
    }

    public Element getOutput() {
        return outputs.length == 0 ? null : outputs[0];
    }

    public Element[] getOutputs() {
        return Arrays.copyOf(outputs, outputs.length);
    }

    public void setMaxFlow(double maxFlow) {
        this.maxFlow = maxFlow;
    }
	protected double getMaxFlow() {
    return maxFlow;
}

    


    abstract void simulate(SimulationObserver observer, double inFlow, boolean enableMaxFlowCheck);

    protected static String pad(String current, String down) {
        int n = current.length();
        String fmt = "\n%" + n + "s";
        return current + down.replace("\n", String.format(fmt, ""));
    }

    @Override
    public String toString() {
        String result = "[%s] ".formatted(getName());
        Element[] outs = getOutputs();
        if (outs != null) {
            StringBuilder b = new StringBuilder();
            for (int i = 0; i < outs.length; i++) {
                if (i > 0) {
                    b.append("\n");
                }
                if (outs[i] == null) {
                    b.append("+-> *");
                } else {
                    b.append(pad("+-> ", outs[i].toString()));
                }
            }
            result = pad(result, b.toString());
        }
        return result;
    }

    Element getInput() {
        return input;
    }

    public void replaceWith(Element current, Element output) {
        for (int i = 0; i < outputs.length; i++) {
            if (outputs[i] == current) {
                outputs[i] = output;
                if (output != null) {
                    output.input = this;
                }
            }
        }
    }

    public boolean selfRemove() {
        int nonNull = 0;
        Element last = null;
        for (Element e : outputs) {
            if (e != null) {
                nonNull++;
                last = e;
            }
        }
        if (this instanceof Split || this instanceof Multisplit) {
            if (nonNull > 1) {
                return false;
            }
        }
        Element upstream = input;
        if (upstream != null) {
            upstream.replaceWith(this, last);
        }
        if (last != null) {
            last.input = upstream;
        }
        return true;
    }
}
