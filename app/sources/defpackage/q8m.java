package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q8m extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ NavigatorComposeFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q8m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        super(0);
        this.h = b;
        this.i = navigatorComposeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        NavigatorComposeFragment navigatorComposeFragment = this.i;
        switch (b) {
            case 0:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 1:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 3:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 4:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 5:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 6:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 7:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 8:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 9:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 10:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 11:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 12:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 13:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 14:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 15:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 16:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            case 17:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 18:
                return navigatorComposeFragment.requireActivity().getViewModelStore();
            default:
                return navigatorComposeFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
