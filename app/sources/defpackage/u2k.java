package defpackage;

import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u2k implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapLayerMenuSheetFragment c;

    public /* synthetic */ u2k(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, byte b) {
        this.b = b;
        this.c = mapLayerMenuSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w23 w23VarC;
        byte b = this.b;
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = this.c;
        switch (b) {
            case 0:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                g4k g4kVarX = mapLayerMenuSheetFragment.X();
                qlo qloVar = g4kVarX.H;
                bba bbaVar = g4kVarX.I;
                g4kVarX.H = null;
                g4kVarX.I = null;
                if (qn10Var instanceof pn10) {
                    if (qloVar != null && (w23VarC = g4kVarX.U4().c(qloVar)) != null) {
                        g4kVarX.C6(w23VarC, true);
                    }
                    if (bbaVar != null) {
                        g4kVarX.N6(bbaVar);
                    }
                }
                return Unit.a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aa9 aa9Var = mapLayerMenuSheetFragment.n;
                if (aa9Var != null) {
                    aa9.a(aa9Var, zBooleanValue);
                    return Unit.a;
                }
                Intrinsics.l("logOfflineNotificationShownUseCase");
                throw null;
        }
    }
}
