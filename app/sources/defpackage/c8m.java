package defpackage;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c8m implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public /* synthetic */ c8m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Intent intent;
        byte b = this.b;
        Bundle extras = null;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        switch (b) {
            case 0:
                navigatorComposeFragment.k0(a.c(qlo.NearbyTrailsOverlay));
                return Unit.a;
            case 1:
                navigatorComposeFragment.j0(CollectionsKt.M0(CollectionsKt.P0(CollectionsKt.t0(navigatorComposeFragment.s0().j(), qlo.GroundReportsOverlay))));
                return Unit.a;
            case 2:
                ll20 viewModelStore = navigatorComposeFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 3:
                ll20 viewModelStore2 = navigatorComposeFragment.getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            case 4:
                ll20 viewModelStore3 = navigatorComposeFragment.requireActivity().getViewModelStore();
                viewModelStore3.getClass();
                return viewModelStore3;
            case 5:
                aqu aquVar = navigatorComposeFragment.c;
                if (aquVar == null) {
                    Intrinsics.l("savedStateFactory");
                    throw null;
                }
                q activity = navigatorComposeFragment.getActivity();
                if (activity != null && (intent = activity.getIntent()) != null) {
                    extras = intent.getExtras();
                }
                return new zpu(navigatorComposeFragment, extras, aquVar);
            case 6:
                ll20 viewModelStore4 = navigatorComposeFragment.requireActivity().getViewModelStore();
                viewModelStore4.getClass();
                return viewModelStore4;
            case 7:
                aqu aquVar2 = navigatorComposeFragment.c;
                if (aquVar2 != null) {
                    return new zpu(navigatorComposeFragment, navigatorComposeFragment.getArguments(), aquVar2);
                }
                Intrinsics.l("savedStateFactory");
                throw null;
            case 8:
                ll20 viewModelStore5 = navigatorComposeFragment.getViewModelStore();
                viewModelStore5.getClass();
                return viewModelStore5;
            case 9:
                aqu aquVar3 = navigatorComposeFragment.c;
                if (aquVar3 != null) {
                    return new zpu(navigatorComposeFragment, navigatorComposeFragment.getArguments(), aquVar3);
                }
                Intrinsics.l("savedStateFactory");
                throw null;
            case 10:
                ll20 viewModelStore6 = navigatorComposeFragment.getViewModelStore();
                viewModelStore6.getClass();
                return viewModelStore6;
            default:
                aqu aquVar4 = navigatorComposeFragment.c;
                if (aquVar4 != null) {
                    return new zpu(navigatorComposeFragment, navigatorComposeFragment.getArguments(), aquVar4);
                }
                Intrinsics.l("savedStateFactory");
                throw null;
        }
    }
}
