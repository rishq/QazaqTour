package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yq1 implements zq1 {
    public final xcj b;
    public final e6x c;
    public final g1s d;
    public final nfd e;
    public List f;
    public MapPageContext g;

    public yq1(xcj xcjVar, grf grfVar, yif yifVar) {
        yifVar.getClass();
        this.b = xcjVar;
        y9a y9aVar = y9a.b;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(new cr1(y9aVar, null, false));
        this.c = e6xVarO;
        this.d = oo3.s(e6xVarO);
        hgc hgcVar = grfVar.b;
        int i = 3;
        this.e = new nfd(new nfd(hgcVar.a(ggc.LayerMenuRedesign), hgcVar.a(ggc.MultiSelectOverlays), new x00(i, continuation, (byte) 12)), ((zif) yifVar).a(cfe.b), new x00(i, continuation, (byte) 1));
        this.f = y9aVar;
        this.g = MapPageContext.Explore;
    }

    @Override // defpackage.zq1
    public final void E5(qlo qloVar) {
        Object value;
        qloVar.getClass();
        e6x e6xVar = this.c;
        cr1 cr1Var = (cr1) e6xVar.getValue();
        if (cr1Var.a.contains(qloVar)) {
            if (qloVar == cr1Var.b) {
                a();
                return;
            }
            mko mkoVarN = waj.N(this.f, qloVar);
            if (mkoVarN != null) {
                int iA = gmk.a(mkoVarN.b * 100.0d);
                alo aloVarM0 = waj.m0(this.f);
                MapPageContext mapPageContext = this.g;
                mapPageContext.getClass();
                this.b.a.b(new nio(xcj.a(aloVarM0), xcj.d(mapPageContext), xcj.e(qloVar), iA, xcj.g(aloVarM0), xcj.h(aloVarM0)));
            }
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, cr1.a((cr1) value, null, qloVar, false, 5)));
        }
    }

    @Override // defpackage.zq1
    public final void K4(qlo qloVar) {
        alo aloVarM0 = waj.m0(this.f);
        MapPageContext mapPageContext = this.g;
        mapPageContext.getClass();
        oo0 oo0Var = oo0.RemoveOverlay;
        xcj xcjVar = this.b;
        xcjVar.b(oo0Var, qloVar, null, aloVarM0, mapPageContext);
        xcjVar.a.b(new q7k(Long.valueOf(aloVarM0.a.size()), xcj.a(aloVarM0), false, null, null, xcj.d(mapPageContext), xcj.e(qloVar), xcj.g(aloVarM0), Long.valueOf(xcj.h(aloVarM0)), 52));
        a();
    }

    @Override // defpackage.zq1
    public final c6x N4() {
        return this.d;
    }

    @Override // defpackage.zq1
    public final void U5(p7k p7kVar, boolean z, MapPageContext mapPageContext) {
        e6x e6xVar;
        Object value;
        cr1 cr1VarA;
        p7kVar.getClass();
        mapPageContext.getClass();
        List list = p7kVar.d;
        this.f = list;
        this.g = mapPageContext;
        List listO0 = z ? waj.o0(list) : y9a.b;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
            cr1VarA = (cr1) value;
            if (!Intrinsics.f(cr1VarA.a, listO0)) {
                qlo qloVar = cr1VarA.b;
                if (qloVar == null || !listO0.contains(qloVar)) {
                    qloVar = null;
                }
                cr1VarA = cr1.a(cr1VarA, listO0, qloVar, false, 4);
                if (cr1VarA.a.isEmpty()) {
                    cr1VarA = cr1.a(cr1VarA, null, null, false, 1);
                }
            }
        } while (!e6xVar.k(value, cr1VarA));
    }

    @Override // defpackage.zq1
    public final void X5(qlo qloVar, double d) {
        if (waj.N(this.f, qloVar) == null) {
            return;
        }
        int iA = gmk.a(d * 100.0d);
        alo aloVarM0 = waj.m0(this.f);
        MapPageContext mapPageContext = this.g;
        mapPageContext.getClass();
        this.b.b(oo0.OpacityChanged, qloVar, Integer.valueOf(iA), aloVarM0, mapPageContext);
    }

    public final void a() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cr1.a((cr1) value, null, null, false, 5)));
    }

    @Override // defpackage.zq1
    public final ycd b0() {
        return this.e;
    }

    @Override // defpackage.zq1
    public final void n() {
        alo aloVarM0 = waj.m0(this.f);
        MapPageContext mapPageContext = this.g;
        mapPageContext.getClass();
        this.b.a.b(new p0k(xcj.a(aloVarM0), o0k.OverlayPlus, xcj.d(mapPageContext), 8));
        a();
    }

    @Override // defpackage.zq1
    public final void t1(int i, int i2) {
        qlo qloVar = (qlo) CollectionsKt.W(i, ((cr1) this.c.getValue()).a);
        if (qloVar == null) {
            return;
        }
        alo aloVarM0 = waj.m0(this.f);
        MapPageContext mapPageContext = this.g;
        mapPageContext.getClass();
        this.b.a.b(new i7k(xcj.a(aloVarM0), i, xcj.d(mapPageContext), xcj.e(qloVar), xcj.g(aloVarM0), xcj.h(aloVarM0), i2));
    }

    @Override // defpackage.zq1
    public final void t2() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cr1.a((cr1) value, null, null, false, 1)));
    }

    @Override // defpackage.zq1
    public final void w1() {
        e6x e6xVar;
        Object value;
        alo aloVarM0 = waj.m0(this.f);
        MapPageContext mapPageContext = this.g;
        mapPageContext.getClass();
        this.b.a.b(new n7k(aloVarM0.a.size(), xcj.a(aloVarM0), xcj.d(mapPageContext), xcj.g(aloVarM0), xcj.h(aloVarM0)));
        do {
            e6xVar = this.c;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cr1.a((cr1) value, null, null, true, 3)));
    }
}
