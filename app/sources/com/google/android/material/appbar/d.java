package com.google.android.material.appbar;

import android.view.View;
import defpackage.t8;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements t8 {
    public final /* synthetic */ AppBarLayout b;
    public final /* synthetic */ boolean c;

    public d(AppBarLayout appBarLayout, boolean z) {
        this.b = appBarLayout;
        this.c = z;
    }

    @Override // defpackage.t8
    public final boolean p(View view) {
        this.b.setExpanded(this.c);
        return true;
    }
}
