package defpackage;

import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.referral.dashboard.ReferralDashboardFragment;
import com.qazaqtour.qazaqtour.ui.referral.howitworks.ReferralHowItWorksFragment;
import com.qazaqtour.qazaqtour.ui.referral.invite.ReferralInviteFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nms extends p2e {
    public static final nms b = new nms(0);
    public static final nms c = new nms(1);
    public static final nms d = new nms(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ nms(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        switch (this.a) {
            case 0:
                ReferralInviteFragment referralInviteFragment = (ReferralInviteFragment) fragment;
                referralInviteFragment.getClass();
                y supportFragmentManager = referralInviteFragment.requireActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                a aVar = new a(supportFragmentManager);
                aVar.o(R.anim.fragment_fade_in, R.anim.fragment_fade_out, R.anim.fragment_fade_in, R.anim.fragment_fade_out);
                ReferralHowItWorksFragment.j.getClass();
                aVar.n(R.id.full_screen_layout, new ReferralHowItWorksFragment(), "ReferralHowItWorksFragment");
                aVar.d("ReferralHowItWorksFragment");
                aVar.g();
                break;
            case 1:
                ReferralInviteFragment referralInviteFragment2 = (ReferralInviteFragment) fragment;
                referralInviteFragment2.getClass();
                y supportFragmentManager2 = referralInviteFragment2.requireActivity().getSupportFragmentManager();
                supportFragmentManager2.getClass();
                a aVar2 = new a(supportFragmentManager2);
                aVar2.o(R.anim.fragment_fade_in, R.anim.fragment_fade_out, R.anim.fragment_fade_in, R.anim.fragment_fade_out);
                ReferralDashboardFragment.k.getClass();
                aVar2.n(R.id.full_screen_layout, new ReferralDashboardFragment(), "ReferralDashboardFragment");
                aVar2.d("ReferralDashboardFragment");
                aVar2.g();
                break;
            default:
                ReferralInviteFragment referralInviteFragment3 = (ReferralInviteFragment) fragment;
                referralInviteFragment3.getClass();
                String string = referralInviteFragment3.getString(R.string.link_terms);
                string.getClass();
                referralInviteFragment3.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string)));
                break;
        }
    }
}
