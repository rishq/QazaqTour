package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rl60 implements wl60, pl60 {
    public static final Object c = new Object();
    public volatile wl60 a;
    public volatile Object b = c;

    public rl60(wl60 wl60Var) {
        this.a = wl60Var;
    }

    public static pl60 a(wl60 wl60Var) {
        return wl60Var instanceof pl60 ? (pl60) wl60Var : new rl60(wl60Var);
    }

    public static rl60 b(wl60 wl60Var) {
        return wl60Var instanceof rl60 ? (rl60) wl60Var : new rl60(wl60Var);
    }

    @Override // defpackage.wl60
    public final Object g() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                Object obj3 = this.b;
                if (obj3 != obj2) {
                    return obj3;
                }
                Object objG = this.a.g();
                Object obj4 = this.b;
                if (obj4 != obj2 && obj4 != objG) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + objG + ". This is likely due to a circular dependency.");
                }
                this.b = objG;
                this.a = null;
                return objG;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
