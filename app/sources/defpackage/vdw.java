package defpackage;

import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vdw implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SingleCommunityFeedPostFragment c;

    public /* synthetic */ vdw(SingleCommunityFeedPostFragment singleCommunityFeedPostFragment, byte b) {
        this.b = b;
        this.c = singleCommunityFeedPostFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = singleCommunityFeedPostFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            case 1:
                aqu aquVar = singleCommunityFeedPostFragment.f;
                if (aquVar != null) {
                    return new zpu(singleCommunityFeedPostFragment, singleCommunityFeedPostFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
            case 2:
                ll20 viewModelStore2 = singleCommunityFeedPostFragment.getViewModelStore();
                viewModelStore2.getClass();
                return viewModelStore2;
            default:
                aqu aquVar2 = singleCommunityFeedPostFragment.f;
                if (aquVar2 != null) {
                    return new zpu(singleCommunityFeedPostFragment, singleCommunityFeedPostFragment.getArguments(), aquVar2);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
