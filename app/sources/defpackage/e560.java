package defpackage;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e560 extends u460 {
    public static final q350 k;
    public static final i1i l = new i1i(e560.class, (byte) 3);
    public volatile Set i;
    public volatile int j;

    static {
        Throwable th;
        q350 d560Var;
        try {
            d560Var = new c560(AtomicReferenceFieldUpdater.newUpdater(e560.class, Set.class, IntegerTokenConverter.CONVERTER_KEY), AtomicIntegerFieldUpdater.newUpdater(e560.class, "j"));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            d560Var = new d560();
        }
        Throwable th3 = th;
        k = d560Var;
        if (th3 != null) {
            l.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFutureState", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
    }
}
