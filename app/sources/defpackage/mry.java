package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mry {
    public static final ThreadLocal a = new ThreadLocal();

    public static sxa a() {
        ThreadLocal threadLocal = a;
        sxa sxaVar = (sxa) threadLocal.get();
        if (sxaVar != null) {
            return sxaVar;
        }
        bf3 bf3Var = new bf3(Thread.currentThread());
        threadLocal.set(bf3Var);
        return bf3Var;
    }
}
