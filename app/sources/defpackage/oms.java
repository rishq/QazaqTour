package defpackage;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.referral.invite.ReferralInviteFragment;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oms extends p2e {
    public final hz0 a;
    public final String b;
    public final String c;
    public final uj0 d;

    public oms(hz0 hz0Var, String str, String str2, uj0 uj0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = str;
        this.c = str2;
        this.d = uj0Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        Object next;
        ReferralInviteFragment referralInviteFragment = (ReferralInviteFragment) fragment;
        referralInviteFragment.getClass();
        String str = this.b;
        boolean zEquals = str.equals("sms");
        String str2 = this.c;
        hz0 hz0Var = this.a;
        if (zEquals) {
            hz0Var.b(new w((byte) 16));
        } else if (str.equals("native")) {
            hz0Var.b(new w0h(false, str2, yj0.Invite));
        }
        String string = referralInviteFragment.requireContext().getString(R.string.refer_invite_share_body, str2);
        string.getClass();
        rny rnyVar = referralInviteFragment.k;
        rnyVar.getClass();
        Iterator it = rnyVar.a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((t0r) next).a.equals(str));
        t0r t0rVar = (t0r) next;
        Intent intent = t0rVar != null ? (Intent) t0rVar.d.invoke(string) : null;
        q qVarRequireActivity = referralInviteFragment.requireActivity();
        qVarRequireActivity.getClass();
        d0f.V0(qVarRequireActivity, referralInviteFragment.requireContext().getString(R.string.share_via), null, string, new tnt(intent, (Intent[]) null, 4), new ucr(this, (byte) 15), new w8r(this, (byte) 10), 4);
    }
}
