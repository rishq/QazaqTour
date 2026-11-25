package defpackage;

import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z2k extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ MapLayerMenuSheetFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z2k(MapLayerMenuSheetFragment mapLayerMenuSheetFragment, byte b) {
        super(0);
        this.h = b;
        this.i = mapLayerMenuSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        MapLayerMenuSheetFragment mapLayerMenuSheetFragment = this.i;
        switch (b) {
            case 0:
                return mapLayerMenuSheetFragment.requireActivity().getViewModelStore();
            case 1:
                return mapLayerMenuSheetFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return mapLayerMenuSheetFragment.requireActivity().getViewModelStore();
            case 3:
                return mapLayerMenuSheetFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 4:
                return mapLayerMenuSheetFragment.requireActivity().getViewModelStore();
            case 5:
                return mapLayerMenuSheetFragment.requireActivity().getDefaultViewModelCreationExtras();
            default:
                return mapLayerMenuSheetFragment;
        }
    }
}
