package defpackage;

import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.mapbox.maps.CoordinateBounds;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gxj extends bl20 {
    public static final /* synthetic */ dgh[] M1 = {new lkr(gxj.class, "isMapDebuggingEnabled", "isMapDebuggingEnabled()Z", 0), new khl(gxj.class, "userPrefersTiltAndPerspective", "getUserPrefersTiltAndPerspective()Z", 0)};
    public m9k A;
    public final e1s A1;
    public i43 B;
    public final m4w B1;
    public final CopyOnWriteArrayList C;
    public final e1s C1;
    public Boolean D;
    public final ycd D1;
    public final e6x E;
    public final g1s E1;
    public final g1s F;
    public final g1s F1;
    public final m4w G;
    public final g1s G1;
    public Function0 H;
    public final e6x H1;
    public final e6x I;
    public final e6x I1;
    public final g1s J;
    public final g1s J1;
    public final ycd K;
    public boolean K1;
    public final m4w L;
    public final e6x L1;
    public final e1s M;
    public final g1s N;
    public final e6x O;
    public final rvj P;
    public final rvj Q;
    public final rvj R;
    public final e6x S;
    public final g1s T;
    public final e6x U;
    public final g1s V;
    public final e6x W;
    public final g1s X;
    public final e6x Y;
    public final g1s Z;
    public final n030 c;
    public final hz0 d;
    public final daj e;
    public final anc f;
    public final i60 g;
    public final opv h;
    public final g7 i;
    public final g1s i1;
    public final jhk j;
    public final c66 k;
    public final un8 l;
    public final io6 m;
    public final ofy n;
    public final l24 o;
    public final qdf p;
    public final g830 q;
    public final anc r;
    public final l6k s;
    public final itj t;
    public final s0o u;
    public final skd v;
    public final n030 w;
    public final v0s x;
    public final v0s y;
    public final g1s y1;
    public final boolean z;
    public final m4w z1;

    public gxj(n030 n030Var, hz0 hz0Var, daj dajVar, anc ancVar, i60 i60Var, opv opvVar, g7 g7Var, jhk jhkVar, c66 c66Var, un8 un8Var, io6 io6Var, ofy ofyVar, l24 l24Var, un8 un8Var2, qdf qdfVar, g830 g830Var, anc ancVar2, l6k l6kVar, itj itjVar, ozq ozqVar, s0o s0oVar, skd skdVar, n030 n030Var2, ez6 ez6Var) {
        hz0Var.getClass();
        dajVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        l24Var.getClass();
        g830Var.getClass();
        l6kVar.getClass();
        itjVar.getClass();
        ozqVar.getClass();
        s0oVar.getClass();
        this.c = n030Var;
        this.d = hz0Var;
        this.e = dajVar;
        this.f = ancVar;
        this.g = i60Var;
        this.h = opvVar;
        this.i = g7Var;
        this.j = jhkVar;
        this.k = c66Var;
        this.l = un8Var;
        this.m = io6Var;
        this.n = ofyVar;
        this.o = l24Var;
        this.p = qdfVar;
        this.q = g830Var;
        this.r = ancVar2;
        this.s = l6kVar;
        this.t = itjVar;
        this.u = s0oVar;
        this.v = skdVar;
        this.w = n030Var2;
        uvj uvjVar = uvj.IsMapboxDebugModeEnabled;
        Boolean bool = Boolean.FALSE;
        kzq kzqVar = kzq.Apply;
        this.x = ozqVar.c(uvjVar, bool, kzqVar);
        this.y = ozqVar.c(uvj.NavigatorTiltAndPerspectiveEnabled, Boolean.TRUE, kzqVar);
        this.z = true;
        this.C = new CopyOnWriteArrayList();
        e6x e6xVarO = al6.O(bool);
        this.E = e6xVarO;
        this.F = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.G = m4wVarC;
        this.H = new v5j((byte) 17);
        i43.Companion.getClass();
        e6x e6xVarO2 = al6.O(new hxj(false, g43.b(), n4k.NOT_STARTED, null, null, null, true, false, true, null));
        this.I = e6xVarO2;
        g1s g1sVarS = oo3.s(e6xVarO2);
        this.J = g1sVarS;
        this.K = j740.v(new yyf(g1sVarS, (byte) 1));
        m4w m4wVarC2 = cn1.c(0, 0, null, 7);
        this.L = m4wVarC2;
        this.M = oo3.r(m4wVarC2);
        this.N = oo3.U(new h96(l6kVar.b, (byte) 1), a930.G(this), i5w.b, -1L);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.O = al6.O(aaaVar);
        this.P = new rvj(this);
        this.Q = new rvj(this);
        this.R = new rvj(this);
        e6x e6xVarO3 = al6.O(isg.I(new o9d[0]));
        this.S = e6xVarO3;
        this.T = oo3.s(e6xVarO3);
        e6x e6xVarO4 = al6.O(null);
        this.U = e6xVarO4;
        this.V = oo3.s(e6xVarO4);
        e6x e6xVarO5 = al6.O(0);
        this.W = e6xVarO5;
        this.X = oo3.s(e6xVarO5);
        e6x e6xVarO6 = al6.O(0);
        this.Y = e6xVarO6;
        this.Z = oo3.s(e6xVarO6);
        ycd ycdVarV = j740.v(g830Var.f(ufe.b));
        mr4 mr4VarG = a930.G(this);
        c56 c56Var = i5w.a;
        this.i1 = oo3.U(ycdVarV, mr4VarG, c56Var, bool);
        this.y1 = oo3.U(ez6Var.a(), a930.G(this), c56Var, bool);
        m4w m4wVarC3 = cn1.c(0, 0, null, 7);
        this.z1 = m4wVarC3;
        this.A1 = oo3.r(m4wVarC3);
        oo3.T(new gv6(m4wVarC3, (byte) 5), a930.G(this), c56Var);
        m4w m4wVarC4 = cn1.c(0, 0, null, 7);
        this.B1 = m4wVarC4;
        this.C1 = oo3.r(m4wVarC4);
        this.D1 = j740.v(new rwj(g1sVarS, (byte) 0));
        rwj rwjVar = new rwj(g1sVarS, (byte) 1);
        mr4 mr4VarG2 = a930.G(this);
        c6x c6xVar = g1sVarS.b;
        this.E1 = oo3.U(rwjVar, mr4VarG2, c56Var, ((hxj) c6xVar.getValue()).f);
        this.F1 = oo3.U(new rwj(g1sVarS, (byte) 2), a930.G(this), c56Var, ((hxj) c6xVar.getValue()).b);
        jtj jtjVar = (jtj) itjVar;
        this.G1 = oo3.U(eo1.m(ued.c(j740.v(new nfd(j740.v(new ku5(e6xVarO2, (byte) 27)), new ced(j740.v(new efb(cn1.i(cn1.j(ued.c(jtjVar.b.a(), new k1g((Continuation) null, (Object) jtjVar, (byte) 5)), h.b)), (byte) 5)), new cb9((byte) 11)), new fd())), new kwj(null, this, (byte) 0)), "MapDisplayFragmentViewModel", "Error retrieving style"), a930.G(this), i5w.a(2), null);
        e6x e6xVarO7 = al6.O(bool);
        this.H1 = e6xVarO7;
        e6x e6xVarO8 = al6.O(jaa.b);
        this.I1 = e6xVarO8;
        g1s g1sVarU = oo3.U(new nfd(e6xVarO7, e6xVarO8, new y32()), a930.G(this), c56Var, bool);
        g1s g1sVar = (g1s) g7Var.f;
        mr4 mr4VarG3 = a930.G(this);
        t4x t4xVarA = i5w.a(2);
        nfd nfdVar = new nfd(g1sVar, g1sVarU, new hwj());
        Object value = g1sVar.b.getValue();
        Boolean bool2 = (Boolean) g1sVarU.b.getValue();
        bool2.getClass();
        g1s g1sVarU2 = oo3.U(nfdVar, mr4VarG3, t4xVarA, new Pair((jrj) value, bool2));
        mr4 mr4VarG4 = a930.G(this);
        huj hujVar = new huj(false, false, false, false, false, false, false, 0.0f, true, false, false);
        this.J1 = oo3.U(new t23(g1sVarU2, this, (byte) 9), mr4VarG4, i5w.a(2), hujVar);
        byte b = 0;
        Continuation continuation = null;
        uq50.O(new ced(g1sVar, new svj(this, continuation, b), (byte) 2), a930.G(this));
        byte b2 = 1;
        uq50.O(new ced(j740.v(new s4j(g1sVar, this, b2)), new tvj(this, continuation, b), (byte) 2), a930.G(this));
        uq50.O(new ced(o41.t(m4wVarC, 10000L), new svj(this, continuation, b2), (byte) 2), a930.G(this));
        uq50.O(new ced(j740.v(skdVar.a()), new tvj(this, continuation, b2), (byte) 2), a930.G(this));
        uq50.O(new ced(new p2d(j740.v(s0oVar.b(3000L)), (byte) 28), new xvj(this, null, (byte) 2), (byte) 2), a930.G(this));
        this.L1 = al6.O(cdk.a);
    }

    public static void H6(gxj gxjVar, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        gxjVar.getClass();
        y.a("MapDisplayFragmentViewModel", "initiateShowMapContent");
        ln1.f0(a930.G(gxjVar), null, null, new tad(z2, gxjVar, z, (Continuation) null), 3);
    }

    public static lcw Q6(long j, long j2, long j3) {
        double dPow = Math.pow(2.0d, j3);
        return new lcw(Math.toDegrees(Math.atan(Math.sinh((1.0d - ((2.0d * j2) / dPow)) * 3.141592653589793d))), ((j / dPow) * 360.0d) - 180.0d);
    }

    public final void B6(List list, b40 b40Var) {
        list.getClass();
        ln1.f0(a930.G(this), null, null, new p23(list, this, b40Var, null, (byte) 5), 3);
    }

    public final void C6(o9d o9dVar) {
        Object value;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        e6x e6xVar = this.S;
        linkedHashSet.addAll((Collection) e6xVar.getValue());
        linkedHashSet.removeIf(new qe(new gzh(o9dVar, (byte) 28), (byte) 2));
        linkedHashSet.add(o9dVar);
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, isg.d0(linkedHashSet)));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0059 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:21:0x005c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0057 -> B:20:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0074
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object D6(defpackage.yk6 r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            boolean r2 = r1 instanceof defpackage.wvj
            if (r2 == 0) goto L17
            r2 = r1
            wvj r2 = (defpackage.wvj) r2
            int r3 = r2.m
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.m = r3
            goto L1c
        L17:
            wvj r2 = new wvj
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.k
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            int r4 = r2.m
            r5 = 1
            if (r4 == 0) goto L38
            if (r4 != r5) goto L31
            hxj r4 = r2.j
            java.lang.Object r6 = r2.i
            e6x r7 = r2.h
            defpackage.hzg.W(r1)
            goto L5a
        L31:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L38:
            defpackage.hzg.W(r1)
            e6x r1 = r0.I
            r7 = r1
        L3e:
            java.lang.Object r6 = r7.getValue()
            r4 = r6
            hxj r4 = (defpackage.hxj) r4
            i43 r1 = r0.B
            if (r1 != 0) goto L5c
            r2.h = r7
            r2.i = r6
            r2.j = r4
            r2.m = r5
            opv r1 = r0.h
            java.lang.Enum r1 = r1.h(r2)
            if (r1 != r3) goto L5a
            return r3
        L5a:
            i43 r1 = (defpackage.i43) r1
        L5c:
            r10 = r1
            r8 = r4
            r17 = 0
            r18 = 2045(0x7fd, float:2.866E-42)
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            hxj r1 = defpackage.hxj.a(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r1 = r7.k(r6, r1)
            if (r1 == 0) goto L3e
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxj.D6(yk6):java.lang.Object");
    }

    public final void E6() {
        Boolean bool = this.D;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.C) {
                if (obj instanceof cf20) {
                    arrayList.add(obj);
                }
            }
            cf20 cf20Var = (cf20) CollectionsKt.firstOrNull(arrayList);
            if (cf20Var == null) {
                return;
            }
            ln1.f0(a930.G(this), null, null, new q93((Object) this, zBooleanValue, (Object) cf20Var, (Continuation) null, (byte) 9), 3);
        }
    }

    public final void F6(boolean z) {
        dvp dvpVar = new dvp("user_cancelled", Boolean.valueOf(z));
        for (eaz eazVar : this.o.e) {
            ofy ofyVar = this.n;
            ofyVar.m(dvpVar, eazVar);
            ofyVar.c(eazVar);
        }
    }

    public final CoordinateBounds G6() {
        Object next;
        ArrayList arrayList = new ArrayList();
        Iterator it = this.C.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            wtj wtjVar = (wtj) it.next();
            vpj vpjVar = wtjVar instanceof vpj ? (vpj) wtjVar : null;
            next = vpjVar != null ? vpjVar.e() : null;
            if (next != null) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            while (it2.hasNext()) {
                next = ((CoordinateBounds) next).extend((CoordinateBounds) it2.next());
                next.getClass();
            }
        }
        return (CoordinateBounds) next;
    }

    public final void I6(List list, List list2, MapPageContext mapPageContext) {
        list.getClass();
        list2.getClass();
        mapPageContext.getClass();
        int i = vvj.b[mapPageContext.ordinal()];
        tmf tmfVar = i != 1 ? i != 2 ? null : tmf.ExploreHeatmapUserDwellDuration : tmf.NavigatorHeatmapUserDwellDuration;
        if (tmfVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list2.contains((qlo) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            if (!list.contains((qlo) obj2)) {
                arrayList2.add(obj2);
            }
        }
        qlo qloVar = qlo.HeatmapOverlay;
        boolean zContains = arrayList2.contains(qloVar);
        ofy ofyVar = this.n;
        if (zContains) {
            ofyVar.f(tmfVar);
        } else if (arrayList.contains(qloVar)) {
            ofyVar.c(tmfVar);
        }
    }

    public final void J6(erj erjVar) {
        ln1.f0(a930.G(this), null, null, new oa0((Object) this, (Object) erjVar, (Continuation) null, (byte) 22), 3);
    }

    public final void K6(arj arjVar) {
        jrj jrjVar = (jrj) ((g1s) this.i.f).b.getValue();
        this.k.getClass();
        jrjVar.getClass();
        J6(arjVar);
    }

    public final void L6(MapPageContext mapPageContext) {
        kl0 kl0Var;
        mapPageContext.getClass();
        b40 b40Var = (b40) ((jtj) this.t).a.K();
        Continuation continuation = null;
        Long lL0 = b40Var != null ? x2j.l0(b40Var.getTrailId()) : null;
        qdf qdfVar = this.p;
        qdfVar.getClass();
        switch (cz0.b[mapPageContext.ordinal()]) {
            case 1:
                kl0Var = kl0.Activity;
                break;
            case 2:
                kl0Var = kl0.AddCustomMap;
                break;
            case 3:
                kl0Var = kl0.CustomRoute;
                break;
            case 4:
                kl0Var = kl0.Explore;
                break;
            case 5:
                kl0Var = kl0.Navigator;
                break;
            case 6:
                kl0Var = kl0.SavedMap;
                break;
            case 7:
                kl0Var = kl0.Trail;
                break;
            case 8:
                kl0Var = kl0.UserLists;
                break;
            case 9:
                kl0Var = kl0.Unknown;
                break;
            default:
                k530.a();
                return;
        }
        qdfVar.a.b(new wry(kl0Var, lL0));
        ln1.f0(a930.G(this), null, null, new xvj(this, continuation, (byte) 7), 3);
    }

    public final void M6(wtj wtjVar) {
        wtjVar.getClass();
        ln1.f0(a930.G(this), null, null, new lki((Object) wtjVar, (Object) this, (Continuation) null, (byte) 28), 3);
    }

    public final void N6(i43 i43Var) {
        y.a("MapDisplayFragmentViewModel", "setBaseLayerStyle (without map): " + i43Var);
        while (true) {
            e6x e6xVar = this.I;
            Object value = e6xVar.getValue();
            i43 i43Var2 = i43Var;
            if (e6xVar.k(value, hxj.a((hxj) value, false, i43Var2, null, null, null, null, false, false, null, 2045))) {
                return;
            } else {
                i43Var = i43Var2;
            }
        }
    }

    public final void O6(List list) {
        list.getClass();
        ln1.f0(a930.G(this), null, null, new ewj(this, list, null, (byte) 0), 3);
    }

    public final boolean P6(jrj jrjVar) {
        Double d = jrjVar.h;
        if ((d != null ? d.doubleValue() : 0.0d) == 0.0d) {
            return false;
        }
        return this.r.p(((hxj) this.I.getValue()).b, jrjVar.p) && ((Boolean) this.i1.b.getValue()).booleanValue();
    }
}
