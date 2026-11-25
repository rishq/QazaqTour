package defpackage;

import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s2k implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ MapLayerMenuSheetFragment c;

    public /* synthetic */ s2k(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, byte b) {
        this.b = b;
        this.c = mapLayerMenuSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = this.c;
        switch (b) {
            case 0:
                return mapLayerMenuSheetFragment.getViewModelFactory();
            case 1:
                mapLayerMenuSheetFragment.V();
                return Unit.a;
            case 2:
                return mapLayerMenuSheetFragment.getViewModelFactory();
            case 3:
                return mapLayerMenuSheetFragment.getViewModelFactory();
            case 4:
                return mapLayerMenuSheetFragment.getViewModelFactory();
            case 5:
                ((gxj) mapLayerMenuSheetFragment.g.getValue()).L6(MapPageContext.Navigator);
                return Unit.a;
            default:
                gxj gxjVar = (gxj) mapLayerMenuSheetFragment.g.getValue();
                ln1.f0(a930.G(gxjVar), null, null, new xvj(gxjVar, null, (byte) 8), 3);
                gxjVar.J6(zqj.a);
                return Unit.a;
        }
    }
}
