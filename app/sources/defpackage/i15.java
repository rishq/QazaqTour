package defpackage;

import java.io.Serializable;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class i15 implements Serializable {
    public static final h15 c = new h15(null);
    public final CoroutineContext[] b;

    public i15(CoroutineContext[] coroutineContextArr) {
        this.b = coroutineContextArr;
    }

    private final Object readResolve() {
        CoroutineContext coroutineContextPlus = h.b;
        for (CoroutineContext coroutineContext : this.b) {
            coroutineContextPlus = coroutineContextPlus.plus(coroutineContext);
        }
        return coroutineContextPlus;
    }
}
