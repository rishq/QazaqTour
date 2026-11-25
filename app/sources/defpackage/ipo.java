package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapPageContext;
import io.netty.handler.codec.http.HttpConstants;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ipo extends bl20 {
    public static final List E1 = iz4.j(qlo.HeatmapOverlay, qlo.PrecipitationOverlay, qlo.SnowDepthOverlay, qlo.TemperatureOverlay, qlo.SlopeAngleOverlay);
    public final wws A;
    public final g1s A1;
    public final zk60 B;
    public final ConcurrentHashMap B1;
    public final e6x C;
    public final AtomicReference C1;
    public final g1s D;
    public y1x D1;
    public final m4w E;
    public final e1s F;
    public final e6x G;
    public final g1s H;
    public final e6x I;
    public final g1s J;
    public final e6x K;
    public final g1s L;
    public final e6x M;
    public final g1s N;
    public final bps O;
    public final bps P;
    public final oil Q;
    public final LinkedHashMap R;
    public final g1s S;
    public final e6x T;
    public final g1s U;
    public final e6x V;
    public final e6x W;
    public final e1s X;
    public final g1s Y;
    public final g1s Z;
    public final dgn c;
    public final cc00 d;
    public final n030 e;
    public final Resources f;
    public final ugo g;
    public final cko h;
    public final t7k i;
    public final ycd i1;
    public final ofy j;
    public final iz20 k;
    public final v2a l;
    public final eio m;
    public final x7s n;
    public final wr10 o;
    public final unm p;
    public final m930 q;
    public final vi r;
    public final g4y s;
    public final MapPageContext t;
    public final mxt u;
    public final phm v;
    public final euw w;
    public final usu x;
    public final q6f y;
    public final e6x y1;
    public final z48 z;
    public final g1s z1;

    public ipo(dgn dgnVar, cc00 cc00Var, n030 n030Var, Resources resources, ugo ugoVar, cko ckoVar, t7k t7kVar, ofy ofyVar, iz20 iz20Var, v2a v2aVar, eio eioVar, x7s x7sVar, wr10 wr10Var, unm unmVar, m930 m930Var, vi viVar, g4y g4yVar, rom romVar, MapPageContext mapPageContext, mxt mxtVar, phm phmVar, euw euwVar, usu usuVar, itj itjVar, q6f q6fVar, z48 z48Var, wws wwsVar, zk60 zk60Var, io6 io6Var) {
        resources.getClass();
        ckoVar.getClass();
        ofyVar.getClass();
        iz20Var.getClass();
        v2aVar.getClass();
        eioVar.getClass();
        x7sVar.getClass();
        wr10Var.getClass();
        g4yVar.getClass();
        romVar.getClass();
        mapPageContext.getClass();
        itjVar.getClass();
        q6fVar.getClass();
        z48Var.getClass();
        wwsVar.getClass();
        io6Var.getClass();
        this.c = dgnVar;
        this.d = cc00Var;
        this.e = n030Var;
        this.f = resources;
        this.g = ugoVar;
        this.h = ckoVar;
        this.i = t7kVar;
        this.j = ofyVar;
        this.k = iz20Var;
        this.l = v2aVar;
        this.m = eioVar;
        this.n = x7sVar;
        this.o = wr10Var;
        this.p = unmVar;
        this.q = m930Var;
        this.r = viVar;
        this.s = g4yVar;
        this.t = mapPageContext;
        this.u = mxtVar;
        this.v = phmVar;
        this.w = euwVar;
        this.x = usuVar;
        this.y = q6fVar;
        this.z = z48Var;
        this.A = wwsVar;
        this.B = zk60Var;
        Continuation continuation = null;
        e6x e6xVarO = al6.O(null);
        this.C = e6xVarO;
        this.D = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.E = m4wVarC;
        this.F = oo3.r(m4wVarC);
        e6x e6xVarO2 = al6.O(isg.H(new yho[0]));
        this.G = e6xVarO2;
        this.H = oo3.s(e6xVarO2);
        e6x e6xVarO3 = al6.O(0);
        this.I = e6xVarO3;
        this.J = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(jpo.d);
        this.K = e6xVarO4;
        g1s g1sVarS = oo3.s(e6xVarO4);
        this.L = g1sVarS;
        e6x e6xVarO5 = al6.O(y9a.b);
        this.M = e6xVarO5;
        g1s g1sVarS2 = oo3.s(e6xVarO5);
        this.N = g1sVarS2;
        bps bpsVar = new bps();
        this.O = bpsVar;
        bps bpsVar2 = new bps();
        this.P = bpsVar2;
        this.Q = uq50.f();
        this.R = new LinkedHashMap();
        g1s g1sVarU = oo3.U(new a90(((pom) romVar).d, (byte) 18), a930.G(this), i5w.a(2), null);
        this.S = g1sVarU;
        e6x e6xVarO6 = al6.O(wgy.a);
        this.T = e6xVarO6;
        g1s g1sVarS3 = oo3.s(e6xVarO6);
        this.U = g1sVarS3;
        e6x e6xVarO7 = al6.O(2);
        this.V = e6xVarO7;
        e6x e6xVarO8 = al6.O(null);
        this.W = e6xVarO8;
        this.X = oo3.r(e6xVarO8);
        fko fkoVar = (fko) ckoVar;
        oh4 oh4Var = fkoVar.g;
        byte b = 3;
        nfd nfdVar = new nfd(j740.v(ut3.g0(g1sVarU, new ycn(oh4Var, (byte) 6), new rwj(g1sVarS2, (byte) 11), new m11(4, continuation, (byte) 5))), bpsVar, new vj5((int) b, continuation, (byte) 7));
        byte b2 = 1;
        g1s g1sVarU2 = oo3.U(ued.c(nfdVar, new vno(b2, this, continuation)), a930.G(this), i5w.a(2), dz20.a);
        this.Y = g1sVarU2;
        ycd ycdVarV = j740.v(new rwj(g1sVarS, (byte) 12));
        mr4 mr4VarG = a930.G(this);
        t4x t4xVarA = i5w.a(2);
        rvp rvpVar = rvp.d;
        g1s g1sVarU3 = oo3.U(ycdVarV, mr4VarG, t4xVarA, rvpVar);
        this.Z = g1sVarU3;
        g1s g1sVarU4 = oo3.U(ued.c(new nfd(j740.v(ut3.g0(g1sVarU, j740.v(new ycn(fkoVar.b, (byte) 7)), g1sVarS3, epo.b)), bpsVar2, new vj5((int) b, continuation, (byte) 6)), new vno((byte) 2, this, continuation)), a930.G(this), i5w.a(2), fno.a);
        g1s g1sVarU5 = oo3.U(j740.v(new nfd(g1sVarU4, g1sVarU3, new d90(this, continuation, (byte) 16))), a930.G(this), i5w.a(2), new ogy(rvpVar));
        this.i1 = j740.v(new too(new nfd(g1sVarS3, j740.v(cn1.i(((jtj) itjVar).a())), ono.b), this, (byte) 0));
        ycd ycdVarG = p45.G(ued.c(j740.v(new rwj(g1sVarS2, HttpConstants.CR)), new vno(b, this, continuation)), io6Var);
        too tooVar = new too(new nfd(g1sVarU4, oh4Var, lno.b), this, (byte) 1);
        d1o d1oVar = new d1o(ut3.g0(g1sVarU4, wr10Var.h, e6xVarO7, coo.b), this, (byte) 5);
        e6x e6xVarO9 = al6.O(null);
        this.y1 = e6xVarO9;
        g1s g1sVarU6 = oo3.U(j740.v(new d1o(new ycd[]{g1sVarU5, j740.v(ycdVarG), g1sVarS3, j740.v(tooVar), j740.v(d1oVar), j740.v(new rwj(g1sVarS2, (byte) 10)), new k85(new nfd(e6xVarO9, j740.v(new vpn(d1oVar, b2)), boo.b), (byte) 4)}, this, (byte) 4)), a930.G(this), i5w.a(2), hhy.a);
        this.z1 = g1sVarU6;
        this.A1 = oo3.U(j740.v(new nfd(g1sVarU2, g1sVarU6, new e6m((int) b, continuation, (byte) 8))), a930.G(this), i5w.a(2), iko.a);
        this.B1 = new ConcurrentHashMap();
        this.C1 = new AtomicReference(null);
    }

    @Override // defpackage.bl20
    public final void A6() {
        fko fkoVar = (fko) this.h;
        fkoVar.a.l(null);
        fkoVar.c.l(null);
    }

    public final void B6(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((yho) it.next()).a());
        }
        e6x e6xVar = this.G;
        ArrayList arrayListO0 = CollectionsKt.O0((Collection) e6xVar.getValue());
        oz4.A(arrayListO0, new xf1(arrayList, (byte) 2));
        arrayListO0.addAll(list);
        byte b = 1;
        if (arrayListO0.size() > 1) {
            nz4.u(new y0o(b), arrayListO0);
        }
        tfg tfgVarC0 = isg.c0(arrayListO0);
        e6xVar.getClass();
        e6xVar.m(null, tfgVarC0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object C6(fa00 fa00Var, yk6 yk6Var) {
        kno knoVar;
        e6x e6xVar;
        Object value;
        ConcurrentHashMap concurrentHashMap = this.B1;
        if (yk6Var instanceof kno) {
            knoVar = (kno) yk6Var;
            int i = knoVar.j;
            if ((i & Level.ALL_INT) != 0) {
                knoVar.j = i - Level.ALL_INT;
            } else {
                knoVar = new kno(this, yk6Var);
            }
        } else {
            knoVar = new kno(this, yk6Var);
        }
        Object objA = knoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = knoVar.j;
        cko ckoVar = this.h;
        try {
            if (i2 == 0) {
                hzg.W(objA);
                ugo ugoVar = this.g;
                ZonedDateTime zonedDateTime = (ZonedDateTime) ((fko) ckoVar).b.b.getValue();
                knoVar.j = 1;
                objA = ugoVar.a(fa00Var, zonedDateTime, knoVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objA);
            }
            rgo rgoVar = (rgo) objA;
            ZoneId zoneId = rgoVar.c;
            fko fkoVar = (fko) ckoVar;
            fkoVar.getClass();
            e6x e6xVar2 = fkoVar.e;
            e6xVar2.getClass();
            e6xVar2.m(null, zoneId);
            concurrentHashMap.clear();
            concurrentHashMap.putAll(rgoVar.b);
            pvp pvpVar = rgoVar.d;
            tfg tfgVar = (tfg) concurrentHashMap.get(new nvp(pvpVar.a));
            if (tfgVar == null) {
                throw new IllegalStateException("No snap points found");
            }
            int iG6 = G6(tfgVar, (ZonedDateTime) ((fko) ckoVar).b.b.getValue());
            String str = pvpVar.a;
            for (Object obj : rgoVar.a.b) {
                if (((pvp) obj).a.equals(str)) {
                    T6(new wr(str, rgoVar, (pvp) obj, tfgVar, iG6, (byte) 1));
                    D6();
                    return Unit.a;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (Exception e) {
            tfj.k(this.j.a(), "OverlayViewModel", "Error getting available times for overlays", e, null, null, 24);
            do {
                e6xVar = this.K;
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, jpo.a((jpo) value, wjo.a, false, false, 6)));
        }
    }

    public final void D6() {
        yjo yjoVar = (yjo) CollectionsKt.W(H6().d, H6().c);
        if (yjoVar != null) {
            ((fko) this.h).c.l(new olo(yjoVar.c, H6().b.b, H6().e));
        }
    }

    public final void E6(List list, boolean z) {
        List list2 = E1;
        Q6(list2);
        List list3 = list;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            if (list2.contains((qlo) it.next())) {
                qlo qloVar = qlo.HeatmapOverlay;
                boolean zContains = list.contains(qloVar);
                n030 n030Var = this.e;
                if (zContains) {
                    Map map = zmf.a;
                    Resources resources = this.f;
                    B6(a.c(f9j.I(zmf.a(iz4.j(resources.getString(R.string.map_layer_menu_heatmap_legend_low), resources.getString(R.string.map_layer_menu_heatmap_legend_high)), z, resources), n030Var.k(), qloVar)));
                    return;
                } else {
                    qlo qloVar2 = qlo.SlopeAngleOverlay;
                    if (list.contains(qloVar2)) {
                        B6(a.c(f9j.I(xjw.a(), n030Var.k(), qloVar2)));
                        return;
                    } else {
                        ln1.f0(a930.G(this), null, null, new xko((Object) this, (Object) list, (Continuation) null, (byte) 1), 3);
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F6(List list, fa00 fa00Var, yk6 yk6Var) {
        nno nnoVar;
        long j;
        if (yk6Var instanceof nno) {
            nnoVar = (nno) yk6Var;
            int i = nnoVar.k;
            if ((i & Level.ALL_INT) != 0) {
                nnoVar.k = i - Level.ALL_INT;
            } else {
                nnoVar = new nno(this, yk6Var);
            }
        } else {
            nnoVar = new nno(this, yk6Var);
        }
        Object objR = nnoVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nnoVar.k;
        if (i2 == 0) {
            hzg.W(objR);
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                e6x e6xVar = this.T;
                e6xVar.getClass();
                e6xVar.m(null, wgy.a);
                y9a y9aVar = y9a.b;
                eio eioVar = this.m;
                eioVar.getClass();
                y9aVar.getClass();
                eioVar.c.m(null, y9aVar);
                qlo.Companion.getClass();
                Q6(qlo.h);
            } else {
                Iterator it = list2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        qlo qloVar = (qlo) it.next();
                        qlo.Companion.getClass();
                        if (qlo.h.contains(qloVar)) {
                            if (fa00Var != null) {
                                j = fa00Var.a;
                                nnoVar.h = j;
                                nnoVar.k = 1;
                                objR = this.u.r(j, true, nnoVar);
                                if (objR == vo6Var) {
                                    return vo6Var;
                                }
                            }
                        }
                    } else {
                        e6x e6xVar2 = this.T;
                        e6xVar2.getClass();
                        e6xVar2.m(null, wgy.a);
                        y9a y9aVar2 = y9a.b;
                        eio eioVar2 = this.m;
                        eioVar2.getClass();
                        y9aVar2.getClass();
                        eioVar2.c.m(null, y9aVar2);
                        qlo.Companion.getClass();
                        Q6(qlo.h);
                    }
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = nnoVar.h;
        hzg.W(objR);
        ((pyi) objR).a(new sxn(1, this, ipo.class, "updateSurfaceTypes", "updateSurfaceTypes(Lcom/alltrails/overlays/domain/model/SurfaceTypes;)V", 0, (byte) 11), new bz0((Object) this, j, (byte) 14));
        return Unit.a;
    }

    public final int G6(tfg tfgVar, ZonedDateTime zonedDateTime) {
        int i;
        Instant instant;
        List list = tfgVar.b;
        t7k t7kVar = this.i;
        t7kVar.getClass();
        xty xtyVar = (zonedDateTime == null || (instant = zonedDateTime.toInstant()) == null) ? null : new xty(aij.D(instant.toEpochMilli()));
        if (xtyVar == null) {
            olo oloVar = (olo) ((fko) this.h).d.b.getValue();
            xtyVar = oloVar != null ? new xty(oloVar.a) : null;
        }
        String strC = xtyVar != null ? t7kVar.c(xtyVar.a) : null;
        String strB = t7kVar.b();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            i = -1;
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (t7kVar.c(((yjo) it.next()).c).equals(strC)) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Iterator it2 = list.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            if (t7kVar.c(((yjo) it2.next()).c).equals(strB)) {
                i = i3;
                break;
            }
            i3++;
        }
        Integer numValueOf2 = i >= 0 ? Integer.valueOf(i) : null;
        if (numValueOf2 != null) {
            return numValueOf2.intValue();
        }
        return 0;
    }

    public final zjo H6() {
        ako akoVar = ((jpo) this.K.getValue()).a;
        zjo zjoVar = akoVar instanceof zjo ? (zjo) akoVar : null;
        return zjoVar == null ? zjo.g : zjoVar;
    }

    public final int I6() {
        ako akoVar = ((jpo) this.L.b.getValue()).a;
        Object obj = null;
        zjo zjoVar = akoVar instanceof zjo ? (zjo) akoVar : null;
        if (zjoVar == null) {
            return 0;
        }
        rvp rvpVar = zjoVar.b;
        for (Object obj2 : rvpVar.c.b) {
            if (((pvp) obj2).a.equals(rvpVar.b)) {
                obj = obj2;
                break;
            }
        }
        return rvpVar.c.indexOf((pvp) obj);
    }

    public final void J6(String str) {
        O6(ev0.DateChanged);
        R6();
        tfg tfgVar = (tfg) this.B1.get(new nvp(str));
        if (tfgVar != null) {
            T6(new agm(str, tfgVar, this));
            D6();
        }
    }

    public final void K6(jmo jmoVar) {
        Object value;
        Object value2;
        boolean zF = Intrinsics.f(jmoVar, gmo.a);
        e6x e6xVar = this.V;
        if (zF) {
            do {
                value2 = e6xVar.getValue();
                ((Number) value2).intValue();
            } while (!e6xVar.k(value2, 2));
            return;
        }
        if (Intrinsics.f(jmoVar, hmo.a)) {
            O6(ev0.ReviewsShowMoreTapped);
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, Integer.valueOf(((Number) value).intValue() + 3)));
            return;
        }
        Continuation continuation = null;
        if (jmoVar instanceof emo) {
            ln1.f0(a930.G(this), null, null, new yz0(this, jmoVar, continuation, (byte) 16), 3);
            return;
        }
        if (jmoVar instanceof imo) {
            this.p.J0(((imo) jmoVar).a, a930.G(this), new egn((Object) this, (byte) 9));
            return;
        }
        boolean z = jmoVar instanceof fmo;
        e6x e6xVar2 = this.y1;
        if (z) {
            bot botVar = new bot(((fmo) jmoVar).a);
            e6xVar2.getClass();
            e6xVar2.m(null, botVar);
            O6(ev0.RelatedReviewsTapped);
            return;
        }
        if (jmoVar instanceof dmo) {
            e6xVar2.l(null);
        } else if (Intrinsics.f(jmoVar, ylo.a)) {
            O6(ev0.ShowMoreTapped);
        } else {
            k530.a();
        }
    }

    public final void L6(int i) {
        O6(ev0.TimeScrubbed);
        R6();
        while (true) {
            e6x e6xVar = this.K;
            Object value = e6xVar.getValue();
            zjo zjoVarH6 = H6();
            zjoVarH6.getClass();
            int i2 = i;
            if (e6xVar.k(value, jpo.a((jpo) value, zjo.a(zjoVarH6, null, null, null, i2, false, 119), false, false, 6))) {
                D6();
                return;
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M6(wmo wmoVar) {
        if (wmoVar != null) {
            Object[] objArr = 0;
            if (wmoVar instanceof umo) {
                ln1.f0(a930.G(this), null, null, new sno(this, objArr == true ? 1 : 0, (byte) 0), 3);
                return;
            }
            if (wmoVar instanceof vmo) {
                vmo vmoVar = (vmo) wmoVar;
                if (vmoVar.b == f7w.Collapsed) {
                    f7w f7wVar = vmoVar.a;
                    if (f7wVar == f7w.MidExpanded || f7wVar == f7w.Expanded) {
                        R6();
                        O6(ev0.OverlayDrawerExpanded);
                        return;
                    }
                    return;
                }
                return;
            }
            if (wmoVar instanceof tmo) {
                fa00 fa00Var = (fa00) this.S.b.getValue();
                ehy ehyVar = ((tmo) wmoVar).a;
                this.r.a.b(new qen(yn0.MapOverlayTimeDrawer, vi.d(ehyVar), fa00Var != null ? Long.valueOf(fa00Var.a) : null, 1));
                return;
            }
        }
        k530.a();
    }

    public final void N6() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.K;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, jpo.a((jpo) value, xjo.a, false, false, 6)));
        ln1.f0(a930.G(this), null, null, new rno((byte) 1, this, null), 3);
    }

    public final void O6(ev0 ev0Var) {
        ln1.f0(a930.G(this), null, null, new fu((Object) this, (Object) ev0Var, (Continuation) null, (byte) 14), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P6(xmo xmoVar) {
        Object value;
        e6x e6xVar;
        Object value2;
        gp5 gp5Var;
        Object value3;
        zjo zjoVarH6;
        Object value4;
        xmoVar.getClass();
        if (xmoVar instanceof ulo) {
            J6(((ulo) xmoVar).a);
            return;
        }
        boolean z = xmoVar instanceof wlo;
        e6x e6xVar2 = this.G;
        e6x e6xVar3 = this.K;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (z) {
            R6();
            do {
                value4 = e6xVar3.getValue();
            } while (!e6xVar3.k(value4, jpo.a((jpo) value4, null, false, false, 5)));
            tfg tfgVarH = isg.H(new yho[0]);
            e6xVar2.getClass();
            e6xVar2.m(null, tfgVarH);
            O6(ev0.OverlayDeleted);
            O6(ev0.TimeDrawerClosed);
            return;
        }
        boolean z2 = xmoVar instanceof qmo;
        byte b = 3;
        bps bpsVar = this.O;
        if (z2) {
            qmo qmoVar = (qmo) xmoVar;
            if (qmoVar instanceof kmo) {
                L6(((kmo) qmoVar).a);
                return;
            }
            if (qmoVar instanceof lmo) {
                L6(((lmo) qmoVar).a);
                return;
            }
            if (qmoVar instanceof pmo) {
                AtomicReference atomicReference = this.C1;
                if (atomicReference.get() != null) {
                    R6();
                    O6(ev0.TimePaused);
                    return;
                }
                do {
                    value3 = e6xVar3.getValue();
                    zjoVarH6 = H6();
                    zjoVarH6.getClass();
                } while (!e6xVar3.k(value3, jpo.a((jpo) value3, zjo.a(zjoVarH6, null, null, null, 0, true, 95), false, false, 6)));
                atomicReference.set(ln1.f0(a930.G(this), null, null, new rno((byte) 4, this, objArr3 == true ? 1 : 0), 3));
                O6(ev0.TimePlayed);
                return;
            }
            if (qmoVar instanceof omo) {
                S6();
                return;
            }
            if (qmoVar instanceof nmo) {
                N6();
                if (this.Y.b.getValue() instanceof bz20) {
                    bpsVar.g();
                    return;
                }
                return;
            }
            if (qmoVar instanceof mmo) {
                R6();
                return;
            } else {
                k530.a();
                return;
            }
        }
        if (xmoVar instanceof jmo) {
            K6((jmo) xmoVar);
            return;
        }
        if (xmoVar instanceof xlo) {
            xlo xloVar = (xlo) xmoVar;
            if (!(xloVar instanceof xlo)) {
                k530.a();
                return;
            }
            do {
                e6xVar = this.W;
                value2 = e6xVar.getValue();
                gp5Var = xloVar.a;
            } while (!e6xVar.k(value2, gp5Var));
            if (gp5Var != null) {
                double d = gp5Var.a;
                if ((d > 0.0d ? Double.valueOf(d) : null) != null) {
                    O6(ev0.OverlayGraphScrubbed);
                    return;
                }
                return;
            }
            return;
        }
        if (xmoVar instanceof wmo) {
            M6((wmo) xmoVar);
            return;
        }
        if (xmoVar instanceof cmo) {
            bpsVar.g();
            if (((jpo) e6xVar3.getValue()).a instanceof wjo) {
                N6();
                return;
            }
            return;
        }
        if (xmoVar instanceof vlo) {
            this.C.l(null);
            return;
        }
        if (xmoVar instanceof smo) {
            ln1.f0(a930.G(this), null, null, new rhm(this, ((smo) xmoVar).a, objArr2 == true ? 1 : 0, (byte) 20), 3);
            return;
        }
        if (!(xmoVar instanceof amo)) {
            if (!(xmoVar instanceof zlo)) {
                k530.a();
                return;
            }
            qlo qloVar = ((zlo) xmoVar).a;
            if (qloVar == qlo.SurfaceTypeOverlay || qloVar == qlo.GroundConditionsOverlay) {
                do {
                    value = e6xVar3.getValue();
                } while (!e6xVar3.k(value, jpo.a((jpo) value, null, false, true, 3)));
                return;
            }
            return;
        }
        Iterable iterable = (Iterable) e6xVar2.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj instanceof uho) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new who(((uho) it.next()).a));
        }
        B6(arrayList2);
        g1s g1sVar = this.N;
        Iterable<qlo> iterable2 = (Iterable) g1sVar.b.getValue();
        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
            for (qlo qloVar2 : iterable2) {
                qlo.Companion.getClass();
                if (qlo.h.contains(qloVar2)) {
                    ln1.f0(a930.G(this), null, null, new rno(b, this, objArr == true ? 1 : 0), 3);
                    break;
                }
            }
        }
        E6((List) g1sVar.b.getValue(), false);
    }

    public final void Q6(Collection collection) {
        e6x e6xVar = this.G;
        Iterable iterable = (Iterable) e6xVar.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collection.contains(((yho) obj).a())) {
                arrayList.add(obj);
            }
        }
        tfg tfgVarC0 = isg.c0(arrayList);
        e6xVar.getClass();
        e6xVar.m(null, tfgVarC0);
    }

    public final void R6() {
        e6x e6xVar;
        Object value;
        zjo zjoVarH6;
        m7h m7hVar = (m7h) this.C1.getAndSet(null);
        if (m7hVar != null) {
            m7hVar.a(null);
        }
        do {
            e6xVar = this.K;
            value = e6xVar.getValue();
            zjoVarH6 = H6();
            zjoVarH6.getClass();
        } while (!e6xVar.k(value, jpo.a((jpo) value, zjo.a(zjoVarH6, null, null, null, 0, false, 95), false, false, 6)));
    }

    public final void S6() {
        qvp qvpVar;
        e6x e6xVar;
        Object value;
        zjo zjoVarH6;
        R6();
        int i = jno.a[H6().b.a.ordinal()];
        if (i == 1) {
            qvpVar = qvp.Hide;
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            qvpVar = qvp.Show;
        }
        do {
            e6xVar = this.K;
            value = e6xVar.getValue();
            zjoVarH6 = H6();
            zjoVarH6.getClass();
        } while (!e6xVar.k(value, jpo.a((jpo) value, zjo.a(zjoVarH6, null, rvp.a(zjoVarH6.b, qvpVar, null, 6), null, 0, false, 125), false, false, 6)));
    }

    public final void T6(Function1 function1) {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.K;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, jpo.a((jpo) value, (ako) function1.invoke(H6()), false, false, 6)));
    }
}
