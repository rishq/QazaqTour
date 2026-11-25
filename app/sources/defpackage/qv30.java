package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qv30 implements cs30 {
    public es30 e;
    public xs30 f;
    public int h;
    public f440 i;
    public long k;
    public long l;
    public int n;
    public sv30 o;
    public boolean p;
    public final rd50 a = new rd50(10);
    public final ucl b = new ucl();
    public final is30 c = new is30();
    public long j = -9223372036854775807L;
    public final qvy d = new qvy((byte) 9);
    public xs30 g = new bs30();
    public long m = -1;

    public final void a() {
        sv30 sv30Var = this.o;
        if ((sv30Var instanceof ov30) && ((ov30) sv30Var).h()) {
            long j = this.m;
            if (j == -1 || j == this.o.k()) {
                return;
            }
            ov30 ov30Var = (ov30) this.o;
            this.o = new ov30(this.m, ov30Var.h, ov30Var.i, ov30Var.g);
            es30 es30Var = this.e;
            es30Var.getClass();
            es30Var.w(this.o);
            this.f.getClass();
            this.o.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean b(ds30 ds30Var) {
        sv30 sv30Var = this.o;
        if (sv30Var != null) {
            long jK = sv30Var.k();
            if (jK == -1 || ds30Var.c() <= jK - 4) {
                try {
                    if (!ds30Var.B(this.a.a, 0, 4, true)) {
                        return false;
                    }
                } catch (EOFException unused) {
                }
            }
        } else if (!ds30Var.B(this.a.a, 0, 4, true)) {
            return false;
        }
        return true;
    }

    public final boolean c(ds30 ds30Var, boolean z) throws EOFException {
        int iC;
        int i;
        int iS;
        ds30Var.j();
        if (ds30Var.d() == 0) {
            f440 f440VarR = this.d.r(ds30Var, null);
            this.i = f440VarR;
            if (f440VarR != null) {
                this.c.a(f440VarR);
            }
            iC = (int) ds30Var.c();
            if (!z) {
                ds30Var.z(iC);
            }
            i = 0;
        } else {
            iC = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (b(ds30Var)) {
                if (i2 > 0) {
                    break;
                }
                a();
                k530.g();
                return false;
            }
            rd50 rd50Var = this.a;
            rd50Var.j(0);
            int iO = rd50Var.o();
            if ((i == 0 || ((-128000) & iO) == (((long) i) & (-128000))) && (iS = wq60.S(iO)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.b.b(iO);
                    i = iO;
                }
                ds30Var.y(iS - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == (true != z ? 131072 : 32768)) {
                    if (z) {
                        return false;
                    }
                    a();
                    k530.g();
                    return false;
                }
                if (z) {
                    ds30Var.j();
                    ds30Var.y(iC + i4);
                } else {
                    ds30Var.z(1);
                }
                i = 0;
                i3 = i4;
                i2 = 0;
            }
        }
        if (z) {
            ds30Var.z(iC + i3);
        } else {
            ds30Var.j();
        }
        this.h = i;
        return true;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0226  */
    /* JADX WARN: Code duplicated, block: B:105:0x0232  */
    /* JADX WARN: Code duplicated, block: B:111:0x0247  */
    /* JADX WARN: Code duplicated, block: B:115:0x024e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0254  */
    /* JADX WARN: Code duplicated, block: B:121:0x027b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0293  */
    /* JADX WARN: Code duplicated, block: B:131:0x029d  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:135:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:137:0x02af  */
    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:67:0x018b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0190  */
    /* JADX WARN: Code duplicated, block: B:71:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01aa A[LOOP:4: B:76:0x01a8->B:77:0x01aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d5  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws EOFException, InterruptedIOException {
        qv30 qv30Var;
        ucl uclVar;
        int i;
        int iO;
        int iO2;
        int iW;
        long jB;
        long[] jArr;
        int i2;
        int i3;
        long j;
        int i4;
        int i5;
        long j2;
        long j3;
        long j4;
        long jU;
        long j5;
        sv30 ov30Var;
        long jU2;
        long[] jArr2;
        int i6;
        pv30 pv30Var;
        sv30 ov30Var2;
        long jT;
        ucl uclVar2;
        int iT;
        i150.c(this.f);
        int i7 = vi50.a;
        if (this.h == 0) {
            try {
                c(ds30Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        sv30 sv30Var = this.o;
        rd50 rd50Var = this.a;
        ucl uclVar3 = this.b;
        if (sv30Var == null) {
            rd50 rd50Var2 = new rd50(uclVar3.c);
            ((tr30) ds30Var).B(rd50Var2.a, 0, uclVar3.c, false);
            int i8 = uclVar3.a & 1;
            int i9 = uclVar3.e;
            if (i8 != 0) {
                if (i9 != 1) {
                    i = 36;
                } else {
                    i = 21;
                }
            } else if (i9 != 1) {
                i = 21;
            } else {
                i = 13;
            }
            if (rd50Var2.c >= i + 4) {
                rd50Var2.j(i);
                iO = rd50Var2.o();
                if (iO != 1483304551) {
                    if (iO == 1231971951) {
                        iO = 1231971951;
                    } else if (rd50Var2.c >= 40) {
                        rd50Var2.j(36);
                        if (rd50Var2.o() == 1447187017) {
                            iO = 1447187017;
                        } else {
                            iO = 0;
                        }
                    } else {
                        iO = 0;
                    }
                }
            } else if (rd50Var2.c >= 40) {
                rd50Var2.j(36);
                if (rd50Var2.o() == 1447187017) {
                    iO = 1447187017;
                } else {
                    iO = 0;
                }
            } else {
                iO = 0;
            }
            is30 is30Var = this.c;
            if (iO == 1231971951) {
                uclVar = uclVar3;
                iO2 = rd50Var2.o();
                if ((iO2 & 1) != 0) {
                    iW = rd50Var2.w();
                } else {
                    iW = -1;
                }
                if ((iO2 & 2) != 0) {
                    jB = rd50Var2.B();
                } else {
                    jB = -1;
                }
                if ((iO2 & 4) == 4) {
                    jArr2 = new long[100];
                    for (i6 = 0; i6 < 100; i6++) {
                        jArr2[i6] = rd50Var2.t();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iO2 & 8) != 0) {
                    rd50Var2.k(4);
                }
                if (rd50Var2.n() >= 24) {
                    rd50Var2.k(21);
                    int iV = rd50Var2.v();
                    i3 = iV >> 12;
                    i2 = iV & 4095;
                } else {
                    i2 = -1;
                    i3 = -1;
                }
                j = iW;
                i4 = uclVar.c;
                int i10 = uclVar.d;
                i5 = uclVar.f;
                int i11 = uclVar.g;
                if ((is30Var.a != -1 || is30Var.b == -1) && i3 != -1 && i2 != -1) {
                    is30Var.a = i3;
                    is30Var.b = i2;
                }
                tr30 tr30Var = (tr30) ds30Var;
                j2 = tr30Var.d;
                j3 = tr30Var.e;
                if (j2 != -1 || jB == -1) {
                    j4 = j;
                } else {
                    j4 = j;
                    long j6 = j3 + jB;
                    if (j2 != j6) {
                        StringBuilder sbP = fbu.p(j2, "Data size mismatch between stream (", ") and Xing frame (");
                        sbP.append(j6);
                        sbP.append("), using Xing value.");
                        uwm.S("Mp3Extractor", sbP.toString());
                    }
                }
                tr30Var.e(uclVar.c);
                if (iO == 1483304551) {
                    if (j4 != -1 || j4 == 0) {
                        jU2 = -9223372036854775807L;
                    } else {
                        jU2 = vi50.u(i10, (j4 * ((long) i11)) - 1);
                    }
                    if (jU2 == -9223372036854775807L) {
                        ov30Var = (jB != -1 || jArr == null) ? new uv30(j3, i4, jU2, i5, -1L, null) : new uv30(j3, i4, jU2, i5, jB, jArr);
                    }
                    qv30Var = this;
                } else {
                    if (j4 != -1 || j4 == 0) {
                        jU = -9223372036854775807L;
                    } else {
                        jU = vi50.u(i10, (j4 * ((long) i11)) - 1);
                    }
                    if (jU != -9223372036854775807L) {
                        if (jB != -1) {
                            j2 = j3 + jB;
                            j5 = jB - ((long) i4);
                        } else if (j2 != -1) {
                            j5 = (j2 - j3) - ((long) i4);
                        }
                        long j7 = j2;
                        long j8 = j5;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        qv30Var = this;
                        ov30Var = new ov30(j7, dz40.b(vi50.v(j8, 8000000L, jU, roundingMode)), dz40.b(gw40.c(j8, j4, roundingMode)), j3 + ((long) i4));
                    }
                }
                ov30Var = null;
                qv30Var = this;
            } else if (iO == 1447187017) {
                tr30 tr30Var2 = (tr30) ds30Var;
                long j9 = tr30Var2.d;
                long j10 = tr30Var2.e;
                rd50Var2.k(6);
                int iO3 = rd50Var2.o();
                long j11 = uclVar3.c;
                long j12 = iO3;
                int iO4 = rd50Var2.o();
                if (iO4 <= 0) {
                    uclVar2 = uclVar3;
                } else {
                    long jU3 = vi50.u(uclVar3.d, (((long) iO4) * ((long) uclVar3.g)) - 1);
                    int iX = rd50Var2.x();
                    int iX2 = rd50Var2.x();
                    int iX3 = rd50Var2.x();
                    rd50Var2.k(2);
                    uclVar2 = uclVar3;
                    long[] jArr3 = new long[iX];
                    long[] jArr4 = new long[iX];
                    long j13 = j10 + ((long) uclVar3.c);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= iX) {
                            long[] jArr5 = jArr3;
                            long jMax = j10 + j11 + j12;
                            if (j9 != -1 && j9 != jMax) {
                                StringBuilder sbP2 = fbu.p(j9, "VBRI data size mismatch: ", ", ");
                                sbP2.append(jMax);
                                uwm.T("VbriSeeker", sbP2.toString());
                            }
                            if (jMax != j13) {
                                StringBuilder sbP3 = fbu.p(jMax, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                sbP3.append(j13);
                                sbP3.append("\nSeeking will be inaccurate.");
                                uwm.T("VbriSeeker", sbP3.toString());
                                jMax = Math.max(jMax, j13);
                            }
                            uclVar = uclVar2;
                            ov30Var = new tv30(jArr5, jArr4, jU3, jMax, uclVar.f);
                            break;
                        }
                        long[] jArr6 = jArr3;
                        int i13 = i12;
                        jArr6[i13] = (((long) i12) * jU3) / ((long) iX);
                        jArr4[i13] = j13;
                        if (iX3 == 1) {
                            iT = rd50Var2.t();
                        } else if (iX3 == 2) {
                            iT = rd50Var2.x();
                        } else if (iX3 == 3) {
                            iT = rd50Var2.v();
                        } else if (iX3 == 4) {
                            iT = rd50Var2.w();
                        }
                        j13 += ((long) iT) * ((long) iX2);
                        i12 = i13 + 1;
                        jArr3 = jArr6;
                    }
                    tr30Var2.e(uclVar.c);
                    qv30Var = this;
                }
                uclVar = uclVar2;
                ov30Var = null;
                tr30Var2.e(uclVar.c);
                qv30Var = this;
            } else if (iO != 1483304551) {
                ((tr30) ds30Var).g = 0;
                qv30Var = this;
                uclVar = uclVar3;
                ov30Var = null;
            } else {
                uclVar = uclVar3;
                iO2 = rd50Var2.o();
                if ((iO2 & 1) != 0) {
                    iW = rd50Var2.w();
                } else {
                    iW = -1;
                }
                if ((iO2 & 2) != 0) {
                    jB = rd50Var2.B();
                } else {
                    jB = -1;
                }
                if ((iO2 & 4) == 4) {
                    jArr2 = new long[100];
                    while (i6 < 100) {
                        jArr2[i6] = rd50Var2.t();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iO2 & 8) != 0) {
                    rd50Var2.k(4);
                }
                if (rd50Var2.n() >= 24) {
                    rd50Var2.k(21);
                    int iV2 = rd50Var2.v();
                    i3 = iV2 >> 12;
                    i2 = iV2 & 4095;
                } else {
                    i2 = -1;
                    i3 = -1;
                }
                j = iW;
                i4 = uclVar.c;
                int i14 = uclVar.d;
                i5 = uclVar.f;
                int i15 = uclVar.g;
                if (is30Var.a != -1) {
                    is30Var.a = i3;
                    is30Var.b = i2;
                } else {
                    is30Var.a = i3;
                    is30Var.b = i2;
                }
                tr30 tr30Var3 = (tr30) ds30Var;
                j2 = tr30Var3.d;
                j3 = tr30Var3.e;
                if (j2 != -1) {
                    j4 = j;
                } else {
                    j4 = j;
                }
                tr30Var3.e(uclVar.c);
                if (iO == 1483304551) {
                    if (j4 != -1) {
                        jU2 = -9223372036854775807L;
                    } else {
                        jU2 = -9223372036854775807L;
                    }
                    if (jU2 == -9223372036854775807L) {
                        if (jB != -1) {
                        }
                    }
                    qv30Var = this;
                } else {
                    if (j4 != -1) {
                        jU = -9223372036854775807L;
                    } else {
                        jU = -9223372036854775807L;
                    }
                    if (jU != -9223372036854775807L) {
                        if (jB != -1) {
                            j2 = j3 + jB;
                            j5 = jB - ((long) i4);
                        } else if (j2 != -1) {
                            j5 = (j2 - j3) - ((long) i4);
                        }
                        long j14 = j2;
                        long j15 = j5;
                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                        qv30Var = this;
                        ov30Var = new ov30(j14, dz40.b(vi50.v(j15, 8000000L, jU, roundingMode2)), dz40.b(gw40.c(j15, j4, roundingMode2)), j3 + ((long) i4));
                    }
                }
                ov30Var = null;
                qv30Var = this;
            }
            f440 f440Var = qv30Var.i;
            tr30 tr30Var4 = (tr30) ds30Var;
            long j16 = tr30Var4.e;
            if (f440Var == null) {
                pv30Var = null;
                break;
            }
            s340[] s340VarArr = f440Var.a;
            int length = s340VarArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    pv30Var = null;
                    break;
                }
                s340 s340Var = s340VarArr[i16];
                if (s340Var instanceof su30) {
                    su30 su30Var = (su30) s340Var;
                    int[] iArr = su30Var.e;
                    int length2 = s340VarArr.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length2) {
                            jT = -9223372036854775807L;
                            break;
                        }
                        s340 s340Var2 = s340VarArr[i17];
                        if (s340Var2 instanceof uu30) {
                            uu30 uu30Var = (uu30) s340Var2;
                            if (uu30Var.a.equals("TLEN")) {
                                jT = vi50.t(Long.parseLong((String) uu30Var.c.get(0)));
                                break;
                            }
                        }
                        i17++;
                    }
                    int length3 = iArr.length;
                    int i18 = length3 + 1;
                    long[] jArr7 = new long[i18];
                    long[] jArr8 = new long[i18];
                    jArr7[0] = j16;
                    jArr8[0] = 0;
                    long j17 = 0;
                    int i19 = 1;
                    while (i19 <= length3) {
                        int i20 = i19 - 1;
                        long j18 = j16 + ((long) (su30Var.c + iArr[i20]));
                        j17 += (long) (su30Var.d + su30Var.f[i20]);
                        jArr7[i19] = j18;
                        jArr8[i19] = j17;
                        i19++;
                        length3 = length3;
                        j16 = j18;
                    }
                    pv30Var = new pv30(jT, jArr7, jArr8);
                    break;
                }
                i16++;
            }
            if (qv30Var.p) {
                ov30Var2 = new rv30(-9223372036854775807L, 0L);
            } else {
                sv30 sv30Var2 = pv30Var != null ? pv30Var : ov30Var == null ? null : ov30Var;
                if (sv30Var2 != null) {
                    sv30Var2.h();
                    ov30Var2 = sv30Var2;
                } else {
                    tr30Var4.B(rd50Var.a, 0, 4, false);
                    rd50Var.j(0);
                    uclVar.b(rd50Var.o());
                    ov30Var2 = new ov30(tr30Var4.d, uclVar.f, uclVar.c, tr30Var4.e);
                }
                xs30 xs30Var = qv30Var.f;
                ov30Var2.b();
                xs30Var.getClass();
            }
            qv30Var.o = ov30Var2;
            qv30Var.e.w(ov30Var2);
            r570 r570Var = new r570();
            r570Var.a("audio/mpeg");
            r570Var.c(uclVar.b);
            r570Var.m = 4096;
            r570Var.B = uclVar.e;
            r570Var.C = uclVar.d;
            r570Var.E = is30Var.a;
            r570Var.F = is30Var.b;
            r570Var.j = qv30Var.i;
            if (qv30Var.o.i() != -2147483647) {
                r570Var.g = qv30Var.o.i();
            }
            qv30Var.g.f(new r670(r570Var));
            qv30Var.l = tr30Var4.e;
        } else {
            qv30Var = this;
            uclVar = uclVar3;
            long j19 = qv30Var.l;
            if (j19 != 0) {
                long j20 = ((tr30) ds30Var).e;
                if (j20 < j19) {
                    ((tr30) ds30Var).e((int) (j19 - j20));
                }
            }
        }
        int i21 = qv30Var.n;
        if (i21 == 0) {
            ((tr30) ds30Var).g = 0;
            if (b(ds30Var)) {
                return -1;
            }
            rd50Var.j(0);
            int iO5 = rd50Var.o();
            if (((-128000) & iO5) != (((long) qv30Var.h) & (-128000)) || wq60.S(iO5) == -1) {
                ((tr30) ds30Var).e(1);
                qv30Var.h = 0;
                return 0;
            }
            uclVar.b(iO5);
            if (qv30Var.j == -9223372036854775807L) {
                qv30Var.j = qv30Var.o.c(((tr30) ds30Var).e);
            }
            i21 = uclVar.c;
            qv30Var.n = i21;
            qv30Var.m = ((tr30) ds30Var).e + ((long) i21);
        }
        int iD = qv30Var.g.d(ds30Var, i21, true);
        if (iD == -1) {
            return -1;
        }
        int i22 = qv30Var.n - iD;
        qv30Var.n = i22;
        if (i22 > 0) {
            return 0;
        }
        qv30Var.g.c(((qv30Var.k * 1000000) / ((long) uclVar.d)) + qv30Var.j, 1, uclVar.c, 0, null);
        qv30Var.k += (long) uclVar.g;
        qv30Var.n = 0;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        this.h = 0;
        this.j = -9223372036854775807L;
        this.k = 0L;
        this.n = 0;
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        return c(ds30Var, true);
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.e = es30Var;
        xs30 xs30VarV = es30Var.v(0, 1);
        this.f = xs30VarV;
        this.g = xs30VarV;
        this.e.u();
    }
}
