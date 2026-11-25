package com.mapbox.bindgen;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Expected<E, V> {
    private final E error;
    private final V value;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @FunctionalInterface
    public interface Action<T> {
        void run(T t);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes5.dex */
    @FunctionalInterface
    public interface Transformer<T, R> {
        R invoke(T t);
    }

    public Expected(E e, V v) {
        this.value = v;
        this.error = e;
    }

    public <R> R fold(Transformer<E, R> transformer, Transformer<V, R> transformer2) {
        return isValue() ? transformer2.invoke(getValue()) : transformer.invoke(getError());
    }

    public E getError() {
        return this.error;
    }

    public V getValue() {
        return this.value;
    }

    public V getValueOrElse(Transformer<E, V> transformer) {
        return isValue() ? getValue() : transformer.invoke(getError());
    }

    public boolean isError() {
        return !isValue();
    }

    public boolean isValue() {
        return this.value != null;
    }

    public <E1, V1> Expected<E1, V1> map(Transformer<E, E1> transformer, Transformer<V, V1> transformer2) {
        return isValue() ? ExpectedFactory.createValue(transformer2.invoke(getValue())) : ExpectedFactory.createError(transformer.invoke(getError()));
    }

    public <E1> Expected<E1, V> mapError(Transformer<E, E1> transformer) {
        return isValue() ? ExpectedFactory.createValue(getValue()) : ExpectedFactory.createError(transformer.invoke(getError()));
    }

    public <V1> Expected<E, V1> mapValue(Transformer<V, V1> transformer) {
        return isValue() ? ExpectedFactory.createValue(transformer.invoke(getValue())) : ExpectedFactory.createError(getError());
    }

    public Expected<E, V> onError(Action<E> action) {
        if (isError()) {
            action.run(getError());
        }
        return this;
    }

    public Expected<E, V> onValue(Action<V> action) {
        if (isValue()) {
            action.run(getValue());
        }
        return this;
    }
}
