package defpackage;

import com.alltrails.alltrails.ui.user.profile.photo.FullProfilePhotoFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m2e implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FullProfilePhotoFragment c;

    public /* synthetic */ m2e(FullProfilePhotoFragment fullProfilePhotoFragment, byte b) {
        this.b = b;
        this.c = fullProfilePhotoFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        FullProfilePhotoFragment fullProfilePhotoFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = fullProfilePhotoFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = fullProfilePhotoFragment.b;
                if (aquVar != null) {
                    return new zpu(fullProfilePhotoFragment, fullProfilePhotoFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateFactory");
                throw null;
        }
    }
}
