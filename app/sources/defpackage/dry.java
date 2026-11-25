package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dry {
    public static final pq8 a = new pq8("NO_THREAD_ELEMENTS", (byte) 4);
    public static final etu b = new etu(27);
    public static final etu c = new etu(28);
    public static final etu d = new etu(29);

    public static final void a(CoroutineContext coroutineContext, Object obj) {
        if (obj == a) {
            return;
        }
        if (obj instanceof Ctry) {
            ((Ctry) obj).b(coroutineContext);
            return;
        }
        Object objFold = coroutineContext.fold(null, c);
        objFold.getClass();
        ((cry) objFold).q(obj);
    }

    public static final Object b(CoroutineContext coroutineContext) {
        Object objFold = coroutineContext.fold(0, b);
        objFold.getClass();
        return objFold;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return a;
        }
        return obj instanceof Integer ? coroutineContext.fold(new Ctry(((Number) obj).intValue(), coroutineContext), d) : ((cry) obj).z();
    }
}
