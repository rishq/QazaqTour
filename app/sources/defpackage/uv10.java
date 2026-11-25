package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.infra.permissions.android.PermissionDialog;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uv10 extends p2e {
    public final boolean a;

    public uv10(boolean z) {
        this.a = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
        userDetailsFragment.getClass();
        ru5 ru5Var = new ru5(this.a, userDetailsFragment, (byte) 6);
        ll10 ll10Var = new ll10((byte) 27);
        xh xhVar = new xh("PermissionDialog", userDetailsFragment, new gsn((byte) 28), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$Text;)Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", 0, (byte) 26), new j6f(ru5Var, ll10Var, (byte) 2));
        String string = userDetailsFragment.getString(R.string.permission_prompt_allow_camera_title);
        string.getClass();
        String string2 = userDetailsFragment.getString(R.string.permission_prompt_allow_camera_description);
        string2.getClass();
        xhVar.I(new vyr(string, string2, (String) null, 12));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uv10) && this.a == ((uv10) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("ShowCameraPermissionDeniedDialog(showRationaleDialog=", ")", this.a);
    }
}
