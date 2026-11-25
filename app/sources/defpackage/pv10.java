package defpackage;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pv10 extends p2e {
    public final String a;
    public final String b;
    public final hz0 c;
    public final tnt d;

    public pv10(String str, String str2, hz0 hz0Var, tnt tntVar) {
        hz0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = hz0Var;
        this.d = tntVar;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
        userDetailsFragment.getClass();
        q qVarRequireActivity = userDetailsFragment.requireActivity();
        qVarRequireActivity.getClass();
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(qVarRequireActivity.getString(R.string.base_sharing_url)).appendPath("members").appendPath(this.a).appendQueryParameter("utm_campaign", "mobile-android").appendQueryParameter("sh", this.b);
        builderAppendQueryParameter.getClass();
        String string = builderAppendQueryParameter.build().toString();
        string.getClass();
        String string2 = qVarRequireActivity.getString(R.string.share_via);
        string2.getClass();
        String string3 = qVarRequireActivity.getString(R.string.share_profile_text);
        string3.getClass();
        tnt tntVar = this.d;
        hz0 hz0Var = (hz0) tntVar.c;
        nt10 nt10Var = (nt10) tntVar.b;
        hz0Var.b(new ndr(Boolean.valueOf(nt10Var.a), Long.valueOf(nt10Var.b)));
        d0f.V0(qVarRequireActivity, string2, string3, string, null, new nu00(1, this, pv10.class, "onShareChannelSelected", "onShareChannelSelected(Landroid/content/ComponentName;)V", 0, (byte) 22), new js10(0, this, pv10.class, "onShareCanceled", "onShareCanceled()V", 0, (byte) 8), 16);
    }
}
