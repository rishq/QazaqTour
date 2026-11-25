package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class lwc implements ygw {
    public final bch b;
    public long c;
    public boolean d;

    public lwc(bch bchVar) {
        bchVar.getClass();
        this.b = bchVar;
        this.c = 0L;
    }

    @Override // defpackage.ygw
    public final void S(fm3 fm3Var, long j) {
        fm3Var.getClass();
        if (this.d) {
            k530.f("closed");
            return;
        }
        bch bchVar = this.b;
        long j2 = this.c;
        bchVar.getClass();
        o41.h(fm3Var.c, 0L, j);
        long j3 = j2 + j;
        while (j2 < j3) {
            pbv pbvVar = fm3Var.b;
            pbvVar.getClass();
            int iMin = (int) Math.min(j3 - j2, pbvVar.c - pbvVar.b);
            byte[] bArr = pbvVar.a;
            int i = pbvVar.b;
            synchronized (bchVar) {
                bArr.getClass();
                bchVar.f.seek(j2);
                bchVar.f.write(bArr, i, iMin);
            }
            int i2 = pbvVar.b + iMin;
            pbvVar.b = i2;
            long j4 = iMin;
            j2 += j4;
            fm3Var.c -= j4;
            if (i2 == pbvVar.c) {
                fm3Var.b = pbvVar.a();
                vcv.a(pbvVar);
            }
        }
        this.c += j;
    }

    @Override // defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        bch bchVar = this.b;
        if (this.d) {
            return;
        }
        this.d = true;
        ReentrantLock reentrantLock = bchVar.e;
        reentrantLock.lock();
        try {
            int i = bchVar.d - 1;
            bchVar.d = i;
            if (i == 0 && bchVar.c) {
                Unit unit = Unit.a;
                reentrantLock.unlock();
                synchronized (bchVar) {
                    bchVar.f.close();
                }
                return;
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // defpackage.ygw, java.io.Flushable
    public final void flush() {
        if (this.d) {
            k530.f("closed");
            return;
        }
        bch bchVar = this.b;
        synchronized (bchVar) {
            bchVar.f.getFD().sync();
        }
    }

    @Override // defpackage.ygw
    public final evy timeout() {
        return evy.d;
    }
}
