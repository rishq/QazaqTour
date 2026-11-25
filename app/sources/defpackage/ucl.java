package defpackage;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ucl {
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    public boolean a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.a = i2;
        this.b = cb60.g[3 - i3];
        int i6 = cb60.h[i5];
        this.d = i6;
        if (i2 == 2) {
            i6 /= 2;
            this.d = i6;
        } else if (i2 == 0) {
            i6 /= 4;
            this.d = i6;
        }
        int i7 = (i >>> 9) & 1;
        int i8 = 1152;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    qfu.e();
                    return false;
                }
                i8 = 384;
            }
        } else if (i2 != 3) {
            i8 = 576;
        }
        this.g = i8;
        if (i3 == 3) {
            int i9 = i2 == 3 ? cb60.i[i4 - 1] : cb60.j[i4 - 1];
            this.f = i9;
            this.c = (((i9 * 12) / i6) + i7) * 4;
        } else {
            int i10 = SyslogConstants.LOG_LOCAL2;
            if (i2 == 3) {
                int i11 = i3 == 2 ? cb60.k[i4 - 1] : cb60.l[i4 - 1];
                this.f = i11;
                this.c = d6e.D(i11, SyslogConstants.LOG_LOCAL2, i6, i7);
            } else {
                int i12 = cb60.m[i4 - 1];
                this.f = i12;
                if (i3 == 1) {
                    i10 = 72;
                }
                this.c = d6e.D(i10, i12, i6, i7);
            }
        }
        this.e = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public boolean b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        int i6 = i4 - 1;
        this.a = i2;
        this.b = wq60.k[3 - i3];
        int i7 = wq60.l[i5];
        this.d = i7;
        if (i2 == 2) {
            i7 /= 2;
            this.d = i7;
        } else if (i2 == 0) {
            i7 /= 4;
            this.d = i7;
        }
        int i8 = (i >>> 9) & 1;
        int i9 = 1152;
        if (i3 != 1) {
            if (i3 != 2) {
                i9 = 384;
            }
        } else if (i2 != 3) {
            i9 = 576;
        }
        this.g = i9;
        if (i3 == 3) {
            int i10 = i2 == 3 ? wq60.m[i6] : wq60.n[i6];
            this.f = i10;
            this.c = (((i10 * 12) / i7) + i8) * 4;
        } else {
            int i11 = SyslogConstants.LOG_LOCAL2;
            if (i2 == 3) {
                int i12 = i3 == 2 ? wq60.o[i6] : wq60.p[i6];
                this.f = i12;
                this.c = d6e.D(i12, SyslogConstants.LOG_LOCAL2, i7, i8);
            } else {
                int i13 = wq60.q[i6];
                this.f = i13;
                if (i3 == 1) {
                    i11 = 72;
                }
                this.c = d6e.D(i11, i13, i7, i8);
            }
        }
        this.e = ((i >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
