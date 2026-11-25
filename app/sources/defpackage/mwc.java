package defpackage;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mwc implements tsw {
    public final bch b;
    public long c;
    public boolean d;

    public mwc(bch bchVar, long j) {
        this.b = bchVar;
        this.c = j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) {
        long j2;
        long j3;
        int i;
        fm3Var.getClass();
        if (this.d) {
            k530.f("closed");
            return 0L;
        }
        bch bchVar = this.b;
        long j4 = this.c;
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        long j5 = j + j4;
        long j6 = j4;
        while (true) {
            if (j6 < j5) {
                pbv pbvVarE = fm3Var.E(1);
                byte[] bArr = pbvVarE.a;
                int i2 = pbvVarE.c;
                j2 = -1;
                int iMin = (int) Math.min(j5 - j6, 8192 - i2);
                synchronized (bchVar) {
                    bArr.getClass();
                    bchVar.f.seek(j6);
                    i = 0;
                    while (true) {
                        if (i < iMin) {
                            int i3 = bchVar.f.read(bArr, i2, iMin - i);
                            if (i3 != -1) {
                                i += i3;
                            } else if (i == 0) {
                                i = -1;
                                break;
                            }
                        }
                        break;
                    }
                }
                if (i == -1) {
                    if (pbvVarE.b == pbvVarE.c) {
                        fm3Var.b = pbvVarE.a();
                        vcv.a(pbvVarE);
                    }
                    if (j4 == j6) {
                        j3 = -1;
                        break;
                    }
                } else {
                    pbvVarE.c += i;
                    long j7 = i;
                    j6 += j7;
                    fm3Var.c += j7;
                }
            } else {
                j2 = -1;
            }
            j3 = j6 - j4;
            break;
        }
        if (j3 != j2) {
            this.c += j3;
        }
        return j3;
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return evy.d;
    }
}
