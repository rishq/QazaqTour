package defpackage;

import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a820 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserStatsV2Fragment c;

    public /* synthetic */ a820(UserStatsV2Fragment userStatsV2Fragment, byte b) {
        this.b = b;
        this.c = userStatsV2Fragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        UserStatsV2Fragment userStatsV2Fragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = userStatsV2Fragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = userStatsV2Fragment.d;
                if (aquVar != null) {
                    return new zpu(userStatsV2Fragment, userStatsV2Fragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
