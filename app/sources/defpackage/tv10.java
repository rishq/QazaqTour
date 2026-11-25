package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.apiclient.GlideResponseInterceptor;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tv10 extends p2e {
    public final b6j a;
    public final GlideResponseInterceptor b;
    public final g0r c;
    public final io6 d;

    public tv10(b6j b6jVar, GlideResponseInterceptor glideResponseInterceptor, g0r g0rVar, io6 io6Var) {
        glideResponseInterceptor.getClass();
        g0rVar.getClass();
        io6Var.getClass();
        this.a = b6jVar;
        this.b = glideResponseInterceptor;
        this.c = g0rVar;
        this.d = io6Var;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        UserDetailsFragment userDetailsFragment = (UserDetailsFragment) fragment;
        userDetailsFragment.getClass();
        b6j b6jVar = this.a;
        if (b6jVar instanceof a6j) {
            String str = ((a6j) b6jVar).a;
            ln1.f0(vbh.B(userDetailsFragment.getLifecycle()), this.d, null, new sv10(str, this, (Continuation) null), 2);
        }
    }
}
