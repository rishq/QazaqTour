package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class eh30 implements hh30 {
    public static final Object d = new Object();
    public volatile hh30 b;
    public volatile Object c;

    public static eh30 b(hh30 hh30Var) {
        if (hh30Var instanceof eh30) {
            return (eh30) hh30Var;
        }
        eh30 eh30Var = new eh30();
        eh30Var.c = d;
        eh30Var.b = hh30Var;
        return eh30Var;
    }

    @Override // defpackage.hh30
    public final Object a() {
        Object objA;
        Object obj = this.c;
        Object obj2 = d;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.c;
                if (objA == obj2) {
                    objA = this.b.a();
                    Object obj3 = this.c;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.c = objA;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
