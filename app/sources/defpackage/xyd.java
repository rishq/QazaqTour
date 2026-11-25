package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xyd extends swd {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ FrameLayout b;

    public xyd(zyd zydVar, Fragment fragment, FrameLayout frameLayout) {
        this.a = fragment;
        this.b = frameLayout;
    }

    @Override // defpackage.swd
    public final void c(y yVar, Fragment fragment, View view) {
        if (fragment == this.a) {
            yVar.q0(this);
            zyd.a(view, this.b);
        }
    }
}
