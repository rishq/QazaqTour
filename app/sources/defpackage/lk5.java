package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lk5 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {
    public final /* synthetic */ mk5 b;

    public lk5(mk5 mk5Var) {
        this.b = mk5Var;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.b.t(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        mk5 mk5Var = this.b;
        mk5Var.f.a.clear();
        mk5Var.g.a();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        mk5 mk5Var = this.b;
        mk5Var.f.a.clear();
        mk5Var.g.a();
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        ((nqw) this.b.s.c).setValue(Boolean.valueOf(z));
    }
}
