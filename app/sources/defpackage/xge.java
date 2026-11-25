package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.gdpremailsignup.GdprEmailSignupFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xge extends p2e {
    public static final xge b = new xge(0);
    public static final xge c = new xge(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ xge(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        y supportFragmentManager;
        y supportFragmentManager2;
        switch (this.a) {
            case 0:
                GdprEmailSignupFragment gdprEmailSignupFragment = (GdprEmailSignupFragment) fragment;
                gdprEmailSignupFragment.getClass();
                q activity = gdprEmailSignupFragment.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    supportFragmentManager.X();
                    break;
                }
                break;
            default:
                GdprEmailSignupFragment gdprEmailSignupFragment2 = (GdprEmailSignupFragment) fragment;
                gdprEmailSignupFragment2.getClass();
                q activity2 = gdprEmailSignupFragment2.getActivity();
                if (activity2 != null && (supportFragmentManager2 = activity2.getSupportFragmentManager()) != null) {
                    supportFragmentManager2.X();
                    break;
                }
                break;
        }
    }
}
