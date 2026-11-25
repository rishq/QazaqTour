package defpackage;

import com.alltrails.invalid.localmunity.page.CommunityActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s45 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CommunityActivity c;

    public /* synthetic */ s45(CommunityActivity communityActivity, byte b) {
        this.b = b;
        this.c = communityActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CommunityActivity communityActivity = this.c;
        switch (b) {
            case 0:
                return communityActivity.getViewModelStore();
            case 1:
                return communityActivity.getDefaultViewModelCreationExtras();
            case 2:
                return communityActivity.getViewModelStore();
            default:
                return communityActivity.getDefaultViewModelCreationExtras();
        }
    }
}
