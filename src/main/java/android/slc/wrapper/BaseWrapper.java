package android.slc.wrapper;

import cn.hutool.core.collection.CollectionUtil;

import java.util.Collections;
import java.util.List;

/**
 * @author slc
 * @date 2024/9/25
 **/
public abstract class BaseWrapper<T> {

    public void fill(T data) {
        if (data != null) {
            fill(Collections.singletonList(data));
        }
    }

    public void fill(List<T> dataList) {
        if (CollectionUtil.isEmpty(dataList)) {
            return;
        }
        fillData(dataList);
    }

    public abstract void fillData(List<T> dataList);


}
