package hydraulic;

import java.util.Arrays;

public class HSystem {

    private Element[] elements = new Element[100];
    private int size;

    public void addElement(Element elem) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size++] = elem;
    }

    public int size() {
        return size;
    }

    public Element[] getElements() {
        return Arrays.copyOf(elements, size);
    }

    public void simulate(SimulationObserver observer) {
        simulate(observer, false);
    }

    @Override
    public String toString() {
        for (int i = 0; i < size; i++) {
            Element e = elements[i];
            if (e instanceof Source) {
                return e.toString();
            }
        }
        return "";
    }

    public boolean deleteElement(String name) {
        Element current = findElement(name);
        if (current == null) {
            return false;
        }
        if (!current.selfRemove()) {
            return false;
        }
        remove(current);
        return true;
    }

    private Element findElement(String name) {
        for (int i = 0; i < size; i++) {
            Element e = elements[i];
            if (e != null && e.getName().equals(name)) {
                return e;
            }
        }
        return null;
    }

    private void remove(Element target) {
        boolean shift = false;
        for (int i = 0; i < size - 1; i++) {
            if (!shift && elements[i] == target) {
                shift = true;
            }
            if (shift) {
                elements[i] = elements[i + 1];
            }
        }
        elements[size - 1] = null;
        size--;
    }

    public void simulate(SimulationObserver observer, boolean enableMaxFlowCheck) {
        for (int i = 0; i < size; i++) {
            Element e = elements[i];
            if (e instanceof Source) {
                e.simulate(observer, SimulationObserver.NO_FLOW, enableMaxFlowCheck);
            }
        }
    }

    public static HBuilder build() {
        return new HBuilder();
    }
}
