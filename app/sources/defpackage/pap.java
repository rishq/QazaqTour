package defpackage;

import com.qazaqtour.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pap implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ParkDownloadEducationFragment c;

    public /* synthetic */ pap(ParkDownloadEducationFragment parkDownloadEducationFragment, byte b) {
        this.b = b;
        this.c = parkDownloadEducationFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ParkDownloadEducationFragment parkDownloadEducationFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = parkDownloadEducationFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = parkDownloadEducationFragment.b;
                if (aquVar != null) {
                    return new zpu(parkDownloadEducationFragment, parkDownloadEducationFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
