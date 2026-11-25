package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.referral.ReferralActivity;
import com.qazaqtour.qazaqtour.ui.referral.invite.ReferralInviteFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mms extends p2e {
    public final hz0 a;
    public final String b;
    public final fms c;

    public mms(hz0 hz0Var, String str, fms fmsVar) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = str;
        this.c = fmsVar;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        ReferralInviteFragment referralInviteFragment = (ReferralInviteFragment) fragment;
        referralInviteFragment.getClass();
        Context context = referralInviteFragment.getContext();
        if (context == null) {
            return;
        }
        String str = this.b;
        this.a.b(new o0h(str));
        if (str.length() == 0) {
            y.c("OnCopyLinkEvent", "Current user's referralLink should not be null when copying the invite link", true);
            q activity = referralInviteFragment.getActivity();
            ReferralActivity referralActivity = activity instanceof ReferralActivity ? (ReferralActivity) activity : null;
            if (referralActivity != null) {
                v2y v2yVar = referralActivity.q;
                ((Toast) v2yVar.getValue()).cancel();
                ((Toast) v2yVar.getValue()).show();
                return;
            }
            return;
        }
        String string = context.getString(R.string.refer_referral_url_description);
        string.getClass();
        Object objD = tb20.D(context, str, string);
        Throwable thB = gct.b(objD);
        if (thB != null) {
            y.b("OnCopyLinkEvent", "Error copying text to clipboard", thB);
            return;
        }
        this.c.invoke();
        View view = referralInviteFragment.getView();
        if (view != null) {
            view.performHapticFeedback(1);
        }
    }
}
