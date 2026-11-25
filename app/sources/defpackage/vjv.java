package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vjv extends bl20 {
    public final ao6 c;
    public final mxt d;
    public final tfj e;
    public final n640 f;
    public final yif g;
    public final xcj h;
    public final pyx i;
    public final m4w j;
    public final m4w k;
    public final e6x l;
    public final g1s m;
    public final e6x n;

    public vjv(ao6 ao6Var, mxt mxtVar, tfj tfjVar, n640 n640Var, yif yifVar, xcj xcjVar, pyx pyxVar) {
        ao6Var.getClass();
        tfjVar.getClass();
        yifVar.getClass();
        this.c = ao6Var;
        this.d = mxtVar;
        this.e = tfjVar;
        this.f = n640Var;
        this.g = yifVar;
        this.h = xcjVar;
        this.i = pyxVar;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.j = m4wVarC;
        this.k = m4wVarC;
        e6x e6xVarO = al6.O(wjv.b);
        this.l = e6xVarO;
        this.m = oo3.s(e6xVarO);
        this.n = al6.O(null);
    }

    public static /* synthetic */ void E6(vjv vjvVar, r30 r30Var, v30 v30Var, int i) {
        if ((i & 2) != 0) {
            v30Var = null;
        }
        vjvVar.D6(r30Var, v30Var, true);
    }

    public static void F6(vjv vjvVar) {
        Object value;
        e6x e6xVar = vjvVar.l;
        do {
            value = e6xVar.getValue();
            ((wjv) value).getClass();
        } while (!e6xVar.k(value, new wjv(jjv.b)));
    }

    public final void B6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
            ((wjv) value).getClass();
        } while (!e6xVar.k(value, new wjv(ljv.b)));
    }

    public final void C6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
            ((wjv) value).getClass();
        } while (!e6xVar.k(value, new wjv(ljv.b)));
        e6x e6xVar2 = this.n;
        nkv nkvVar = (nkv) e6xVar2.getValue();
        if (nkvVar == null) {
            F6(this);
            return;
        }
        r30 r30Var = new r30(nkvVar.a());
        Object value2 = e6xVar2.getValue();
        mkv mkvVar = value2 instanceof mkv ? (mkv) value2 : null;
        D6(r30Var, mkvVar != null ? new v30(mkvVar.b) : null, false);
    }

    public final void D6(r30 r30Var, v30 v30Var, boolean z) {
        if (z) {
            iy5 iy5Var = iy5.Coros;
            Long lValueOf = v30Var != null ? Long.valueOf(v30Var.a) : null;
            iy5Var.getClass();
            this.h.a.b(new nqy(u8o.P(iy5Var), lValueOf));
        }
        ln1.f0(a930.G(this), null, null, new ujv(this, r30Var, v30Var, null), 3);
    }

    public final void G6() {
        e6x e6xVar;
        Object value;
        ijv ijvVar;
        do {
            e6xVar = this.l;
            value = e6xVar.getValue();
            ijvVar = new ijv(fkv.a);
            ((wjv) value).getClass();
        } while (!e6xVar.k(value, new wjv(ijvVar)));
        ln1.f0(a930.G(this), null, null, new g5t(this, null, (byte) 25), 3);
    }
}
