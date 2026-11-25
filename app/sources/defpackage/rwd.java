package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rwd implements txd {
    public final /* synthetic */ Fragment b;

    public rwd(Fragment fragment) {
        this.b = fragment;
    }

    @Override // defpackage.txd
    public final void a(y yVar, Fragment fragment) {
        this.b.onAttachFragment(fragment);
    }
}
