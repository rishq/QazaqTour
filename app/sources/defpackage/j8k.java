package defpackage;

import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j8k extends v63 implements wjg, k8k {
    public final d8k l;
    public final hyx m;
    public final v78 n;
    public final i1y o;
    public HashMap p;

    public j8k(d8k d8kVar, hyx hyxVar, v78 v78Var, gzx gzxVar, ofy ofyVar, fzx fzxVar) {
        super(ofyVar, fzxVar);
        this.l = d8kVar;
        this.m = hyxVar;
        this.n = v78Var;
        this.o = i1y.MAP_PHOTO_UPDATE;
        this.p = new LinkedHashMap();
    }

    @Override // defpackage.v63
    public final i1y x() {
        return this.o;
    }

    @Override // defpackage.v63
    public final qgn z(laz lazVar) {
        byte b = 6;
        return new vf3(new qoi(this, lazVar, b), (byte) 2).n(new fm2(this, b));
    }

    @Override // defpackage.wjg
    public final v63 d() {
        return this;
    }
}
