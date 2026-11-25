package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.alltrails.ui.user.profile.photo.FullProfilePhotoFragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wv10 extends p2e {
    public final String a;
    public final String b;
    public final long c;
    public final String d;

    public wv10(hz0 hz0Var, String str, String str2, long j, String str3) {
        hz0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
        userDetailsFragment.getClass();
        ldr ldrVarZ = userDetailsFragment.Z();
        ldrVarZ.getClass();
        y yVar = ldrVarZ.b;
        if (yVar.F("FullProfilePhotoFragment") == null) {
            a aVar = new a(yVar);
            aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVar.d("FullProfilePhotoFragment");
            sx5 sx5Var = FullProfilePhotoFragment.e;
            ws10 ws10Var = ldrVarZ.c.a.k;
            ws10Var.getClass();
            long j = this.c;
            Boolean boolValueOf = Boolean.valueOf(!ws10Var.r(j));
            sx5Var.getClass();
            FullProfilePhotoFragment fullProfilePhotoFragment = new FullProfilePhotoFragment();
            fullProfilePhotoFragment.setArguments(ut3.X(new Pair("IS_THIRD_PARTY", boolValueOf), new Pair("USER_PROFILE_PHOTO_FILE_PATH", this.a), new Pair("USER_PROFILE_URL", this.b), new Pair("USER_REMOTE_ID", Long.valueOf(j)), new Pair("USER_DISPLAY_NAME", this.d)));
            aVar.n(R.id.full_screen_layout, fullProfilePhotoFragment, "FullProfilePhotoFragment");
            aVar.g();
        }
    }
}
