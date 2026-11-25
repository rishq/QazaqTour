package ch.qos.logback.core.pattern;

import defpackage.k530;

/* JADX INFO: loaded from: classes.dex */
public abstract class Converter<E> {
    Converter<E> next;

    public abstract String convert(E e);

    public final Converter<E> getNext() {
        return this.next;
    }

    public final void setNext(Converter<E> converter) {
        if (this.next == null) {
            this.next = converter;
        } else {
            k530.f("Next converter has been already set");
        }
    }

    public void write(StringBuilder sb, E e) {
        sb.append(convert(e));
    }
}
