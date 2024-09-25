package android.slc.utils;

import cn.hutool.core.collection.CollUtil;

import java.util.Enumeration;
import java.util.Iterator;

/**
 * @author slc
 * @date 2024/9/25
 **/
public class SlcCollUtils {
    /**
     * 遍历，为空不accept
     *
     * @param iterable
     * @param consumer
     * @param <T>
     */
    public static <T> void forEachWithNoNull(Iterable<T> iterable, SlcCollUtils.ConsumerNoNull<T> consumer) {
        CollUtil.forEach(iterable, consumer);
    }

    /**
     * 遍历，为空不accept
     *
     * @param iterator
     * @param consumer
     * @param <T>
     */
    public static <T> void forEachWithNoNull(Iterator<T> iterator, SlcCollUtils.ConsumerNoNull<T> consumer) {
        CollUtil.forEach(iterator, consumer);
    }

    /**
     * 遍历，为空不accept
     *
     * @param enumeration
     * @param consumer
     * @param <T>
     */
    public static <T> void forEachWithNoNull(Enumeration<T> enumeration, SlcCollUtils.ConsumerNoNull<T> consumer) {
        CollUtil.forEach(enumeration, consumer);
    }

    /**
     * 过滤空
     *
     * @param <T>
     */
    public interface ConsumerNoNull<T> extends CollUtil.Consumer<T> {
        default void accept(T value, int index) {
            if (value != null) {
                acceptNoNull(value, index);
            }
        }

        void acceptNoNull(T value, int index);
    }
}
