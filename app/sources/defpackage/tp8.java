package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tp8 implements n2o, zw30 {
    public final long b;
    public final long c;
    public byte d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public final Object l;
    public final Object m;

    public tp8(fcx fcxVar, long j, long j2, long j3, long j4, boolean z, boolean z2) {
        i150.d(j >= 0 && j2 > j);
        this.m = fcxVar;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.e = j4;
            this.d = (byte) 4;
        } else {
            this.d = (byte) 0;
        }
        this.l = new m2o((byte) 1);
    }

    @Override // defpackage.zw30
    public /* bridge */ /* synthetic */ rs30 c() {
        if (this.e != 0) {
            return new ww30(this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // defpackage.n2o
    public long d(d7c d7cVar) throws IOException {
        long j;
        long jK;
        m2o m2oVar = (m2o) this.l;
        byte b = this.d;
        long j2 = this.c;
        if (b == 0) {
            long position = d7cVar.getPosition();
            this.f = position;
            this.d = (byte) 1;
            long j3 = j2 - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (b != 1) {
            if (b == 2) {
                if (this.h == this.i) {
                    jK = -1;
                } else {
                    long position2 = d7cVar.getPosition();
                    if (m2oVar.b(d7cVar, this.i)) {
                        m2oVar.a(d7cVar, false);
                        d7cVar.l();
                        long j4 = this.g;
                        long j5 = m2oVar.b;
                        long j6 = j4 - j5;
                        j = 2;
                        int i = m2oVar.d + m2oVar.e;
                        if (0 > j6 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.i = position2;
                                this.k = j5;
                            } else {
                                this.h = d7cVar.getPosition() + ((long) i);
                                this.j = m2oVar.b;
                            }
                            long j7 = this.i;
                            long j8 = this.h;
                            if (j7 - j8 < 100000) {
                                this.i = j8;
                                jK = j8;
                            } else {
                                long position3 = d7cVar.getPosition() - (((long) i) * (j6 <= 0 ? 2L : 1L));
                                long j9 = this.i;
                                long j10 = this.h;
                                jK = va20.k((((j9 - j10) * j6) / (this.k - this.j)) + position3, j10, j9 - 1);
                            }
                        } else {
                            jK = -1;
                        }
                    } else {
                        jK = this.h;
                        if (jK == position2) {
                            k530.n("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (jK != -1) {
                        return jK;
                    }
                    this.d = (byte) 3;
                }
                j = 2;
                if (jK != -1) {
                    return jK;
                }
                this.d = (byte) 3;
            } else {
                if (b != 3) {
                    if (b == 4) {
                        return -1L;
                    }
                    ea20.q();
                    return 0L;
                }
                j = 2;
            }
            while (true) {
                m2oVar.b(d7cVar, -1L);
                m2oVar.a(d7cVar, false);
                if (m2oVar.b > this.g) {
                    d7cVar.l();
                    this.d = (byte) 4;
                    return -(this.j + j);
                }
                d7cVar.H(m2oVar.d + m2oVar.e);
                this.h = d7cVar.getPosition();
                this.j = m2oVar.b;
            }
        }
        m2oVar.a = (short) 0;
        m2oVar.b = 0L;
        m2oVar.c = (short) 0;
        m2oVar.d = 0;
        m2oVar.e = 0;
        if (!m2oVar.b(d7cVar, -1L)) {
            k530.g();
            return 0L;
        }
        m2oVar.a(d7cVar, false);
        d7cVar.H(m2oVar.d + m2oVar.e);
        long j11 = m2oVar.b;
        while ((m2oVar.a & 4) != 4 && m2oVar.b(d7cVar, -1L) && d7cVar.getPosition() < j2 && m2oVar.a(d7cVar, true)) {
            try {
                d7cVar.H(m2oVar.d + m2oVar.e);
                j11 = m2oVar.b;
            } catch (EOFException unused) {
            }
        }
        this.e = j11;
        this.d = (byte) 4;
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00be A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [boolean, int, short] */
    @Override // defpackage.zw30
    public long e(ds30 ds30Var) throws IOException {
        long j;
        ?? r3;
        long j2;
        long j3;
        long jMax;
        long j4;
        m2o m2oVar = (m2o) this.l;
        byte b = this.d;
        long j5 = this.c;
        if (b == 0) {
            j = 0;
            long jD = ds30Var.d();
            this.f = jD;
            this.d = (byte) 1;
            long j6 = (-65307) + j5;
            if (j6 > jD) {
                return j6;
            }
            r3 = 0;
        } else if (b != 1) {
            if (b == 2) {
                long j7 = this.h;
                long j8 = this.i;
                if (j7 == j8) {
                    jMax = -1;
                    j3 = -1;
                } else {
                    long jD2 = ds30Var.d();
                    if (m2oVar.d(ds30Var, j8)) {
                        m2oVar.c(ds30Var, false);
                        ds30Var.j();
                        long j9 = this.g;
                        long j10 = m2oVar.b;
                        long j11 = j9 - j10;
                        j2 = 2;
                        int i = m2oVar.d + m2oVar.e;
                        if (j11 < 0 || j11 >= 72000) {
                            if (j11 < 0) {
                                this.i = jD2;
                                this.k = j10;
                            } else {
                                this.h = ds30Var.d() + ((long) i);
                                this.j = j10;
                            }
                            long j12 = this.i;
                            long j13 = this.h;
                            long j14 = j12 - j13;
                            if (j14 < 100000) {
                                this.i = j13;
                                j3 = -1;
                                jMax = j13;
                            } else {
                                long jD3 = ds30Var.d() - (((long) i) * (j11 <= 0 ? 2L : 1L));
                                j3 = -1;
                                int i2 = vi50.a;
                                jMax = Math.max(j13, Math.min(((j11 * j14) / (this.k - this.j)) + jD3, j12 - 1));
                            }
                        } else {
                            jMax = -1;
                            j3 = -1;
                        }
                    } else {
                        jMax = this.h;
                        if (jMax == jD2) {
                            k530.n("No ogg page can be found.");
                            return 0L;
                        }
                        j3 = -1;
                    }
                    if (jMax != j3) {
                        return jMax;
                    }
                    this.d = (byte) 3;
                    j4 = j3;
                }
                j2 = 2;
                if (jMax != j3) {
                    return jMax;
                }
                this.d = (byte) 3;
                j4 = j3;
            } else {
                if (b != 3) {
                    return -1L;
                }
                j4 = -1;
                j2 = 2;
            }
            while (true) {
                m2oVar.d(ds30Var, j4);
                m2oVar.c(ds30Var, false);
                if (m2oVar.b > this.g) {
                    ds30Var.j();
                    this.d = (byte) 4;
                    return -(this.j + j2);
                }
                ds30Var.z(m2oVar.d + m2oVar.e);
                this.h = ds30Var.d();
                this.j = m2oVar.b;
                j4 = -1;
            }
        } else {
            j = 0;
            r3 = 0;
        }
        m2oVar.a = r3;
        m2oVar.b = j;
        m2oVar.c = r3;
        m2oVar.d = r3;
        m2oVar.e = r3;
        if (!m2oVar.d(ds30Var, -1L)) {
            k530.g();
            return 0L;
        }
        m2oVar.c(ds30Var, r3);
        ds30Var.z(m2oVar.d + m2oVar.e);
        long j15 = m2oVar.b;
        while ((m2oVar.a & 4) != 4 && m2oVar.d(ds30Var, -1L) && ds30Var.d() < j5 && m2oVar.c(ds30Var, true)) {
            try {
                ds30Var.z(m2oVar.d + m2oVar.e);
                j15 = m2oVar.b;
            } catch (EOFException unused) {
            }
        }
        this.e = j15;
        this.d = (byte) 4;
        return this.f;
    }

    @Override // defpackage.n2o
    public vav h() {
        if (this.e != 0) {
            return new sp8(this);
        }
        return null;
    }

    @Override // defpackage.zw30
    public void j(long j) {
        long j2 = this.e - 1;
        int i = vi50.a;
        this.g = Math.max(0L, Math.min(j, j2));
        this.d = (byte) 2;
        this.h = this.b;
        this.i = this.c;
        this.j = 0L;
        this.k = this.e;
    }

    @Override // defpackage.n2o
    public void k(long j) {
        this.g = va20.k(j, 0L, this.e - 1);
        this.d = (byte) 2;
        this.h = this.b;
        this.i = this.c;
        this.j = 0L;
        this.k = this.e;
    }

    public tp8(fcx fcxVar, long j, long j2, long j3, long j4, boolean z) {
        ln1.w(j >= 0 && j2 > j);
        this.m = fcxVar;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.d = (byte) 0;
        } else {
            this.e = j4;
            this.d = (byte) 4;
        }
        this.l = new m2o((byte) 0);
    }
}
