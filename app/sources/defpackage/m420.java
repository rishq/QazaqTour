package defpackage;

import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m420 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ UserProfileFeedFragment i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m420(UserProfileFeedFragment userProfileFeedFragment, byte b) {
        super(0);
        this.h = b;
        this.i = userProfileFeedFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        UserProfileFeedFragment userProfileFeedFragment = this.i;
        switch (b) {
            case 0:
                return userProfileFeedFragment.requireActivity().getViewModelStore();
            default:
                return userProfileFeedFragment.requireActivity().getDefaultViewModelCreationExtras();
        }
    }
}
