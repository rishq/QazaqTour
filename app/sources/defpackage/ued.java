package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ued {
    public static final /* synthetic */ int a = 0;

    static {
        al6.U0(16L, 1L, 2147483647L, "kotlinx.coroutines.flow.defaultConcurrency");
    }

    public static final oh4 a(ycd ycdVar, Function2 function2) {
        return c(ycdVar, new ted((b4e) function2, (Continuation) null, (byte) 0));
    }

    public static final hh4 b(Iterable iterable) {
        return new hh4(iterable, h.b, -2, im3.SUSPEND, (byte) 1);
    }

    public static final oh4 c(ycd ycdVar, y3e y3eVar) {
        return new oh4(y3eVar, ycdVar, h.b, -2, im3.SUSPEND);
    }
}
