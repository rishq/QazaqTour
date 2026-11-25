package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sze extends hw7 {
    public final Handler c;
    public final int d;
    public final long e;
    public Bitmap f;

    public sze(Handler handler, int i, long j) {
        this.c = handler;
        this.d = i;
        this.e = j;
    }

    @Override // defpackage.ydy
    public final void d(Object obj, np00 np00Var) {
        this.f = (Bitmap) obj;
        Handler handler = this.c;
        handler.sendMessageAtTime(handler.obtainMessage(1, this), this.e);
    }

    @Override // defpackage.ydy
    public final void e(Drawable drawable) {
        this.f = null;
    }
}
