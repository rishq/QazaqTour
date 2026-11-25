package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b900 extends bl20 implements s9e {
    public final spu c;
    public final qbe d;
    public final jae e;
    public final lce f;
    public final nbe g;
    public final ofy h;
    public final r700 i;
    public final io6 j;
    public final l18 k;
    public final e6x l;
    public final e6x m;
    public final g1s n;

    public b900(spu spuVar, qbe qbeVar, jae jaeVar, lce lceVar, nbe nbeVar, ofy ofyVar, xs4 xs4Var, r700 r700Var, yif yifVar, io6 io6Var, l18 l18Var) {
        ycd gv6Var;
        qbeVar.getClass();
        lceVar.getClass();
        nbeVar.getClass();
        ofyVar.getClass();
        r700Var.getClass();
        yifVar.getClass();
        io6Var.getClass();
        l18Var.getClass();
        this.c = spuVar;
        this.d = qbeVar;
        this.e = jaeVar;
        this.f = lceVar;
        this.g = nbeVar;
        this.h = ofyVar;
        this.i = r700Var;
        this.j = io6Var;
        this.k = l18Var;
        e6x e6xVarO = al6.O(null);
        this.l = e6xVarO;
        Boolean bool = Boolean.FALSE;
        e6x e6xVarO2 = al6.O(bool);
        this.m = e6xVarO2;
        g1s g1sVar = qbeVar.c;
        long jB6 = B6();
        zt9 zt9Var = spuVar.b;
        Object objH = zt9Var.h("TrailGalleryFragment.TrailLengthMeters");
        objH.getClass();
        float fFloatValue = ((Number) objH).floatValue();
        Object objH2 = zt9Var.h("TrailGalleryFragment.StartTourIndex");
        objH2.getClass();
        int iIntValue = ((Number) objH2).intValue();
        Boolean bool2 = (Boolean) zt9Var.h("TrailGalleryFragment.LowPhotosFallback");
        byte b = 0;
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = (Boolean) zt9Var.h("TrailGalleryFragment.PlayTrailTour");
        boolean zBooleanValue2 = bool3 != null ? bool3.booleanValue() : false;
        Boolean bool4 = (Boolean) zt9Var.h("TrailGalleryFragment.ShouldPaywallPremiumTabs");
        if (bool4 != null ? bool4.booleanValue() : false) {
            z8w z8wVar = (z8w) xs4Var.g;
            z8wVar.getClass();
            gv6Var = j740.v(new w8w(z8wVar.a.a(), z8wVar, (byte) 0));
        } else {
            gv6Var = new gv6(bool, (byte) 2);
        }
        Continuation continuation = null;
        g1s g1sVarU = oo3.U(ut3.e0(e6xVarO, g1sVar, p45.G(new nfd(new cgu(new q1(xs4Var, jB6, continuation, (byte) 18)), gv6Var, new a800(xs4Var, jB6, fFloatValue, iIntValue, zBooleanValue, zBooleanValue2, null)), (io6) xs4Var.e), ((zif) yifVar).a(hfe.b), e6xVarO2, new a900(null, (byte) 0)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), null);
        this.n = g1sVarU;
        uq50.O(new ced(j740.v(new nrv(new vpn(new vpn(new jnu(g1sVarU, (byte) 12), (byte) 19), (byte) 20), ConcurrentHashMap.newKeySet(), (byte) 16)), new h7x((Object) this, continuation, (byte) 23), (byte) 2), a930.G(this));
        ln1.f0(a930.G(this), null, null, new n800(this, continuation, b), 3);
    }

    public final long B6() {
        spu spuVar = this.c;
        spuVar.getClass();
        Object objH = spuVar.b.h("TrailGalleryFragment.TrailRemoteId");
        objH.getClass();
        return ((Number) objH).longValue();
    }

    @Override // defpackage.s9e
    public final ycd I2(zae zaeVar) {
        return nw4.r(this.e.a(new d8e(B6()), zaeVar), a930.G(this));
    }

    @Override // defpackage.s9e
    public final void P0(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        e6x e6xVar = this.m;
        e6xVar.getClass();
        e6xVar.m(null, boolValueOf);
    }

    @Override // defpackage.s9e
    public final void T0(boolean z) {
        this.d.c(z);
    }

    @Override // defpackage.s9e
    public final void X(int i) {
        Integer numValueOf = Integer.valueOf(i);
        e6x e6xVar = this.l;
        e6xVar.getClass();
        e6xVar.m(null, numValueOf);
    }

    @Override // defpackage.s9e
    public final void Y(s7e s7eVar) {
        aj0 aj0Var;
        d8e d8eVar = new d8e(B6());
        lr7 lr7Var = this.i.a;
        if (s7eVar instanceof m7e) {
            m7e m7eVar = (m7e) s7eVar;
            lr7Var.f(m7eVar.a, d8eVar, m7eVar.b);
        }
        if (s7eVar instanceof n7e) {
            n7e n7eVar = (n7e) s7eVar;
            lr7Var.g(n7eVar.a, d8eVar, n7eVar.b);
            return;
        }
        if (s7eVar instanceof o7e) {
            lr7Var.h(((o7e) s7eVar).a, d8eVar);
            return;
        }
        if (s7eVar instanceof i7e) {
            String str = ((i7e) s7eVar).a;
            wi0.Companion.getClass();
            lr7Var.a(vi0.a(str), d8eVar);
            return;
        }
        if (s7eVar instanceof j7e) {
            j7e j7eVar = (j7e) s7eVar;
            aj0 analyticsValue = j7eVar.b.getAnalyticsValue();
            String str2 = j7eVar.a;
            wi0.Companion.getClass();
            lr7Var.b(analyticsValue, vi0.a(str2), d8eVar);
            return;
        }
        if (s7eVar instanceof k7e) {
            lr7Var.c(d8eVar);
            return;
        }
        if (s7eVar instanceof l7e) {
            l7e l7eVar = (l7e) s7eVar;
            aj0 analyticsValue2 = l7eVar.b.getAnalyticsValue();
            String str3 = l7eVar.a;
            wi0.Companion.getClass();
            lr7Var.e(analyticsValue2, vi0.a(str3), d8eVar);
            return;
        }
        if (s7eVar instanceof p7e) {
            p7e p7eVar = (p7e) s7eVar;
            i8e i8eVar = p7eVar.b;
            String str4 = p7eVar.a;
            wi0.Companion.getClass();
            lr7Var.i(vi0.a(str4), i8eVar.getToggle().getAnalyticsValue(), i8eVar.getAnalyticsValue(), d8eVar);
            return;
        }
        if (!(s7eVar instanceof h7e)) {
            if ((s7eVar instanceof r7e) || (s7eVar instanceof q7e)) {
                return;
            }
            k530.a();
            return;
        }
        h7e h7eVar = (h7e) s7eVar;
        int i = h7eVar.a;
        String str5 = h7eVar.b;
        wi0.Companion.getClass();
        wi0 wi0VarA = vi0.a(str5);
        v7e v7eVar = h7eVar.c;
        byte b = lr7Var.a;
        wi0VarA.getClass();
        v7eVar.getClass();
        switch (b) {
            case 0:
            case 1:
                break;
            default:
                long j = i;
                int i2 = t7e.a[v7eVar.ordinal()];
                if (i2 == 1) {
                    aj0Var = aj0.Fullscreen;
                } else if (i2 != 2) {
                    k530.a();
                } else {
                    aj0Var = aj0.List;
                }
                lr7Var.b.b(new gpz(j, wi0VarA, aj0Var, null, kw0.PhotosGallery, Long.valueOf(d8eVar.l).longValue(), 72));
                break;
        }
    }

    @Override // defpackage.s9e
    public final void Y5(kce kceVar) {
        this.f.a(kceVar, a930.G(this));
    }

    @Override // defpackage.s9e
    public final c6x b() {
        return this.n;
    }

    @Override // defpackage.s9e
    public final void g4(mbe mbeVar) {
        mr4 mr4VarG = a930.G(this);
        nbe nbeVar = this.g;
        nbeVar.getClass();
        ln1.f0(mr4VarG, null, null, new lfc((Object) nbeVar, (Continuation) null, (Object) mbeVar, (byte) 21), 3);
    }

    @Override // defpackage.s9e
    public final String g5() {
        spu spuVar = this.c;
        spuVar.getClass();
        return (String) spuVar.b.h("TrailGalleryFragment.StartingImageUrl");
    }

    @Override // defpackage.s9e
    public final void m5(boolean z) {
        this.d.b(z);
    }

    @Override // defpackage.s9e
    public final l18 r1() {
        return this.k;
    }

    @Override // defpackage.s9e
    public final void z1() {
        this.d.d();
    }
}
