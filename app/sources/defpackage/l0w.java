package defpackage;

import com.qazaqtour.memories.ui.interop.ShareMemoriesFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l0w implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ShareMemoriesFragment c;

    public /* synthetic */ l0w(ShareMemoriesFragment shareMemoriesFragment, byte b) {
        this.b = b;
        this.c = shareMemoriesFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ShareMemoriesFragment shareMemoriesFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = shareMemoriesFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = shareMemoriesFragment.b;
                if (aquVar != null) {
                    return new zpu(shareMemoriesFragment, shareMemoriesFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
