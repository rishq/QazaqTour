package defpackage;

import com.google.android.gms.internal.ads.zzaes;
import com.google.android.gms.internal.ads.zzaz;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ut30 implements cs30 {
    public final rd50 a = new rd50(4);
    public final rd50 b = new rd50(9);
    public final rd50 c = new rd50(11);
    public final rd50 d = new rd50();
    public final vt30 e;
    public es30 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public tt30 o;
    public wt30 p;

    public ut30() {
        vt30 vt30Var = new vt30(new bs30(), (byte) 17);
        vt30Var.d = -9223372036854775807L;
        vt30Var.e = new long[0];
        vt30Var.f = new long[0];
        this.e = vt30Var;
        this.g = (byte) 1;
    }

    public final rd50 a(ds30 ds30Var) {
        int i = this.l;
        rd50 rd50Var = this.d;
        byte[] bArr = rd50Var.a;
        if (i > bArr.length) {
            int length = bArr.length;
            rd50Var.h(0, new byte[Math.max(length + length, i)]);
        } else {
            rd50Var.j(0);
        }
        rd50Var.i(this.l);
        ds30Var.D(rd50Var.a, 0, this.l);
        return rd50Var;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x029c  */
    /* JADX WARN: Code duplicated, block: B:137:0x0375  */
    /* JADX WARN: Code duplicated, block: B:175:0x0290 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x0169  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0228  */
    /* JADX WARN: Code duplicated, block: B:98:0x028c  */
    /* JADX WARN: Type inference failed for: r2v38, types: [int, short] */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        long j;
        long j2;
        boolean z;
        boolean z2;
        wt30 wt30Var;
        rd50 rd50VarA;
        int i;
        int i2;
        boolean z3;
        xs30 xs30Var;
        int iT;
        int i3;
        boolean z4;
        i150.c(this.f);
        while (true) {
            byte b = this.g;
            if (b == 1) {
                rd50 rd50Var = this.b;
                if (!((tr30) ds30Var).A(rd50Var.a, 0, 9, true)) {
                    return -1;
                }
                rd50Var.j(0);
                rd50Var.k(4);
                int iT2 = rd50Var.t();
                int i4 = iT2 & 4;
                int i5 = iT2 & 1;
                if (i4 != 0 && this.o == null) {
                    this.o = new tt30(this.f.v(8, 1), (byte) 17);
                }
                if (i5 != 0 && this.p == null) {
                    this.p = new wt30(this.f.v(9, 2));
                }
                this.f.u();
                this.j = rd50Var.o() - 5;
                this.g = (byte) 2;
            } else if (b == 2) {
                ((tr30) ds30Var).e(this.j);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b == 3) {
                rd50 rd50Var2 = this.c;
                if (!((tr30) ds30Var).A(rd50Var2.a, 0, 11, true)) {
                    return -1;
                }
                rd50Var2.j(0);
                this.k = rd50Var2.t();
                this.l = rd50Var2.v();
                this.m = rd50Var2.v();
                this.m = (((long) (rd50Var2.t() << 24)) | this.m) * 1000;
                rd50Var2.k(3);
                this.g = (byte) 4;
            } else {
                if (b != 4) {
                    ea20.q();
                    return 0;
                }
                boolean z5 = this.h;
                vt30 vt30Var = this.e;
                if (z5) {
                    j = 1000;
                    j2 = this.i + this.m;
                } else {
                    j = 1000;
                    j2 = vt30Var.d == -9223372036854775807L ? 0L : this.m;
                }
                long j3 = j2;
                short s = this.k;
                if (s != 8) {
                    if (s != 9) {
                        if (this.p != null) {
                            if (!this.n) {
                                this.f.w(new gs30(-9223372036854775807L, 0L));
                                this.n = true;
                            }
                            wt30Var = this.p;
                            rd50VarA = a(ds30Var);
                            wt30Var.getClass();
                            int iT3 = rd50VarA.t();
                            i = iT3 >> 4;
                            i2 = iT3 & 15;
                            if (i2 == 7) {
                                throw new zzaes(fbu.f(i2, "Video format not supported: "));
                            }
                            wt30Var.i = i;
                            if (i != 5) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                rd50 rd50Var3 = wt30Var.d;
                                xs30Var = (xs30) wt30Var.c;
                                rd50 rd50Var4 = wt30Var.e;
                                iT = rd50VarA.t();
                                byte[] bArr = rd50VarA.a;
                                int i6 = rd50VarA.b;
                                int i7 = i6 + 1;
                                rd50VarA.b = i7;
                                int i8 = bArr[i6] & 255;
                                int i9 = 4;
                                int i10 = i6 + 2;
                                rd50VarA.b = i10;
                                int i11 = bArr[i7] & 255;
                                rd50VarA.b = i6 + 3;
                                long j4 = (i11 << 8) | ((i8 << 24) >> 8) | (bArr[i10] & 255);
                                if (iT == 0) {
                                    if (iT != 1 && wt30Var.g) {
                                        int i12 = wt30Var.i == 1 ? 1 : 0;
                                        if (wt30Var.h) {
                                            i3 = i12;
                                        } else if (i12 != 0) {
                                            i3 = 1;
                                        }
                                        byte[] bArr2 = rd50Var4.a;
                                        bArr2[0] = 0;
                                        bArr2[1] = 0;
                                        bArr2[2] = 0;
                                        int i13 = 4 - wt30Var.f;
                                        int i14 = 0;
                                        while (rd50VarA.n() > 0) {
                                            rd50VarA.f(rd50Var4.a, i13, wt30Var.f);
                                            rd50Var4.j(0);
                                            int iW = rd50Var4.w();
                                            rd50Var3.j(0);
                                            xs30Var.b(i9, rd50Var3);
                                            xs30Var.b(iW, rd50VarA);
                                            i14 = i14 + 4 + iW;
                                            i9 = 4;
                                        }
                                        ((xs30) wt30Var.c).c((j4 * j) + j3, i3, i14, 0, null);
                                        wt30Var.h = true;
                                        z4 = true;
                                    }
                                    z = z4;
                                    z2 = true;
                                } else if (!wt30Var.g) {
                                    byte[] bArr3 = new byte[rd50VarA.n()];
                                    rd50 rd50Var5 = new rd50(bArr3);
                                    rd50VarA.f(bArr3, 0, rd50VarA.n());
                                    vw2 vw2VarB = vw2.b(rd50Var5);
                                    wt30Var.f = vw2VarB.b;
                                    r570 r570Var = new r570();
                                    r570Var.a("video/x-flv");
                                    r570Var.c("video/avc");
                                    r570Var.i = vw2VarB.l;
                                    r570Var.s = vw2VarB.c;
                                    r570Var.t = vw2VarB.d;
                                    r570Var.w = vw2VarB.k;
                                    r570Var.o = vw2VarB.a;
                                    xs30Var.f(new r670(r570Var));
                                    wt30Var.g = true;
                                }
                                z4 = false;
                                if (z4) {
                                }
                                z2 = true;
                            }
                            z2 = true;
                        } else {
                            ((tr30) ds30Var).e(this.l);
                            z = false;
                            z2 = false;
                        }
                    } else if (s == 18 || this.n) {
                        ((tr30) ds30Var).e(this.l);
                        z = false;
                        z2 = false;
                    } else {
                        rd50 rd50VarA2 = a(ds30Var);
                        if (rd50VarA2.t() == 2 && "onMetaData".equals(vt30.W1(rd50VarA2)) && rd50VarA2.n() != 0 && rd50VarA2.t() == 8) {
                            HashMap mapX1 = vt30.X1(rd50VarA2);
                            Object obj = mapX1.get("duration");
                            if (obj instanceof Double) {
                                double dDoubleValue = ((Double) obj).doubleValue();
                                if (dDoubleValue > 0.0d) {
                                    vt30Var.d = (long) (dDoubleValue * 1000000.0d);
                                }
                            }
                            Object obj2 = mapX1.get("keyframes");
                            if (obj2 instanceof Map) {
                                Map map = (Map) obj2;
                                Object obj3 = map.get("filepositions");
                                Object obj4 = map.get("times");
                                if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                    List list = (List) obj3;
                                    List list2 = (List) obj4;
                                    int size = list2.size();
                                    vt30Var.e = new long[size];
                                    vt30Var.f = new long[size];
                                    for (int i15 = 0; i15 < size; i15++) {
                                        Object obj5 = list.get(i15);
                                        Object obj6 = list2.get(i15);
                                        if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                            vt30Var.e = new long[0];
                                            vt30Var.f = new long[0];
                                            break;
                                        }
                                        vt30Var.e[i15] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                        vt30Var.f[i15] = ((Double) obj5).longValue();
                                    }
                                }
                            }
                        }
                        long j5 = vt30Var.d;
                        if (j5 != -9223372036854775807L) {
                            this.f.w(new ps30(j5, vt30Var.f, vt30Var.e));
                            this.n = true;
                        }
                        z2 = true;
                    }
                } else if (this.o != null) {
                    if (!this.n) {
                        this.f.w(new gs30(-9223372036854775807L, 0L));
                        this.n = true;
                    }
                    tt30 tt30Var = this.o;
                    rd50 rd50VarA3 = a(ds30Var);
                    xs30 xs30Var2 = (xs30) tt30Var.c;
                    if (tt30Var.d) {
                        rd50VarA3.k(1);
                    } else {
                        int iT4 = rd50VarA3.t();
                        int i16 = iT4 >> 4;
                        tt30Var.f = i16;
                        if (i16 == 2) {
                            int i17 = tt30.g[(iT4 >> 2) & 3];
                            r570 r570Var2 = new r570();
                            r570Var2.a("video/x-flv");
                            r570Var2.c("audio/mpeg");
                            r570Var2.B = 1;
                            r570Var2.C = i17;
                            xs30Var2.f(new r670(r570Var2));
                            tt30Var.e = true;
                        } else if (i16 == 7 || i16 == 8) {
                            r570 r570Var3 = new r570();
                            r570Var3.a("video/x-flv");
                            r570Var3.c(i16 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw");
                            r570Var3.B = 1;
                            r570Var3.C = 8000;
                            xs30Var2.f(new r670(r570Var3));
                            tt30Var.e = true;
                        } else if (i16 != 10) {
                            throw new zzaes(fbu.f(i16, "Audio format not supported: "));
                        }
                        tt30Var.d = true;
                    }
                    xs30 xs30Var3 = (xs30) tt30Var.c;
                    if (tt30Var.f == 2) {
                        int iN = rd50VarA3.n();
                        xs30Var3.b(iN, rd50VarA3);
                        ((xs30) tt30Var.c).c(j3, 1, iN, 0, null);
                    } else {
                        int iT5 = rd50VarA3.t();
                        if (iT5 != 0 || tt30Var.e) {
                            if (tt30Var.f != 10 || iT5 == 1) {
                                int iN2 = rd50VarA3.n();
                                xs30Var3.b(iN2, rd50VarA3);
                                ((xs30) tt30Var.c).c(j3, 1, iN2, 0, null);
                            }
                            z2 = true;
                        } else {
                            int iN3 = rd50VarA3.n();
                            byte[] bArr4 = new byte[iN3];
                            rd50VarA3.f(bArr4, 0, iN3);
                            o0 o0VarN = cb60.N(new xb4(bArr4, iN3, (byte) 4), false);
                            r570 r570Var4 = new r570();
                            r570Var4.a("video/x-flv");
                            r570Var4.c("audio/mp4a-latm");
                            r570Var4.i = o0VarN.c;
                            r570Var4.B = o0VarN.b;
                            r570Var4.C = o0VarN.a;
                            r570Var4.o = Collections.singletonList(bArr4);
                            xs30Var3.f(new r670(r570Var4));
                            tt30Var.e = true;
                        }
                        z2 = true;
                    }
                    z2 = true;
                } else {
                    s = 8;
                    if (s != 9) {
                        if (s == 18) {
                        }
                        ((tr30) ds30Var).e(this.l);
                        z = false;
                        z2 = false;
                    } else if (this.p != null) {
                        if (!this.n) {
                            this.f.w(new gs30(-9223372036854775807L, 0L));
                            this.n = true;
                        }
                        wt30Var = this.p;
                        rd50VarA = a(ds30Var);
                        wt30Var.getClass();
                        int iT6 = rd50VarA.t();
                        i = iT6 >> 4;
                        i2 = iT6 & 15;
                        if (i2 == 7) {
                            throw new zzaes(fbu.f(i2, "Video format not supported: "));
                        }
                        wt30Var.i = i;
                        if (i != 5) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            rd50 rd50Var6 = wt30Var.d;
                            xs30Var = (xs30) wt30Var.c;
                            rd50 rd50Var7 = wt30Var.e;
                            iT = rd50VarA.t();
                            byte[] bArr5 = rd50VarA.a;
                            int i18 = rd50VarA.b;
                            int i19 = i18 + 1;
                            rd50VarA.b = i19;
                            int i20 = bArr5[i18] & 255;
                            int i21 = 4;
                            int i110 = i18 + 2;
                            rd50VarA.b = i110;
                            int i111 = bArr5[i19] & 255;
                            rd50VarA.b = i18 + 3;
                            long j6 = (i111 << 8) | ((i20 << 24) >> 8) | (bArr5[i110] & 255);
                            if (iT == 0) {
                                if (iT != 1) {
                                }
                                if (z4) {
                                }
                                z2 = true;
                            } else if (!wt30Var.g) {
                                byte[] bArr6 = new byte[rd50VarA.n()];
                                rd50 rd50Var8 = new rd50(bArr6);
                                rd50VarA.f(bArr6, 0, rd50VarA.n());
                                vw2 vw2VarB2 = vw2.b(rd50Var8);
                                wt30Var.f = vw2VarB2.b;
                                r570 r570Var5 = new r570();
                                r570Var5.a("video/x-flv");
                                r570Var5.c("video/avc");
                                r570Var5.i = vw2VarB2.l;
                                r570Var5.s = vw2VarB2.c;
                                r570Var5.t = vw2VarB2.d;
                                r570Var5.w = vw2VarB2.k;
                                r570Var5.o = vw2VarB2.a;
                                xs30Var.f(new r670(r570Var5));
                                wt30Var.g = true;
                            }
                            z4 = false;
                            if (z4) {
                            }
                            z2 = true;
                        }
                        z2 = true;
                    } else {
                        ((tr30) ds30Var).e(this.l);
                        z = false;
                        z2 = false;
                    }
                }
                if (!this.h && z) {
                    this.h = true;
                    this.i = vt30Var.d == -9223372036854775807L ? -this.m : 0L;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (z2) {
                    return 0;
                }
            }
        }
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) throws EOFException, InterruptedIOException {
        rd50 rd50Var = this.a;
        tr30 tr30Var = (tr30) ds30Var;
        tr30Var.B(rd50Var.a, 0, 3, false);
        rd50Var.j(0);
        if (rd50Var.v() == 4607062) {
            tr30Var.B(rd50Var.a, 0, 2, false);
            rd50Var.j(0);
            if ((rd50Var.x() & 250) == 0) {
                tr30Var.B(rd50Var.a, 0, 4, false);
                rd50Var.j(0);
                int iO = rd50Var.o();
                tr30Var.g = 0;
                tr30Var.a(iO, false);
                tr30Var.B(rd50Var.a, 0, 4, false);
                rd50Var.j(0);
                if (rd50Var.o() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.f = es30Var;
    }
}
