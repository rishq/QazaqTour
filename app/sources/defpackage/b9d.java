package defpackage;

import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.shared.flexmap.android.models.FlexMapPadding$Dp;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9d implements ugm {
    public final int a;
    public final e6x b;
    public final oh4 c;
    public final e6x d;
    public final e6x e;
    public final e6x f;
    public final e6x g;
    public final g1s h;
    public final g1s i;
    public final ycd j;
    public final e6x k;
    public final y8d l;

    public b9d(w7i w7iVar, int i) {
        this.a = i;
        e6x e6xVarO = al6.O(null);
        this.b = e6xVarO;
        oh4 oh4VarC = ued.c(new w8b(e6xVarO, (byte) 3), new n8d(3, null, (byte) 0));
        this.c = oh4VarC;
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO2 = al6.O(bool);
        this.d = e6xVarO2;
        this.e = al6.O(new d9d(15, 0.0f, 0.0f));
        e6x e6xVarO3 = al6.O(y9a.b);
        this.f = e6xVarO3;
        this.g = e6xVarO3;
        kf kfVar = new kf(oh4VarC, (byte) 2);
        c56 c56Var = i5w.a;
        this.h = oo3.U(kfVar, w7iVar, c56Var, bool);
        kf kfVar2 = new kf(oh4VarC, (byte) 3);
        i43.Companion.getClass();
        g1s g1sVarU = oo3.U(kfVar2, w7iVar, c56Var, i43.c);
        this.i = g1sVarU;
        this.j = j740.v(new gvb(g1sVarU, (byte) 17));
        this.k = e6xVarO2;
        this.l = new y8d(eo1.q(j740.v(new kf(oh4VarC, (byte) 4)), 1), (byte) 0);
    }

    @Override // defpackage.ugm
    public final ycd C() {
        return this.j;
    }

    @Override // defpackage.ugm
    public final Object H(h8m h8mVar) {
        return Unit.a;
    }

    @Override // defpackage.ugm
    public final void I(int i) {
        e6x e6xVar = this.e;
        d9d d9dVar = (d9d) e6xVar.getValue();
        d9dVar.getClass();
        e6xVar.m(null, d9d.a(d9dVar, 0.0f, i, 7));
        c(new f8d((e9d) e6xVar.getValue()));
    }

    @Override // defpackage.ugm
    public final ycd J() {
        return w9a.b;
    }

    @Override // defpackage.ugm
    public final ycd M() {
        return w9a.b;
    }

    @Override // defpackage.ugm
    public final void T(qbw qbwVar) {
        c(new m7d(iz4.j(j740.Z(qbwVar.getSouthwest()), j740.Z(qbwVar.getNortheast()))));
    }

    @Override // defpackage.ugm
    public final void U(String str, k9d k9dVar) {
        str.getClass();
    }

    @Override // defpackage.ugm
    public final ycd V() {
        return w9a.b;
    }

    @Override // defpackage.tgm
    public final void W(List list) {
        list.getClass();
        this.f.m(null, list);
        c(new u7d(list));
    }

    @Override // defpackage.ugm
    public final ycd Y() {
        return this.l;
    }

    @Override // defpackage.ugm
    public final void b(int i) {
        c(new e8d(i));
    }

    public final void c(l7d l7dVar) {
        uad uadVar = (uad) this.b.getValue();
        if (uadVar != null) {
            uadVar.J4(l7dVar);
        }
    }

    @Override // defpackage.tgm
    public final c6x d() {
        return this.g;
    }

    @Override // defpackage.tgm
    public final g1s h() {
        return this.h;
    }

    @Override // defpackage.tgm
    public final void i(String str, boolean z) {
        c(new k8d(str, z));
    }

    @Override // defpackage.tgm
    public final List j() {
        List list = (List) this.f.getValue();
        return list == null ? y9a.b : list;
    }

    @Override // defpackage.ugm
    public final ycd o() {
        return this.k;
    }

    @Override // defpackage.ugm
    public final void p(vie vieVar, Double d, boolean z) {
        vieVar.getClass();
        if (d != null) {
            c(new g8d(d.doubleValue()));
        }
        c(new n7d(vieVar, (e9d) this.e.getValue()));
    }

    @Override // defpackage.ugm
    /* JADX INFO: renamed from: pixelForCoordinate-x-9fifI, reason: not valid java name */
    public final z1o mo38pixelForCoordinatex9fifI(vie vieVar) {
        vieVar.getClass();
        return null;
    }

    @Override // defpackage.ugm
    public final c6x q() {
        return this.i;
    }

    @Override // defpackage.ugm
    public final ycd t() {
        return w9a.b;
    }

    @Override // defpackage.ugm
    public final void u(int i) {
        e6x e6xVar = this.e;
        d9d d9dVar = (d9d) e6xVar.getValue();
        d9dVar.getClass();
        float f = i;
        e6xVar.m(null, d9d.a(d9dVar, f, 0.0f, 13));
        c(new f8d((e9d) e6xVar.getValue()));
        c(new d8d(new d9d(12, this.a, f), new FlexMapPadding$Dp(15, 0.0f, 0.0f, 0.0f)));
    }

    @Override // defpackage.ugm
    public final ycd w() {
        return j740.v(new w8b(new kf(this.c, (byte) 5), (byte) 3));
    }

    @Override // defpackage.ugm
    public final void x() {
        c(z6d.a);
    }

    @Override // defpackage.ugm
    public final ycd y() {
        return w9a.b;
    }

    @Override // defpackage.tgm
    public final void R() {
    }

    @Override // defpackage.tgm
    public final void X() {
    }

    @Override // defpackage.ugm
    public final void G(int i) {
    }

    @Override // defpackage.ugm
    public final void K(qoi qoiVar) {
    }

    @Override // defpackage.tgm
    public final void r(MapOptionsArgs.InitialTab initialTab) {
    }

    @Override // defpackage.ugm
    public final void setPanGestureEnabled(boolean z) {
    }

    @Override // defpackage.tgm
    public final void L(MapOptionsArgs.InitialTab initialTab, boolean z) {
    }
}
