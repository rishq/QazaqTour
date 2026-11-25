package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class idb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ExploreFragment c;

    public /* synthetic */ idb(ExploreFragment exploreFragment, byte b) {
        this.b = b;
        this.c = exploreFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ExploreFragment exploreFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = exploreFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 1:
                ll20 viewModelStore2 = exploreFragment.requireActivity().getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 2:
                aqu aquVar = (aqu) exploreFragment.U().g;
                Bundle arguments = exploreFragment.getArguments();
                aquVar.getClass();
                return new zpu(exploreFragment, arguments, aquVar);
            case 3:
                ll20 viewModelStore3 = exploreFragment.requireActivity().getViewModelStore();
                viewModelStore3.getClass();
                return viewModelStore3;
            case 4:
                aqu aquVar2 = (aqu) exploreFragment.U().g;
                Bundle arguments2 = exploreFragment.getArguments();
                aquVar2.getClass();
                return new zpu(exploreFragment, arguments2, aquVar2);
            case 5:
                ll20 viewModelStore4 = exploreFragment.getViewModelStore();
                viewModelStore4.getClass();
                return viewModelStore4;
            case 6:
                aqu aquVar3 = (aqu) exploreFragment.U().g;
                Bundle arguments3 = exploreFragment.getArguments();
                aquVar3.getClass();
                return new zpu(exploreFragment, arguments3, aquVar3);
            default:
                return new jdb(exploreFragment, (byte) 0);
        }
    }
}
