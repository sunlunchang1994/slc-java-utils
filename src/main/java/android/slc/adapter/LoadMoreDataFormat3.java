package android.slc.adapter;

import io.reactivex.rxjava3.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;

public class LoadMoreDataFormat3 {
    protected final int baseOffset;
    protected int offset;
    protected int size;
    protected LoadModelCallback loadModelCallback;

    private boolean canLoadMoreEnd = false;
    private boolean canRefresh = true;

    public LoadMoreDataFormat3() {
        this(1, 10);
    }

    public LoadMoreDataFormat3(int offset, int size) {
        this.baseOffset = offset;
        this.offset = offset;
        this.size = size;
    }

    public <T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                              @NonNull PageModel<D> pageModel) {
        formatSimple(targetList, hToList(), pageModel);
    }

    public <T, H extends T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                                           H head,
                                                           @NonNull PageModel<D> pageModel) {
        formatSimple(targetList, hToList(head), pageModel);
    }

    public <T, H extends T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                                           List<H> headList,
                                                           @NonNull PageModel<D> pageModel) {
        formatSimple(targetList, headList, pageModel.getListNoNull(), pageModel.getIsLastPage());
    }

    public <T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                              @NonNull List<D> sourceList,
                                              boolean isLastPage) {
        formatSimple(targetList, hToList(), sourceList, isLastPage);
    }


    public <T, H extends T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                                           H head,
                                                           @NonNull List<D> sourceList,
                                                           boolean isLastPage) {
        formatSimple(targetList, hToList(head), sourceList, isLastPage);
    }

    /**
     * 简单格式化全部参数
     *
     * @param targetList
     * @param headList
     * @param sourceList
     * @param isLastPage
     * @param <T>
     * @param <D>
     */
    public <T, H extends T, D extends T> void formatSimple(@NonNull List<T> targetList,
                                                           List<H> headList,
                                                           @NonNull List<D> sourceList,
                                                           boolean isLastPage) {
        if (offsetEqualsBaseOffset()) {
            targetList.clear();
            if (headList != null) {
                targetList.addAll(headList);
            }
        }
        targetList.addAll(sourceList);
        if (offsetEqualsBaseOffset()) {
            if (loadModelCallback != null) {
                loadModelCallback.refresh(targetList);
            }
        }
        if (isLastPage) {
            canLoadMoreEnd = false;
            canRefresh = true;
            if (loadModelCallback != null) {
                loadModelCallback.loadMoreEnd();
            }
        } else {
            canLoadMoreEnd = true;
            canRefresh = true;
            if (loadModelCallback != null) {
                loadModelCallback.loadMoreComplete();
            }
        }
        if (targetList.isEmpty()) {
            return;
        }
        offset++;
    }

    protected <H> List<H> hToList(H obj) {
        List<H> dList = new ArrayList<>();
        if (obj != null) {
            dList.add(obj);
        }
        return dList;
    }

    protected <H> List<H> hToList() {
        return new ArrayList<>();
    }

    public void loadMoreFail() {
        canLoadMoreEnd = true;
        canRefresh = true;
        if (loadModelCallback != null) {
            loadModelCallback.loadMoreFail();
            loadModelCallback.setRefreshing(false);
        }
    }

    /**
     * 刷新，做清除数据操作
     */
    public void refresh() {
        offset = getBaseOffset();
        canLoadMoreEnd = false;
        canRefresh = false;
        if (loadModelCallback != null) {
            loadModelCallback.setRefreshing(true);
        }
    }

    public int getBaseOffset() {
        return baseOffset;
    }

    public boolean offsetEqualsBaseOffset() {
        return getBaseOffset() == getOffset();
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public void setLoadModelCallback(LoadModelCallback loadModelCallback) {
        this.loadModelCallback = loadModelCallback;
    }

    public LoadModelCallback getLoadModelCallback() {
        return loadModelCallback;
    }

    public boolean canLoadMoreEnd() {
        return canLoadMoreEnd;
    }

    public void startLoadMoreEnd() {
        this.canLoadMoreEnd = false;
    }

    public boolean canRefresh() {
        return canRefresh;
    }


    public interface LoadModelCallback {
        void refresh(List<?> list);

        void loadMoreEnd();

        void loadMoreComplete();

        void loadMoreFail();

        void setRefreshing(boolean refresh);
    }

}
