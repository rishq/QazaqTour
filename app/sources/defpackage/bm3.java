package defpackage;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bm3 implements Closeable {
    public fm3 b;
    public boolean c;
    public pbv d;
    public byte[] f;
    public long e = -1;
    public int g = -1;
    public int h = -1;

    public final void a(long j) {
        fm3 fm3Var = this.b;
        if (fm3Var == null) {
            k530.f("not attached to a buffer");
            return;
        }
        if (!this.c) {
            k530.f("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j2 = fm3Var.c;
        if (j <= j2) {
            if (j < 0) {
                wg3.l(d6e.i(j, "newSize < 0: "));
                return;
            }
            long j3 = j2 - j;
            while (j3 > 0) {
                pbv pbvVar = fm3Var.b;
                pbvVar.getClass();
                pbv pbvVar2 = pbvVar.g;
                pbvVar2.getClass();
                int i = pbvVar2.c;
                long j4 = i - pbvVar2.b;
                if (j4 > j3) {
                    pbvVar2.c = i - ((int) j3);
                    break;
                } else {
                    fm3Var.b = pbvVar2.a();
                    vcv.a(pbvVar2);
                    j3 -= j4;
                }
            }
            this.d = null;
            this.e = j;
            this.f = null;
            this.g = -1;
            this.h = -1;
        } else if (j > j2) {
            long j5 = j - j2;
            int i2 = 1;
            boolean z = true;
            for (long j6 = 0; j5 > j6; j6 = 0) {
                pbv pbvVarE = fm3Var.E(i2);
                int iMin = (int) Math.min(j5, 8192 - pbvVarE.c);
                int i3 = pbvVarE.c + iMin;
                pbvVarE.c = i3;
                j5 -= (long) iMin;
                if (z) {
                    this.d = pbvVarE;
                    this.e = j2;
                    this.f = pbvVarE.a;
                    this.g = i3 - iMin;
                    this.h = i3;
                    z = false;
                }
                i2 = 1;
            }
        }
        fm3Var.c = j;
    }

    public final int b(long j) {
        fm3 fm3Var = this.b;
        if (fm3Var == null) {
            k530.f("not attached to a buffer");
            return 0;
        }
        if (j >= -1) {
            long j2 = fm3Var.c;
            if (j <= j2) {
                if (j == -1 || j == j2) {
                    this.d = null;
                    this.e = j;
                    this.f = null;
                    this.g = -1;
                    this.h = -1;
                    return -1;
                }
                pbv pbvVar = fm3Var.b;
                pbv pbvVar2 = this.d;
                long j3 = 0;
                if (pbvVar2 != null) {
                    long j4 = this.e - ((long) (this.g - pbvVar2.b));
                    if (j4 > j) {
                        pbvVar2 = pbvVar;
                        pbvVar = pbvVar2;
                        j2 = j4;
                    } else {
                        j3 = j4;
                    }
                } else {
                    pbvVar2 = pbvVar;
                }
                if (j2 - j > j - j3) {
                    while (true) {
                        pbvVar2.getClass();
                        long j5 = ((long) (pbvVar2.c - pbvVar2.b)) + j3;
                        if (j < j5) {
                            break;
                        }
                        pbvVar2 = pbvVar2.f;
                        j3 = j5;
                    }
                } else {
                    while (j2 > j) {
                        pbvVar.getClass();
                        pbvVar = pbvVar.g;
                        pbvVar.getClass();
                        j2 -= (long) (pbvVar.c - pbvVar.b);
                    }
                    pbvVar2 = pbvVar;
                    j3 = j2;
                }
                if (this.c) {
                    pbvVar2.getClass();
                    if (pbvVar2.d) {
                        byte[] bArr = pbvVar2.a;
                        pbv pbvVar3 = new pbv(Arrays.copyOf(bArr, bArr.length), pbvVar2.b, pbvVar2.c, false, true);
                        if (fm3Var.b == pbvVar2) {
                            fm3Var.b = pbvVar3;
                        }
                        pbvVar2.b(pbvVar3);
                        pbv pbvVar4 = pbvVar3.g;
                        pbvVar4.getClass();
                        pbvVar4.a();
                        pbvVar2 = pbvVar3;
                    }
                }
                this.d = pbvVar2;
                this.e = j;
                pbvVar2.getClass();
                this.f = pbvVar2.a;
                int i = pbvVar2.b + ((int) (j - j3));
                this.g = i;
                int i2 = pbvVar2.c;
                this.h = i2;
                return i2 - i;
            }
        }
        StringBuilder sbP = fbu.p(j, "offset=", " > size=");
        sbP.append(fm3Var.c);
        throw new ArrayIndexOutOfBoundsException(sbP.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b == null) {
            k530.f("not attached to a buffer");
            return;
        }
        this.b = null;
        this.d = null;
        this.e = -1L;
        this.f = null;
        this.g = -1;
        this.h = -1;
    }
}
