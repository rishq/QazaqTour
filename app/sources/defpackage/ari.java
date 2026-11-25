package defpackage;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ari implements x73 {
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ ari(Function1 function1, Integer num) {
        this.b = function1;
        this.c = num;
    }

    @Override // defpackage.x73
    public final void onClick(View view) {
        view.getClass();
        this.b.invoke(this.c);
    }
}
