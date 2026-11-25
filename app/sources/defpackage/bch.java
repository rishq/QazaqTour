package defpackage;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bch implements Closeable {
    public final boolean b;
    public boolean c;
    public int d;
    public final ReentrantLock e = new ReentrantLock();
    public final RandomAccessFile f;

    public bch(boolean z, RandomAccessFile randomAccessFile) {
        this.b = z;
        this.f = randomAccessFile;
    }

    public static lwc a(bch bchVar) {
        if (!bchVar.b) {
            k530.f("file handle is read-only");
            return null;
        }
        ReentrantLock reentrantLock = bchVar.e;
        reentrantLock.lock();
        try {
            if (bchVar.c) {
                throw new IllegalStateException("closed");
            }
            bchVar.d++;
            reentrantLock.unlock();
            return new lwc(bchVar);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final mwc b(long j) {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            this.d++;
            reentrantLock.unlock();
            return new mwc(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.c) {
                reentrantLock.unlock();
                return;
            }
            this.c = true;
            if (this.d != 0) {
                reentrantLock.unlock();
                return;
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            synchronized (this) {
                this.f.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void flush() {
        if (!this.b) {
            k530.f("file handle is read-only");
            return;
        }
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            synchronized (this) {
                this.f.getFD().sync();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.c) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
