package defpackage;

import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kv10 extends p2e {
    public final /* synthetic */ byte a;
    public final tnt b;

    public /* synthetic */ kv10(tnt tntVar, byte b) {
        this.a = b;
        this.b = tntVar;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        tnt tntVar = this.b;
        switch (b) {
            case 0:
                ((UserDetailsFragment) fragment).getClass();
                hz0 hz0Var = (hz0) tntVar.c;
                nt10 nt10Var = (nt10) tntVar.b;
                hz0Var.b(new mdr(Boolean.valueOf(nt10Var.a), Long.valueOf(nt10Var.b)));
                break;
            default:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                ((hz0) tntVar.c).b(new uln((byte) 11));
                ComponentActivity componentActivity = userDetailsFragment.Z().a;
                int i = EditProfileActivity.q;
                componentActivity.startActivity(new Intent(componentActivity, (Class<?>) EditProfileActivity.class));
                break;
        }
    }
}
