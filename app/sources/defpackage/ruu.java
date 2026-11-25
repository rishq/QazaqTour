package defpackage;

import android.view.MotionEvent;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ruu implements a4e {
    public final /* synthetic */ byte b;

    public /* synthetic */ ruu(byte b) {
        this.b = b;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.b) {
            case 0:
                ((MotionEvent) obj2).getClass();
                ((sbd) obj4).getClass();
                break;
            default:
                nnx nnxVar = (nnx) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((jdu) obj).getClass();
                nnxVar.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= (iIntValue & 64) == 0 ? ((wce) rk5Var).h(nnxVar) : ((wce) rk5Var).j(nnxVar) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                    h1r h1rVar = i1r.Companion;
                    i1r i1rVarZ = chj.Z(nnxVar);
                    h1rVar.getClass();
                    h1r.a(i1rVarZ).e(k1r.Small, wceVar, 6);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }
}
