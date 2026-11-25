package defpackage;

import com.qazaqtour.qazaqtour.util.debugdrawer.ToolboxActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g1z implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ToolboxActivity c;

    public /* synthetic */ g1z(ToolboxActivity toolboxActivity, byte b) {
        this.b = b;
        this.c = toolboxActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ToolboxActivity toolboxActivity = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = ToolboxActivity.t;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ozq ozqVar = toolboxActivity.j;
                    if (ozqVar == null) {
                        Intrinsics.l("preferenceDelegate");
                        throw null;
                    }
                    k98 k98Var = toolboxActivity.o;
                    if (k98Var == null) {
                        Intrinsics.l("datastore");
                        throw null;
                    }
                    l1z.a(ozqVar, k98Var, szr.K(2069927638, wceVar, new g1z(toolboxActivity, b2)), wceVar, 384);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = ToolboxActivity.t;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    dol dolVarP = ghj.P(new vwl[0], wceVar2);
                    g3z g3zVar = (g3z) toolboxActivity.s.getValue();
                    boolean zJ = wceVar2.j(toolboxActivity);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new i1z(toolboxActivity, (byte) 4);
                        wceVar2.R0(objO0);
                    }
                    p45.h(dolVarP, g3zVar, null, null, null, null, null, null, null, (Function1) objO0, wceVar2, 0, 2044);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }
}
