package androidx.fragment.app;

import android.view.View;
import defpackage.k530;
import defpackage.rr4;
import defpackage.zvd;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j extends zvd {
    public final /* synthetic */ Fragment b;

    public j(Fragment fragment) {
        this.b = fragment;
    }

    @Override // defpackage.zvd
    public final View b(int i) {
        Fragment fragment = this.b;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        k530.f(rr4.k("Fragment ", fragment, " does not have a view"));
        return null;
    }

    @Override // defpackage.zvd
    public final boolean c() {
        return this.b.mView != null;
    }
}
