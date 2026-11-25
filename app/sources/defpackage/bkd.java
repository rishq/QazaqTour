package defpackage;

import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bkd implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FlyoverFragment c;

    public /* synthetic */ bkd(FlyoverFragment flyoverFragment, byte b) {
        this.b = b;
        this.c = flyoverFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        FlyoverFragment flyoverFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = flyoverFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = flyoverFragment.f;
                if (aquVar != null) {
                    return new zpu(flyoverFragment, flyoverFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateFactory");
                throw null;
        }
    }
}
