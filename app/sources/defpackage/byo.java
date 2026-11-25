package defpackage;

import com.alltrails.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class byo implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ PagedCommunityFeedFragment c;

    public /* synthetic */ byo(PagedCommunityFeedFragment pagedCommunityFeedFragment, byte b) {
        this.b = b;
        this.c = pagedCommunityFeedFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        PagedCommunityFeedFragment pagedCommunityFeedFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = pagedCommunityFeedFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = pagedCommunityFeedFragment.f;
                if (aquVar != null) {
                    return new zpu(pagedCommunityFeedFragment, pagedCommunityFeedFragment.getArguments(), aquVar);
                }
                Intrinsics.l("saveStateViewModelFactory");
                throw null;
        }
    }
}
