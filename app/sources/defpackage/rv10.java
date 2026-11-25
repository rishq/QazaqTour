package defpackage;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;
import com.qazaqtour.ugc.filter.ui.ReportAndBlockPostConfirmationDialogFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rv10 extends p2e {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public rv10(hz0 hz0Var, long j) {
        this.a = (byte) 2;
        hz0Var.getClass();
        this.c = hz0Var;
        this.b = j;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                ldr ldrVarZ = userDetailsFragment.Z();
                ComponentActivity componentActivity = ldrVarZ.a;
                int i = UserContentListActivity.Q;
                componentActivity.startActivity(b3j.A(componentActivity, ldrVarZ.d, new nzi(j, (mb20) obj)));
                break;
            case 1:
                UserDetailsFragment userDetailsFragment2 = (UserDetailsFragment) fragment;
                userDetailsFragment2.getClass();
                ComponentActivity componentActivity2 = userDetailsFragment2.Z().a;
                int i2 = UserStatsV2Activity.q;
                componentActivity2.startActivity(mbj.c0(componentActivity2, j, (mb20) obj, null));
                break;
            default:
                UserDetailsFragment userDetailsFragment3 = (UserDetailsFragment) fragment;
                userDetailsFragment3.getClass();
                ((hz0) obj).b(new xh6(null, ar0.User, String.valueOf(j), cr0.ThirdPartyProfile));
                new ReportAndBlockPostConfirmationDialogFragment().b0(userDetailsFragment3.getParentFragmentManager(), "ReportAndBlockPostConfirmationDialogFragment");
                break;
        }
    }

    public /* synthetic */ rv10(long j, mb20 mb20Var, byte b) {
        this.a = b;
        this.b = j;
        this.c = mb20Var;
    }
}
