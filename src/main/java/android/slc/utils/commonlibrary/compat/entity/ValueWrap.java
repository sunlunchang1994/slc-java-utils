package android.slc.utils.commonlibrary.compat.entity;

/**
 * @author slc
 * @param <T>
 */
public class ValueWrap<T> {
    private T data;

    public ValueWrap(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
