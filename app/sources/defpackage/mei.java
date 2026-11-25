package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mei implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ oei c;

    public /* synthetic */ mei(oei oeiVar, byte b) {
        this.b = b;
        this.c = oeiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        oei oeiVar = this.c;
        byte b2 = 2;
        byte b3 = 1;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rwm.a(oeiVar.i.m, szr.K(-1264599853, wceVar, new mei(oeiVar, b3)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-2015472375, wceVar2, new mei(oeiVar, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    pm9 pm9Var = oeiVar.i.k;
                    Function0 function0 = oeiVar.h;
                    a8g a8gVar = a8g.SMALL;
                    mx8 mx8Var = zfx.a;
                    yg8.f(pm9Var, ry8.d, a8gVar, function0, null, false, wceVar3, 384, 48);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
