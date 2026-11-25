package defpackage;

import android.media.MediaCodec;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class d170 {
    public static final ArrayDeque g = new ArrayDeque();
    public static final Object h = new Object();
    public final MediaCodec a;
    public final HandlerThread b;
    public ox c;
    public final AtomicReference d;
    public final eig e;
    public boolean f;

    public d170(MediaCodec mediaCodec, HandlerThread handlerThread) {
        eig eigVar = new eig((byte) 15, false);
        this.a = mediaCodec;
        this.b = handlerThread;
        this.e = eigVar;
        this.d = new AtomicReference();
    }

    public static c170 c() {
        ArrayDeque arrayDeque = g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new c170();
                }
                return (c170) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a() {
        eig eigVar = this.e;
        if (this.f) {
            try {
                ox oxVar = this.c;
                if (oxVar == null) {
                    throw null;
                }
                oxVar.removeCallbacksAndMessages(null);
                synchronized (eigVar) {
                    eigVar.c = false;
                }
                ox oxVar2 = this.c;
                if (oxVar2 == null) {
                    throw null;
                }
                oxVar2.obtainMessage(3).sendToTarget();
                synchronized (eigVar) {
                    while (!eigVar.c) {
                        eigVar.wait();
                    }
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                bwm.r(e);
            }
        }
    }

    public final void b() {
        RuntimeException runtimeException = (RuntimeException) this.d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }
}
