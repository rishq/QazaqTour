package defpackage;

import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class xr60 implements Future {
    public static final Object e = new Object();
    public static final i1i f = new i1i();
    public static final boolean g;
    public static final oz50 h;
    public volatile Object b;
    public volatile gp60 c;
    public volatile tr60 d;

    static {
        boolean z;
        oz50 rr60Var;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        g = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                rr60Var = new sr60();
            } catch (Error | Exception e2) {
                try {
                    rr60Var = new qr60();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    rr60Var = new rr60();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                rr60Var = new qr60();
            } catch (NoClassDefFoundError unused2) {
                rr60Var = new rr60();
            }
        }
        th = null;
        th2 = null;
        h = rr60Var;
        if (th != null) {
            i1i i1iVar = f;
            Logger loggerC = i1iVar.c();
            Level level = Level.SEVERE;
            loggerC.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            i1iVar.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(tr60 tr60Var) {
        tr60Var.a = null;
        while (true) {
            tr60 tr60Var2 = this.d;
            if (tr60Var2 != tr60.c) {
                tr60 tr60Var3 = null;
                while (tr60Var2 != null) {
                    tr60 tr60Var4 = tr60Var2.b;
                    if (tr60Var2.a != null) {
                        tr60Var3 = tr60Var2;
                    } else if (tr60Var3 != null) {
                        tr60Var3.b = tr60Var4;
                        if (tr60Var3.a == null) {
                        }
                    } else if (!h.f(this, tr60Var2, tr60Var4)) {
                    }
                    tr60Var2 = tr60Var4;
                }
                return;
            }
            return;
        }
    }
}
