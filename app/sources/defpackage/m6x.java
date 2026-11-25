package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m6x implements Runnable {
    public static final Object i = new Object();
    public final Executor b;
    public final pgn c;
    public final AtomicReference e;
    public final AtomicBoolean d = new AtomicBoolean(true);
    public Object f = i;
    public int g = -1;
    public boolean h = false;

    public m6x(AtomicReference atomicReference, Executor executor, pgn pgnVar) {
        this.e = atomicReference;
        this.b = executor;
        this.c = pgnVar;
    }

    public final void a(int i2) {
        synchronized (this) {
            try {
                if (this.d.get()) {
                    if (i2 <= this.g) {
                        return;
                    }
                    this.g = i2;
                    if (this.h) {
                        return;
                    }
                    this.h = true;
                    try {
                        this.b.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.h = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this) {
            try {
                if (!this.d.get()) {
                    this.h = false;
                    return;
                }
                Object obj = this.e.get();
                int i2 = this.g;
                while (true) {
                    if (!Objects.equals(this.f, obj)) {
                        this.f = obj;
                        boolean z = obj instanceof zu2;
                        pgn pgnVar = this.c;
                        if (z) {
                            pgnVar.onError(null);
                        } else {
                            pgnVar.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i2 == this.g || !this.d.get()) {
                                break;
                                break;
                            } else {
                                obj = this.e.get();
                                i2 = this.g;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.h = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
