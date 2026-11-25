package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g8k extends v63 implements h8k {
    public final d8k l;
    public final hm2 m;
    public final hyx n;
    public final v78 o;
    public final i1y p;
    public final LinkedHashMap q;

    public g8k(d8k d8kVar, hm2 hm2Var, hyx hyxVar, v78 v78Var, ofy ofyVar, fzx fzxVar) {
        super(ofyVar, fzxVar);
        this.l = d8kVar;
        this.m = hm2Var;
        this.n = hyxVar;
        this.o = v78Var;
        this.p = i1y.MAP_PHOTO;
        this.q = new LinkedHashMap();
    }

    @Override // defpackage.v63
    public final i1y x() {
        return this.p;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        return new vf3(new qoi(this, lazVar, (byte) 4), (byte) 2).n(new fm2(this, (byte) 5));
    }
}
