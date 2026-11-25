package defpackage;

import android.content.Context;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class op4 extends m7 {
    public final v7 e;

    public op4(Context context, int i) {
        this.e = new v7(16, context.getString(i));
    }

    @Override // defpackage.m7
    public void d(View view, b8 b8Var) {
        this.b.onInitializeAccessibilityNodeInfo(view, b8Var.a);
        b8Var.b(this.e);
    }
}
