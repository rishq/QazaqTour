package defpackage;

import android.content.Context;
import androidx.fragment.app.FragmentContainerView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bwd implements Function1 {
    public final int b;
    public FragmentContainerView c;

    public bwd(int i) {
        this.b = i;
    }

    public final FragmentContainerView a() {
        FragmentContainerView fragmentContainerView = this.c;
        if (fragmentContainerView != null) {
            return fragmentContainerView;
        }
        k530.d(d6e.q(new StringBuilder("AndroidView has not created a container for "), " yet", this.b));
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentContainerView fragmentContainerView = new FragmentContainerView((Context) obj);
        fragmentContainerView.setId(this.b);
        this.c = fragmentContainerView;
        return fragmentContainerView;
    }
}
