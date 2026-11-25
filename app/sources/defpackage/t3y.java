package defpackage;

import android.view.View;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t3y extends fog {
    public Function1 s;
    public p530 t;

    @Override // defpackage.bog, defpackage.n7l
    public final void U0() {
        View viewK = dl5.K(this);
        WeakHashMap weakHashMap = p530.x;
        p530 p530VarC = wsy.c(viewK);
        p530VarC.a(viewK);
        g430 g430Var = (g430) this.s.invoke(p530VarC);
        if (!Intrinsics.f(g430Var, this.r)) {
            this.r = g430Var;
            d1();
        }
        this.t = p530VarC;
        super.U0();
    }

    @Override // defpackage.bog, defpackage.n7l
    public final void V0() {
        View viewK = dl5.K(this);
        p530 p530Var = this.t;
        if (p530Var != null) {
            int i = p530Var.v - 1;
            p530Var.v = i;
            if (i == 0) {
                WeakHashMap weakHashMap = tj20.a;
                lj20.c(viewK, null);
                o430.a(viewK, null);
                viewK.removeOnAttachStateChangeListener(p530Var.w);
            }
        }
        super.V0();
    }
}
