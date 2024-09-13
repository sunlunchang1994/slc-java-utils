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

}
