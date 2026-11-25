package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gif extends qvu {
    public final Handler c;

    public gif(Handler handler) {
        this.c = handler;
    }

    @Override // defpackage.qvu
    public final pvu b() {
        return new eif(this.c);
    }

    @Override // defpackage.qvu
    public final cj9 d(Runnable runnable, long j, TimeUnit timeUnit) {
        if (timeUnit == null) {
            k530.j("unit == null");
            return null;
        }
        Handler handler = this.c;
        fif fifVar = new fif(handler, runnable);
        handler.sendMessageDelayed(Message.obtain(handler, fifVar), timeUnit.toMillis(j));
        return fifVar;
    }
}
