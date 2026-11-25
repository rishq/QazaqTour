package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gj2 implements dh2 {
    public final /* synthetic */ ij2 a;
    public final /* synthetic */ boolean b;

    public gj2(ij2 ij2Var, boolean z) {
        this.a = ij2Var;
        this.b = z;
    }

    @Override // defpackage.dh2
    public final Unit invoke() {
        this.a.d.m(null, new bj2(this.b));
        Unit unit = Unit.a;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return unit;
    }
}
