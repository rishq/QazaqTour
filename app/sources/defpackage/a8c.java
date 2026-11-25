package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.facebookconnection.FacebookConnectionFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a8c implements d610 {
    public final /* synthetic */ byte a;

    public /* synthetic */ a8c(byte b) {
        this.a = b;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                FacebookConnectionFragment facebookConnectionFragment = (FacebookConnectionFragment) fragment;
                facebookConnectionFragment.getClass();
                facebookConnectionFragment.U(null, facebookConnectionFragment.requireContext().getString(R.string.error_facebook_failed_link), null);
                break;
            default:
                FacebookConnectionFragment facebookConnectionFragment2 = (FacebookConnectionFragment) fragment;
                facebookConnectionFragment2.getClass();
                facebookConnectionFragment2.b0(R.string.facebook_disconnect_friends_followup, new u7c(facebookConnectionFragment2, (byte) 1));
                break;
        }
    }
}
