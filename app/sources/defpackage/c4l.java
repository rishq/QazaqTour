package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c4l {
    public static c4l h;
    public final huh a;
    public final ioy b;
    public final m39 c;
    public final fqd d;
    public final ioy e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public c4l(huh huhVar, ioy ioyVar, m39 m39Var, fqd fqdVar) {
        this.a = huhVar;
        this.b = ioyVar;
        this.c = m39Var;
        this.d = fqdVar;
        this.e = koy.e(ioyVar, huhVar);
    }

    public final long a(int i, long j) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = d4l.a;
            long jB = e96.b(0, 0, 0, 0, 15);
            ioy ioyVar = this.e;
            m39 m39Var = this.c;
            float fB = oo3.k(str, ioyVar, jB, m39Var, this.d, null, 1, 96).b();
            float fB2 = oo3.k(d4l.b, ioyVar, e96.b(0, 0, 0, 0, 15), m39Var, this.d, null, 2, 96).b() - fB;
            this.g = fB;
            this.f = fB2;
            f2 = fB2;
            f = fB;
        }
        if (i != 1) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            i2 = iRound >= 0 ? iRound : 0;
            int iG = b96.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = b96.i(j);
        }
        return e96.a(b96.j(j), b96.h(j), i2, b96.g(j));
    }
}
