package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hhz implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ihz c;
    public final /* synthetic */ liz d;
    public final /* synthetic */ jhz e;

    public /* synthetic */ hhz(ihz ihzVar, liz lizVar, jhz jhzVar, byte b) {
        this.b = b;
        this.c = ihzVar;
        this.d = lizVar;
        this.e = jhzVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        jhz jhzVar = this.e;
        liz lizVar = this.d;
        ihz ihzVar = this.c;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    rwm.a(ihzVar.f.h, szr.K(-1559170976, wceVar, new hhz(ihzVar, lizVar, jhzVar, b3)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-645883114, wceVar2, new hhz(ihzVar, lizVar, jhzVar, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    lizVar.getClass();
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(l7l.b, y29.E);
                    pm9 pm9Var = (pm9) ut3.d0(ihzVar.k, wceVar3, 0).getValue();
                    boolean zBooleanValue = ((Boolean) ut3.d0(ihzVar.l, wceVar3, 0).getValue()).booleanValue();
                    ygz ygzVar = ihzVar.g;
                    z930 z930Var = ihzVar.h;
                    n0g n0gVar = ihzVar.i;
                    boolean zJ = wceVar3.j(ihzVar);
                    Object objO0 = wceVar3.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new h0x(ihzVar, (byte) 15);
                        wceVar3.R0(objO0);
                    }
                    ghz.a(this.e, pm9Var, zBooleanValue, ygzVar, z930Var, n0gVar, (Function0) objO0, o7lVarF0, wceVar3, 8);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
