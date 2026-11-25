package defpackage;

import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.internal.ads.zzaz;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ev implements f0a, zy30 {
    public static final byte[] x = {73, 68, 51};
    public static final byte[] y = {73, 68, 51};
    public final boolean a;
    public final String b;
    public final int c;
    public final String d;
    public String e;
    public byte f;
    public int g;
    public short h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public long o;
    public int p;
    public long q;
    public long r;
    public final Object s;
    public final Object t;
    public Object u;
    public Object v;
    public Object w;

    public ev(boolean z, String str, int i, String str2, byte b) {
        switch (b) {
            case 1:
                this.s = new xb4(new byte[7], 7, (byte) 4);
                this.t = new rd50(Arrays.copyOf(y, 10));
                this.k = -1;
                this.l = -1;
                this.o = -9223372036854775807L;
                this.q = -9223372036854775807L;
                this.a = z;
                this.b = str;
                this.c = i;
                this.d = str2;
                this.f = (byte) 0;
                this.g = 0;
                this.h = Http2CodecUtil.MAX_WEIGHT;
                break;
            default:
                this.s = new xb4(new byte[7], 7, (byte) 1);
                this.t = new lop(Arrays.copyOf(x, 10));
                this.k = -1;
                this.l = -1;
                this.o = -9223372036854775807L;
                this.q = -9223372036854775807L;
                this.a = z;
                this.b = str;
                this.c = i;
                this.d = str2;
                this.f = (byte) 0;
                this.g = 0;
                this.h = Http2CodecUtil.MAX_WEIGHT;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0219  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f0a
    public void a(lop lopVar) {
        byte b;
        int i;
        byte b2;
        char c;
        int i2;
        char c2;
        int i3;
        int i4;
        int i5;
        lop lopVar2 = (lop) this.t;
        xb4 xb4Var = (xb4) this.s;
        ((jbz) this.u).getClass();
        String str = va20.a;
        while (lopVar.a() > 0) {
            byte b3 = this.f;
            byte b4 = -1;
            byte b5 = 3;
            int i6 = 0;
            int i7 = 4;
            int i8 = 1;
            if (b3 == 0) {
                int i9 = 7;
                byte[] bArr = lopVar.a;
                int i10 = lopVar.b;
                int i11 = lopVar.c;
                while (true) {
                    if (i10 < i11) {
                        int i12 = i10 + 1;
                        byte b6 = bArr[i10];
                        byte b7 = b5;
                        int i13 = b6 & 255;
                        if (this.h == 512 && ((65280 | (((byte) i13) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.j) {
                                int i14 = i10 - 1;
                                lopVar.M(i10);
                                byte[] bArr2 = xb4Var.b;
                                if (lopVar.a() < i8) {
                                    b = -1;
                                } else {
                                    lopVar.k(bArr2, i6, i8);
                                    xb4Var.m(i7);
                                    int iG = xb4Var.g(i8);
                                    int i15 = this.k;
                                    if (i15 == -1 || iG == i15) {
                                        if (this.l != -1) {
                                            byte[] bArr3 = xb4Var.b;
                                            if (lopVar.a() >= i8) {
                                                lopVar.k(bArr3, i6, i8);
                                                xb4Var.m(2);
                                                i3 = 4;
                                                if (xb4Var.g(4) != this.l) {
                                                    b = -1;
                                                } else {
                                                    lopVar.M(i12);
                                                }
                                            }
                                        } else {
                                            i3 = 4;
                                        }
                                        byte[] bArr4 = xb4Var.b;
                                        if (lopVar.a() >= i3) {
                                            lopVar.k(bArr4, i6, i3);
                                            xb4Var.m(14);
                                            int iG2 = xb4Var.g(13);
                                            if (iG2 < i9) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = lopVar.a;
                                                int i16 = lopVar.c;
                                                int i17 = i14 + iG2;
                                                if (i17 < i16) {
                                                    byte b8 = bArr5[i17];
                                                    b = -1;
                                                    if (b8 == -1) {
                                                        int i18 = i17 + 1;
                                                        if (i18 != i16) {
                                                            byte b9 = bArr5[i18];
                                                            if (((65280 | (b9 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b9 & 8) >> 3) == iG) {
                                                            }
                                                        }
                                                    } else if (b8 == 73 && ((i4 = i17 + 1) == i16 || (bArr5[i4] == 68 && ((i5 = i17 + 2) == i16 || bArr5[i5] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i = 1;
                            }
                            this.m = (b6 & 8) >> 3;
                            this.i = (b6 & 1) == 0;
                            if (this.j) {
                                this.f = b7;
                                this.g = 0;
                            } else {
                                this.f = (byte) 1;
                                this.g = 0;
                            }
                            lopVar.M(i12);
                        } else {
                            b = b4;
                            i = i8;
                        }
                        short s = this.h;
                        int i19 = s | i13;
                        if (i19 == 329) {
                            b2 = 3;
                            c = 256;
                            i2 = 0;
                            c2 = 2;
                            this.h = (short) 768;
                        } else if (i19 == 511) {
                            b2 = 3;
                            c = 256;
                            i2 = 0;
                            c2 = 2;
                            this.h = (short) 512;
                        } else if (i19 == 836) {
                            b2 = 3;
                            c = 256;
                            i2 = 0;
                            c2 = 2;
                            this.h = (short) 1024;
                        } else if (i19 != 1075) {
                            c = 256;
                            if (s != 256) {
                                this.h = Http2CodecUtil.MAX_WEIGHT;
                                b2 = 3;
                                i2 = 0;
                                c2 = 2;
                            } else {
                                b2 = 3;
                                i2 = 0;
                                c2 = 2;
                            }
                            int i20 = i2;
                            b5 = b2;
                            b4 = b;
                            i6 = i20;
                            i8 = i;
                            i7 = 4;
                            i9 = 7;
                        } else {
                            this.f = (byte) 2;
                            this.g = 3;
                            this.p = 0;
                            lopVar2.M(0);
                            lopVar.M(i12);
                        }
                        i10 = i12;
                        int i21 = i2;
                        b5 = b2;
                        b4 = b;
                        i6 = i21;
                        i8 = i;
                        i7 = 4;
                        i9 = 7;
                    } else {
                        lopVar.M(i10);
                    }
                }
            } else if (b3 != 1) {
                if (b3 == 2) {
                    byte[] bArr6 = lopVar2.a;
                    int iMin = Math.min(lopVar.a(), 10 - this.g);
                    lopVar.k(bArr6, this.g, iMin);
                    int i22 = this.g + iMin;
                    this.g = i22;
                    if (i22 == 10) {
                        ((jbz) this.v).g(10, lopVar2);
                        lopVar2.M(6);
                        jbz jbzVar = (jbz) this.v;
                        int iY = lopVar2.y() + 10;
                        this.f = (byte) 4;
                        this.g = 10;
                        this.w = jbzVar;
                        this.r = 0L;
                        this.p = iY;
                    }
                } else if (b3 == 3) {
                    int i23 = this.i ? 7 : 5;
                    byte[] bArr7 = xb4Var.b;
                    int iMin2 = Math.min(lopVar.a(), i23 - this.g);
                    lopVar.k(bArr7, this.g, iMin2);
                    int i24 = this.g + iMin2;
                    this.g = i24;
                    if (i24 == i23) {
                        xb4Var.m(0);
                        if (this.n) {
                            xb4Var.o(10);
                        } else {
                            int iG3 = xb4Var.g(2) + 1;
                            if (iG3 != 2) {
                                sm30.I("AdtsReader", "Detected audio object type: " + iG3 + ", but assuming AAC LC.");
                                iG3 = 2;
                            }
                            xb4Var.o(5);
                            int iG4 = xb4Var.g(3);
                            int i25 = this.l;
                            byte[] bArr8 = {(byte) (((iG3 << 3) & 248) | ((i25 >> 1) & 7)), (byte) (((iG4 << 3) & SyslogConstants.LOG_CLOCK) | ((i25 << 7) & 128))};
                            o0 o0VarE = wv7.E(new xb4(bArr8, 2, (byte) 1), false);
                            nud nudVar = new nud();
                            nudVar.a = this.e;
                            nudVar.n = b4l.n(this.d);
                            nudVar.o = b4l.n("audio/mp4a-latm");
                            nudVar.k = o0VarE.c;
                            nudVar.I = o0VarE.b;
                            nudVar.K = o0VarE.a;
                            nudVar.r = Collections.singletonList(bArr8);
                            nudVar.d = this.b;
                            nudVar.f = this.c;
                            a aVar = new a(nudVar);
                            this.o = 1024000000 / ((long) aVar.L);
                            ((jbz) this.u).d(aVar);
                            this.n = true;
                        }
                        xb4Var.o(4);
                        int iG5 = xb4Var.g(13);
                        int i26 = iG5 - 7;
                        if (this.i) {
                            i26 = iG5 - 9;
                        }
                        jbz jbzVar2 = (jbz) this.u;
                        long j = this.o;
                        this.f = (byte) 4;
                        this.g = 0;
                        this.w = jbzVar2;
                        this.r = j;
                        this.p = i26;
                    }
                } else {
                    if (b3 != 4) {
                        ea20.q();
                        return;
                    }
                    int iMin3 = Math.min(lopVar.a(), this.p - this.g);
                    ((jbz) this.w).g(iMin3, lopVar);
                    int i27 = this.g + iMin3;
                    this.g = i27;
                    if (i27 == this.p) {
                        ln1.F(this.q != -9223372036854775807L);
                        ((jbz) this.w).a(this.q, 1, this.p, 0, null);
                        this.q += this.r;
                        this.f = (byte) 0;
                        this.g = 0;
                        this.h = Http2CodecUtil.MAX_WEIGHT;
                    }
                }
            } else if (lopVar.a() != 0) {
                xb4Var.b[0] = lopVar.a[lopVar.b];
                xb4Var.m(2);
                int iG6 = xb4Var.g(4);
                int i28 = this.l;
                if (i28 == -1 || iG6 == i28) {
                    if (!this.j) {
                        this.j = true;
                        this.k = this.m;
                        this.l = iG6;
                    }
                    this.f = (byte) 3;
                    this.g = 0;
                } else {
                    this.j = false;
                    this.f = (byte) 0;
                    this.g = 0;
                    this.h = Http2CodecUtil.MAX_WEIGHT;
                }
            }
        }
    }

    @Override // defpackage.zy30
    public void c() {
        this.q = -9223372036854775807L;
        this.j = false;
        this.f = (byte) 0;
        this.g = 0;
        this.h = Http2CodecUtil.MAX_WEIGHT;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:123:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:127:0x0300  */
    /* JADX WARN: Code duplicated, block: B:129:0x0315  */
    /* JADX WARN: Code duplicated, block: B:131:0x031f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0327  */
    /* JADX WARN: Code duplicated, block: B:162:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zy30
    public void d(rd50 rd50Var) throws zzaz {
        byte b;
        short s;
        int i;
        char c;
        char c2;
        int i2;
        short s2;
        byte b2;
        boolean z;
        byte b3;
        boolean z2;
        int i3;
        int i4;
        int i5;
        rd50 rd50Var2 = (rd50) this.t;
        xb4 xb4Var = (xb4) this.s;
        ((xs30) this.u).getClass();
        int i6 = vi50.a;
        while (rd50Var.n() > 0) {
            byte b4 = this.f;
            int i7 = 4;
            byte b5 = 3;
            byte b6 = -1;
            int i8 = 0;
            byte b7 = 1;
            if (b4 == 0) {
                int i9 = 7;
                byte[] bArr = rd50Var.a;
                int i10 = rd50Var.b;
                int i11 = rd50Var.c;
                while (true) {
                    if (i10 < i11) {
                        int i12 = i10 + 1;
                        byte b8 = bArr[i10];
                        byte b9 = b5;
                        int i13 = b8 & 255;
                        if (this.h == 512 && (((((byte) i13) & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) == 65520) {
                            if (!this.j) {
                                int i14 = i10 - 1;
                                rd50Var.j(i10);
                                byte[] bArr2 = xb4Var.b;
                                if (rd50Var.n() < b7) {
                                    b7 = b7;
                                } else {
                                    rd50Var.f(bArr2, i8, b7);
                                    xb4Var.I(i7);
                                    int iV = xb4Var.v(b7);
                                    int i15 = this.k;
                                    if (i15 == -1 || iV == i15) {
                                        if (this.l != -1) {
                                            byte[] bArr3 = xb4Var.b;
                                            if (rd50Var.n() >= b7) {
                                                rd50Var.f(bArr3, i8, b7);
                                                xb4Var.I(2);
                                                i3 = 4;
                                                b2 = b7;
                                                if (xb4Var.v(4) == this.l) {
                                                    rd50Var.j(i12);
                                                } else {
                                                    b7 = b2;
                                                }
                                            }
                                        } else {
                                            b2 = b7;
                                            i3 = 4;
                                        }
                                        byte[] bArr4 = xb4Var.b;
                                        if (rd50Var.n() >= i3) {
                                            rd50Var.f(bArr4, i8, i3);
                                            xb4Var.I(14);
                                            int iV2 = xb4Var.v(13);
                                            if (iV2 >= i9) {
                                                byte[] bArr5 = rd50Var.a;
                                                int i16 = rd50Var.c;
                                                int i17 = i14 + iV2;
                                                if (i17 < i16) {
                                                    byte b10 = bArr5[i17];
                                                    b = -1;
                                                    if (b10 == -1) {
                                                        int i18 = i17 + 1;
                                                        if (i18 != i16) {
                                                            byte b11 = bArr5[i18];
                                                            if ((((b11 & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) == 65520 && ((b11 & 8) >> 3) == iV) {
                                                            }
                                                        }
                                                    } else if (b10 == 73 && ((i4 = i17 + 1) == i16 || (bArr5[i4] == 68 && ((i5 = i17 + 2) == i16 || bArr5[i5] == 51)))) {
                                                    }
                                                }
                                            } else {
                                                b = -1;
                                            }
                                            b7 = b2;
                                        }
                                        this.m = (b8 & 8) >> 3;
                                        z = !(b8 & 1);
                                        b3 = b2;
                                        if (b3 != z) {
                                            z2 = 0;
                                        } else {
                                            z2 = b3;
                                        }
                                        this.i = z2;
                                        if (this.j) {
                                            this.f = b9;
                                            this.g = 0;
                                        } else {
                                            this.f = b3;
                                            this.g = 0;
                                        }
                                        rd50Var.j(i12);
                                    } else {
                                        b = -1;
                                    }
                                    s = this.h;
                                    i = s | i13;
                                    if (i == 329) {
                                        c = 2;
                                        c2 = 256;
                                        b5 = 3;
                                        i2 = 0;
                                        s2 = 768;
                                    } else if (i != 511) {
                                        if (i == 836) {
                                            c = 2;
                                            c2 = 256;
                                            b5 = 3;
                                            i2 = 0;
                                            s2 = 1024;
                                        } else if (i != 1075) {
                                            c2 = 256;
                                            if (s != 256) {
                                                this.h = Http2CodecUtil.MAX_WEIGHT;
                                                b6 = b;
                                                i7 = 4;
                                                b5 = 3;
                                                i8 = 0;
                                            } else {
                                                c = 2;
                                                b5 = 3;
                                                i2 = 0;
                                                byte b12 = b;
                                                i8 = i2;
                                                b6 = b12;
                                                i10 = i12;
                                                i7 = 4;
                                            }
                                        } else {
                                            this.f = (byte) 2;
                                            this.g = 3;
                                            this.p = 0;
                                            rd50Var2.j(0);
                                            rd50Var.j(i12);
                                        }
                                        i9 = 7;
                                    } else {
                                        c = 2;
                                        s2 = 512;
                                        c2 = 256;
                                        b5 = 3;
                                        i2 = 0;
                                    }
                                    this.h = s2;
                                    byte b13 = b;
                                    i8 = i2;
                                    b6 = b13;
                                    i10 = i12;
                                    i7 = 4;
                                    i9 = 7;
                                }
                                b = -1;
                                s = this.h;
                                i = s | i13;
                                if (i == 329) {
                                    c = 2;
                                    c2 = 256;
                                    b5 = 3;
                                    i2 = 0;
                                    s2 = 768;
                                } else if (i != 511) {
                                    if (i == 836) {
                                        c = 2;
                                        c2 = 256;
                                        b5 = 3;
                                        i2 = 0;
                                        s2 = 1024;
                                    } else if (i != 1075) {
                                        c2 = 256;
                                        if (s != 256) {
                                            this.h = Http2CodecUtil.MAX_WEIGHT;
                                            b6 = b;
                                            i7 = 4;
                                            b5 = 3;
                                            i8 = 0;
                                        } else {
                                            c = 2;
                                            b5 = 3;
                                            i2 = 0;
                                            byte b14 = b;
                                            i8 = i2;
                                            b6 = b14;
                                            i10 = i12;
                                            i7 = 4;
                                        }
                                    } else {
                                        this.f = (byte) 2;
                                        this.g = 3;
                                        this.p = 0;
                                        rd50Var2.j(0);
                                        rd50Var.j(i12);
                                    }
                                    i9 = 7;
                                } else {
                                    c = 2;
                                    s2 = 512;
                                    c2 = 256;
                                    b5 = 3;
                                    i2 = 0;
                                }
                                this.h = s2;
                                byte b15 = b;
                                i8 = i2;
                                b6 = b15;
                                i10 = i12;
                                i7 = 4;
                                i9 = 7;
                            }
                            b2 = b7;
                            this.m = (b8 & 8) >> 3;
                            z = !(b8 & 1);
                            b3 = b2;
                            if (b3 != z) {
                                z2 = 0;
                            } else {
                                z2 = b3;
                            }
                            this.i = z2;
                            if (this.j) {
                                this.f = b3;
                                this.g = 0;
                            } else {
                                this.f = b9;
                                this.g = 0;
                            }
                            rd50Var.j(i12);
                        } else {
                            b = b6;
                        }
                        b7 = b7;
                        s = this.h;
                        i = s | i13;
                        if (i == 329) {
                            c = 2;
                            c2 = 256;
                            b5 = 3;
                            i2 = 0;
                            s2 = 768;
                        } else if (i != 511) {
                            if (i == 836) {
                                c = 2;
                                c2 = 256;
                                b5 = 3;
                                i2 = 0;
                                s2 = 1024;
                            } else if (i != 1075) {
                                c2 = 256;
                                if (s != 256) {
                                    this.h = Http2CodecUtil.MAX_WEIGHT;
                                    b6 = b;
                                    i7 = 4;
                                    b5 = 3;
                                    i8 = 0;
                                } else {
                                    c = 2;
                                    b5 = 3;
                                    i2 = 0;
                                    byte b16 = b;
                                    i8 = i2;
                                    b6 = b16;
                                    i10 = i12;
                                    i7 = 4;
                                }
                            } else {
                                this.f = (byte) 2;
                                this.g = 3;
                                this.p = 0;
                                rd50Var2.j(0);
                                rd50Var.j(i12);
                            }
                            i9 = 7;
                        } else {
                            c = 2;
                            s2 = 512;
                            c2 = 256;
                            b5 = 3;
                            i2 = 0;
                        }
                        this.h = s2;
                        byte b17 = b;
                        i8 = i2;
                        b6 = b17;
                        i10 = i12;
                        i7 = 4;
                        i9 = 7;
                    } else {
                        rd50Var.j(i10);
                    }
                }
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = rd50Var2.a;
                    int iMin = Math.min(rd50Var.n(), 10 - this.g);
                    rd50Var.f(bArr6, this.g, iMin);
                    int i19 = this.g + iMin;
                    this.g = i19;
                    if (i19 == 10) {
                        ((xs30) this.v).b(10, rd50Var2);
                        rd50Var2.j(6);
                        xs30 xs30Var = (xs30) this.v;
                        int iS = rd50Var2.s() + 10;
                        this.f = (byte) 4;
                        this.g = 10;
                        this.w = xs30Var;
                        this.r = 0L;
                        this.p = iS;
                    }
                } else if (b4 != 3) {
                    int iMin2 = Math.min(rd50Var.n(), this.p - this.g);
                    ((xs30) this.w).b(iMin2, rd50Var);
                    int i20 = this.g + iMin2;
                    this.g = i20;
                    if (i20 == this.p) {
                        i150.f(this.q != -9223372036854775807L);
                        ((xs30) this.w).c(this.q, 1, this.p, 0, null);
                        this.q += this.r;
                        this.f = (byte) 0;
                        this.g = 0;
                        this.h = Http2CodecUtil.MAX_WEIGHT;
                    }
                } else {
                    int i21 = true != this.i ? 5 : 7;
                    byte[] bArr7 = xb4Var.b;
                    int iMin3 = Math.min(rd50Var.n(), i21 - this.g);
                    rd50Var.f(bArr7, this.g, iMin3);
                    int i22 = this.g + iMin3;
                    this.g = i22;
                    if (i22 == i21) {
                        xb4Var.I(0);
                        if (this.n) {
                            xb4Var.K(10);
                        } else {
                            int iV3 = xb4Var.v(2) + 1;
                            if (iV3 != 2) {
                                uwm.T("AdtsReader", "Detected audio object type: " + iV3 + ", but assuming AAC LC.");
                            }
                            xb4Var.K(5);
                            int iV4 = xb4Var.v(3);
                            int i23 = this.l;
                            byte[] bArr8 = {(byte) (((i23 >> 1) & 7) | 16), (byte) (((iV4 << 3) & SyslogConstants.LOG_CLOCK) | ((i23 << 7) & 128))};
                            o0 o0VarN = cb60.N(new xb4(bArr8, 2, (byte) 4), false);
                            r570 r570Var = new r570();
                            r570Var.a = this.e;
                            r570Var.a(this.d);
                            r570Var.c("audio/mp4a-latm");
                            r570Var.i = o0VarN.c;
                            r570Var.B = o0VarN.b;
                            r570Var.C = o0VarN.a;
                            r570Var.o = Collections.singletonList(bArr8);
                            r570Var.d = this.b;
                            r570Var.f = this.c;
                            r670 r670Var = new r670(r570Var);
                            this.o = 1024000000 / ((long) r670Var.D);
                            ((xs30) this.u).f(r670Var);
                            this.n = true;
                        }
                        xb4Var.K(4);
                        int iV5 = xb4Var.v(13);
                        int i24 = iV5 - 7;
                        if (this.i) {
                            i24 = iV5 - 9;
                        }
                        xs30 xs30Var2 = (xs30) this.u;
                        long j = this.o;
                        this.f = (byte) 4;
                        this.g = 0;
                        this.w = xs30Var2;
                        this.r = j;
                        this.p = i24;
                    }
                }
            } else if (rd50Var.n() != 0) {
                xb4Var.b[0] = rd50Var.a[rd50Var.b];
                xb4Var.I(2);
                int iV6 = xb4Var.v(4);
                int i25 = this.l;
                if (i25 == -1 || iV6 == i25) {
                    if (!this.j) {
                        this.j = true;
                        this.k = this.m;
                        this.l = iV6;
                    }
                    this.f = (byte) 3;
                    this.g = 0;
                } else {
                    this.j = false;
                    this.f = (byte) 0;
                    this.g = 0;
                    this.h = Http2CodecUtil.MAX_WEIGHT;
                }
            }
        }
    }

    @Override // defpackage.f0a
    public void e() {
        this.q = -9223372036854775807L;
        this.j = false;
        this.f = (byte) 0;
        this.g = 0;
        this.h = Http2CodecUtil.MAX_WEIGHT;
    }

    @Override // defpackage.f0a
    public void g(e7c e7cVar, a010 a010Var) {
        a010Var.a();
        a010Var.b();
        this.e = a010Var.e;
        a010Var.b();
        jbz jbzVarI = e7cVar.I(a010Var.d, 1);
        this.u = jbzVarI;
        this.w = jbzVarI;
        if (!this.a) {
            this.v = new eh9();
            return;
        }
        a010Var.a();
        a010Var.b();
        jbz jbzVarI2 = e7cVar.I(a010Var.d, 5);
        this.v = jbzVarI2;
        nud nudVar = new nud();
        a010Var.b();
        nudVar.a = a010Var.e;
        nudVar.n = b4l.n(this.d);
        nudVar.o = b4l.n("application/id3");
        yjx.s(nudVar, jbzVarI2);
    }

    @Override // defpackage.zy30
    public void h(int i, long j) {
        this.q = j;
    }

    @Override // defpackage.zy30
    public void i(es30 es30Var, a010 a010Var) {
        a010Var.c();
        a010Var.d();
        this.e = a010Var.e;
        a010Var.d();
        xs30 xs30VarV = es30Var.v(a010Var.d, 1);
        this.u = xs30VarV;
        this.w = xs30VarV;
        if (!this.a) {
            this.v = new bs30();
            return;
        }
        a010Var.c();
        a010Var.d();
        xs30 xs30VarV2 = es30Var.v(a010Var.d, 5);
        this.v = xs30VarV2;
        r570 r570Var = new r570();
        a010Var.d();
        r570Var.a = a010Var.e;
        r570Var.a(this.d);
        r570Var.c("application/id3");
        xs30VarV2.f(new r670(r570Var));
    }

    @Override // defpackage.f0a
    public void k(int i, long j) {
        this.q = j;
    }

    @Override // defpackage.zy30
    public void b(boolean z) {
    }
}
