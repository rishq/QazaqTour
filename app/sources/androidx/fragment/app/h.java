package androidx.fragment.app;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ Fragment b;

    public /* synthetic */ h(Fragment fragment) {
        this.b = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Fragment fragment = this.b;
        c0 c0Var = fragment.mViewLifecycleOwner;
        c0Var.g.a(fragment.mSavedViewRegistryState);
        fragment.mSavedViewRegistryState = null;
    }
}
