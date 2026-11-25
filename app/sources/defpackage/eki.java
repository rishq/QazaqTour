package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.contentlist.listmapview.ListMapViewComposeFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eki implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ListMapViewComposeFragment c;

    public /* synthetic */ eki(ListMapViewComposeFragment listMapViewComposeFragment, byte b) {
        this.b = b;
        this.c = listMapViewComposeFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ListMapViewComposeFragment listMapViewComposeFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = listMapViewComposeFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = (aqu) listMapViewComposeFragment.T().f;
                Bundle arguments = listMapViewComposeFragment.getArguments();
                aquVar.getClass();
                return new zpu(listMapViewComposeFragment, arguments, aquVar);
        }
    }
}
