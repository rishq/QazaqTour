package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import ch.qos.logback.core.rolling.SizeBasedTriggeringPolicy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qcl implements c7c {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public e7c F;
    public pcl[] G;
    public long[][] H;
    public int I;
    public final iox a;
    public final int b;
    public final boolean c;
    public final lop d;
    public final lop e;
    public final lop f;
    public final lop g;
    public final ArrayDeque h;
    public final kbv i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public cqs m;
    public int n;
    public int o;
    public long p;
    public int q;
    public lop r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public qcl(iox ioxVar, int i) {
        this.a = ioxVar;
        this.b = i;
        this.c = (i & 256) != 0;
        ofg ofgVar = sfg.c;
        this.m = cqs.f;
        this.n = (i & 4) != 0 ? 3 : 0;
        this.i = new kbv();
        this.j = new ArrayList();
        this.g = new lop(16);
        this.h = new ArrayDeque();
        this.d = new lop(kf60.k);
        this.e = new lop(6);
        this.f = new lop();
        this.s = -1;
        this.F = e7c.o0;
        this.G = new pcl[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:234:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:235:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:342:0x0710  */
    /* JADX WARN: Code duplicated, block: B:343:0x071c  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        long j;
        boolean zEquals;
        char c;
        int i;
        int iH;
        int i2;
        long j2;
        long j3;
        long position;
        long j4;
        lop lopVar;
        char c2;
        pcl[] pclVarArr;
        int i3;
        e2l e2lVar;
        boolean z;
        boolean z2;
        mcl mclVar;
        if (!this.c || !this.B) {
            while (true) {
                int i4 = this.n;
                ArrayDeque arrayDeque = this.h;
                lop lopVar2 = this.f;
                int i5 = 0;
                boolean z3 = true;
                if (i4 != 0) {
                    int i6 = 4;
                    if (i4 == 1) {
                        long j5 = this.p - ((long) this.q);
                        long position2 = d7cVar.getPosition() + j5;
                        lop lopVar3 = this.r;
                        if (lopVar3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 < 262144) {
                                d7cVar.H((int) j5);
                            } else {
                                s5dVar.b = d7cVar.getPosition() + j5;
                                z = true;
                            }
                            g(position2);
                            i2 = 1;
                            if (this.y) {
                                this.A = true;
                                s5dVar.b = this.z;
                                this.y = false;
                                z2 = true;
                            } else {
                                z2 = z;
                            }
                            if (z2 && this.n != 2) {
                                break;
                            }
                        } else {
                            d7cVar.readFully(lopVar3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                lopVar3.M(8);
                                int i7 = lopVar3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    lopVar3.N(4);
                                    do {
                                        if (lopVar3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = lopVar3.m() != 1903435808 ? 0 : 1;
                                    } while (i7 == 0);
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((mcl) arrayDeque.peek()).e.add(new ncl(this.o, lopVar3));
                            }
                        }
                        z = false;
                        g(position2);
                        i2 = 1;
                        if (this.y) {
                            this.A = true;
                            s5dVar.b = this.z;
                            this.y = false;
                            z2 = true;
                        } else {
                            z2 = z;
                        }
                        if (z2) {
                            continue;
                        }
                    } else {
                        if (i4 == 2) {
                            long position3 = d7cVar.getPosition();
                            int i8 = this.s;
                            if (i8 == -1) {
                                long jMin = Long.MAX_VALUE;
                                boolean z4 = true;
                                boolean z5 = true;
                                int i9 = 0;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                long j6 = Long.MAX_VALUE;
                                long j7 = Long.MAX_VALUE;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                while (true) {
                                    pcl[] pclVarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= pclVarArr2.length) {
                                        break;
                                    }
                                    pcl pclVar = pclVarArr2[i9];
                                    int i13 = pclVar.g;
                                    uez uezVar = pclVar.b;
                                    boolean z6 = z4;
                                    if (i13 == uezVar.b) {
                                        z4 = z6;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j10 = uezVar.f[i13];
                                        if (pclVar.e) {
                                            jMin = Math.min(jMin, j10);
                                        } else if (pclVar.f && j10 < j6) {
                                            i10 = i9;
                                            j6 = j10;
                                        }
                                        long j11 = uezVar.c[i13];
                                        long[][] jArr = this.H;
                                        jArr.getClass();
                                        long j12 = jArr[i9][i13];
                                        long j13 = j11 - j;
                                        z4 = j13 < 0 || j13 >= 262144;
                                        if ((z4 || !z5) && (z4 != z5 || j13 >= j9)) {
                                            i12 = i15;
                                        } else {
                                            j7 = j12;
                                            z5 = z4;
                                            j9 = j13;
                                            i12 = i9;
                                        }
                                        if (j12 < j8) {
                                            j8 = j12;
                                            i11 = i9;
                                        } else {
                                            z4 = z6;
                                            i11 = i14;
                                        }
                                    }
                                    i9++;
                                    position3 = j;
                                }
                                i8 = (jMin == Long.MAX_VALUE || i10 == -1 || j6 > jMin) ? (j8 == Long.MAX_VALUE || !z4 || j7 < j8 + SizeBasedTriggeringPolicy.DEFAULT_MAX_FILE_SIZE) ? i12 : i11 : i10;
                                this.s = i8;
                                if (i8 == -1) {
                                    return -1;
                                }
                            } else {
                                j = position3;
                            }
                            pcl pclVar2 = this.G[i8];
                            jbz jbzVar = pclVar2.c;
                            uez uezVar2 = pclVar2.b;
                            bbz bbzVar = pclVar2.a;
                            int i16 = pclVar2.g;
                            long[] jArr2 = uezVar2.c;
                            int[] iArr = uezVar2.d;
                            long j14 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            vz00 vz00Var = pclVar2.d;
                            long j15 = (j14 - j) + ((long) this.t);
                            if (j15 < 0 || j15 >= 262144) {
                                s5dVar.b = j14;
                                return 1;
                            }
                            boolean z7 = bbzVar.h;
                            int i18 = bbzVar.k;
                            a aVar = bbzVar.g;
                            if (z7) {
                                j15 += 8;
                                i17 -= 8;
                            }
                            d7cVar.H((int) j15);
                            String str = aVar.p;
                            String str2 = aVar.p;
                            boolean zEquals2 = Objects.equals(str, "video/avc");
                            int i19 = this.b;
                            if (zEquals2) {
                                if ((i19 & 32) != 0) {
                                    zEquals = true;
                                } else {
                                    zEquals = false;
                                }
                            } else if (!Objects.equals(str, "video/hevc")) {
                                zEquals = Objects.equals(str, "video/apv");
                            } else if ((i19 & 128) != 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                            if (zEquals) {
                                c = 1;
                            } else {
                                c = 1;
                                this.w = true;
                            }
                            if (i18 == 0) {
                                a aVar2 = pclVar2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        gn1.H(i17, lopVar2);
                                        jbzVar.g(7, lopVar2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else if (aVar2 != null && Objects.equals(str2, "audio/mpeg")) {
                                    lopVar2.J(4);
                                    d7cVar.J(lopVar2.a, 0, 4);
                                    d7cVar.l();
                                    ucl uclVar = new ucl();
                                    if (uclVar.a(lopVar2.m()) && !Objects.equals(aVar2.p, uclVar.b)) {
                                        nud nudVarA = aVar2.a();
                                        String str3 = uclVar.b;
                                        str3.getClass();
                                        nudVarA.o = b4l.n(str3);
                                        aVar2 = new a(nudVarA);
                                    }
                                    jbzVar.d(aVar2);
                                    pclVar2.h = null;
                                } else if (aVar2 != null && v5g.U(str2)) {
                                    jbzVar.d(v5g.c0(d7cVar, i17, aVar2));
                                    pclVar2.h = null;
                                } else if (vz00Var != null) {
                                    vz00Var.c(d7cVar);
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int iC = jbzVar.c(d7cVar, i17 - i20, false);
                                    this.t += iC;
                                    this.u += iC;
                                    this.v -= iC;
                                }
                            } else {
                                lop lopVar4 = this.e;
                                byte[] bArr = lopVar4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || kf60.H(aVar) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            iH = 0;
                                        } else {
                                            iH = kf60.H(aVar);
                                            i = i18 + iH;
                                        }
                                        d7cVar.readFully(bArr, i21, i);
                                        this.t += i;
                                        lopVar4.M(0);
                                        int iM = lopVar4.m();
                                        if (iM < 0) {
                                            throw ParserException.a("Invalid NAL length", null);
                                        }
                                        this.v = iM - iH;
                                        lop lopVar5 = this.d;
                                        lopVar5.M(0);
                                        jbzVar.g(4, lopVar5);
                                        this.u += 4;
                                        if (iH > 0) {
                                            jbzVar.g(iH, lopVar4);
                                            this.u += iH;
                                            if (kf60.G(bArr, iH, aVar)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int iC2 = jbzVar.c(d7cVar, i22, false);
                                        this.t += iC2;
                                        this.u += iC2;
                                        this.v -= iC2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j16 = uezVar2.f[i16];
                            int i24 = uezVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (vz00Var != null) {
                                vz00Var.b(jbzVar, j16, i25, i23, 0, null);
                                if (i16 + 1 == uezVar2.b) {
                                    vz00Var.a(jbzVar, null);
                                }
                            } else {
                                jbzVar.a(j16, i25, i23, 0, null);
                            }
                            pclVar2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (i4 != 3) {
                            if (i4 != 4) {
                                ea20.q();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            uez uezVar3 = (uez) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = uezVar3.b;
                            long[] jArr3 = uezVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j17 = uezVar3.c[i27];
                                if (d7cVar.getPosition() != j17) {
                                    s5dVar.b = j17;
                                    return 1;
                                }
                                int i29 = uezVar3.d[this.D];
                                lopVar2.J(i29);
                                d7cVar.readFully(lopVar2.a, 0, i29);
                                String strX = lopVar2.x(Math.min(lopVar2.G(), lopVar2.a()), StandardCharsets.UTF_8);
                                long jC0 = va20.c0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new xh4(jC0, i30 < uezVar3.b ? va20.c0(jArr3[i30]) : va20.c0(uezVar3.i), false, new pnh(null, strX)));
                                this.D++;
                                return 0;
                            }
                            pcl[] pclVarArr3 = this.G;
                            int length = pclVarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                pcl pclVar3 = pclVarArr3[i31];
                                if (pclVar3.a.l == uezVar3.a.a) {
                                    a aVar3 = pclVar3.h;
                                    aVar3.getClass();
                                    f2l f2lVar = aVar3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (f2lVar != null) {
                                        nfg nfgVarS = sfg.s();
                                        e2l[] e2lVarArr = f2lVar.a;
                                        int length2 = e2lVarArr.length;
                                        while (i5 < length2) {
                                            e2l e2lVar2 = e2lVarArr[i5];
                                            pcl[] pclVarArr4 = pclVarArr3;
                                            int i32 = length;
                                            if (e2l.class.isAssignableFrom(e2lVar2.getClass())) {
                                                e2lVar = (e2l) e2l.class.cast(e2lVar2);
                                                if (e2lVar instanceof vh4) {
                                                    e2lVar = null;
                                                }
                                            } else {
                                                e2lVar = null;
                                            }
                                            if (e2lVar != null) {
                                                nfgVarS.b(e2lVar);
                                            }
                                            i5++;
                                            pclVarArr3 = pclVarArr4;
                                            length = i32;
                                        }
                                        pclVarArr = pclVarArr3;
                                        i3 = length;
                                        arrayList3.addAll(nfgVarS.g());
                                    } else {
                                        pclVarArr = pclVarArr3;
                                        i3 = length;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    nud nudVarA2 = aVar3.a();
                                    nudVarA2.l = new f2l(arrayList3);
                                    a aVar4 = new a(nudVarA2);
                                    String str4 = aVar4.p;
                                    if (Objects.equals(str4, "audio/mpeg") || v5g.U(str4)) {
                                        pclVar3.h = aVar4;
                                    } else {
                                        pclVar3.c.d(aVar4);
                                        pclVar3.h = null;
                                    }
                                } else {
                                    pclVarArr = pclVarArr3;
                                    i3 = length;
                                    z3 = z3;
                                }
                                i31++;
                                pclVarArr3 = pclVarArr;
                                length = i3;
                                z3 = z3;
                                i5 = 0;
                            }
                            this.C++;
                            this.D = 0;
                            arrayList2.clear();
                            if (this.C == arrayList.size()) {
                                this.n = 2;
                            }
                            return 0;
                        }
                        kbv kbvVar = this.i;
                        ArrayList arrayList4 = kbvVar.a;
                        byte b = kbvVar.b;
                        if (b != 0) {
                            if (b != 1) {
                                short s = 2817;
                                int i33 = 8;
                                if (b == 2) {
                                    long length3 = d7cVar.getLength();
                                    int i34 = kbvVar.c - 20;
                                    lop lopVar6 = new lop(i34);
                                    d7cVar.readFully(lopVar6.a, 0, i34);
                                    int i35 = 0;
                                    while (i35 < i34 / 12) {
                                        lopVar6.N(2);
                                        lopVar6.f(2);
                                        byte[] bArr2 = lopVar6.a;
                                        int i36 = lopVar6.b;
                                        int i37 = i36 + 1;
                                        lopVar6.b = i37;
                                        int i38 = bArr2[i36] & 255;
                                        lopVar6.b = i36 + 2;
                                        short s2 = (short) (((bArr2[i37] & 255) << 8) | i38);
                                        if (s2 != 2192 && s2 != 2816 && s2 != s) {
                                            if (s2 != 2819 && s2 != 2820) {
                                                lopVar6.N(i33);
                                                lopVar = lopVar6;
                                            }
                                            i35++;
                                            lopVar6 = lopVar;
                                            s = 2817;
                                            i33 = 8;
                                        }
                                        lopVar = lopVar6;
                                        arrayList4.add(new jbv((length3 - ((long) kbvVar.c)) - ((long) lopVar.o()), lopVar.o()));
                                        i35++;
                                        lopVar6 = lopVar;
                                        s = 2817;
                                        i33 = 8;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        s5dVar.b = 0L;
                                        j4 = 0;
                                    } else {
                                        kbvVar.b = (byte) 3;
                                        j4 = ((jbv) arrayList4.get(0)).a;
                                        s5dVar.b = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b != 3) {
                                        ea20.q();
                                        return 0;
                                    }
                                    long position4 = d7cVar.getPosition();
                                    int length4 = (int) ((d7cVar.getLength() - d7cVar.getPosition()) - ((long) kbvVar.c));
                                    lop lopVar7 = new lop(length4);
                                    d7cVar.readFully(lopVar7.a, 0, length4);
                                    int i39 = 0;
                                    while (i39 < arrayList4.size()) {
                                        jbv jbvVar = (jbv) arrayList4.get(i39);
                                        lopVar7.M((int) (jbvVar.a - position4));
                                        lopVar7.N(i6);
                                        int iO = lopVar7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        switch (lopVar7.x(iO, charset)) {
                                            case "SlowMotion_Data":
                                                c2 = 2192;
                                                break;
                                            case "Super_SlowMotion_Edit_Data":
                                                c2 = 2819;
                                                break;
                                            case "Super_SlowMotion_Data":
                                                c2 = 2816;
                                                break;
                                            case "Super_SlowMotion_Deflickering_On":
                                                c2 = 2820;
                                                break;
                                            case "Super_SlowMotion_BGM":
                                                c2 = 2817;
                                                break;
                                            default:
                                                throw ParserException.a("Invalid SEF name", null);
                                        }
                                        int i40 = jbvVar.b - (iO + 8);
                                        if (c2 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List listS = kbv.e.S(lopVar7.x(i40, charset));
                                            for (int i41 = 0; i41 < listS.size(); i41++) {
                                                List listS2 = kbv.d.S((CharSequence) listS.get(i41));
                                                if (listS2.size() != 3) {
                                                    throw ParserException.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new gkw(Long.parseLong((String) listS2.get(0)), 1 << (Integer.parseInt((String) listS2.get(2)) - 1), Long.parseLong((String) listS2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw ParserException.a(null, e);
                                                }
                                            }
                                            this.j.add(new hkw(arrayList5));
                                        } else if (c2 != 2816 && c2 != 2817 && c2 != 2819 && c2 != 2820) {
                                            ea20.q();
                                            return 0;
                                        }
                                        i39++;
                                        i6 = 4;
                                    }
                                    s5dVar.b = 0L;
                                    j3 = 0;
                                    i2 = 1;
                                    j2 = 0;
                                }
                            } else {
                                lop lopVar8 = new lop(8);
                                d7cVar.readFully(lopVar8.a, 0, 8);
                                kbvVar.c = lopVar8.o() + 8;
                                if (lopVar8.m() != 1397048916) {
                                    s5dVar.b = 0L;
                                    position = 0;
                                } else {
                                    position = d7cVar.getPosition() - ((long) (kbvVar.c - 12));
                                    s5dVar.b = position;
                                    kbvVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i2 = 1;
                        } else {
                            long length5 = d7cVar.getLength();
                            long j18 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            s5dVar.b = j18;
                            i2 = 1;
                            kbvVar.b = (byte) 1;
                            j2 = j18;
                            j3 = 0;
                        }
                        if (j2 == j3) {
                            this.n = 0;
                            this.q = 0;
                            return i2;
                        }
                    }
                } else {
                    int i42 = this.q;
                    lop lopVar9 = this.g;
                    if (i42 == 0) {
                        if (d7cVar.o(lopVar9.a, 0, 8, true)) {
                            this.q = 8;
                            lopVar9.M(0);
                            this.p = lopVar9.B();
                            this.o = lopVar9.m();
                        }
                    }
                    long j19 = this.p;
                    if (j19 == 1) {
                        d7cVar.readFully(lopVar9.a, 8, 8);
                        this.q += 8;
                        this.p = lopVar9.F();
                    } else if (j19 == 0) {
                        long length6 = d7cVar.getLength();
                        if (length6 == -1 && (mclVar = (mcl) arrayDeque.peek()) != null) {
                            length6 = mclVar.d;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - d7cVar.getPosition()) + ((long) this.q);
                        }
                    }
                    long j20 = this.p;
                    int i43 = this.q;
                    long j21 = i43;
                    if (j20 < j21) {
                        if (this.o != 1718773093 || i43 != 8) {
                            throw ParserException.d("Atom size less than header length (unsupported).");
                        }
                        this.p = j21;
                    }
                    int i44 = this.o;
                    if (i44 == 1836019574 || i44 == 1953653099 || i44 == 1835297121 || i44 == 1835626086 || i44 == 1937007212 || i44 == 1701082227 || i44 == 1835365473 || i44 == 1635284069 || i44 == 1953654118) {
                        long position5 = d7cVar.getPosition();
                        long j22 = this.p;
                        long j23 = this.q;
                        long j24 = (position5 + j22) - j23;
                        if (j22 != j23 && this.o == 1835365473) {
                            lopVar2.J(8);
                            d7cVar.J(lopVar2.a, 0, 8);
                            dk3.a(lopVar2);
                            d7cVar.H(lopVar2.b);
                            d7cVar.l();
                        }
                        arrayDeque.push(new mcl(this.o, j24));
                        if (this.p == this.q) {
                            g(j24);
                        } else {
                            this.n = 0;
                            this.q = 0;
                        }
                    } else if (i44 == 1835296868 || i44 == 1836476516 || i44 == 1751411826 || i44 == 1937011556 || i44 == 1937011827 || i44 == 1937011571 || i44 == 1668576371 || i44 == 1701606260 || i44 == 1937011555 || i44 == 1937011578 || i44 == 1937013298 || i44 == 1937007471 || i44 == 1668232756 || i44 == 1953196132 || i44 == 1718909296 || i44 == 1969517665 || i44 == 1801812339 || i44 == 1768715124 || i44 == 1667785072) {
                        ln1.F(i43 == 8);
                        ln1.F(this.p <= 2147483647L);
                        lop lopVar10 = new lop((int) this.p);
                        System.arraycopy(lopVar9.a, 0, lopVar10.a, 0, 8);
                        this.r = lopVar10;
                        this.n = 1;
                    } else {
                        this.r = null;
                        this.n = 1;
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        cqs cqsVarZ;
        yqw yqwVarO = doj.O(d7cVar, false);
        if (yqwVarO != null) {
            cqsVarZ = sfg.z(yqwVarO);
        } else {
            ofg ofgVar = sfg.c;
            cqsVarZ = cqs.f;
        }
        this.m = cqsVarZ;
        return yqwVarO == null;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = 0;
                this.q = 0;
                return;
            } else {
                kbv kbvVar = this.i;
                kbvVar.a.clear();
                kbvVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (pcl pclVar : this.G) {
            uez uezVar = pclVar.b;
            int iA = uezVar.a(j2);
            if (iA == -1) {
                iA = uezVar.b(j2);
            }
            pclVar.g = iA;
            vz00 vz00Var = pclVar.d;
            if (vz00Var != null) {
                vz00Var.b = false;
                vz00Var.c = 0;
            }
        }
    }

    @Override // defpackage.c7c
    public final List e() {
        return this.m;
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        if ((this.b & 16) == 0) {
            e7cVar = new rc2(e7cVar, this.a);
        }
        this.F = e7cVar;
    }

    /* JADX WARN: Code duplicated, block: B:185:0x036f  */
    /* JADX WARN: Code duplicated, block: B:186:0x037f  */
    /* JADX WARN: Code duplicated, block: B:195:0x039a  */
    /* JADX WARN: Code duplicated, block: B:197:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:204:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:214:0x03ec A[EDGE_INSN: B:214:0x03ec->B:215:0x03ee BREAK  A[LOOP:8: B:209:0x03d8->B:315:?]] */
    /* JADX WARN: Code duplicated, block: B:217:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[LOOP:1: B:14:0x004d->B:24:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x007d A[EDGE_INSN: B:285:0x007d->B:26:0x007d BREAK  A[LOOP:1: B:14:0x004d->B:24:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x012c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        f2l f2lVarF;
        ArrayList arrayList2;
        boolean z;
        f2l f2lVarK;
        long[][] jArr;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i2;
        pcl pclVar;
        long j2;
        int i3;
        f2l f2lVar;
        ArrayList arrayList5;
        f2l f2lVar2;
        f2l f2lVar3;
        f2l f2lVar4;
        f2l f2lVar5;
        a aVar;
        int i4;
        int i5;
        pcl pclVar2;
        int size;
        ArrayList arrayList6;
        int i6;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList7;
        e2l e2lVar;
        e2l e2lVar2;
        e2l e2lVar3;
        int i10;
        while (true) {
            ArrayDeque arrayDeque = this.h;
            if (arrayDeque.isEmpty() || ((mcl) arrayDeque.peek()).d != j) {
                break;
            }
            mcl mclVar = (mcl) arrayDeque.pop();
            if (mclVar.c == 1836019574) {
                mcl mclVarG = mclVar.g(1835365473);
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = this.k;
                boolean z2 = this.c;
                long j3 = 0;
                int i11 = this.b;
                if (mclVarG != null) {
                    f2lVarF = dk3.f(mclVarG);
                    if (this.A) {
                        f2lVarF.getClass();
                        e2l[] e2lVarArr = f2lVarF.a;
                        int length = e2lVarArr.length;
                        int i12 = 0;
                        while (true) {
                            if (i12 >= length) {
                                i = 0;
                                e2lVar2 = null;
                                break;
                            }
                            e2l e2lVar4 = e2lVarArr[i12];
                            if (knk.class.isAssignableFrom(e2lVar4.getClass())) {
                                e2lVar2 = (e2l) knk.class.cast(e2lVar4);
                                i = 0;
                                if (!((knk) e2lVar2).a.equals("auxiliary.tracks.interleaved")) {
                                }
                                if (e2lVar2 != null) {
                                    break;
                                } else {
                                    i12++;
                                }
                            } else {
                                i = 0;
                            }
                            e2lVar2 = null;
                            if (e2lVar2 != null) {
                                break;
                                break;
                            }
                            i12++;
                        }
                        knk knkVar = (knk) e2lVar2;
                        if (knkVar != null && knkVar.b[i] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = e2lVarArr.length;
                        int i13 = i;
                        while (true) {
                            if (i13 >= length2) {
                                e2lVar3 = null;
                                break;
                            }
                            e2l e2lVar5 = e2lVarArr[i13];
                            if (knk.class.isAssignableFrom(e2lVar5.getClass())) {
                                e2lVar3 = (e2l) knk.class.cast(e2lVar5);
                                if (!((knk) e2lVar3).a.equals("auxiliary.tracks.map")) {
                                    e2lVar3 = null;
                                }
                            } else {
                                e2lVar3 = null;
                            }
                            if (e2lVar3 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        knk knkVar2 = (knk) e2lVar3;
                        knkVar2.getClass();
                        ArrayList arrayListD = knkVar2.d();
                        arrayList8 = new ArrayList(arrayListD.size());
                        for (int i14 = i; i14 < arrayListD.size(); i14++) {
                            int iIntValue = ((Integer) arrayListD.get(i14)).intValue();
                            if (iIntValue == 0) {
                                i10 = 1;
                            } else if (iIntValue != 1) {
                                i10 = 3;
                                if (iIntValue != 2) {
                                    i10 = iIntValue != 3 ? i : 4;
                                }
                            } else {
                                i10 = 2;
                            }
                            arrayList8.add(Integer.valueOf(i10));
                        }
                    } else {
                        i = 0;
                        if (f2lVarF != null && (i11 & 64) != 0) {
                            e2l[] e2lVarArr2 = f2lVarF.a;
                            int length3 = e2lVarArr2.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length3) {
                                    e2lVar = null;
                                    break;
                                }
                                e2l e2lVar6 = e2lVarArr2[i15];
                                if (knk.class.isAssignableFrom(e2lVar6.getClass())) {
                                    e2lVar = (e2l) knk.class.cast(e2lVar6);
                                    if (!((knk) e2lVar).a.equals("auxiliary.tracks.offset")) {
                                        e2lVar = null;
                                    }
                                } else {
                                    e2lVar = null;
                                }
                                if (e2lVar != null) {
                                    break;
                                } else {
                                    i15++;
                                }
                            }
                            knk knkVar3 = (knk) e2lVar;
                            if (knkVar3 != null) {
                                long jF = new lop(knkVar3.b).F();
                                if (jF > 0) {
                                    this.z = jF;
                                    this.y = true;
                                    arrayList2 = arrayList9;
                                    z = z2;
                                }
                                arrayDeque.clear();
                                this.B = true;
                                if (this.y && !z) {
                                    this.n = !arrayList2.isEmpty() ? 4 : 2;
                                }
                            }
                        }
                    }
                    arrayList = arrayList8;
                } else {
                    i = 0;
                    arrayList = arrayList8;
                    f2lVarF = null;
                }
                ArrayList arrayList10 = new ArrayList();
                boolean z3 = this.I == 1 ? 1 : i;
                cde cdeVar = new cde();
                ncl nclVarH = mclVar.h(1969517665);
                if (nclVarH != null) {
                    f2lVarK = dk3.k(nclVarH, (i11 & 512) != 0 ? 1 : i);
                    cdeVar.b(f2lVarK);
                } else {
                    f2lVarK = null;
                }
                ncl nclVarH2 = mclVar.h(1836476516);
                nclVarH2.getClass();
                e2l[] e2lVarArr3 = new e2l[1];
                e2lVarArr3[i] = dk3.g(nclVarH2.d);
                f2l f2lVar6 = new f2l(e2lVarArr3);
                ArrayList arrayList11 = arrayList9;
                z = z2;
                ArrayList<uez> arrayListJ = dk3.j(mclVar, cdeVar, -9223372036854775807L, null, (i11 & 1) != 0 ? 1 : i, z3, new lgk(this, (byte) 5), this.c);
                if (this.A) {
                    boolean z4 = arrayList.size() == arrayListJ.size() ? 1 : i;
                    Locale locale = Locale.US;
                    ln1.E(fbu.e(arrayList.size(), arrayListJ.size(), "The number of auxiliary track types from metadata (", ") is not same as the number of auxiliary tracks (", ")"), z4);
                }
                ArrayList arrayList12 = new ArrayList();
                for (uez uezVar : arrayListJ) {
                    int i16 = uezVar.a.l;
                    if (i16 != -1 && !arrayList12.contains(Integer.valueOf(i16))) {
                        arrayList12.add(Integer.valueOf(uezVar.a.l));
                    }
                }
                arrayList11.clear();
                for (uez uezVar2 : arrayListJ) {
                    if (arrayList12.contains(Integer.valueOf(uezVar2.a.a))) {
                        arrayList7 = arrayList11;
                        arrayList7.add(uezVar2);
                    } else {
                        arrayList7 = arrayList11;
                    }
                    arrayList11 = arrayList7;
                }
                ArrayList arrayList13 = arrayList11;
                String strM = p2j.M(arrayListJ);
                int i17 = -1;
                int i18 = i;
                int i19 = i18;
                long j4 = -9223372036854775807L;
                while (i18 < arrayListJ.size()) {
                    uez uezVar3 = (uez) arrayListJ.get(i18);
                    ArrayList arrayList14 = arrayListJ;
                    int i20 = uezVar3.b;
                    long[] jArr2 = uezVar3.f;
                    String str = strM;
                    bbz bbzVar = uezVar3.a;
                    if (i20 == 0) {
                        arrayList4 = arrayList10;
                        arrayList3 = arrayList13;
                    } else {
                        arrayList3 = arrayList13;
                        boolean z5 = bbzVar.m;
                        a aVar2 = bbzVar.g;
                        arrayList4 = arrayList10;
                        int i21 = bbzVar.l;
                        int i22 = bbzVar.b;
                        if (z5) {
                            f2l f2lVar7 = f2lVarF;
                            f2l f2lVar8 = f2lVarK;
                            int i23 = i19 + 1;
                            jbz jbzVarI = this.F.I(i19, i22);
                            pcl pclVar3 = new pcl(bbzVar, uezVar3, jbzVarI);
                            f2l f2lVar9 = f2lVar6;
                            long j5 = bbzVar.e;
                            if (j5 == -9223372036854775807L) {
                                j5 = uezVar3.i;
                            }
                            jbzVarI.f(j5);
                            long jMax = Math.max(j4, j5);
                            String str2 = aVar2.p;
                            boolean zEquals = "audio/true-hd".equals(str2);
                            int i24 = uezVar3.e;
                            int i25 = zEquals ? i24 * 16 : i24 + 30;
                            nud nudVarA = aVar2.a();
                            nudVarA.p = i25;
                            if (i22 == 2) {
                                int i26 = aVar2.f;
                                if ((i11 & 8) != 0) {
                                    i26 |= i17 == -1 ? 1 : 2;
                                }
                                if (this.A) {
                                    i26 |= 32768;
                                    nudVarA.h = ((Integer) arrayList.get(i18)).intValue();
                                }
                                nudVarA.f = i26;
                            }
                            int[] iArr = uezVar3.h;
                            boolean z6 = uezVar3.j;
                            if (!b4l.m(aVar2.p) || jArr2.length <= 0) {
                                i2 = i17;
                                pclVar = pclVar3;
                            } else {
                                int iMin = Math.min(z6 ? uezVar3.b : iArr.length, 20);
                                ln1.F(j5 != -9223372036854775807L ? 1 : i);
                                i2 = i17;
                                pclVar = pclVar3;
                                long jMin = Math.min(j5, 10000000L);
                                int i27 = i;
                                int i28 = i27;
                                int i29 = -1;
                                while (i27 < iMin) {
                                    int i30 = z6 ? i27 : iArr[i27];
                                    long j6 = jArr2[i30];
                                    if (j6 > jMin) {
                                        break;
                                    }
                                    if (j6 >= 0 && (i9 = uezVar3.d[(i8 = i30)]) > i28) {
                                        i28 = i9;
                                        i29 = i8;
                                    }
                                    i27++;
                                }
                                if (i29 != -1) {
                                    j2 = jArr2[i29];
                                }
                                if (j2 != -9223372036854775807L) {
                                    fsy fsyVar = new fsy(j2);
                                    i3 = 1;
                                    e2l[] e2lVarArr4 = new e2l[1];
                                    e2lVarArr4[i] = fsyVar;
                                    f2lVar = new f2l(e2lVarArr4);
                                } else {
                                    i3 = 1;
                                    f2lVar = null;
                                }
                                if (i22 == i3 && (i6 = cdeVar.a) != -1 && (i7 = cdeVar.b) != -1) {
                                    nudVarA.M = i6;
                                    nudVarA.N = i7;
                                }
                                f2l f2lVar10 = aVar2.m;
                                arrayList5 = this.j;
                                if (arrayList5.isEmpty()) {
                                    f2lVar2 = null;
                                } else {
                                    f2lVar2 = new f2l(arrayList5);
                                }
                                f2lVar3 = f2lVar8;
                                f2lVar4 = f2lVar9;
                                f2l[] f2lVarArr = {f2lVar2, f2lVar3, f2lVar4, f2lVar};
                                f2lVar5 = f2lVar7;
                                swi.L(i22, f2lVar5, nudVarA, f2lVar10, f2lVarArr);
                                nudVarA.n = b4l.n(str);
                                aVar = new a(nudVarA);
                                if (!Objects.equals(str2, "audio/mpeg") || v5g.U(str2)) {
                                    i4 = 1;
                                } else {
                                    i4 = i;
                                }
                                if (z && i21 != -1) {
                                    Iterator it = arrayList3.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (((uez) it.next()).a.a == i21) {
                                                i5 = 1;
                                                break;
                                            }
                                        } else {
                                            i5 = i;
                                            break;
                                        }
                                    }
                                } else {
                                    i5 = i;
                                    break;
                                }
                                if (i4 == 0 || i5 != 0) {
                                    pclVar2 = pclVar;
                                    pclVar2.h = aVar;
                                } else {
                                    pclVar2 = pclVar;
                                    pclVar2.c.d(aVar);
                                }
                                size = (i22 == 2 || i2 != -1) ? i2 : arrayList4.size();
                                arrayList6 = arrayList4;
                                arrayList6.add(pclVar2);
                                i19 = i23;
                                j4 = jMax;
                            }
                            j2 = -9223372036854775807L;
                            if (j2 != -9223372036854775807L) {
                                fsy fsyVar2 = new fsy(j2);
                                i3 = 1;
                                e2l[] e2lVarArr5 = new e2l[1];
                                e2lVarArr5[i] = fsyVar2;
                                f2lVar = new f2l(e2lVarArr5);
                            } else {
                                i3 = 1;
                                f2lVar = null;
                            }
                            if (i22 == i3) {
                                nudVarA.M = i6;
                                nudVarA.N = i7;
                            }
                            f2l f2lVar11 = aVar2.m;
                            arrayList5 = this.j;
                            if (arrayList5.isEmpty()) {
                                f2lVar2 = null;
                            } else {
                                f2lVar2 = new f2l(arrayList5);
                            }
                            f2lVar3 = f2lVar8;
                            f2lVar4 = f2lVar9;
                            f2l[] f2lVarArr2 = {f2lVar2, f2lVar3, f2lVar4, f2lVar};
                            f2lVar5 = f2lVar7;
                            swi.L(i22, f2lVar5, nudVarA, f2lVar11, f2lVarArr2);
                            nudVarA.n = b4l.n(str);
                            aVar = new a(nudVarA);
                            if (Objects.equals(str2, "audio/mpeg")) {
                                i4 = 1;
                            } else {
                                i4 = 1;
                            }
                            if (z) {
                                i5 = i;
                                break;
                            } else {
                                i5 = i;
                                break;
                            }
                            if (i4 == 0) {
                                pclVar2 = pclVar;
                                pclVar2.h = aVar;
                            } else {
                                pclVar2 = pclVar;
                                pclVar2.h = aVar;
                            }
                            if (i22 == 2) {
                            }
                            arrayList6 = arrayList4;
                            arrayList6.add(pclVar2);
                            i19 = i23;
                            j4 = jMax;
                        }
                        i18++;
                        i17 = size;
                        arrayList10 = arrayList6;
                        f2lVar6 = f2lVar4;
                        arrayListJ = arrayList14;
                        arrayList13 = arrayList3;
                        arrayList = arrayList;
                        f2lVarK = f2lVar3;
                        f2lVarF = f2lVar5;
                        strM = str;
                    }
                    size = i17;
                    f2lVar5 = f2lVarF;
                    f2lVar3 = f2lVarK;
                    f2lVar4 = f2lVar6;
                    arrayList6 = arrayList4;
                    i18++;
                    i17 = size;
                    arrayList10 = arrayList6;
                    f2lVar6 = f2lVar4;
                    arrayListJ = arrayList14;
                    arrayList13 = arrayList3;
                    arrayList = arrayList;
                    f2lVarK = f2lVar3;
                    f2lVarF = f2lVar5;
                    strM = str;
                }
                int i31 = i17;
                arrayList2 = arrayList13;
                int i32 = -1;
                pcl[] pclVarArr = (pcl[]) arrayList10.toArray(new pcl[i]);
                this.G = pclVarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[pclVarArr.length][];
                    int[] iArr2 = new int[pclVarArr.length];
                    long[] jArr3 = new long[pclVarArr.length];
                    boolean[] zArr = new boolean[pclVarArr.length];
                    for (int i33 = 0; i33 < pclVarArr.length; i33++) {
                        jArr[i33] = new long[pclVarArr[i33].b.b];
                        jArr3[i33] = pclVarArr[i33].b.f[0];
                    }
                    int i34 = 0;
                    while (i34 < pclVarArr.length) {
                        long j7 = Long.MAX_VALUE;
                        int i35 = i32;
                        for (int i36 = 0; i36 < pclVarArr.length; i36++) {
                            if (!zArr[i36]) {
                                long j8 = jArr3[i36];
                                if (j8 <= j7) {
                                    i35 = i36;
                                    j7 = j8;
                                }
                            }
                        }
                        int i37 = iArr2[i35];
                        long[] jArr4 = jArr[i35];
                        jArr4[i37] = j3;
                        uez uezVar4 = pclVarArr[i35].b;
                        pcl[] pclVarArr2 = pclVarArr;
                        j3 += (long) uezVar4.d[i37];
                        int i38 = i37 + 1;
                        iArr2[i35] = i38;
                        if (i38 < jArr4.length) {
                            jArr3[i35] = uezVar4.f[i38];
                        } else {
                            zArr[i35] = true;
                            i34++;
                        }
                        pclVarArr = pclVarArr2;
                        i32 = -1;
                    }
                }
                this.H = jArr;
                this.F.E();
                this.F.m(new ocl(j4, this.G, i31));
                arrayDeque.clear();
                this.B = true;
                if (this.y) {
                }
            } else if (!arrayDeque.isEmpty()) {
                ((mcl) arrayDeque.peek()).f.add(mclVar);
            }
        }
        int i39 = this.n;
        if (i39 == 4 || i39 == 2) {
            return;
        }
        this.n = 0;
        this.q = 0;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
