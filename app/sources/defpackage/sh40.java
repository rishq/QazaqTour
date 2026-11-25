package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sh40 implements jf40 {
    public final /* synthetic */ long b;
    public final /* synthetic */ vh40 c;
    public final /* synthetic */ hh40 d;
    public final /* synthetic */ wh40 e;

    public sh40(wh40 wh40Var, long j, vh40 vh40Var, hh40 hh40Var) {
        this.b = j;
        this.c = vh40Var;
        this.d = hh40Var;
        this.e = wh40Var;
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        g470.A.getClass();
        zvz.N("onGmsg /jsLoaded. JsLoaded latency is " + (System.currentTimeMillis() - this.b) + " ms.");
        zvz.N("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        synchronized (this.e.a) {
            zvz.N("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            if (((AtomicInteger) this.c.b).get() != -1 && ((AtomicInteger) this.c.b).get() != 1) {
                this.e.g = (byte) 0;
                hh40 hh40Var = this.d;
                hh40Var.k("/log", if40.g);
                hh40Var.k("/result", if40.o);
                ((sp40) this.c.a).a(this.d);
                this.e.f = this.c;
                zvz.N("Successfully loaded JS Engine.");
                zvz.N("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            zvz.N("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
