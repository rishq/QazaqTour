package defpackage;

import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ol5 implements evw {
    public final List a;
    public final e0t b;
    public final yks c;

    public ol5(List list, e0t e0tVar) {
        list.getClass();
        e0tVar.getClass();
        this.a = list;
        this.b = e0tVar;
        this.c = new yks();
    }

    @Override // defpackage.evw
    public final void a(w0s w0sVar, qi6 qi6Var) {
        qi6Var.getClass();
        ReentrantReadWriteLock reentrantReadWriteLock = this.c.a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            v5g.B(this.a, this.b, new nb4((Object) w0sVar, (Object) qi6Var, (byte) 11));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.evw
    public final void b(w0s w0sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.c.a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            v5g.B(this.a, this.b, new z64(w0sVar, (byte) 8));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.evw
    public final void c(a1s a1sVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.c.a;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            v5g.B(this.a, this.b, new z64(a1sVar, (byte) 9));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // defpackage.evw
    public final boolean l() {
        return true;
    }

    @Override // defpackage.evw
    public final boolean x() {
        return true;
    }
}
