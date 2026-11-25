package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nvj extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ MapDisplayFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nvj(MapDisplayFragment mapDisplayFragment, byte b) {
        super(0);
        this.h = b;
        this.i = mapDisplayFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.i;
        switch (b) {
            case 0:
                return mapDisplayFragment.requireActivity().getViewModelStore();
            default:
                return mapDisplayFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
