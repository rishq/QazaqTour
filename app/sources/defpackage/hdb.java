package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.hybrid.compose.ExploreFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hdb extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ ExploreFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hdb(ExploreFragment exploreFragment, byte b) {
        super(0);
        this.h = b;
        this.i = exploreFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        ExploreFragment exploreFragment = this.i;
        switch (b) {
            case 0:
                return exploreFragment.requireActivity().getViewModelStore();
            case 1:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return exploreFragment.requireActivity().getViewModelStore();
            case 3:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 4:
                return exploreFragment.requireActivity().getViewModelStore();
            case 5:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 6:
                return exploreFragment.requireActivity().getViewModelStore();
            case 7:
                return exploreFragment.requireActivity().getViewModelStore();
            case 8:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 9:
                return exploreFragment.requireActivity().getViewModelStore();
            case 10:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 11:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 12:
                return exploreFragment.requireActivity().getViewModelStore();
            case 13:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 14:
                return exploreFragment.requireActivity().getViewModelStore();
            case 15:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 16:
                return exploreFragment.requireActivity().getViewModelStore();
            default:
                return exploreFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
