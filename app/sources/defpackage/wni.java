package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wni extends v63 implements wjg, yni {
    public final hm2 l;
    public final hyx m;
    public final lni n;
    public final dck o;
    public final v78 p;
    public final xyx q;
    public final gzx r;
    public final oqh s;
    public final i1y t;
    public boolean u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wni(hm2 hm2Var, hyx hyxVar, lni lniVar, dck dckVar, v78 v78Var, xyx xyxVar, gzx gzxVar, oqh oqhVar, ofy ofyVar, fzx fzxVar) {
        super(ofyVar, fzxVar);
        hm2Var.getClass();
        hyxVar.getClass();
        lniVar.getClass();
        dckVar.getClass();
        xyxVar.getClass();
        gzxVar.getClass();
        oqhVar.getClass();
        ofyVar.getClass();
        fzxVar.getClass();
        this.l = hm2Var;
        this.m = hyxVar;
        this.n = lniVar;
        this.o = dckVar;
        this.p = v78Var;
        this.q = xyxVar;
        this.r = gzxVar;
        this.s = oqhVar;
        this.t = i1y.LIST;
        this.u = true;
    }

    @Override // defpackage.v63
    public final i1y x() {
        return this.t;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        return new vf3(new e30((Object) this, (Object) lazVar, (byte) 29), (byte) 2).n(new fm2(this, (byte) 3));
    }

    @Override // defpackage.wjg
    public final v63 d() {
        return this;
    }
}
