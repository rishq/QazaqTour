package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.referral.ReferralActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sms implements d610 {
    public final hz0 a;
    public final String b;
    public final boolean c;
    public final yj0 d;

    public sms(hz0 hz0Var, String str, boolean z, yj0 yj0Var) {
        hz0Var.getClass();
        yj0Var.getClass();
        this.a = hz0Var;
        this.b = str;
        this.c = z;
        this.d = yj0Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        fragment.getClass();
        Context contextRequireContext = fragment.requireContext();
        contextRequireContext.getClass();
        String str = this.b;
        String string = contextRequireContext.getString(R.string.refer_invite_share_body, str);
        String strP = sh5.p(contextRequireContext, R.string.share_via, string);
        this.a.b(new w0h(this.c, str, this.d));
        if (str.length() != 0) {
            q qVarRequireActivity = fragment.requireActivity();
            qVarRequireActivity.getClass();
            d0f.V0(qVarRequireActivity, strP, null, string, null, new ucr(this, (byte) 16), new pbs(0, this, sms.class, "onShareCanceled", "onShareCanceled()V", 0, (byte) 7), 20);
            return;
        }
        y.c("OnShowInviteShareSheetEvent", "Current user's referralLink should not be null when showing the invite share sheet", true);
        q activity = fragment.getActivity();
        ReferralActivity referralActivity = activity instanceof ReferralActivity ? (ReferralActivity) activity : null;
        if (referralActivity != null) {
            v2y v2yVar = referralActivity.q;
            ((Toast) v2yVar.getValue()).cancel();
            ((Toast) v2yVar.getValue()).show();
        }
    }
}
