package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qog implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ InspirationalContentActivity c;

    public /* synthetic */ qog(InspirationalContentActivity inspirationalContentActivity, byte b) {
        this.b = b;
        this.c = inspirationalContentActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        InspirationalContentActivity inspirationalContentActivity = this.c;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = InspirationalContentActivity.f;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1753949362, wceVar, new qog(inspirationalContentActivity, b3)), wceVar, 3072, 6);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = InspirationalContentActivity.f;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    vlf.c.s(false, szr.K(654113757, wceVar2, new qog(inspirationalContentActivity, b2)), wceVar2, 48, 1);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                v2y v2yVar = inspirationalContentActivity.e;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i3 = InspirationalContentActivity.f;
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    g1s g1sVar = ((uqg) v2yVar.getValue()).n;
                    uqg uqgVar = (uqg) v2yVar.getValue();
                    boolean zJ = wceVar3.j(uqgVar);
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ || objO0 == pk5Var) {
                        sog sogVar = new sog(0, uqgVar, uqg.class, "onRetryClick", "onRetryClick()V", 0, (byte) 0);
                        wceVar3.R0(sogVar);
                        objO0 = sogVar;
                    }
                    Function0 function0 = (Function0) ((dfh) objO0);
                    boolean zJ2 = wceVar3.j(inspirationalContentActivity);
                    Object objO1 = wceVar3.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new rog(inspirationalContentActivity, (byte) 0);
                        wceVar3.R0(objO1);
                    }
                    e250.x(g1sVar, function0, (Function0) objO1, (uqg) v2yVar.getValue(), null, wceVar3, 4096);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
