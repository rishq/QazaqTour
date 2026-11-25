package defpackage;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.activityMap.ActivityMapActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ui implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ActivityMapActivity c;
    public final /* synthetic */ ActivityMapActivity d;

    public /* synthetic */ ui(ActivityMapActivity activityMapActivity, ActivityMapActivity activityMapActivity2, byte b) {
        this.b = b;
        this.c = activityMapActivity;
        this.d = activityMapActivity2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ActivityMapActivity activityMapActivity = this.d;
        ActivityMapActivity activityMapActivity2 = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = activityMapActivity2.getViewModelStore();
                viewModelStore.getClass();
                aqu aquVar = (aqu) activityMapActivity.H().f;
                Bundle extras = activityMapActivity.getIntent().getExtras();
                aquVar.getClass();
                zpu zpuVar = new zpu(activityMapActivity, extras, aquVar);
                fw6 fw6Var = fw6.b;
                return euw.m(cy3.e(fw6Var, viewModelStore, zpuVar, fw6Var), tos.a.b(uad.class));
            default:
                ll20 viewModelStore2 = activityMapActivity2.getViewModelStore();
                viewModelStore2.getClass();
                aqu aquVar2 = (aqu) activityMapActivity.H().f;
                Bundle extras2 = activityMapActivity.getIntent().getExtras();
                if (extras2 == null) {
                    extras2 = new Bundle();
                }
                s9 s9Var = activityMapActivity.t;
                if (s9Var == null) {
                    Intrinsics.l("withCurrentUser");
                    throw null;
                }
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                extras2.putSerializable("ListMapViewComposeFragment.LoadConfig", new bki(ws10Var.p()));
                Unit unit = Unit.a;
                aquVar2.getClass();
                zpu zpuVar2 = new zpu(activityMapActivity, extras2, aquVar2);
                fw6 fw6Var2 = fw6.b;
                return euw.m(cy3.e(fw6Var2, viewModelStore2, zpuVar2, fw6Var2), tos.a.b(tki.class));
        }
    }
}
