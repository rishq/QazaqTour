package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f4p implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ParkActivity c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ f4p(ParkActivity parkActivity, uhl uhlVar, byte b) {
        this.b = b;
        this.c = parkActivity;
        this.d = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        uhl uhlVar = this.d;
        ParkActivity parkActivity = this.c;
        byte b2 = 0;
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                int i = ParkActivity.L;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    parkActivity.v = ghj.P(new vwl[0], wceVar);
                    aqu aquVar = parkActivity.q;
                    if (aquVar == null) {
                        Intrinsics.l("savedStateViewModelFactory");
                        throw null;
                    }
                    el20 el20Var = parkActivity.r;
                    if (el20Var == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    ohp ohpVar = (ohp) uhlVar.getValue();
                    b bVarH = parkActivity.H();
                    dol dolVar = parkActivity.v;
                    if (dolVar == null) {
                        Intrinsics.l("navController");
                        throw null;
                    }
                    pgj.c(ohpVar, bVarH, aquVar, el20Var, dolVar, wceVar, 64);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                int i2 = ParkActivity.L;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(544974197, wceVar2, new f4p(parkActivity, uhlVar, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
