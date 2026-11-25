package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sd20 extends b2p {
    public final uhl f;
    public final uhl g;
    public final nd20 h;
    public final uhl i;
    public float j;
    public wz4 k;

    public sd20(x7f x7fVar) {
        bhw bhwVar = new bhw(0L);
        vlf vlfVar = vlf.t;
        this.f = b.d(bhwVar, vlfVar);
        this.g = b.d(Boolean.FALSE, vlfVar);
        nd20 nd20Var = new nd20(x7fVar);
        nd20Var.e = new v91(this, (byte) 18);
        this.h = nd20Var;
        this.i = b.d(Unit.a, jy9.B);
        this.j = 1.0f;
    }

    @Override // defpackage.b2p
    public final void a(float f) {
        this.j = f;
    }

    @Override // defpackage.b2p
    public final void b(wz4 wz4Var) {
        this.k = wz4Var;
    }

    @Override // defpackage.b2p
    public final long g() {
        return ((bhw) ((nqw) this.f).getValue()).a;
    }

    @Override // defpackage.b2p
    public final void h(yr9 yr9Var) {
        wz4 wz4Var = this.k;
        nd20 nd20Var = this.h;
        if (wz4Var == null) {
            wz4Var = (wz4) ((nqw) nd20Var.f).getValue();
        }
        if (((Boolean) ((nqw) this.g).getValue()).booleanValue() && yr9Var.getLayoutDirection() == huh.Rtl) {
            long jH0 = yr9Var.H0();
            rt60 rt60VarB0 = yr9Var.B0();
            long jO = rt60VarB0.o();
            rt60VarB0.k().q();
            try {
                ((s0f) rt60VarB0.b).A(-1.0f, 1.0f, jH0);
                nd20Var.e(yr9Var, this.j, wz4Var);
                u.D(rt60VarB0, jO);
            } catch (Throwable th) {
                u.D(rt60VarB0, jO);
                throw th;
            }
        } else {
            nd20Var.e(yr9Var, this.j, wz4Var);
        }
        ((nqw) this.i).getValue();
        Unit unit = Unit.a;
    }
}
