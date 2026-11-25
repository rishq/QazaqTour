package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class je00 extends v63 {
    public final hm2 l;
    public final hyx m;
    public final fe00 n;
    public final ee00 o;
    public final a2y p;
    public final gzx q;

    public je00(hm2 hm2Var, hyx hyxVar, fe00 fe00Var, ee00 ee00Var, a2y a2yVar, gzx gzxVar, ofy ofyVar, fzx fzxVar) {
        super(ofyVar, fzxVar);
        this.l = hm2Var;
        this.m = hyxVar;
        this.n = fe00Var;
        this.o = ee00Var;
        this.p = a2yVar;
        this.q = gzxVar;
    }

    @Override // defpackage.v63
    public final i1y x() {
        return i1y.TRAIL_PHOTO;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        return new vf3(new kty((Object) this, (Object) lazVar, (byte) 4), (byte) 2).n(new o63(this, lazVar, (byte) 9));
    }
}
