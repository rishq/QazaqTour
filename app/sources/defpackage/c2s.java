package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class c2s implements ssw {
    public final nzr b;
    public boolean c;
    public final em3 d;

    public c2s(nzr nzrVar) {
        nzrVar.getClass();
        this.b = nzrVar;
        this.d = new em3();
    }

    @Override // defpackage.ssw
    public final long K(mzr mzrVar) {
        em3 em3Var;
        mzrVar.getClass();
        long j = 0;
        while (true) {
            nzr nzrVar = this.b;
            em3Var = this.d;
            if (nzrVar.readAtMostTo(em3Var, 8192L) == -1) {
                break;
            }
            long jA = em3Var.a();
            if (jA > 0) {
                j += jA;
                mzrVar.write(em3Var, jA);
            }
        }
        long j2 = em3Var.d;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        mzrVar.write(em3Var, j2);
        return j3;
    }

    @Override // defpackage.ssw
    public final void O0(mzr mzrVar, long j) throws EOFException {
        em3 em3Var = this.d;
        mzrVar.getClass();
        try {
            n(j);
            em3Var.O0(mzrVar, j);
        } catch (EOFException e) {
            mzrVar.write(em3Var, em3Var.d);
            throw e;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        em3 em3Var = this.d;
        em3Var.skip(em3Var.d);
    }

    @Override // defpackage.ssw
    public final em3 getBuffer() {
        return this.d;
    }

    @Override // defpackage.ssw
    public final void n(long j) throws EOFException {
        if (!request(j)) {
            throw new EOFException(d6e.j(j, "Source doesn't contain required number of bytes (", ")."));
        }
    }

    @Override // defpackage.ssw
    public final c2s peek() {
        if (!this.c) {
            return new c2s(new jup(this));
        }
        k530.f("Source is closed.");
        return null;
    }

    @Override // defpackage.nzr
    public final long readAtMostTo(em3 em3Var, long j) {
        em3Var.getClass();
        if (this.c) {
            k530.f("Source is closed.");
            return 0L;
        }
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount: "));
            return 0L;
        }
        em3 em3Var2 = this.d;
        if (em3Var2.d == 0 && this.b.readAtMostTo(em3Var2, 8192L) == -1) {
            return -1L;
        }
        return em3Var2.readAtMostTo(em3Var, Math.min(j, em3Var2.d));
    }

    @Override // defpackage.ssw
    public final byte readByte() throws EOFException {
        n(1L);
        return this.d.readByte();
    }

    @Override // defpackage.ssw
    public final int readInt() throws EOFException {
        n(4L);
        return this.d.readInt();
    }

    @Override // defpackage.ssw
    public final long readLong() throws EOFException {
        n(8L);
        return this.d.readLong();
    }

    @Override // defpackage.ssw
    public final short readShort() throws EOFException {
        n(2L);
        return this.d.readShort();
    }

    @Override // defpackage.ssw
    public final boolean request(long j) {
        em3 em3Var;
        if (this.c) {
            k530.f("Source is closed.");
            return false;
        }
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount: "));
            return false;
        }
        do {
            em3Var = this.d;
            if (em3Var.d >= j) {
                return true;
            }
        } while (this.b.readAtMostTo(em3Var, 8192L) != -1);
        return false;
    }

    public final String toString() {
        return "buffered(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.ssw
    public final boolean x0() {
        if (this.c) {
            k530.f("Source is closed.");
            return false;
        }
        em3 em3Var = this.d;
        return em3Var.x0() && this.b.readAtMostTo(em3Var, 8192L) == -1;
    }

    @Override // defpackage.ssw
    public final int z0(byte[] bArr, int i, int i2) {
        bArr.getClass();
        eg4.A(bArr.length, i, i2);
        em3 em3Var = this.d;
        if (em3Var.d == 0 && this.b.readAtMostTo(em3Var, 8192L) == -1) {
            return -1;
        }
        return em3Var.z0(bArr, i, ((int) Math.min(i2 - i, em3Var.d)) + i);
    }
}
