package defpackage;

import android.view.View;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qvh implements View.OnLayoutChangeListener {
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        StringBuilder sbS = d6e.s(i, i2, "onLayoutChange: ", ServerSentEventKt.SPACE, ServerSentEventKt.SPACE);
        h18.o(i3, i4, ServerSentEventKt.SPACE, " - ", sbS);
        sbS.append(i4 - i2);
        y.g("HackyViewPager", sbS.toString());
    }
}
