package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l2o {
    public int a;
    public int b;
    public boolean c;
    public final Object d;
    public final Object e;

    public l2o(byte b) {
        switch (b) {
            case 1:
                this.d = new m2o((byte) 1);
                this.e = new rd50(new byte[65025], 0);
                this.a = -1;
                break;
            default:
                this.d = new m2o((byte) 0);
                this.e = new lop(new byte[65025], 0);
                this.a = -1;
                break;
        }
    }

    public int a(int i) {
        int i2;
        int i3 = 0;
        this.b = 0;
        do {
            int i4 = this.b;
            int i5 = i + i4;
            m2o m2oVar = (m2o) this.d;
            if (i5 >= m2oVar.c) {
                break;
            }
            int[] iArr = m2oVar.f;
            this.b = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public boolean b(d7c d7cVar) {
        int i;
        m2o m2oVar = (m2o) this.d;
        lop lopVar = (lop) this.e;
        ln1.F(d7cVar != null);
        if (this.c) {
            this.c = false;
            lopVar.J(0);
        }
        while (!this.c) {
            int i2 = this.a;
            if (i2 < 0) {
                if (m2oVar.b(d7cVar, -1L) && m2oVar.a(d7cVar, true)) {
                    int iA = m2oVar.d;
                    if ((m2oVar.a & 1) == 1 && lopVar.c == 0) {
                        iA += a(0);
                        i = this.b;
                    } else {
                        i = 0;
                    }
                    try {
                        d7cVar.H(iA);
                        this.a = i;
                        i2 = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(i2);
            int i3 = this.a + this.b;
            if (iA2 > 0) {
                lopVar.c(lopVar.c + iA2);
                try {
                    d7cVar.readFully(lopVar.a, lopVar.c, iA2);
                    lopVar.L(lopVar.c + iA2);
                    this.c = m2oVar.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == m2oVar.c) {
                i3 = -1;
            }
            this.a = i3;
        }
        return true;
    }

    public boolean c(ds30 ds30Var) {
        int i;
        m2o m2oVar = (m2o) this.d;
        rd50 rd50Var = (rd50) this.e;
        if (this.c) {
            this.c = false;
            rd50Var.g(0);
        }
        while (true) {
            if (this.c) {
                return true;
            }
            int i2 = this.a;
            if (i2 < 0) {
                if (m2oVar.d(ds30Var, -1L) && m2oVar.c(ds30Var, true)) {
                    int iD = m2oVar.d;
                    if ((m2oVar.a & 1) == 1 && rd50Var.c == 0) {
                        iD += d(0);
                        i = this.b;
                    } else {
                        i = 0;
                    }
                    try {
                        ds30Var.z(iD);
                        this.a = i;
                        i2 = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iD2 = d(i2);
            int i3 = this.a + this.b;
            if (iD2 > 0) {
                rd50Var.e(rd50Var.c + iD2);
                try {
                    ds30Var.D(rd50Var.a, rd50Var.c, iD2);
                    rd50Var.i(rd50Var.c + iD2);
                    this.c = m2oVar.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == m2oVar.c) {
                i3 = -1;
            }
            this.a = i3;
        }
    }

    public int d(int i) {
        int i2;
        int i3 = 0;
        this.b = 0;
        do {
            int i4 = this.b;
            int i5 = i + i4;
            m2o m2oVar = (m2o) this.d;
            if (i5 >= m2oVar.c) {
                break;
            }
            this.b = i4 + 1;
            i2 = m2oVar.f[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }
}
