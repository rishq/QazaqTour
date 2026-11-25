package defpackage;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rgf implements tsw {
    public byte b;
    public final j1s c;
    public final Inflater d;
    public final ikg e;
    public final CRC32 f;

    public rgf(tsw tswVar) {
        tswVar.getClass();
        j1s j1sVar = new j1s(tswVar);
        this.c = j1sVar;
        Inflater inflater = new Inflater(true);
        this.d = inflater;
        this.e = new ikg(j1sVar, inflater);
        this.f = new CRC32();
    }

    public static void a(int i, int i2, String str) throws IOException {
        if (i2 == i) {
            return;
        }
        StringBuilder sbV = d6e.v(str, ": actual 0x");
        sbV.append(StringsKt.X(o41.f0(i2), 8, '0'));
        sbV.append(" != expected 0x");
        sbV.append(StringsKt.X(o41.f0(i), 8, '0'));
        throw new IOException(sbV.toString());
    }

    public final void b(fm3 fm3Var, long j, long j2) {
        pbv pbvVar = fm3Var.b;
        pbvVar.getClass();
        while (true) {
            long j3 = pbvVar.c - pbvVar.b;
            if (j < j3) {
                break;
            }
            j -= j3;
            pbvVar = pbvVar.f;
            pbvVar.getClass();
        }
        while (j2 > 0) {
            int i = (int) (((long) pbvVar.b) + j);
            int iMin = (int) Math.min(pbvVar.c - i, j2);
            this.f.update(pbvVar.a, i, iMin);
            j2 -= (long) iMin;
            pbvVar = pbvVar.f;
            pbvVar.getClass();
            j = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e.close();
    }

    @Override // defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        byte b;
        rgf rgfVar = this;
        j1s j1sVar = rgfVar.c;
        fm3 fm3Var2 = j1sVar.c;
        fm3Var.getClass();
        if (j < 0) {
            wg3.l(d6e.i(j, "byteCount < 0: "));
            return 0L;
        }
        if (j == 0) {
            return 0L;
        }
        byte b2 = rgfVar.b;
        CRC32 crc32 = rgfVar.f;
        if (b2 == 0) {
            j1sVar.n(10L);
            byte bF = fm3Var2.f(3L);
            boolean z = ((bF >> 1) & 1) == 1;
            if (z) {
                rgfVar.b(fm3Var2, 0L, 10L);
            }
            a(8075, j1sVar.readShort(), "ID1ID2");
            j1sVar.skip(8L);
            if (((bF >> 2) & 1) == 1) {
                j1sVar.n(2L);
                if (z) {
                    b(fm3Var2, 0L, 2L);
                }
                long jQ = fm3Var2.q() & 65535;
                j1sVar.n(jQ);
                if (z) {
                    b(fm3Var2, 0L, jQ);
                }
                j1sVar.skip(jQ);
            }
            if (((bF >> 3) & 1) == 1) {
                long jA = j1sVar.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    k530.g();
                    return 0L;
                }
                if (z) {
                    b(fm3Var2, 0L, jA + 1);
                }
                j1sVar.skip(jA + 1);
            }
            if (((bF >> 4) & 1) == 1) {
                long jA2 = j1sVar.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    k530.g();
                    return 0L;
                }
                if (z) {
                    rgfVar = this;
                    rgfVar.b(fm3Var2, 0L, jA2 + 1);
                } else {
                    rgfVar = this;
                }
                j1sVar.skip(jA2 + 1);
            } else {
                rgfVar = this;
            }
            if (z) {
                a(j1sVar.f(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            rgfVar.b = (byte) 1;
            b2 = 1;
        }
        if (b2 == 1) {
            long j2 = fm3Var.c;
            long j3 = rgfVar.e.read(fm3Var, j);
            if (j3 != -1) {
                rgfVar.b(fm3Var, j2, j3);
                return j3;
            }
            b = 2;
            rgfVar.b = (byte) 2;
            b2 = 2;
        } else {
            b = 2;
        }
        if (b2 == b) {
            a(j1sVar.c(), (int) crc32.getValue(), "CRC");
            a(j1sVar.c(), (int) rgfVar.d.getBytesWritten(), "ISIZE");
            rgfVar.b = (byte) 3;
            if (!j1sVar.x0()) {
                k530.n("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.c.b.timeout();
    }
}
