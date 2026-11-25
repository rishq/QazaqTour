package com.google.android.material.appbar;

import android.view.View;
import android.widget.ScrollView;
import defpackage.b8;
import defpackage.m7;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends m7 {
    public final /* synthetic */ AppBarLayout.BaseBehavior e;

    public b(AppBarLayout.BaseBehavior baseBehavior) {
        this.e = baseBehavior;
    }

    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        this.b.onInitializeAccessibilityNodeInfo(view, b8Var.a);
        b8Var.l(this.e.o);
        b8Var.h(ScrollView.class.getName());
    }
}
