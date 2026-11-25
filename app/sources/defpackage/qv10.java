package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qv10 extends p2e {
    public final /* synthetic */ byte a;
    public final long b;
    public final boolean c;

    public /* synthetic */ qv10(long j, boolean z, byte b) {
        this.a = b;
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        boolean z = this.c;
        long j = this.b;
        switch (b) {
            case 0:
                UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
                userDetailsFragment.getClass();
                ldr ldrVarZ = userDetailsFragment.Z();
                ldrVarZ.getClass();
                ldrVarZ.e(iod.FOLLOWERS, j, z);
                break;
            case 1:
                UserDetailsFragment userDetailsFragment2 = (UserDetailsFragment) fragment;
                userDetailsFragment2.getClass();
                ldr ldrVarZ2 = userDetailsFragment2.Z();
                ldrVarZ2.getClass();
                ldrVarZ2.e(iod.FOLLOWING, j, z);
                break;
            default:
                UserDetailsFragment userDetailsFragment3 = (UserDetailsFragment) fragment;
                userDetailsFragment3.getClass();
                ldr ldrVarZ3 = userDetailsFragment3.Z();
                ldrVarZ3.getClass();
                ldrVarZ3.e(iod.MUTUAL_CONNECTIONS, j, z);
                break;
        }
    }
}
