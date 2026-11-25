package defpackage;

import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kcr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ kcr(ProfileActivity profileActivity, byte b) {
        this.b = b;
        this.c = profileActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                return profileActivity.getViewModelStore();
            case 1:
                return profileActivity.getDefaultViewModelCreationExtras();
            case 2:
                return profileActivity.getViewModelStore();
            default:
                return profileActivity.getDefaultViewModelCreationExtras();
        }
    }
}
