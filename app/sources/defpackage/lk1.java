package defpackage;

import androidx.activity.ComponentActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lk1 implements u4o {
    public final /* synthetic */ mk1 a;

    public lk1(mk1 mk1Var) {
        this.a = mk1Var;
    }

    @Override // defpackage.u4o
    public final void a(ComponentActivity componentActivity) {
        mk1 mk1Var = this.a;
        xk1 delegate = mk1Var.getDelegate();
        delegate.a();
        fqu savedStateRegistry = mk1Var.getSavedStateRegistry();
        savedStateRegistry.getClass();
        savedStateRegistry.a.a("androidx:appcompat");
        delegate.d();
    }
}
