package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class in60 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ dn60 b;

    public in60(dn60 dn60Var, String str) {
        this.b = dn60Var;
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.j().h.a(th, this.a);
    }
}
