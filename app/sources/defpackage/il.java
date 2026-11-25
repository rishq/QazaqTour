package defpackage;

import android.os.Bundle;
import com.qazaqtour.invalid.localmunity.activitytabs.ActivityTabsFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class il implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ActivityTabsFragment c;

    public /* synthetic */ il(ActivityTabsFragment activityTabsFragment, byte b) {
        this.b = b;
        this.c = activityTabsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ActivityTabsFragment activityTabsFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = activityTabsFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = (aqu) activityTabsFragment.a0().d;
                Bundle arguments = activityTabsFragment.getArguments();
                aquVar.getClass();
                return new zpu(activityTabsFragment, arguments, aquVar);
        }
    }
}
