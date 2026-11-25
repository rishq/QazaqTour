package defpackage;

import android.os.CountDownTimer;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o0g extends CountDownTimer {
    public final /* synthetic */ p0g a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0g(p0g p0gVar) {
        super(2000L, 1000L);
        this.a = p0gVar;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        p0g p0gVar = this.a;
        for (View view : p0gVar.a) {
            view.setAlpha(0.0f);
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(500L).setListener(null);
        }
        p0gVar.c = false;
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
