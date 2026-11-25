package defpackage;

import com.qazaqtour.navigator.ui.changeroute.ChangeRouteFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ig4 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ChangeRouteFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ig4(ChangeRouteFragment changeRouteFragment, byte b) {
        super(0);
        this.h = b;
        this.i = changeRouteFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ChangeRouteFragment changeRouteFragment = this.i;
        switch (b) {
            case 0:
                return changeRouteFragment.requireActivity().getViewModelStore();
            case 1:
                return changeRouteFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return changeRouteFragment.requireActivity().getViewModelStore();
            default:
                return changeRouteFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
