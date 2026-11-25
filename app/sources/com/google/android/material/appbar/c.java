package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import defpackage.t8;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements t8 {
    public final /* synthetic */ CoordinatorLayout b;
    public final /* synthetic */ AppBarLayout c;
    public final /* synthetic */ View d;
    public final /* synthetic */ int e;
    public final /* synthetic */ AppBarLayout.BaseBehavior f;

    public c(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        this.f = baseBehavior;
        this.b = coordinatorLayout;
        this.c = appBarLayout;
        this.d = view;
        this.e = i;
    }

    @Override // defpackage.t8
    public final boolean p(View view) {
        this.f.C(this.b, this.c, this.d, this.e, new int[]{0, 0});
        return true;
    }
}
