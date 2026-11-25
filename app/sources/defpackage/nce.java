package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nce implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ i1r c;

    public /* synthetic */ nce(i1r i1rVar, byte b) {
        this.b = b;
        this.c = i1rVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = 6;
        i1r i1rVar = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i1r.Companion.getClass();
                    h1r.a(i1rVar).e(k1r.Large, wceVar, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i1r.Companion.getClass();
                    h1r.a(i1rVar).a(ut3.J0(phw.n(l7l.b, 28.0f), 0.0f, 0.0f, y29.C, 0.0f, 11), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                num.getClass();
                shj.a(i1rVar, rk5Var, p45.i0(1));
                break;
            case 3:
                num.getClass();
                shj.F(i1rVar, rk5Var, p45.i0(1));
                break;
            case 4:
                num.getClass();
                syi.x(i1rVar, rk5Var, p45.i0(1));
                break;
            case 5:
                int iIntValue3 = num.intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar3.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-1355262246, wceVar3, new nce(i1rVar, b2)), wceVar3, 3072, 6);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                int iIntValue4 = num.intValue();
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    i1r.Companion.getClass();
                    h1r.a(i1rVar).c(j1r.Medium, wceVar4, 6);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ nce(i1r i1rVar, int i, byte b) {
        this.b = b;
        this.c = i1rVar;
    }
}
