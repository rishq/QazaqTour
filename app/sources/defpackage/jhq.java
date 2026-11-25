package defpackage;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jhq {
    public final Object a;
    public Looper b;
    public HandlerThread c;
    public int d;

    public jhq(byte b) {
        switch (b) {
            case 1:
                this.a = new Object();
                this.b = null;
                this.c = null;
                this.d = 0;
                break;
            default:
                this.a = new Object();
                this.b = null;
                this.c = null;
                this.d = 0;
                break;
        }
    }

    public void a() {
        HandlerThread handlerThread;
        synchronized (this.a) {
            try {
                ln1.F(this.d > 0);
                int i = this.d - 1;
                this.d = i;
                if (i == 0 && (handlerThread = this.c) != null) {
                    handlerThread.quit();
                    this.c = null;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        HandlerThread handlerThread;
        synchronized (this.a) {
            try {
                i150.f(this.d > 0);
                int i = this.d - 1;
                this.d = i;
                if (i == 0 && (handlerThread = this.c) != null) {
                    handlerThread.quit();
                    this.c = null;
                    this.b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
