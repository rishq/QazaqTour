package com.alltrails.shared.custom.route.gallery.ui;

import defpackage.a930;
import defpackage.aj0;
import defpackage.b8e;
import defpackage.bl20;
import defpackage.c6x;
import defpackage.dm;
import defpackage.fd;
import defpackage.g1s;
import defpackage.h7e;
import defpackage.i7e;
import defpackage.i8e;
import defpackage.j7e;
import defpackage.k530;
import defpackage.k7e;
import defpackage.kce;
import defpackage.kr7;
import defpackage.l7e;
import defpackage.lr7;
import defpackage.m7e;
import defpackage.mbe;
import defpackage.myh;
import defpackage.n7e;
import defpackage.nfd;
import defpackage.o7e;
import defpackage.oo3;
import defpackage.p0p;
import defpackage.p37;
import defpackage.p7e;
import defpackage.q7e;
import defpackage.qbe;
import defpackage.r7e;
import defpackage.s7e;
import defpackage.s9e;
import defpackage.spu;
import defpackage.t4x;
import defpackage.vi0;
import defpackage.wi0;
import defpackage.ycd;
import defpackage.zae;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends bl20 implements s9e {
    public final spu c;
    public final qbe d;
    public final kr7 e;
    public final g1s f;

    public b(spu spuVar, qbe qbeVar, kr7 kr7Var) {
        qbeVar.getClass();
        kr7Var.getClass();
        this.c = spuVar;
        this.d = qbeVar;
        this.e = kr7Var;
        this.f = oo3.U(new nfd((ycd) myh.b(new p37(this, (byte) 4)).getValue(), qbeVar.c, new fd(3, (Continuation) null, (byte) 8)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), null);
        qbeVar.a((B6().f < 3 || B6().g != a.List) ? i8e.Grid : i8e.List);
        qbeVar.c(B6().f >= 3);
    }

    public final CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs B6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Object objH = spuVar.b.h("custom_route_photo_tour_args");
        objH.getClass();
        return (CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs) objH;
    }

    @Override // defpackage.s9e
    public final ycd I2(zae zaeVar) {
        return new dm(new p0p[0], (byte) 16);
    }

    @Override // defpackage.s9e
    public final void T0(boolean z) {
        if (B6().f < 3) {
            z = false;
        }
        this.d.c(z);
    }

    @Override // defpackage.s9e
    public final void Y(s7e s7eVar) {
        Long l = B6().b;
        b8e b8eVar = new b8e(l != null ? l.longValue() : -1L);
        lr7 lr7Var = this.e.a;
        if (s7eVar instanceof m7e) {
            m7e m7eVar = (m7e) s7eVar;
            lr7Var.f(m7eVar.a, b8eVar, m7eVar.b);
            return;
        }
        if (s7eVar instanceof n7e) {
            n7e n7eVar = (n7e) s7eVar;
            lr7Var.g(n7eVar.a, b8eVar, n7eVar.b);
            return;
        }
        if (s7eVar instanceof o7e) {
            lr7Var.h(((o7e) s7eVar).a, b8eVar);
            return;
        }
        if (s7eVar instanceof j7e) {
            j7e j7eVar = (j7e) s7eVar;
            aj0 analyticsValue = j7eVar.b.getAnalyticsValue();
            String str = j7eVar.a;
            wi0.Companion.getClass();
            lr7Var.b(analyticsValue, vi0.a(str), b8eVar);
            return;
        }
        if ((s7eVar instanceof p7e) || (s7eVar instanceof k7e) || (s7eVar instanceof l7e) || (s7eVar instanceof i7e) || (s7eVar instanceof h7e) || (s7eVar instanceof r7e) || (s7eVar instanceof q7e)) {
            return;
        }
        k530.a();
    }

    @Override // defpackage.s9e
    public final c6x b() {
        return this.f;
    }

    @Override // defpackage.s9e
    public final String g5() {
        return null;
    }

    @Override // defpackage.s9e
    public final void m5(boolean z) {
        this.d.b(false);
    }

    @Override // defpackage.s9e
    public final void z1() {
        this.d.d();
    }

    @Override // defpackage.s9e
    public final void P0(boolean z) {
    }

    @Override // defpackage.s9e
    public final void X(int i) {
    }

    @Override // defpackage.s9e
    public final void Y5(kce kceVar) {
    }

    @Override // defpackage.s9e
    public final void g4(mbe mbeVar) {
    }
}
