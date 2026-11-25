package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a2s implements zgw {
    public final mzr b;
    public boolean c;
    public final em3 d = new em3();

    public a2s(mzr mzrVar) {
        this.b = mzrVar;
    }

    @Override // defpackage.zgw
    public final void A(ssw sswVar, long j) throws EOFException {
        if (this.c) {
            k530.f("Sink is closed.");
            return;
        }
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount: "));
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            long atMostTo = sswVar.readAtMostTo(this.d, j2);
            if (atMostTo == -1) {
                throw new EOFException(d6e.r(fbu.p(j, "Source exhausted before reading ", " bytes from it (number of bytes read: "), ").", j - j2));
            }
            j2 -= atMostTo;
            U();
        }
    }

    @Override // defpackage.zgw
    public final void A0(byte b) {
        if (this.c) {
            k530.f("Sink is closed.");
        } else {
            this.d.A0(b);
            U();
        }
    }

    @Override // defpackage.zgw
    public final void U() {
        if (this.c) {
            k530.f("Sink is closed.");
            return;
        }
        em3 em3Var = this.d;
        long jA = em3Var.a();
        if (jA > 0) {
            this.b.write(em3Var, jA);
        }
    }

    @Override // defpackage.zgw
    public final long V(nzr nzrVar) {
        nzrVar.getClass();
        long j = 0;
        if (this.c) {
            k530.f("Sink is closed.");
            return 0L;
        }
        while (true) {
            long atMostTo = nzrVar.readAtMostTo(this.d, 8192L);
            if (atMostTo == -1) {
                return j;
            }
            j += atMostTo;
            U();
        }
    }

    @Override // defpackage.mzr, java.lang.AutoCloseable
    public final void close() throws Throwable {
        mzr mzrVar = this.b;
        if (this.c) {
            return;
        }
        em3 em3Var = this.d;
        long j = em3Var.d;
        if (j > 0) {
            mzrVar.write(em3Var, j);
        }
        th = null;
        try {
            mzrVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.mzr, java.io.Flushable
    public final void flush() {
        if (this.c) {
            k530.f("Sink is closed.");
            return;
        }
        em3 em3Var = this.d;
        long j = em3Var.d;
        mzr mzrVar = this.b;
        if (j > 0) {
            mzrVar.write(em3Var, j);
        }
        mzrVar.flush();
    }

    @Override // defpackage.zgw
    public final em3 getBuffer() {
        return this.d;
    }

    @Override // defpackage.zgw
    public final void s0(short s) {
        if (this.c) {
            k530.f("Sink is closed.");
        } else {
            this.d.s0(s);
            U();
        }
    }

    public final String toString() {
        return "buffered(" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // defpackage.mzr
    public final void write(em3 em3Var, long j) {
        em3Var.getClass();
        if (this.c) {
            k530.f("Sink is closed.");
        } else if (j < 0) {
            wg3.l(d6e.i(j, "byteCount: "));
        } else {
            this.d.write(em3Var, j);
            U();
        }
    }

    @Override // defpackage.zgw
    public final void writeInt(int i) {
        if (this.c) {
            k530.f("Sink is closed.");
        } else {
            this.d.writeInt(i);
            U();
        }
    }

    @Override // defpackage.zgw
    public final void writeLong(long j) {
        if (this.c) {
            k530.f("Sink is closed.");
        } else {
            this.d.writeLong(j);
            U();
        }
    }

    @Override // defpackage.zgw
    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        if (!this.c) {
            eg4.A(bArr.length, i, i2);
            this.d.write(bArr, i, i2);
            U();
            return;
        }
        k530.f("Sink is closed.");
    }
}
