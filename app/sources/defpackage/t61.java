package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t61 implements wfq {
    public f3i a;
    public y1x b;
    public z5i c;
    public m4w d;

    @Override // defpackage.wfq
    public final void a() {
        j(null);
    }

    @Override // defpackage.wfq
    public final void b() throws Throwable {
        y1x y1xVar = this.b;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        this.b = null;
        rhl rhlVarI = i();
        if (rhlVarI != null) {
            ((m4w) rhlVarI).c();
        }
    }

    @Override // defpackage.wfq
    public final void c(vly vlyVar, vly vlyVar2) {
        z5i z5iVar = this.c;
        if (z5iVar != null) {
            boolean z = (tny.b(z5iVar.h.b, vlyVar2.b) && Intrinsics.f(z5iVar.h.c, vlyVar2.c)) ? false : true;
            z5iVar.h = vlyVar2;
            int size = z5iVar.j.size();
            for (int i = 0; i < size; i++) {
                rgs rgsVar = (rgs) ((WeakReference) z5iVar.j.get(i)).get();
                if (rgsVar != null) {
                    rgsVar.g = vlyVar2;
                }
            }
            k3i k3iVar = z5iVar.m;
            synchronized (k3iVar.c) {
                k3iVar.j = null;
                k3iVar.l = null;
                k3iVar.k = null;
                k3iVar.m = null;
                k3iVar.n = null;
                Unit unit = Unit.a;
            }
            if (Intrinsics.f(vlyVar, vlyVar2)) {
                if (z) {
                    lng lngVar = z5iVar.b;
                    int iF = tny.f(vlyVar2.b);
                    int iE = tny.e(vlyVar2.b);
                    tny tnyVar = z5iVar.h.c;
                    int iF2 = tnyVar != null ? tny.f(tnyVar.a) : -1;
                    tny tnyVar2 = z5iVar.h.c;
                    lngVar.i().updateSelection((View) lngVar.c, iF, iE, iF2, tnyVar2 != null ? tny.e(tnyVar2.a) : -1);
                    return;
                }
                return;
            }
            if (vlyVar != null && (!Intrinsics.f(vlyVar.a.c, vlyVar2.a.c) || (tny.b(vlyVar.b, vlyVar2.b) && !Intrinsics.f(vlyVar.c, vlyVar2.c)))) {
                lng lngVar2 = z5iVar.b;
                lngVar2.i().restartInput((View) lngVar2.c);
                return;
            }
            int size2 = z5iVar.j.size();
            for (int i2 = 0; i2 < size2; i2++) {
                rgs rgsVar2 = (rgs) ((WeakReference) z5iVar.j.get(i2)).get();
                if (rgsVar2 != null) {
                    vly vlyVar3 = z5iVar.h;
                    lng lngVar3 = z5iVar.b;
                    if (rgsVar2.k) {
                        rgsVar2.g = vlyVar3;
                        if (rgsVar2.i) {
                            lngVar3.i().updateExtractedText((View) lngVar3.c, rgsVar2.h, s2j.g0(vlyVar3));
                        }
                        tny tnyVar3 = vlyVar3.c;
                        long j = vlyVar3.b;
                        int iF3 = tnyVar3 != null ? tny.f(tnyVar3.a) : -1;
                        tny tnyVar4 = vlyVar3.c;
                        lngVar3.i().updateSelection((View) lngVar3.c, tny.f(j), tny.e(j), iF3, tnyVar4 != null ? tny.e(tnyVar4.a) : -1);
                    }
                }
            }
        }
    }

    @Override // defpackage.wfq
    public final void d() {
        trw trwVar;
        f3i f3iVar = this.a;
        if (f3iVar == null || (trwVar = (trw) yg8.u(f3iVar, lm5.q)) == null) {
            return;
        }
        ((ou8) trwVar).a();
    }

    @Override // defpackage.wfq
    public final void e(zis zisVar) {
        Rect rect;
        z5i z5iVar = this.c;
        if (z5iVar != null) {
            z5iVar.l = new Rect(gmk.b(zisVar.a), gmk.b(zisVar.b), gmk.b(zisVar.c), gmk.b(zisVar.d));
            if (!z5iVar.j.isEmpty() || (rect = z5iVar.l) == null) {
                return;
            }
            z5iVar.a.requestRectangleOnScreen(new Rect(rect));
        }
    }

    @Override // defpackage.wfq
    public final void f(vly vlyVar, e2o e2oVar, eny enyVar, j1 j1Var, zis zisVar, zis zisVar2) {
        z5i z5iVar = this.c;
        if (z5iVar != null) {
            k3i k3iVar = z5iVar.m;
            synchronized (k3iVar.c) {
                try {
                    k3iVar.j = vlyVar;
                    k3iVar.l = e2oVar;
                    k3iVar.k = enyVar;
                    k3iVar.m = zisVar;
                    k3iVar.n = zisVar2;
                    if (k3iVar.e || k3iVar.d) {
                        k3iVar.a();
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.wfq
    public final void g(vly vlyVar, yeg yegVar, qks qksVar, dn6 dn6Var) {
        j(new gk(vlyVar, this, yegVar, qksVar, dn6Var, (byte) 1));
    }

    @Override // defpackage.wfq
    public final void h() {
        trw trwVar;
        f3i f3iVar = this.a;
        if (f3iVar == null || (trwVar = (trw) yg8.u(f3iVar, lm5.q)) == null) {
            return;
        }
        ((ou8) trwVar).b();
    }

    public final rhl i() {
        m4w m4wVar = this.d;
        if (m4wVar != null) {
            return m4wVar;
        }
        if (!cgx.a) {
            return null;
        }
        m4w m4wVarC = cn1.c(1, 0, im3.DROP_LATEST, 2);
        this.d = m4wVarC;
        return m4wVarC;
    }

    public final void j(gk gkVar) {
        f3i f3iVar = this.a;
        if (f3iVar == null) {
            return;
        }
        this.b = f3iVar.o ? ln1.f0(f3iVar.Q0(), null, yo6.UNDISPATCHED, new c2f((Object) f3iVar, (Object) new gl(gkVar, this, f3iVar, null), (Continuation) null, (byte) 29), 1) : null;
    }

    public final void k(f3i f3iVar) {
        if (this.a != f3iVar) {
            jmg.c("Expected textInputModifierNode to be " + f3iVar + " but was " + this.a);
        }
        this.a = null;
    }
}
