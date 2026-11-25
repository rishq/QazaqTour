package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z3o implements OnBackAnimationCallback {
    public final /* synthetic */ a4o a;

    public z3o(a4o a4oVar) {
        this.a = a4oVar;
    }

    public final void onBackCancelled() {
        a4o a4oVar = this.a;
        xul xulVar = a4oVar.a;
        if (xulVar == null) {
            k530.f("This input is not added to any dispatcher.");
            return;
        }
        if (!a4oVar.b) {
            xulVar.d(a4oVar, null);
        }
        fvl fvlVar = xulVar.b;
        if (a4oVar.equals(fvlVar.h) && -1 == fvlVar.g) {
            zul zulVarC = fvlVar.f;
            if (zulVarC == null) {
                zulVarC = fvlVar.c(-1);
            }
            fvlVar.f = null;
            fvlVar.g = 0;
            fvlVar.h = null;
            hvl hvlVar = hvl.a;
            if (zulVarC != null) {
                zulVarC.d = hvlVar;
                zulVarC.a();
            }
            fvlVar.a.m(null, hvlVar);
        }
        a4oVar.b = false;
    }

    public final void onBackInvoked() {
        this.a.b();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        vul vulVarA = y7.a(backEvent);
        a4o a4oVar = this.a;
        xul xulVar = a4oVar.a;
        if (xulVar == null) {
            k530.f("This input is not added to any dispatcher.");
            return;
        }
        if (a4oVar.b) {
            fvl fvlVar = xulVar.b;
            if (a4oVar.equals(fvlVar.h) && -1 == fvlVar.g) {
                zul zulVarC = fvlVar.f;
                if (zulVarC == null) {
                    zulVarC = fvlVar.c(-1);
                }
                if (zulVarC != null) {
                    zulVarC.d = new ivl(vulVarA, -1);
                    zulVarC.c(vulVarA);
                }
                fvlVar.a.m(null, new ivl(vulVarA, -1));
            }
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        vul vulVarA = y7.a(backEvent);
        a4o a4oVar = this.a;
        xul xulVar = a4oVar.a;
        if (xulVar == null) {
            k530.f("This input is not added to any dispatcher.");
        } else {
            if (a4oVar.b) {
                return;
            }
            xulVar.d(a4oVar, vulVarA);
            a4oVar.b = true;
        }
    }
}
