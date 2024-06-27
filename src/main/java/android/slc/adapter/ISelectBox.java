package android.slc.adapter;

public interface ISelectBox<T> {

    public T getData();

    public void setData(T data);

    public int getSelectIndex();

    public void setSelectIndex(int index);

    public boolean isChecked();

    public void setChecked(boolean checked);
}
