package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b82 extends Thread {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ b82(Runnable runnable, String str) {
        super(runnable, str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        switch (this.b) {
            case 0:
                break;
            case 1:
            default:
                super.run();
                return;
            case 2:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
                break;
        }
        while (true) {
            try {
                ReentrantLock reentrantLock = e82.h;
                reentrantLock.lock();
                try {
                    e82 e82VarX = al6.X();
                    if (e82VarX == e82.l) {
                        e82.l = null;
                        reentrantLock.unlock();
                        return;
                    } else {
                        Unit unit = Unit.a;
                        reentrantLock.unlock();
                        if (e82VarX != null) {
                            e82VarX.k();
                        }
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused2) {
                continue;
            }
        }
    }

    public /* synthetic */ b82(String str) {
        super(str);
    }

    public /* synthetic */ b82(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
