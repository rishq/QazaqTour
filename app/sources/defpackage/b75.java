package defpackage;

import com.alltrails.alltrails.community.feedpages.CommunityFeedPagesFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b75 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ CommunityFeedPagesFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b75(CommunityFeedPagesFragment communityFeedPagesFragment, byte b) {
        super(0);
        this.h = b;
        this.i = communityFeedPagesFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        CommunityFeedPagesFragment communityFeedPagesFragment = this.i;
        switch (b) {
            case 0:
                return communityFeedPagesFragment.requireActivity().getViewModelStore();
            case 1:
                return communityFeedPagesFragment.requireActivity().getDefaultViewModelCreationExtras();
            case 2:
                return communityFeedPagesFragment.requireActivity().getViewModelStore();
            default:
                return communityFeedPagesFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
