package defpackage;

import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q420 implements eor {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserProfilePhotoFragment b;

    public /* synthetic */ q420(UserProfilePhotoFragment userProfilePhotoFragment, byte b) {
        this.a = b;
        this.b = userProfilePhotoFragment;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        UserProfilePhotoFragment userProfilePhotoFragment = this.b;
        switch (b) {
            case 0:
                return userProfilePhotoFragment.getViewLifecycleOwner();
            default:
                return userProfilePhotoFragment.requireContext();
        }
    }
}
