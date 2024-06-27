package android.slc.rx;

import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.observers.DisposableSingleObserver;

/**
 * @author slc
 * @date 2019/10/23 15:38
 */
public class SimpleDisposableSingleObserver<T> extends DisposableSingleObserver<T> {

    @Override
    public void onSuccess(@NonNull T t) {

    }

    @Override
    public void onError(@NonNull Throwable e) {

    }
}
