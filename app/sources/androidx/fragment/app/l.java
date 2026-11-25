package androidx.fragment.app;

import defpackage.h4e;
import defpackage.jk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l implements h4e {
    public final /* synthetic */ Fragment b;

    public l(Fragment fragment) {
        this.b = fragment;
    }

    @Override // defpackage.h4e
    public final Object apply(Object obj) {
        Fragment fragment = this.b;
        Object obj2 = fragment.mHost;
        return obj2 instanceof jk ? ((jk) obj2).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }
}
