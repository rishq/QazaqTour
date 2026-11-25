package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfilePhotoOptionBottomSheetFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nv10 extends p2e {
    public final /* synthetic */ byte a;
    public final hz0 b;

    public nv10(hz0 hz0Var, byte b) {
        this.a = b;
        hz0Var.getClass();
        switch (b) {
            case 1:
                this.b = hz0Var;
                break;
            default:
                this.b = hz0Var;
                break;
        }
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        hz0 hz0Var = this.b;
        switch (b) {
            case 0:
                ((UserDetailsFragment) fragment).getClass();
                hz0Var.b(new r0h(wj0.Profile));
                break;
            default:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                hz0Var.b(new uln((byte) 15));
                nv5 nv5Var = EditProfilePhotoOptionBottomSheetFragment.u;
                y childFragmentManager = userDetailsFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                nv5Var.getClass();
                if (childFragmentManager.F("EditProfilePhotoOptionBottomSheetFragment") == null) {
                    new EditProfilePhotoOptionBottomSheetFragment().b0(childFragmentManager, "EditProfilePhotoOptionBottomSheetFragment");
                    break;
                }
                break;
        }
    }
}
