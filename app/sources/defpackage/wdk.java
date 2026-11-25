package defpackage;

import com.mapbox.common.OfflineSwitch;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wdk extends bl20 {
    public final mgk c;
    public final jp8 d;
    public final k3l e;
    public final mr5 f;
    public final ov9 g;
    public final dbu h;
    public final e6x i;
    public final g1s j;
    public final e6x k;
    public final g1s l;
    public final e6x m;
    public final g1s n;

    public wdk(mgk mgkVar, jp8 jp8Var, k3l k3lVar, mr5 mr5Var, ov9 ov9Var, dbu dbuVar) {
        this.c = mgkVar;
        this.d = jp8Var;
        this.e = k3lVar;
        this.f = mr5Var;
        this.g = ov9Var;
        this.h = dbuVar;
        e6x e6xVarO = al6.O(Boolean.valueOf(!OfflineSwitch.getInstance().isMapboxStackConnected()));
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(a1o.c);
        this.k = e6xVarO2;
        this.l = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(mex.c);
        this.m = e6xVarO3;
        this.n = oo3.s(e6xVarO3);
    }
}
