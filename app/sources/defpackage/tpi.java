package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tpi {
    public final Executor a;
    public volatile rpi b;

    public tpi(Looper looper, Object obj, String str) {
        this.a = new bif(looper);
        cn1.y(obj, "Listener must not be null");
        cn1.u(str);
        this.b = new rpi(obj, str);
    }

    public final void a(spi spiVar) {
        this.a.execute(new d660(this, spiVar, (byte) 14));
    }

    public tpi(Object obj, String str, Executor executor) {
        cn1.y(executor, "Executor must not be null");
        this.a = executor;
        cn1.y(obj, "Listener must not be null");
        cn1.u(str);
        this.b = new rpi(obj, str);
    }
}
