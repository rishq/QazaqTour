package defpackage;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.FullProfilePhotoFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o2e extends p2e {
    public static final o2e b = new o2e(0);
    public static final o2e c = new o2e(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ o2e(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                FullProfilePhotoFragment fullProfilePhotoFragment = (FullProfilePhotoFragment) fragment;
                fullProfilePhotoFragment.getClass();
                fullProfilePhotoFragment.getParentFragmentManager().X();
                break;
            default:
                FullProfilePhotoFragment fullProfilePhotoFragment2 = (FullProfilePhotoFragment) fragment;
                fullProfilePhotoFragment2.getClass();
                View viewFindViewById = fullProfilePhotoFragment2.requireView().findViewById(R.id.overflowButton);
                viewFindViewById.getClass();
                evg.U(viewFindViewById, 0, new s7c(fullProfilePhotoFragment2, (byte) 11));
                break;
        }
    }
}
