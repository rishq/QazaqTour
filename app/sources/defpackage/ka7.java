package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.custom.route.details.ui.model.CustomRouteDetailsArgs;
import com.qazaqtour.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ka7 extends bl20 implements t77, v0k, hxa {
    public final vu A;
    public final zct B;
    public final aa9 C;
    public final e6x D;
    public final g1s E;
    public final c6x F;
    public final CustomRouteDetailsArgs G;
    public final h40 H;
    public String I;
    public final e6x J;
    public final g1s K;
    public final g1s L;
    public final t2h M;
    public final g1s N;
    public final /* synthetic */ k77 c;
    public final /* synthetic */ xs4 d;
    public final /* synthetic */ e26 e;
    public final /* synthetic */ mq50 f;
    public final /* synthetic */ d6r g;
    public final /* synthetic */ pl40 h;
    public final /* synthetic */ pl40 i;
    public final /* synthetic */ dl20 j;
    public final io6 k;
    public final om9 l;
    public final yif m;
    public final n640 n;
    public final xr7 o;
    public final g830 p;
    public final g830 q;
    public final jiu r;
    public final ozv s;
    public final i77 t;
    public final ofy u;
    public final vu v;
    public final s0o w;
    public final dgn x;
    public final mpd y;
    public final g4c z;

    public ka7(spu spuVar, io6 io6Var, om9 om9Var, yif yifVar, n640 n640Var, xr7 xr7Var, g830 g830Var, g830 g830Var2, jiu jiuVar, ozv ozvVar, i77 i77Var, ofy ofyVar, vu vuVar, s0o s0oVar, dgn dgnVar, mpd mpdVar, g4c g4cVar, kx50 kx50Var, vu vuVar2, grf grfVar, zct zctVar, aa9 aa9Var, k77 k77Var, xs4 xs4Var, e26 e26Var, mq50 mq50Var, d6r d6rVar, pl40 pl40Var, pl40 pl40Var2, t2h t2hVar) {
        Object value;
        Object value2;
        io6Var.getClass();
        yifVar.getClass();
        xr7Var.getClass();
        g830Var.getClass();
        g830Var2.getClass();
        jiuVar.getClass();
        ofyVar.getClass();
        s0oVar.getClass();
        g4cVar.getClass();
        zctVar.getClass();
        this.c = k77Var;
        this.d = xs4Var;
        this.e = e26Var;
        this.f = mq50Var;
        this.g = d6rVar;
        this.h = pl40Var;
        this.i = pl40Var2;
        Continuation continuation = null;
        byte b = 3;
        this.j = new dl20(null, 3);
        this.k = io6Var;
        this.l = om9Var;
        this.m = yifVar;
        this.n = n640Var;
        this.o = xr7Var;
        this.p = g830Var;
        this.q = g830Var2;
        this.r = jiuVar;
        this.s = ozvVar;
        this.t = i77Var;
        this.u = ofyVar;
        this.v = vuVar;
        this.w = s0oVar;
        this.x = dgnVar;
        this.y = mpdVar;
        this.z = g4cVar;
        this.A = vuVar2;
        this.B = zctVar;
        this.C = aa9Var;
        e6x e6xVarO = al6.O(new ra7(false, na7.b, qa7.None, null, sox.a, null));
        this.D = e6xVarO;
        this.E = oo3.s(e6xVarO);
        this.F = zctVar.offlineRetryStateFlow(a930.G(this));
        CustomRouteDetailsArgs customRouteDetailsArgs = (CustomRouteDetailsArgs) spuVar.b.h("custom_route_details_args_key");
        customRouteDetailsArgs = customRouteDetailsArgs == null ? new CustomRouteDetailsArgs(0L, 0L, qd0.Unknown, v77.Default) : customRouteDetailsArgs;
        this.G = customRouteDetailsArgs;
        h40 h40Var = new h40(customRouteDetailsArgs.c, customRouteDetailsArgs.b, "", null, null);
        this.H = h40Var;
        e6x e6xVarO2 = al6.O(new bb9(false, false));
        this.J = e6xVarO2;
        this.K = oo3.s(e6xVarO2);
        byte b2 = 2;
        ycd ycdVarV = j740.v(new nfd(grfVar.b.a(ggc.HikeTogether), s0oVar.b(0L), new x00(3, null, (byte) 2)));
        mr4 mr4VarG = a930.G(this);
        t4x t4xVar = new t4x(5000L, Long.MAX_VALUE);
        Boolean bool = Boolean.FALSE;
        this.L = oo3.U(ycdVarV, mr4VarG, t4xVar, bool);
        this.M = t2hVar;
        v93 v93Var = ((a4y) t2hVar.c).h;
        v93Var.getClass();
        this.N = oo3.U(new ucb(cn1.i(xc5.b(new vf3(v93Var, (byte) 5))), h40Var, (byte) 25), a930.G(this), i5w.a, bool);
        int i = y97.a[customRouteDetailsArgs.e.ordinal()];
        byte b3 = 1;
        if (i != 1) {
            if (i != 2) {
                k530.a();
                throw null;
            }
            e6x e6xVar = (e6x) this.d.g;
            do {
                value2 = e6xVar.getValue();
            } while (!e6xVar.k(value2, mr5.a(one.a)));
            return;
        }
        ln1.f0(a930.G(this), null, null, new l26(this, continuation, (byte) 22), 3);
        uq50.O(new ced(kx50Var.l(), new ea7(this, continuation, b3), (byte) 2), a930.G(this));
        e6x e6xVar2 = (e6x) this.i.d;
        do {
            value = e6xVar2.getValue();
        } while (!e6xVar2.k(value, new nr7(((nr7) value).a, cpf.a)));
        uq50.O(new ced(s0oVar.b(0L), new a10(this, continuation, b2), (byte) 2), a930.G(this));
        ln1.f0(a930.G(this), io6Var, null, new ea(this, continuation, b), 2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    public static void E6(ka7 ka7Var, ig0 ig0Var, a aVar, Long l, int i) {
        ug0 ug0Var;
        ug0 ug0Var2 = null;
        if ((i & 2) != 0) {
            aVar = null;
        }
        Long l2 = (i & 4) != 0 ? null : l;
        h40 h40Var = ka7Var.H;
        boolean zU = ka7Var.y.u((d40) ka7Var.d.f);
        if (aVar != null) {
            a.c cVar = aVar instanceof a.c ? (a.c) aVar : null;
            if (cVar != null) {
                int i2 = j77.a[cVar.getLevel().ordinal()];
                if (i2 == 1) {
                    ug0Var = ug0.Public;
                } else if (i2 == 2) {
                    ug0Var = ug0.FollowersOnly;
                } else {
                    if (i2 != 3) {
                        k530.a();
                        return;
                    }
                    ug0Var = ug0.Private;
                }
                if (ug0Var == null) {
                    ug0Var = ug0.Unknown;
                }
            } else {
                ug0Var = ug0.Unknown;
            }
            ug0Var2 = ug0Var;
        }
        ig0Var.getClass();
        h40Var.getClass();
        i77 i77Var = ka7Var.t;
        i77Var.getClass();
        i77Var.b(new a77(ig0Var, h40Var.a, zU, ug0Var2, l2));
    }

    @Override // defpackage.t77
    public final void A0() {
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 8), 3);
    }

    @Override // defpackage.t77
    public final void B4() {
        e6x e6xVar;
        Object value;
        E6(this, ig0.DeleteClicked, null, null, 6);
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, la7.DeleteCustomRoute, null, null, null, null, 61)));
    }

    public final void B6() {
        this.g.a();
    }

    @Override // defpackage.t77
    public final void C0(a aVar) {
        ln1.f0(a930.G(this), this.k, null, new lu6(this, aVar, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object C6(boolean z, yk6 yk6Var) {
        aa7 aa7Var;
        boolean z2;
        Object value;
        boolean z3;
        int i;
        hpf apfVar;
        int i2;
        if (yk6Var instanceof aa7) {
            aa7Var = (aa7) yk6Var;
            int i3 = aa7Var.k;
            if ((i3 & Level.ALL_INT) != 0) {
                aa7Var.k = i3 - Level.ALL_INT;
            } else {
                aa7Var = new aa7(this, yk6Var);
            }
        } else {
            aa7Var = new aa7(this, yk6Var);
        }
        Object obj = aa7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = aa7Var.k;
        h40 h40Var = this.H;
        if (i4 == 0) {
            hzg.W(obj);
            aa7Var.h = z;
            aa7Var.k = 1;
            Object objA = this.o.a(h40Var, aa7Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
            z2 = z;
            obj = objA;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z4 = aa7Var.h;
            hzg.W(obj);
            z2 = z4;
        }
        aoe aoeVar = (aoe) obj;
        h40Var.getClass();
        aoeVar.getClass();
        pl40 pl40Var = this.i;
        pl40Var.getClass();
        e6x e6xVar = (e6x) pl40Var.d;
        do {
            value = e6xVar.getValue();
            pxm pxmVar = (pxm) pl40Var.c;
            boolean z5 = aoeVar instanceof zne;
            dpf dpfVar = dpf.a;
            if (!z5) {
                z3 = z5;
                if (!(aoeVar instanceof xne)) {
                    i = 0;
                    if (!(aoeVar instanceof vne)) {
                        if (!(aoeVar instanceof wne)) {
                            k530.a();
                            break;
                        }
                        apfVar = bpf.a;
                    } else {
                        apfVar = new apf(z2);
                    }
                } else {
                    i = 0;
                    apfVar = new gpf(null, dpfVar, isg.G(pxmVar.m(h40Var, 0)), true, z2, false, false, 192);
                }
            } else {
                zne zneVar = (zne) aoeVar;
                if (zneVar.b > 0) {
                    List listF0 = CollectionsKt.F0(7, iz4.h(zneVar.a));
                    ArrayList arrayList = new ArrayList(jz4.q(10, listF0));
                    Iterator it = listF0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(pxmVar.m(h40Var, ((Number) it.next()).intValue()));
                    }
                    i = 0;
                    z3 = z5;
                    apfVar = new gpf(null, dpfVar, isg.c0(arrayList), true, z2, false, false, 192);
                } else {
                    z3 = z5;
                    i = 0;
                    apfVar = new apf(z2);
                }
            }
            if (z3) {
                i2 = ((zne) aoeVar).b;
            } else if (aoeVar instanceof xne) {
                i2 = 1;
            } else {
                if (!(aoeVar instanceof vne) && !(aoeVar instanceof wne)) {
                    k530.a();
                    break;
                }
                i2 = i;
            }
        } while (!e6xVar.k(value, new nr7(i2, apfVar)));
        return Unit.a;
    }

    @Override // defpackage.t77
    public final void D1(h40 h40Var) {
        Continuation continuation = null;
        E6(this, ig0.CustomRouteDownloadClicked, null, null, 6);
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        w97 w97Var = new w97(h40Var);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(w97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) w97Var, continuation, (byte) 29), 3);
    }

    @Override // defpackage.t77
    public final void D3() {
        E6(this, ig0.PhotoTourStarted, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 5), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D6(boolean z, yk6 yk6Var) {
        ba7 ba7Var;
        sne sneVar;
        n40 n40Var;
        if (yk6Var instanceof ba7) {
            ba7Var = (ba7) yk6Var;
            int i = ba7Var.m;
            if ((i & Level.ALL_INT) != 0) {
                ba7Var.m = i - Level.ALL_INT;
            } else {
                ba7Var = new ba7(this, yk6Var);
            }
        } else {
            ba7Var = new ba7(this, yk6Var);
        }
        Object objT = ba7Var.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ba7Var.m;
        h40 h40Var = this.H;
        if (i2 == 0) {
            hzg.W(objT);
            ba7Var.h = z;
            ba7Var.m = 1;
            objT = this.n.t(h40Var, z, ba7Var);
            if (objT != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            z = ba7Var.h;
            hzg.W(objT);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n40Var = ba7Var.j;
            sneVar = ba7Var.i;
            hzg.W(objT);
        }
        h40Var.getClass();
        this.h.A(h40Var, n40Var);
        return sneVar;
        sne sneVar2 = (sne) objT;
        rne rneVar = sneVar2 instanceof rne ? (rne) sneVar2 : null;
        n40 n40Var2 = rneVar != null ? rneVar.a.d : null;
        ba7Var.i = sneVar2;
        ba7Var.j = n40Var2;
        ba7Var.h = z;
        ba7Var.m = 2;
        if (this.g.b(h40Var, ba7Var) != vo6Var) {
            sneVar = sneVar2;
            n40Var = n40Var2;
            h40Var.getClass();
            this.h.A(h40Var, n40Var);
            return sneVar;
        }
        return vo6Var;
    }

    @Override // defpackage.t77
    public final void E3() {
        E6(this, ig0.PhotoSwiped, null, null, 6);
    }

    public final void F6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, ma7.MapSupportNotPresent, null, null, null, null, 60)));
    }

    public final void G6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, qa7.NoConnection, null, null, null, 59)));
    }

    @Override // defpackage.t77
    public final void H3() {
        E6(this, ig0.EditRouteClicked, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 1), 3);
    }

    @Override // defpackage.t77
    public final void H5() {
        if (((i6r) this.g.d.b.getValue()).b) {
            B6();
            return;
        }
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        j97 j97Var = j97.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(j97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) j97Var, (Continuation) null, (byte) 29), 3);
    }

    public final CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs H6(d40 d40Var, com.qazaqtour.shared.custom.route.gallery.ui.a aVar) {
        Long lValueOf = Long.valueOf(d40Var.b.a);
        String str = d40Var.a.b;
        r40 r40Var = d40Var.h.b;
        double d = r40Var != null ? r40Var.a : 0.0d;
        ArrayList arrayList = d40Var.g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ArrayList arrayList3 = ((p40) it.next()).f;
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                vtq vtqVar = ((i40) it2.next()).c;
                String pointsData = vtqVar != null ? vtqVar.getPointsData() : null;
                if (pointsData != null) {
                    arrayList4.add(pointsData);
                }
            }
            oz4.w(arrayList2, arrayList4);
        }
        return new CustomRoutePhotoTourActivity.CustomRoutePhotoTourArgs(lValueOf, str, d, arrayList2, ((nr7) ((g1s) this.i.e).b.getValue()).a, aVar);
    }

    @Override // defpackage.t77
    public final void J3(String str) {
        e6x e6xVar;
        Object value;
        Continuation continuation = null;
        E6(this, ig0.SuggestANewTrailSubmitted, null, null, 6);
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, null, null, tox.a, null, 47)));
        ln1.f0(a930.G(this), this.k, null, new gw(this, str, continuation, (byte) 18), 2);
    }

    @Override // defpackage.t77
    public final void J5(h40 h40Var) {
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        Continuation continuation = null;
        n97 n97Var = new n97(h40Var, null);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(n97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) n97Var, continuation, (byte) 29), 3);
        E6(this, ig0.MapClicked, null, null, 6);
    }

    @Override // defpackage.hxa
    public final void K2(Function0 function0) {
        this.j.K2(function0);
    }

    @Override // defpackage.t77
    public final void K3() {
        E6(this, ig0.PrivacyLevelClicked, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 7), 3);
    }

    @Override // defpackage.t77
    public final void L5(long j) {
        Continuation continuation = null;
        E6(this, ig0.WaypointClicked, null, Long.valueOf(j), 2);
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        n97 n97Var = new n97(this.H, new d50(j));
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(n97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) n97Var, continuation, (byte) 29), 3);
    }

    @Override // defpackage.t77
    public final void O0() {
        E6(this, ig0.OverflowMenuClicked, null, null, 6);
    }

    @Override // defpackage.t77
    public final void O1() {
        E6(this, ig0.EditRouteClicked, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 1), 3);
    }

    @Override // defpackage.v0k
    public final void R4(String str, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        e26 e26Var = this.e;
        e26Var.getClass();
        e26Var.X2(str2, str3);
    }

    @Override // defpackage.t77
    public final void S0() {
        d40 d40Var = (d40) this.d.f;
        n40 n40Var = d40Var != null ? d40Var.d : null;
        h40 h40Var = this.H;
        h40Var.getClass();
        pl40 pl40Var = this.h;
        pl40Var.getClass();
        pl40Var.A(h40Var, n40Var);
    }

    @Override // defpackage.t77
    public final void S3() {
        e6x e6xVar;
        Object value;
        ra7 ra7Var;
        String str;
        E6(this, ig0.SuggestAsANewTrailClicked, null, null, 6);
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
            ra7Var = (ra7) value;
            d40 d40Var = (d40) this.d.f;
            str = d40Var != null ? d40Var.a.b : null;
            if (str == null) {
                str = "";
            }
        } while (!e6xVar.k(value, ra7.a(ra7Var, false, null, null, null, new uox(str), null, 47)));
    }

    @Override // defpackage.t77
    public final void U() {
        g1();
        K3();
    }

    @Override // defpackage.t77
    public final void X0() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, qa7.None, null, null, null, 59)));
    }

    @Override // defpackage.v0k
    public final void X2(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.e.X2(str, str2);
    }

    @Override // defpackage.t77
    public final void Y2(String str, String str2) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, null, null, null, null, 31)));
        ln1.f0(a930.G(this), this.k, null, new ia(this, str, str2, null, (byte) 11), 2);
    }

    @Override // defpackage.t77
    public final void Z5(h40 h40Var) {
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        Continuation continuation = null;
        n97 n97Var = new n97(h40Var, null);
        qxa qxaVar = dl20Var.c;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(n97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) n97Var, continuation, (byte) 29), 3);
        E6(this, ig0.StaticMapClicked, null, null, 6);
    }

    @Override // defpackage.t77
    public final void a2(int i) {
        v87 v87Var;
        kg0 kg0Var;
        xs4 xs4Var = this.d;
        Object value = ((g1s) xs4Var.c).b.getValue();
        i87 i87Var = null;
        n77 n77Var = value instanceof n77 ? (n77) value : null;
        if (n77Var == null || (v87Var = (v87) CollectionsKt.W(i, n77Var.b)) == null) {
            return;
        }
        if (!(v87Var instanceof s87)) {
            if (v87Var instanceof p87) {
                i87Var = i87.Summary;
            } else if (!(v87Var instanceof o87)) {
                if (v87Var instanceof r87) {
                    i87Var = i87.StaticMap;
                } else if (!(v87Var instanceof t87) && !(v87Var instanceof n87) && !(v87Var instanceof u87) && !(v87Var instanceof q87)) {
                    k530.a();
                    return;
                }
            }
        }
        if (i87Var != null) {
            boolean zU = this.y.u((d40) xs4Var.f);
            i77 i77Var = this.t;
            i77Var.getClass();
            h40 h40Var = this.H;
            h40Var.getClass();
            switch (j87.a[i87Var.ordinal()]) {
                case 1:
                    kg0Var = kg0.Conditions;
                    break;
                case 2:
                    kg0Var = kg0.Pois;
                    break;
                case 3:
                    kg0Var = kg0.StaticMap;
                    break;
                case 4:
                    kg0Var = kg0.Summary;
                    break;
                case 5:
                    kg0Var = kg0.Waypoints;
                    break;
                case 6:
                    kg0Var = kg0.Unknown;
                    break;
                default:
                    k530.a();
                    return;
            }
            i77Var.b(new w87(kg0Var, h40Var.a, zU));
        }
    }

    @Override // defpackage.t77
    public final void b3() {
        Object value;
        e6x e6xVar = (e6x) this.h.d;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, e99.a));
    }

    @Override // defpackage.t77
    public final void e() {
        ln1.f0(a930.G(this), null, null, new ja7(this, null), 3);
    }

    @Override // defpackage.t77
    public final void g() {
        ln1.f0(a930.G(this), this.k, null, new t36(this, null, (byte) 4), 2);
    }

    @Override // defpackage.t77
    public final void g1() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, na7.b, null, null, null, null, 61)));
    }

    @Override // defpackage.t77
    public final void h() {
        ln1.f0(a930.G(this), null, null, new ia7(this, null), 3);
    }

    @Override // defpackage.t77
    public final void i0() {
        E6(this, ig0.GetDirectionsClicked, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 3), 3);
    }

    @Override // defpackage.t77
    public final void j() {
        ln1.f0(a930.G(this), null, null, new da7(this, null, (byte) 1), 3);
    }

    @Override // defpackage.t77
    public final void j3() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, null, null, null, null, 31)));
    }

    @Override // defpackage.t77
    public final void l(boolean z) {
        aa9.a(this.C, z);
    }

    @Override // defpackage.v0k
    public final void l0(String str, String str2) {
        this.e.w4(str2);
    }

    @Override // defpackage.t77
    public final void m4() {
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 9), 3);
    }

    @Override // defpackage.t77
    public final void o3() {
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 2), 3);
    }

    @Override // defpackage.t77
    public final void onRefresh() {
        if (!this.w.isConnected()) {
            G6();
            return;
        }
        ln1.f0(a930.G(this), this.k, null, new ha7(this, null, (byte) 0), 2);
    }

    @Override // defpackage.t77
    public final void p5() {
        this.r.b(this.H.a, x120.Map, a930.G(this));
    }

    @Override // defpackage.t77
    public final void r0(pne pneVar) {
        if (pneVar.equals(mne.a)) {
            return;
        }
        if (!pneVar.equals(lne.a) && !pneVar.equals(nne.a) && !pneVar.equals(one.a)) {
            k530.a();
            return;
        }
        dl20 dl20Var = this.j;
        dl20Var.getClass();
        qxa qxaVar = dl20Var.c;
        m97 m97Var = m97.a;
        if (qxaVar != null) {
            ((p8b) qxaVar).b(m97Var);
        }
        ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) m97Var, (Continuation) null, (byte) 29), 3);
    }

    @Override // defpackage.t77
    public final void s3() {
        E6(this, ig0.GalleryTapped, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 4), 3);
    }

    @Override // defpackage.t77
    public final void s6() {
        e6x e6xVar;
        Object value;
        d40 d40Var = (d40) this.d.f;
        if (d40Var == null) {
            return;
        }
        c40 c40Var = d40Var.a;
        String str = c40Var.b;
        boolean z = StringsKt.T(str) || str.equals(this.I);
        String str2 = c40Var.a;
        if (str2 == null) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, null, null, null, new pa7(str, str2, z), 31)));
    }

    @Override // defpackage.t77
    public final void t4() {
        B6();
    }

    @Override // defpackage.t77
    public final void u() {
        E6(this, ig0.TrailPreviewStarted, null, null, 6);
        ln1.f0(a930.G(this), null, null, new z97(this, null, (byte) 6), 3);
    }

    @Override // defpackage.t77
    public final void u4() {
        E6(this, ig0.DescriptionExpanded, null, null, 6);
    }

    @Override // defpackage.t77
    public final void u6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.D;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ra7.a((ra7) value, false, null, null, null, sox.a, null, 47)));
    }

    @Override // defpackage.v0k
    public final void w4(String str) {
        this.e.w4(str);
    }
}
