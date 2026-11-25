package defpackage;

import com.qazaqtour.qazaqtour.ui.map.layermenu.MapLayerMenuSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t2k implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapLayerMenuSheetFragment c;
    public final /* synthetic */ ycd d;

    public /* synthetic */ t2k(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, ycd ycdVar, int i, byte b) {
        this.b = b;
        this.c = mapLayerMenuSheetFragment;
        this.d = ycdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        ycd ycdVar = this.d;
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                mapLayerMenuSheetFragment.T(ycdVar, rk5Var, p45.i0(1));
                break;
            default:
                mapLayerMenuSheetFragment.U(ycdVar, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }
}
