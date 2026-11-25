package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e130 implements Closeable {
    public final xm3 b;
    public final Random c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final fm3 h;
    public boolean i;
    public l1l j;
    public final fm3 g = new fm3();
    public final byte[] k = new byte[4];
    public final bm3 l = new bm3();

    public e130(xm3 xm3Var, Random random, boolean z, boolean z2, long j) {
        this.b = xm3Var;
        this.c = random;
        this.d = z;
        this.e = z2;
        this.f = j;
        this.h = xm3Var.getBuffer();
    }

    public final void a(int i, cs3 cs3Var) {
        if (this.i) {
            k530.n("closed");
            return;
        }
        int iD = cs3Var.d();
        if (iD > 125) {
            k530.l("Payload size must be less than or equal to 125");
            return;
        }
        fm3 fm3Var = this.h;
        fm3Var.H(i | 128);
        fm3Var.H(iD | 128);
        byte[] bArr = this.k;
        bArr.getClass();
        this.c.nextBytes(bArr);
        fm3Var.m417write(bArr, 0, bArr.length);
        if (iD > 0) {
            long j = fm3Var.c;
            fm3Var.G(cs3Var);
            bm3 bm3Var = this.l;
            bm3Var.getClass();
            fm3Var.j(bm3Var);
            bm3Var.b(j);
            b3j.Q(bm3Var, bArr);
            bm3Var.close();
        }
        this.b.flush();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    public final void b(int i, cs3 cs3Var) throws IOException {
        byte[] bArr;
        if (this.i) {
            k530.n("closed");
            return;
        }
        fm3 fm3Var = this.g;
        fm3Var.G(cs3Var);
        int i2 = i | 128;
        if (this.d && cs3Var.b.length >= this.f) {
            l1l l1lVar = this.j;
            if (l1lVar == null) {
                l1lVar = new l1l(this.e, (byte) 0);
                this.j = l1lVar;
            }
            nt8 nt8Var = (nt8) l1lVar.f;
            fm3 fm3Var2 = l1lVar.d;
            if (fm3Var2.c != 0) {
                k530.l("Failed requirement.");
                return;
            }
            if (l1lVar.c) {
                ((Deflater) l1lVar.e).reset();
            }
            nt8Var.S(fm3Var, fm3Var.c);
            nt8Var.flush();
            cs3 cs3Var2 = m1l.a;
            if (fm3Var2.i(fm3Var2.c - ((long) cs3Var2.b.length), cs3Var2)) {
                long j = fm3Var2.c - 4;
                bm3 bm3VarJ = fm3Var2.j(o41.a);
                try {
                    bm3VarJ.a(j);
                    bm3VarJ.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(bm3VarJ, th);
                        throw th2;
                    }
                }
            } else {
                fm3Var2.H(0);
            }
            fm3Var.S(fm3Var2, fm3Var2.c);
            i2 = i | 192;
        }
        long j2 = fm3Var.c;
        fm3 fm3Var3 = this.h;
        fm3Var3.H(i2);
        if (j2 > 125) {
            if (j2 <= 65535) {
                fm3Var3.H(254);
                fm3Var3.R((int) j2);
            } else {
                fm3Var3.H(255);
                pbv pbvVarE = fm3Var3.E(8);
                byte[] bArr2 = pbvVarE.a;
                int i3 = pbvVarE.c;
                bArr2[i3] = (byte) ((j2 >>> 56) & 255);
                bArr2[i3 + 1] = (byte) ((j2 >>> 48) & 255);
                bArr2[i3 + 2] = (byte) ((j2 >>> 40) & 255);
                bArr2[i3 + 3] = (byte) ((j2 >>> 32) & 255);
                bArr2[i3 + 4] = (byte) ((j2 >>> 24) & 255);
                bArr2[i3 + 5] = (byte) ((j2 >>> 16) & 255);
                bArr2[i3 + 6] = (byte) ((j2 >>> 8) & 255);
                bArr2[i3 + 7] = (byte) (j2 & 255);
                pbvVarE.c = i3 + 8;
                fm3Var3.c += 8;
            }
            bArr = this.k;
            bArr.getClass();
            this.c.nextBytes(bArr);
            fm3Var3.m417write(bArr, 0, bArr.length);
            if (j2 > r7) {
                bm3 bm3Var = this.l;
                bm3Var.getClass();
                fm3Var.j(bm3Var);
                bm3Var.b(0L);
                b3j.Q(bm3Var, bArr);
                bm3Var.close();
            }
            fm3Var3.S(fm3Var, j2);
            this.b.k();
        }
        fm3Var3.H(((int) j2) | 128);
        bArr = this.k;
        bArr.getClass();
        this.c.nextBytes(bArr);
        fm3Var3.m417write(bArr, 0, bArr.length);
        if (j2 > r7) {
            bm3 bm3Var2 = this.l;
            bm3Var2.getClass();
            fm3Var.j(bm3Var2);
            bm3Var2.b(0L);
            b3j.Q(bm3Var2, bArr);
            bm3Var2.close();
        }
        fm3Var3.S(fm3Var, j2);
        this.b.k();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l1l l1lVar = this.j;
        if (l1lVar != null) {
            l1lVar.close();
        }
    }
}
