package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j1v {
    public final yt2 a;
    public final long b;
    public final mt2 c;
    public final wvv d;
    public final String e;
    public final nc20 f;
    public final Object g = new Object();
    public qb2 h;

    public j1v(yt2 yt2Var, long j, mt2 mt2Var, wvv wvvVar, String str, nc20 nc20Var, qb2 qb2Var) {
        this.a = yt2Var;
        this.b = j;
        this.c = mt2Var;
        this.d = wvvVar;
        this.e = str;
        this.f = nc20Var;
        this.h = qb2Var;
    }

    public final j1v a(iwg iwgVar, Object obj) {
        if (iwgVar.b.isEmpty() || obj == null) {
            return this;
        }
        synchronized (this.g) {
            try {
                qb2 qb2VarE = this.h;
                if (qb2VarE == null) {
                    yt2 yt2Var = this.a;
                    long j = yt2Var.a;
                    yt2Var.getClass();
                    qb2VarE = qb2.e(j);
                    this.h = qb2VarE;
                }
                qb2VarE.put(iwgVar, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }
}
