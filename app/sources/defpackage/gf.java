package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ of c;
    public final /* synthetic */ ef d;
    public final /* synthetic */ ah e;
    public final /* synthetic */ ef f;
    public final /* synthetic */ ef g;
    public final /* synthetic */ ef h;
    public final /* synthetic */ ef i;
    public final /* synthetic */ w5x j;
    public final /* synthetic */ w5x k;

    public /* synthetic */ gf(of ofVar, ef efVar, ah ahVar, ef efVar2, ef efVar3, ef efVar4, ef efVar5, w5x w5xVar, w5x w5xVar2, byte b) {
        this.b = b;
        this.c = ofVar;
        this.d = efVar;
        this.e = ahVar;
        this.f = efVar2;
        this.g = efVar3;
        this.h = efVar4;
        this.i = efVar5;
        this.j = w5xVar;
        this.k = w5xVar2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(178293189, wceVar, new gf(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (byte) 1)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    bx9 bx9Var = o7j.a;
                    of ofVar = this.c;
                    isg.b(bx9Var.a(ofVar.p), szr.K(1845701893, wceVar2, new gf(ofVar, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, (byte) 2)), wceVar2, 48);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    pm9 pm9Var = (pm9) this.j.getValue();
                    boolean zBooleanValue = ((Boolean) this.k.getValue()).booleanValue();
                    of ofVar2 = this.c;
                    pks pksVar = ofVar2.n;
                    boolean zJ = wceVar3.j(pksVar);
                    Object objO0 = wceVar3.o0();
                    if (zJ || objO0 == qk5.a) {
                        z0 z0Var = new z0(1, pksVar, pks.class, "invoke", "invoke(I)V", 0, (byte) 2);
                        wceVar3.R0(z0Var);
                        objO0 = z0Var;
                    }
                    zvz.a(this.e, pm9Var, zBooleanValue, ofVar2.o, (Function1) ((dfh) objO0), this.f, this.g, this.h, this.i, b.c(l7l.b, false, null, null, this.d, 15), wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
