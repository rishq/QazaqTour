package defpackage;

import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kh40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vh40 c;
    public final /* synthetic */ hh40 d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ long f;
    public final /* synthetic */ wh40 g;

    public /* synthetic */ kh40(wh40 wh40Var, vh40 vh40Var, hh40 hh40Var, ArrayList arrayList, long j, byte b) {
        this.b = b;
        this.g = wh40Var;
        this.c = vh40Var;
        this.d = hh40Var;
        this.e = arrayList;
        this.f = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                wh40 wh40Var = this.g;
                vh40 vh40Var = this.c;
                hh40 hh40Var = this.d;
                ArrayList arrayList = this.e;
                long j = this.f;
                zvz.N("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
                synchronized (wh40Var.a) {
                    try {
                        zvz.N("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                        if (((AtomicInteger) vh40Var.b).get() != -1 && ((AtomicInteger) vh40Var.b).get() != 1) {
                            qa40 qa40Var = xa40.s7;
                            qb40 qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                vh40Var.C("SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener", new TimeoutException("Unable to receive /jsLoaded GMSG."));
                            } else {
                                vh40Var.B();
                            }
                            qp40.f.execute(new jh40(hh40Var, (byte) 0));
                            String strValueOf = String.valueOf(qb40Var.c.a(xa40.b));
                            int i = ((AtomicInteger) vh40Var.b).get();
                            byte b = wh40Var.g;
                            String strValueOf2 = String.valueOf(arrayList.get(0));
                            g470.A.getClass();
                            zvz.N("Could not receive /jsLoaded in " + strValueOf + " ms. JS engine session reference status(onEngLoadedTimeout) is " + i + ". Update status(onEngLoadedTimeout) is " + ((int) b) + ". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is " + strValueOf2 + " ms. Total latency(onEngLoadedTimeout) is " + (System.currentTimeMillis() - j) + " ms. Rejecting.");
                            zvz.N("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                            return;
                        }
                        zvz.N("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                zvz.N("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
                synchronized (this.g.a) {
                    try {
                        zvz.N("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                        if (((AtomicInteger) this.c.b).get() != -1 && ((AtomicInteger) this.c.b).get() != 1) {
                            qa40 qa40Var2 = xa40.s7;
                            qb40 qb40Var2 = qb40.d;
                            boolean zBooleanValue = ((Boolean) qb40Var2.c.a(qa40Var2)).booleanValue();
                            vh40 vh40Var2 = this.c;
                            if (zBooleanValue) {
                                vh40Var2.C("SdkJavascriptFactory.loadJavascriptEngine.Runnable", new TimeoutException("Unable to fully load JS engine."));
                            } else {
                                vh40Var2.B();
                            }
                            qp40.f.execute(new jh40(this.d, (byte) 1));
                            String strValueOf3 = String.valueOf(qb40Var2.c.a(xa40.c));
                            int i2 = ((AtomicInteger) this.c.b).get();
                            byte b2 = this.g.g;
                            String strConcat = this.e.isEmpty() ? ". Still waiting for the engine to be loaded" : ". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ".concat(String.valueOf(this.e.get(0)));
                            g470.A.getClass();
                            zvz.N("Could not finish the full JS engine loading in " + strValueOf3 + " ms. JS engine session reference status(fullLoadTimeout) is " + i2 + ". Update status(fullLoadTimeout) is " + ((int) b2) + strConcat + " ms. Total latency(fullLoadTimeout) is " + (System.currentTimeMillis() - this.f) + " ms at timeout. Rejecting.");
                            zvz.N("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                            return;
                        }
                        zvz.N("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }
}
