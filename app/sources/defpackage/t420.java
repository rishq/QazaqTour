package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t420 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u420 c;

    public /* synthetic */ t420(u420 u420Var, byte b) {
        this.b = b;
        this.c = u420Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        u420 u420Var = this.c;
        byte b2 = 2;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-271173980, wceVar, new t420(u420Var, b2)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1456047629, wceVar2, new t420(u420Var, (byte) 3)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Float f = u420Var.e.e;
                    if (f == null) {
                        wceVar3.F0(289499940);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(289499941);
                        float fFloatValue = f.floatValue();
                        a0t a0tVar = a0t.o;
                        zfx.b.getClass();
                        a0tVar.L(fFloatValue, ut3.J0(l7l.b, 0.0f, 0.0f, y29.C, 0.0f, 11), wceVar3, 0, 4);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    syi.h(u420Var.e.k, null, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
