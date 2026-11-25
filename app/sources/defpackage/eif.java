package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class eif extends pvu {
    public final Handler b;
    public volatile boolean c;

    public eif(Handler handler) {
        this.b = handler;
    }

    @Override // defpackage.pvu
    public final cj9 b(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            k530.j("unit == null");
            return null;
        }
        if (this.c) {
            return v9a.INSTANCE;
        }
        Handler handler = this.b;
        fif fifVar = new fif(handler, runnable);
        Message messageObtain = Message.obtain(handler, fifVar);
        messageObtain.obj = this;
        this.b.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        if (!this.c) {
            return fifVar;
        }
        this.b.removeCallbacks(fifVar);
        return v9a.INSTANCE;
    }

    @Override // defpackage.cj9
    public final void dispose() {
        this.c = true;
        this.b.removeCallbacksAndMessages(this);
    }

    @Override // defpackage.cj9
    public final boolean isDisposed() {
        return this.c;
    }
}
