package defpackage;

import com.alltrails.alltrails.ui.user.profile.feed.UserProfileFeedFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n420 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserProfileFeedFragment c;

    public /* synthetic */ n420(UserProfileFeedFragment userProfileFeedFragment, byte b) {
        this.b = b;
        this.c = userProfileFeedFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        UserProfileFeedFragment userProfileFeedFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = userProfileFeedFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = userProfileFeedFragment.g;
                if (aquVar != null) {
                    return new zpu(userProfileFeedFragment, userProfileFeedFragment.getArguments(), aquVar);
                }
                Intrinsics.l("saveStateViewModelFactory");
                throw null;
        }
    }
}
