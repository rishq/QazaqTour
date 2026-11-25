package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i460 {
    public static final Object f = new Object();
    public final String a;
    public final b260 b;
    public final Object c;
    public final Object d = new Object();
    public volatile Object e = null;

    public i460(String str, Object obj, b260 b260Var) {
        this.a = str;
        this.c = obj;
        this.b = b260Var;
    }

    public final Object a(Object obj) {
        synchronized (this.d) {
        }
        if (obj != null) {
            return obj;
        }
        if (t950.a == null) {
            return this.c;
        }
        synchronized (f) {
            try {
                if (sju.k()) {
                    return this.e == null ? this.c : this.e;
                }
                try {
                    for (i460 i460Var : se40.a) {
                        if (sju.k()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objB = null;
                        try {
                            b260 b260Var = i460Var.b;
                            if (b260Var != null) {
                                objB = b260Var.b();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f) {
                            i460Var.e = objB;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                b260 b260Var2 = this.b;
                if (b260Var2 == null) {
                    return this.c;
                }
                try {
                    return b260Var2.b();
                } catch (IllegalStateException unused3) {
                    return this.c;
                } catch (SecurityException unused4) {
                    return this.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
