package defpackage;

import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m31 extends n7l implements gl3, zhv, ewt, ohh, suh, fr00 {
    public final gp p = new gp(this, 4);
    public final /* synthetic */ a41 q;

    public m31(a41 a41Var) {
        this.q = a41Var;
    }

    @Override // defpackage.gl3
    public final Object S(w4n w4nVar, ge geVar, yk6 yk6Var) {
        long jV = w4nVar.V(0L);
        zis zisVar = (zis) geVar.invoke();
        zis zisVarJ = zisVar != null ? zisVar.j(jV) : null;
        if (zisVarJ != null) {
            this.q.requestRectangleOnScreen(o41.b0(zisVarJ), false);
        }
        return Unit.a;
    }

    @Override // defpackage.ohh
    public final boolean X(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        int i = jdqVarS.b;
        int i2 = jdqVarS.c;
        l31 l31Var = new l31(jdqVarS, (byte) 0);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        return ookVar.D0(i, i2, aaaVar, this.p, l31Var);
    }

    @Override // defpackage.fr00
    public final Object i() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.ohh
    public final boolean i0(KeyEvent keyEvent) {
        sld sldVar;
        int[] iArr = bmd.a;
        long jG = ta20.G(keyEvent);
        byte b = 3;
        if (xgh.a(jG, xgh.b)) {
            sldVar = new sld(2);
        } else if (xgh.a(jG, xgh.c)) {
            sldVar = new sld(1);
        } else if (xgh.a(jG, xgh.r)) {
            sldVar = new sld(keyEvent.isShiftPressed() ? 2 : 1);
        } else if (xgh.a(jG, xgh.g)) {
            sldVar = new sld(4);
        } else if (xgh.a(jG, xgh.f)) {
            sldVar = new sld(3);
        } else if (xgh.a(jG, xgh.d) || xgh.a(jG, xgh.E)) {
            sldVar = new sld(5);
        } else if (xgh.a(jG, xgh.e) || xgh.a(jG, xgh.F)) {
            sldVar = new sld(6);
        } else if (xgh.a(jG, xgh.h) || xgh.a(jG, xgh.t) || xgh.a(jG, xgh.G)) {
            sldVar = new sld(7);
        } else {
            sldVar = (xgh.a(jG, xgh.a) || xgh.a(jG, xgh.w)) ? new sld(8) : null;
        }
        if (sldVar == null) {
            return false;
        }
        int i = sldVar.a;
        if (ta20.L(keyEvent) != 2) {
            return false;
        }
        a41 a41Var = this.q;
        gnd gndVarG = ((omd) a41Var.getFocusOwner()).g();
        if (gndVarG == null || !gndVarG.p || !a41Var.v(i)) {
            Boolean boolF = ((omd) a41Var.getFocusOwner()).f(i, a41Var.getEmbeddedViewFocusRect(), new gp(sldVar, b));
            if (!(boolF != null ? boolF.booleanValue() : true)) {
                if (!fos.D(i)) {
                    return false;
                }
                Integer numC = bmd.c(i);
                int iIntValue = numC != null ? numC.intValue() : 2;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View rootView = a41Var.getRootView();
                rootView.getClass();
                View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, a41Var.getView(), iIntValue);
                if (viewFindNextFocus == null || viewFindNextFocus.equals(a41Var)) {
                    return ((omd) a41Var.getFocusOwner()).i(i);
                }
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
    }
}
