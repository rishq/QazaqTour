package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class imv implements Executor {
    public final /* synthetic */ byte b;
    public final Executor c;
    public final ArrayDeque d;
    public Runnable e;
    public final Object f;

    public imv(Executor executor, byte b) {
        this.b = b;
        switch (b) {
            case 1:
                executor.getClass();
                this.c = executor;
                this.d = new ArrayDeque();
                this.f = new Object();
                break;
            default:
                this.c = executor;
                this.d = new ArrayDeque();
                this.f = new Object();
                break;
        }
    }

    public final void a() {
        switch (this.b) {
            case 0:
                Runnable runnable = (Runnable) this.d.poll();
                this.e = runnable;
                if (runnable != null) {
                    this.c.execute(runnable);
                    return;
                }
                return;
            default:
                synchronized (this.f) {
                    try {
                        Object objPoll = this.d.poll();
                        Runnable runnable2 = (Runnable) objPoll;
                        this.e = runnable2;
                        if (objPoll != null) {
                            this.c.execute(runnable2);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.b) {
            case 0:
                synchronized (this.f) {
                    try {
                        this.d.add(new g050(this, runnable, (byte) 5));
                        if (this.e == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                runnable.getClass();
                synchronized (this.f) {
                    try {
                        this.d.offer(new w0v(runnable, this, HttpConstants.CR));
                        if (this.e == null) {
                            a();
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
