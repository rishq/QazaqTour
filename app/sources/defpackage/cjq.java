package defpackage;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cjq implements xhq {
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ View c;

    public cjq(View view, Function1 function1) {
        this.b = function1;
        this.c = view;
    }

    @Override // defpackage.xhq
    public final void x(int i, int i2) {
        this.b.invoke(this.c);
    }
}
