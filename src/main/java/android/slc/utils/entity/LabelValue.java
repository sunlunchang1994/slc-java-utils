package android.slc.utils.entity;

import java.io.Serializable;

/**
 * Key Value 的键值对
 *
 * @author slc
 */
public class LabelValue<V> implements Serializable {

    private String label;
    private V value;

    public LabelValue() {
    }

    public LabelValue(String label, V value) {
        this.label = label;
        this.value = value;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }
}
