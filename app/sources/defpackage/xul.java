package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xul {
    public final lgk a;
    public final fvl b = new fvl();
    public final LinkedHashSet c;
    public final LinkedHashSet d;

    public xul(lgk lgkVar) {
        this.a = lgkVar;
        new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashSet();
    }

    public static void a(xul xulVar, zul zulVar) {
        xulVar.getClass();
        zulVar.getClass();
        if (xulVar.c.add(zulVar)) {
            fvl fvlVar = xulVar.b;
            if (zulVar.g != null) {
                bwm.t("Handler '", zulVar, "' is already registered with a dispatcher");
                return;
            }
            fvlVar.e.addFirst(zulVar);
            zulVar.g = xulVar;
            fvlVar.b();
        }
    }

    public final void b(evl evlVar) {
        if (this.d.add(evlVar)) {
            this.b.a(this, evlVar, -1);
        }
    }

    public final void c(a4o a4oVar, int i) {
        if (i != 1 && i != 0) {
            wg3.l(fbu.f(i, "Unsupported priority value: "));
        } else if (this.d.add(a4oVar)) {
            this.b.a(this, a4oVar, i);
        }
    }

    public final void d(evl evlVar, vul vulVar) {
        fvl fvlVar = this.b;
        if (fvlVar.g != 0) {
            return;
        }
        zul zulVarC = fvlVar.c(-1);
        fvlVar.f = zulVarC;
        fvlVar.g = -1;
        fvlVar.h = evlVar;
        if (vulVar != null) {
            if (zulVarC != null) {
                zulVarC.d = new ivl(vulVar, -1);
                zulVarC.d(vulVar);
            }
            fvlVar.a.m(null, new ivl(vulVar, -1));
        }
    }
}
