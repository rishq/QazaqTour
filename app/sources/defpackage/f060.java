package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class f060 implements c060 {
    public static final e060 e = new e060((byte) 0);
    public final ph40 b = new ph40();
    public volatile c060 c;
    public Object d;

    public f060(c060 c060Var) {
        this.c = c060Var;
    }

    @Override // defpackage.c060
    /* JADX INFO: renamed from: b */
    public final Object mo550b() {
        c060 c060Var = this.c;
        e060 e060Var = e;
        if (c060Var != e060Var) {
            synchronized (this.b) {
                try {
                    if (this.c != e060Var) {
                        Object objMo550b = this.c.mo550b();
                        this.d = objMo550b;
                        this.c = e060Var;
                        return objMo550b;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public final String toString() {
        Object objB = this.c;
        if (objB == e) {
            objB = d6e.B("<supplier that returned ", String.valueOf(this.d), ">");
        }
        return d6e.B("Suppliers.memoize(", String.valueOf(objB), ")");
    }
}
