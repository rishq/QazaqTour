package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class nw40 extends k550 implements r250 {
    public static final Object e = new Object();
    public static final i1i f = new i1i(z450.class, (byte) 2);
    public static final boolean g;
    public static final gw40 h;
    public volatile Object b;
    public volatile yv40 c;
    public volatile kw40 d;

    static {
        boolean z;
        gw40 iw40Var;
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
                iw40Var = new jw40();
            } catch (Error | Exception e2) {
                try {
                    iw40Var = new hw40();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    iw40Var = new iw40();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                iw40Var = new hw40();
            } catch (NoClassDefFoundError unused2) {
                iw40Var = new iw40();
            }
        }
        th = null;
        th2 = null;
        h = iw40Var;
        if (th != null) {
            i1i i1iVar = f;
            Logger loggerC = i1iVar.c();
            Level level = Level.SEVERE;
            loggerC.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            i1iVar.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void b(kw40 kw40Var) {
        kw40Var.a = null;
        while (true) {
            kw40 kw40Var2 = this.d;
            if (kw40Var2 != kw40.c) {
                kw40 kw40Var3 = null;
                while (kw40Var2 != null) {
                    kw40 kw40Var4 = kw40Var2.b;
                    if (kw40Var2.a != null) {
                        kw40Var3 = kw40Var2;
                    } else if (kw40Var3 != null) {
                        kw40Var3.b = kw40Var4;
                        if (kw40Var3.a == null) {
                        }
                    } else if (!h.k(this, kw40Var2, kw40Var4)) {
                    }
                    kw40Var2 = kw40Var4;
                }
                return;
            }
            return;
        }
    }
}
