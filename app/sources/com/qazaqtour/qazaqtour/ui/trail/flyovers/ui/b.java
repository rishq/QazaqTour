package com.qazaqtour.qazaqtour.ui.trail.flyovers.ui;

import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.flyovers.ui.b;
import com.mapbox.geojson.LineString;
import defpackage.a930;
import defpackage.al5;
import defpackage.al6;
import defpackage.ald;
import defpackage.bb20;
import defpackage.bl20;
import defpackage.bld;
import defpackage.cn1;
import defpackage.cuq;
import defpackage.cv9;
import defpackage.dkd;
import defpackage.dld;
import defpackage.e6x;
import defpackage.ehn;
import defpackage.ekd;
import defpackage.f04;
import defpackage.fg9;
import defpackage.fkd;
import defpackage.g0r;
import defpackage.g1s;
import defpackage.g830;
import defpackage.gif;
import defpackage.gld;
import defpackage.gmk;
import defpackage.guq;
import defpackage.hjd;
import defpackage.hld;
import defpackage.ho8;
import defpackage.ijc;
import defpackage.ikd;
import defpackage.ild;
import defpackage.io6;
import defpackage.iz4;
import defpackage.ji1;
import defpackage.jkd;
import defpackage.k530;
import defpackage.kkd;
import defpackage.l3j;
import defpackage.l8i;
import defpackage.lkd;
import defpackage.ln1;
import defpackage.m00;
import defpackage.mkd;
import defpackage.mr4;
import defpackage.n3l;
import defpackage.nkd;
import defpackage.okd;
import defpackage.oo3;
import defpackage.p9b;
import defpackage.pjd;
import defpackage.q0b;
import defpackage.q1d;
import defpackage.q6c;
import defpackage.qgq;
import defpackage.qkd;
import defpackage.rgq;
import defpackage.rkd;
import defpackage.s9j;
import defpackage.sfk;
import defpackage.sgq;
import defpackage.si0;
import defpackage.skd;
import defpackage.snc;
import defpackage.spu;
import defpackage.tab;
import defpackage.ti00;
import defpackage.to6;
import defpackage.u2j;
import defpackage.v30;
import defpackage.vnh;
import defpackage.vu9;
import defpackage.w3l;
import defpackage.wc1;
import defpackage.wu9;
import defpackage.ww0;
import defpackage.x2a;
import defpackage.xih;
import defpackage.xkd;
import defpackage.y1x;
import defpackage.yjd;
import defpackage.ykd;
import defpackage.zgq;
import defpackage.zkd;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends bl20 implements ho8, pjd {
    public static final long x;
    public static final /* synthetic */ int y = 0;
    public final ti00 c;
    public final sfk d;
    public final tab e;
    public final q0b f;
    public final gif g;
    public final spu h;
    public final g0r i;
    public final skd j;
    public final ijc k;
    public final io6 l;
    public final Resources m;
    public final rkd n;
    public final g830 o;
    public final p9b p;
    public final al5 q;
    public final e6x r;
    public final g1s s;
    public y1x t;
    public boolean u;
    public boolean v;
    public y1x w;

    static {
        vu9 vu9Var = wu9.c;
        x = bb20.G0(2, cv9.SECONDS);
    }

    public b(ti00 ti00Var, sfk sfkVar, tab tabVar, q0b q0bVar, gif gifVar, spu spuVar, g0r g0rVar, skd skdVar, ijc ijcVar, io6 io6Var, Resources resources, rkd rkdVar, g830 g830Var, p9b p9bVar) {
        ti00Var.getClass();
        sfkVar.getClass();
        g0rVar.getClass();
        io6Var.getClass();
        resources.getClass();
        rkdVar.getClass();
        g830Var.getClass();
        this.c = ti00Var;
        this.d = sfkVar;
        this.e = tabVar;
        this.f = q0bVar;
        this.g = gifVar;
        this.h = spuVar;
        this.i = g0rVar;
        this.j = skdVar;
        this.k = ijcVar;
        this.l = io6Var;
        this.m = resources;
        this.n = rkdVar;
        this.o = g830Var;
        this.p = p9bVar;
        this.q = new al5();
        e6x e6xVarO = al6.O(new ekd(null, null, "", ""));
        this.r = e6xVarO;
        this.s = oo3.s(e6xVarO);
        C6();
    }

    public static si0 D6(jkd jkdVar) {
        int i = fkd.a[jkdVar.ordinal()];
        if (i == 1) {
            return si0.TrailDetails;
        }
        if (i == 2) {
            return si0.CustomRoute;
        }
        if (i == 3) {
            return si0.MapDetails;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.q.d();
    }

    public final f04 B6(String str, String str2) {
        this.n.getClass();
        Resources resources = this.m;
        resources.getClass();
        String string = resources.getString(R.string.play_icon_content_description);
        string.getClass();
        final byte b = 0;
        zgq zgqVar = new zgq(string, R.drawable.ic_denali_play, new Function0(this) { // from class: ckd
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                b bVar = this.c;
                switch (b2) {
                    case 0:
                        ijc ijcVar = bVar.k;
                        if (bVar.u) {
                            mr4 mr4VarG = a930.G(bVar);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG, eld.a);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG, ukd.a);
                            bVar.u = false;
                        } else {
                            mr4 mr4VarG2 = a930.G(bVar);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG2, cld.a);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG2, dld.a);
                            mr4 mr4VarG3 = a930.G(bVar);
                            ykd ykdVar = new ykd();
                            ijcVar.getClass();
                            bVar.t = ln1.f0(mr4VarG3, null, null, new wc1(3000L, (Object) ijcVar, (Object) ykdVar, (Continuation) null, (byte) 6), 3);
                        }
                        break;
                    default:
                        mr4 mr4VarG4 = a930.G(bVar);
                        ijc ijcVar2 = bVar.k;
                        ijcVar2.getClass();
                        ijc.f(ijcVar2, mr4VarG4, bld.a);
                        bVar.L6(mr4VarG4);
                        bVar.J6(mr4VarG4);
                        y1x y1xVar = bVar.t;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        bVar.t = null;
                        break;
                }
                return Unit.a;
            }
        });
        String string2 = resources.getString(R.string.pause_icon_content_description);
        string2.getClass();
        final byte b2 = 1;
        return new f04(str, str2, zgqVar, new zgq(string2, R.drawable.ic_denali_pause, new Function0(this) { // from class: ckd
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                b bVar = this.c;
                switch (b3) {
                    case 0:
                        ijc ijcVar = bVar.k;
                        if (bVar.u) {
                            mr4 mr4VarG = a930.G(bVar);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG, eld.a);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG, ukd.a);
                            bVar.u = false;
                        } else {
                            mr4 mr4VarG2 = a930.G(bVar);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG2, cld.a);
                            ijcVar.getClass();
                            ijc.f(ijcVar, mr4VarG2, dld.a);
                            mr4 mr4VarG3 = a930.G(bVar);
                            ykd ykdVar = new ykd();
                            ijcVar.getClass();
                            bVar.t = ln1.f0(mr4VarG3, null, null, new wc1(3000L, (Object) ijcVar, (Object) ykdVar, (Continuation) null, (byte) 6), 3);
                        }
                        break;
                    default:
                        mr4 mr4VarG4 = a930.G(bVar);
                        ijc ijcVar2 = bVar.k;
                        ijcVar2.getClass();
                        ijc.f(ijcVar2, mr4VarG4, bld.a);
                        bVar.L6(mr4VarG4);
                        bVar.J6(mr4VarG4);
                        y1x y1xVar = bVar.t;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        bVar.t = null;
                        break;
                }
                return Unit.a;
            }
        }));
    }

    public final void C6() {
        FlyoverArgs flyoverArgsF6 = F6();
        gld gldVar = gld.a;
        ijc ijcVar = this.k;
        if (flyoverArgsF6 == null) {
            mr4 mr4VarG = a930.G(this);
            ijcVar.getClass();
            ijc.f(ijcVar, mr4VarG, gldVar);
            return;
        }
        Continuation continuation = null;
        byte b = 1;
        if (flyoverArgsF6 instanceof FlyoverArgs.Trail) {
            long j = ((FlyoverArgs.Trail) flyoverArgsF6).b;
            K6(a930.G(this), true);
            ln1.f0(a930.G(this), null, null, new ji1((Object) this, j, continuation, (byte) 7), 3);
            return;
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.CustomRoute) {
            ehn ehnVarW = this.d.f0(((FlyoverArgs.CustomRoute) flyoverArgsF6).b).E(this.f).w(this.g);
            vnh vnhVar = new vnh(new m00(new dkd(this, b), (byte) 24), new m00(new dkd(this, (byte) 2), (byte) 25), cn1.e);
            ehnVarW.b(vnhVar);
            al5 al5Var = this.q;
            al5Var.getClass();
            al5Var.a(vnhVar);
            return;
        }
        if (!(flyoverArgsF6 instanceof FlyoverArgs.TemporaryCustomRoute)) {
            k530.a();
            return;
        }
        FlyoverArgs.TemporaryCustomRoute temporaryCustomRoute = (FlyoverArgs.TemporaryCustomRoute) flyoverArgsF6;
        String str = temporaryCustomRoute.f;
        String str2 = temporaryCustomRoute.g;
        double d = temporaryCustomRoute.e;
        tab tabVar = this.e;
        tabVar.getClass();
        str.getClass();
        str2.getClass();
        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
        Double dValueOf = Double.valueOf(100000.0d);
        cuq cuqVarD = l3j.D(str, new guq(listJ, iz4.j(dValueOf, dValueOf)));
        fg9 fg9Var = fg9.ELEVATION;
        cuq cuqVarD2 = l3j.D(str2, new guq(kotlin.collections.a.c(fg9Var), kotlin.collections.a.c(dValueOf)));
        int iA = cuqVarD2.b.a(fg9Var);
        double[][] dArr = cuqVarD2.a;
        ArrayList arrayList = new ArrayList(dArr.length);
        int length = dArr.length;
        int i = 0;
        while (i < length) {
            arrayList.add(new n3l(dArr[i][iA]));
            i++;
            cuqVarD = cuqVarD;
        }
        LineString lineStringR = u2j.R(cuqVarD);
        hjd hjdVarH = lineStringR != null ? tabVar.h(lineStringR, kotlin.collections.a.c(lineStringR), new x2a(arrayList), new n3l(d)) : null;
        f04 f04VarB6 = B6(temporaryCustomRoute.c, temporaryCustomRoute.d);
        if (hjdVarH != null) {
            ln1.f0(a930.G(this), null, null, new snc(this, hjdVarH, f04VarB6, null, (byte) 3), 3);
            return;
        }
        mr4 mr4VarG2 = a930.G(this);
        ijcVar.getClass();
        ijc.f(ijcVar, mr4VarG2, gldVar);
        K6(mr4VarG2, false);
    }

    public final Long E6() {
        FlyoverArgs flyoverArgsF6 = F6();
        if (flyoverArgsF6 == null) {
            return null;
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.CustomRoute) {
            return Long.valueOf(((FlyoverArgs.CustomRoute) flyoverArgsF6).b);
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.TemporaryCustomRoute) {
            return ((FlyoverArgs.TemporaryCustomRoute) flyoverArgsF6).b;
        }
        return null;
    }

    public final FlyoverArgs F6() {
        spu spuVar = this.h;
        spuVar.getClass();
        return (FlyoverArgs) spuVar.b.h("flyover_args_bundle_key");
    }

    public final jkd G6() {
        FlyoverArgs flyoverArgsF6 = F6();
        if (flyoverArgsF6 == null) {
            return jkd.Trail;
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.Trail) {
            return jkd.Trail;
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.CustomRoute) {
            return jkd.CustomRouteDetails;
        }
        if (flyoverArgsF6 instanceof FlyoverArgs.TemporaryCustomRoute) {
            return jkd.TemporaryCustomRoute;
        }
        k530.a();
        return null;
    }

    public final v30 H6() {
        FlyoverArgs flyoverArgsF6 = F6();
        if (flyoverArgsF6 instanceof FlyoverArgs.Trail) {
            return new v30(((FlyoverArgs.Trail) flyoverArgsF6).b);
        }
        return null;
    }

    public final void I6(s9j s9jVar) {
        boolean zEquals = s9jVar.equals(rgq.b);
        skd skdVar = this.j;
        if (zEquals) {
            si0 si0VarD6 = D6(G6());
            v30 v30VarH6 = H6();
            nkd nkdVar = new nkd(E6(), si0VarD6, Long.valueOf(v30VarH6 != null ? v30VarH6.a : -1L));
            skdVar.getClass();
            skdVar.e(nkdVar);
            return;
        }
        if (s9jVar instanceof sgq) {
            double d = ((sgq) s9jVar).a;
            si0 si0VarD7 = D6(G6());
            v30 v30VarH7 = H6();
            okd okdVar = new okd(E6(), d, si0VarD7, Long.valueOf(v30VarH7 != null ? v30VarH7.a : -1L));
            skdVar.getClass();
            skdVar.e(okdVar);
            return;
        }
        if (s9jVar.equals(rgq.a)) {
            si0 si0VarD8 = D6(G6());
            v30 v30VarH8 = H6();
            qkd qkdVar = new qkd(ww0.Play, E6(), si0VarD8, Long.valueOf(v30VarH8 != null ? v30VarH8.a : -1L), 36);
            skdVar.getClass();
            skdVar.e(qkdVar);
            return;
        }
        if (!(s9jVar instanceof qgq)) {
            k530.a();
            return;
        }
        double d2 = ((qgq) s9jVar).a;
        si0 si0VarD9 = D6(G6());
        v30 v30VarH9 = H6();
        mkd mkdVar = new mkd(E6(), d2, si0VarD9, Long.valueOf(v30VarH9 != null ? v30VarH9.a : -1L));
        skdVar.getClass();
        skdVar.e(mkdVar);
    }

    public final void J6(mr4 mr4Var) {
        ijc ijcVar = this.k;
        ijcVar.getClass();
        ijc.f(ijcVar, mr4Var, new xkd());
    }

    public final y1x K6(to6 to6Var, boolean z) {
        to6Var.getClass();
        ijc ijcVar = this.k;
        ijcVar.getClass();
        return ijc.f(ijcVar, to6Var, new zkd(z));
    }

    public final void L6(mr4 mr4Var) {
        ijc ijcVar = this.k;
        ijcVar.getClass();
        ijc.f(ijcVar, mr4Var, ald.a);
    }

    public final void M6() {
        mr4 mr4VarG = a930.G(this);
        N6(true);
        mr4 mr4VarG2 = a930.G(this);
        ijc ijcVar = this.k;
        ijcVar.getClass();
        ijc.f(ijcVar, mr4VarG2, bld.a);
        L6(mr4VarG2);
        J6(mr4VarG2);
        y1x y1xVar = this.t;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.t = null;
        ijcVar.getClass();
        ijc.f(ijcVar, mr4VarG, ild.a);
        ijc.f(ijcVar, mr4VarG, hld.a);
    }

    public final void N6(boolean z) {
        f04 f04Var = ((ekd) this.r.getValue()).b;
        if (f04Var != null) {
            f04Var.e(z);
        }
    }

    @Override // defpackage.pjd
    public final void f3() {
        mr4 mr4VarG = a930.G(this);
        ijc ijcVar = this.k;
        ijcVar.getClass();
        ijc.f(ijcVar, mr4VarG, dld.a);
        J6(mr4VarG);
        long j = this.u ? 3000L : 3800L;
        mr4 mr4VarG2 = a930.G(this);
        ykd ykdVar = new ykd();
        ijcVar.getClass();
        this.t = ln1.f0(mr4VarG2, null, null, new wc1(j, (Object) ijcVar, (Object) ykdVar, (Continuation) null, (byte) 6), 3);
    }

    @Override // defpackage.pjd
    public final void f4(double d, double d2, double d3, double d4, double d5) {
        L6(a930.G(this));
        N6(true);
        y1x y1xVar = this.t;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.t = null;
        J6(a930.G(this));
        si0 si0VarD6 = D6(G6());
        v30 v30VarH6 = H6();
        lkd lkdVar = new lkd(d, d2, d3, E6(), d4, si0VarD6, Long.valueOf(v30VarH6 != null ? v30VarH6.a : -1L), d5);
        skd skdVar = this.j;
        skdVar.getClass();
        skdVar.e(lkdVar);
    }

    @Override // defpackage.pjd
    public final void i3() {
        ln1.f0(a930.G(this), null, null, new ikd(this, null, (byte) 1), 3);
    }

    @Override // defpackage.pjd
    public final void l1(double d, double d2) {
        String string;
        String string2;
        g0r g0rVar = this.i;
        boolean zE = g0rVar.e();
        this.n.getClass();
        Resources resources = this.m;
        resources.getClass();
        if (zE) {
            string = resources.getString(R.string.distance_kilometers_label, String.valueOf(q6c.t(new xih(new n3l(d).e()).getValue())));
            string.getClass();
        } else {
            string = resources.getString(R.string.distance_miles_label, String.valueOf(q6c.t(new w3l(new n3l(d).b()).getValue())));
            string.getClass();
        }
        if (g0rVar.e()) {
            string2 = resources.getString(R.string.distance_meters_label, String.valueOf(gmk.a(d2)));
            string2.getClass();
        } else {
            string2 = resources.getString(R.string.distance_feet_label, String.valueOf(gmk.a(new n3l(d2).c())));
            string2.getClass();
        }
        e6x e6xVar = this.r;
        ekd ekdVar = (ekd) e6xVar.getValue();
        ekd ekdVar2 = new ekd(ekdVar.a, ekdVar.b, string, string2);
        e6xVar.getClass();
        e6xVar.m(null, ekdVar2);
    }

    @Override // defpackage.ho8
    public final void onPause(l8i l8iVar) {
        L6(a930.G(this));
        N6(true);
    }

    @Override // defpackage.ho8
    public final void onResume(l8i l8iVar) {
        l8iVar.getClass();
        if (this.v) {
            ln1.f0(a930.G(this), null, null, new q1d(this, null, (byte) 1), 3);
        }
    }

    @Override // defpackage.pjd
    public final void q5(double d, double d2, double d3, double d4, double d5) {
        si0 si0VarD6 = D6(G6());
        v30 v30VarH6 = H6();
        kkd kkdVar = new kkd(d, d2, d3, E6(), d4, si0VarD6, Long.valueOf(v30VarH6 != null ? v30VarH6.a : -1L), d5);
        skd skdVar = this.j;
        skdVar.getClass();
        skdVar.e(kkdVar);
    }

    @Override // defpackage.pjd
    public final void w6() {
        this.u = true;
        N6(true);
        y1x y1xVar = this.t;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.t = null;
        J6(a930.G(this));
        ln1.f0(a930.G(this), null, null, new ikd(this, continuation, (byte) 0), 3);
        si0 si0VarD6 = D6(G6());
        v30 v30VarH6 = H6();
        yjd yjdVar = new yjd(E6(), si0VarD6, Long.valueOf(v30VarH6 != null ? v30VarH6.a : -1L));
        skd skdVar = this.j;
        skdVar.getClass();
        skdVar.e(yjdVar);
    }

    @Override // defpackage.pjd
    public final void G3() {
    }
}
