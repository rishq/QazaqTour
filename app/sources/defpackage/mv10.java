package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mv10 extends p2e {
    public final hz0 a;
    public final long b;
    public final boolean c;
    public final wd0 d;

    public mv10(hz0 hz0Var, long j, boolean z, wd0 wd0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = j;
        this.c = z;
        this.d = wd0Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        ((UserDetailsFragment) fragment).getClass();
        this.a.b(new ter(this.d, this.c, String.valueOf(this.b), oe0.Unknown));
    }
}
