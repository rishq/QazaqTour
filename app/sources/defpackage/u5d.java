package defpackage;

import androidx.media3.common.a;
import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u5d {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final Object k;
    public final Object l;

    public u5d(byte[] bArr, int i, byte b) {
        switch (b) {
            case 1:
                xb4 xb4Var = new xb4(bArr, bArr.length, (byte) 4);
                xb4Var.I(i * 8);
                this.a = xb4Var.v(16);
                this.b = xb4Var.v(16);
                this.c = xb4Var.v(24);
                this.d = xb4Var.v(24);
                int iV = xb4Var.v(20);
                this.e = iV;
                this.f = h(iV);
                this.g = xb4Var.v(3) + 1;
                int iV2 = xb4Var.v(5) + 1;
                this.h = iV2;
                this.i = g(iV2);
                this.j = xb4Var.x(36);
                this.k = null;
                this.l = null;
                break;
            default:
                xb4 xb4Var2 = new xb4(bArr, bArr.length, (byte) 1);
                xb4Var2.m(i * 8);
                this.a = xb4Var2.g(16);
                this.b = xb4Var2.g(16);
                this.c = xb4Var2.g(24);
                this.d = xb4Var2.g(24);
                int iG = xb4Var2.g(20);
                this.e = iG;
                this.f = d(iG);
                this.g = xb4Var2.g(3) + 1;
                int iG2 = xb4Var2.g(5) + 1;
                this.h = iG2;
                this.i = a(iG2);
                this.j = xb4Var2.i(36);
                this.k = null;
                this.l = null;
                break;
        }
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public static int g(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int h(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public a c(byte[] bArr, f2l f2lVar) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        f2l f2lVar2 = (f2l) this.l;
        if (f2lVar2 != null) {
            f2lVar = f2lVar2.b(f2lVar);
        }
        nud nudVar = new nud();
        nudVar.o = b4l.n("audio/flac");
        nudVar.p = i;
        nudVar.I = this.g;
        nudVar.K = this.e;
        String str = va20.a;
        nudVar.L = va20.D(this.h, ByteOrder.LITTLE_ENDIAN);
        nudVar.r = Collections.singletonList(bArr);
        nudVar.l = f2lVar;
        return new a(nudVar);
    }

    public long e() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public r670 f(byte[] bArr, f440 f440Var) {
        bArr[4] = -128;
        f440 f440Var2 = (f440) this.l;
        if (f440Var2 != null) {
            f440Var = f440Var2.b(f440Var);
        }
        r570 r570Var = new r570();
        r570Var.c("audio/flac");
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        r570Var.m = i;
        r570Var.B = this.g;
        r570Var.C = this.e;
        r570Var.D = vi50.r(this.h);
        r570Var.o = Collections.singletonList(bArr);
        r570Var.j = f440Var;
        return new r670(r570Var);
    }

    public u5d(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, g620 g620Var, f440 f440Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = h(i5);
        this.g = i6;
        this.h = i7;
        this.i = g(i7);
        this.j = j;
        this.k = g620Var;
        this.l = f440Var;
    }

    public u5d(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, p9b p9bVar, f2l f2lVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = p9bVar;
        this.l = f2lVar;
    }
}
