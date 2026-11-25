package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xq4 extends du8 {
    public final tl5 A;
    public final v71 B;
    public float r;
    public rwv s;
    public long t;
    public long u;
    public final gt3 v;
    public rwv w;
    public float x;
    public long y;
    public long z;

    public xq4(float f, rwv rwvVar, long j, long j2) {
        tl5 tl5Var;
        this.r = f;
        this.s = rwvVar;
        this.t = j;
        this.u = j2;
        gt3 gt3Var = new gt3(new jt3(), new z0(1, this, xq4.class, "cacheDraw", "cacheDraw(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", 0, (byte) 29));
        c1(gt3Var);
        this.v = gt3Var;
        this.w = bb20.k;
        this.x = Float.NaN;
        long j3 = vz4.j;
        this.y = j3;
        this.z = j3;
        if (wq4.a) {
            tl5Var = new tl5(gt3Var);
            c1(tl5Var);
        } else {
            tl5Var = null;
        }
        this.A = tl5Var;
        this.B = z71.a();
    }

    @Override // defpackage.n7l
    public final void U0() {
        this.v.c1();
    }

    public final void f1(yr9 yr9Var, m4f m4fVar) {
        v71 v71Var = this.B;
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            ((s0f) rt60VarB0.b).i(v71Var, 0);
            khg.e0(yr9Var, m4fVar);
        } finally {
            u.D(rt60VarB0, jO);
        }
    }
}
