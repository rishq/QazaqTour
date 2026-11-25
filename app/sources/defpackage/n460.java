package defpackage;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n460 extends a050 {
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(w460.class, Thread.class, "a");
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(w460.class, w460.class, "b");
    public static final AtomicReferenceFieldUpdater c;
    public static final AtomicReferenceFieldUpdater d;
    public static final AtomicReferenceFieldUpdater e;

    static {
        boolean z = x460.e;
        c = AtomicReferenceFieldUpdater.newUpdater(x460.class, w460.class, DateTokenConverter.CONVERTER_KEY);
        d = AtomicReferenceFieldUpdater.newUpdater(x460.class, q460.class, "c");
        e = AtomicReferenceFieldUpdater.newUpdater(x460.class, Object.class, "b");
    }
}
