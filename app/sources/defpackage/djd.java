package defpackage;

import androidx.media3.common.ParserException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class djd implements c7c {
    public final lop a = new lop(4);
    public final lop b = new lop(9);
    public final lop c = new lop(11);
    public final lop d = new lop();
    public final ayu e;
    public e7c f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public yd2 o;
    public ti20 p;

    public djd() {
        ayu ayuVar = new ayu(new eh9(), (byte) 14);
        ayuVar.d = -9223372036854775807L;
        ayuVar.e = new long[0];
        ayuVar.f = new long[0];
        this.e = ayuVar;
        this.g = (byte) 1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:145:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:184:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0170  */
    /* JADX WARN: Code duplicated, block: B:58:0x0178  */
    /* JADX WARN: Code duplicated, block: B:94:0x029d  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b2  */
    /* JADX WARN: Type inference failed for: r3v45, types: [int, short] */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        long j;
        long j2;
        short s;
        boolean z;
        boolean z2;
        long j3;
        byte b;
        this.f.getClass();
        while (true) {
            byte b2 = this.g;
            boolean z3 = true;
            if (b2 == 1) {
                lop lopVar = this.b;
                if (!d7cVar.o(lopVar.a, 0, 9, true)) {
                    return -1;
                }
                lopVar.M(0);
                lopVar.N(4);
                int iZ = lopVar.z();
                boolean z4 = (iZ & 4) != 0;
                boolean z5 = (iZ & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new yd2(this.f.I(8, 1), (byte) 14);
                }
                if (z5 && this.p == null) {
                    b = 2;
                    this.p = new ti20(this.f.I(9, 2));
                } else {
                    b = 2;
                }
                this.f.E();
                this.j = lopVar.m() - 5;
                this.g = b;
            } else if (b2 == 2) {
                d7cVar.H(this.j);
                this.j = 0;
                this.g = (byte) 3;
            } else if (b2 == 3) {
                lop lopVar2 = this.c;
                if (!d7cVar.o(lopVar2.a, 0, 11, true)) {
                    return -1;
                }
                lopVar2.M(0);
                this.k = lopVar2.z();
                this.l = lopVar2.C();
                this.m = lopVar2.C();
                this.m = (((long) (lopVar2.z() << 24)) | this.m) * 1000;
                lopVar2.N(3);
                this.g = (byte) 4;
            } else {
                if (b2 != 4) {
                    ea20.q();
                    return 0;
                }
                boolean z6 = this.h;
                ayu ayuVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else {
                    if (ayuVar.d == -9223372036854775807L) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    s = this.k;
                    if (s == 8 || this.o == null) {
                        int i = 4;
                        if (s != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.m(new yw2(-9223372036854775807L));
                                this.n = true;
                            }
                            ti20 ti20Var = this.p;
                            lop lopVarG = g(d7cVar);
                            ti20Var.getClass();
                            int iZ2 = lopVarG.z();
                            int i2 = (iZ2 >> 4) & 15;
                            int i3 = iZ2 & 15;
                            if (i3 != 7) {
                                final String strF = fbu.f(i3, "Video format not supported: ");
                                throw new ParserException(strF) { // from class: androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            ti20Var.i = i2;
                            if (i2 != 5) {
                                lop lopVar3 = ti20Var.d;
                                jbz jbzVar = (jbz) ti20Var.c;
                                lop lopVar4 = ti20Var.e;
                                int iZ3 = lopVarG.z();
                                lopVarG.f(3);
                                byte[] bArr = lopVarG.a;
                                int i4 = lopVarG.b;
                                int i5 = i4 + 1;
                                lopVarG.b = i5;
                                int i6 = ((bArr[i4] & 255) << 24) >> 8;
                                int i7 = i4 + 2;
                                lopVarG.b = i7;
                                int i8 = ((bArr[i5] & 255) << 8) | i6;
                                lopVarG.b = i4 + 3;
                                long j4 = (((long) (i8 | (bArr[i7] & 255))) * 1000) + j2;
                                if (iZ3 != 0 || ti20Var.g) {
                                    if (iZ3 == 1 && ti20Var.g) {
                                        int i9 = ti20Var.i == 1 ? 1 : 0;
                                        if (ti20Var.h || i9 != 0) {
                                            byte[] bArr2 = lopVar4.a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i10 = 4 - ti20Var.f;
                                            int i11 = 0;
                                            while (lopVarG.a() > 0) {
                                                lopVarG.k(lopVar4.a, i10, ti20Var.f);
                                                lopVar4.M(0);
                                                int iD = lopVar4.D();
                                                lopVar3.M(0);
                                                jbzVar.g(i, lopVar3);
                                                jbzVar.g(iD, lopVarG);
                                                i11 = i11 + 4 + iD;
                                                i = 4;
                                            }
                                            ((jbz) ti20Var.c).a(j4, i9, i11, 0, null);
                                            ti20Var.h = true;
                                            z2 = true;
                                        }
                                    }
                                    z = z2;
                                    z3 = true;
                                } else {
                                    byte[] bArr3 = new byte[lopVarG.a()];
                                    lop lopVar5 = new lop(bArr3);
                                    lopVarG.k(bArr3, 0, lopVarG.a());
                                    vw2 vw2VarA = vw2.a(lopVar5);
                                    ti20Var.f = vw2VarA.b;
                                    nud nudVar = new nud();
                                    nudVar.n = b4l.n("video/x-flv");
                                    nudVar.o = b4l.n("video/avc");
                                    nudVar.k = vw2VarA.l;
                                    nudVar.v = vw2VarA.c;
                                    nudVar.w = vw2VarA.d;
                                    nudVar.D = vw2VarA.k;
                                    nudVar.r = vw2VarA.a;
                                    yjx.s(nudVar, jbzVar);
                                    ti20Var.g = true;
                                }
                                z2 = false;
                                if (z2) {
                                }
                                z3 = true;
                            }
                        } else if (s == 18 || this.n) {
                            d7cVar.H(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            lop lopVarG2 = g(d7cVar);
                            if (lopVarG2.z() == 2 && "onMetaData".equals(ayu.X1(lopVarG2)) && lopVarG2.a() != 0 && lopVarG2.z() == 8) {
                                HashMap mapW1 = ayu.W1(lopVarG2);
                                Object obj = mapW1.get("duration");
                                if (obj instanceof Double) {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue > 0.0d) {
                                        ayuVar.d = (long) (dDoubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = mapW1.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        ayuVar.e = new long[size];
                                        ayuVar.f = new long[size];
                                        for (int i12 = 0; i12 < size; i12++) {
                                            Object obj5 = list.get(i12);
                                            Object obj6 = list2.get(i12);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                ayuVar.e = new long[0];
                                                ayuVar.f = new long[0];
                                                break;
                                            }
                                            ayuVar.e[i12] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            ayuVar.f[i12] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j5 = ayuVar.d;
                            if (j5 != -9223372036854775807L) {
                                this.f.m(new iig(j5, ayuVar.f, ayuVar.e));
                                this.n = true;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.m(new yw2(-9223372036854775807L));
                            this.n = true;
                        }
                        yd2 yd2Var = this.o;
                        lop lopVarG3 = g(d7cVar);
                        jbz jbzVar2 = (jbz) yd2Var.c;
                        if (yd2Var.d) {
                            lopVarG3.N(1);
                        } else {
                            int iZ4 = lopVarG3.z();
                            int i13 = (iZ4 >> 4) & 15;
                            yd2Var.f = i13;
                            if (i13 == 2) {
                                int i14 = yd2.g[(iZ4 >> 2) & 3];
                                nud nudVar2 = new nud();
                                nudVar2.n = b4l.n("video/x-flv");
                                nudVar2.o = b4l.n("audio/mpeg");
                                nudVar2.I = 1;
                                nudVar2.K = i14;
                                yjx.s(nudVar2, jbzVar2);
                                yd2Var.e = true;
                            } else if (i13 == 7 || i13 == 8) {
                                String str = i13 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                nud nudVar3 = new nud();
                                nudVar3.n = b4l.n("video/x-flv");
                                nudVar3.o = b4l.n(str);
                                nudVar3.I = 1;
                                nudVar3.K = 8000;
                                yjx.s(nudVar3, jbzVar2);
                                yd2Var.e = true;
                            } else if (i13 != 10) {
                                final String str2 = "Audio format not supported: " + yd2Var.f;
                                throw new ParserException(str2) { // from class: androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            yd2Var.d = true;
                        }
                        jbz jbzVar3 = (jbz) yd2Var.c;
                        if (yd2Var.f == 2) {
                            int iA = lopVarG3.a();
                            jbzVar3.g(iA, lopVarG3);
                            ((jbz) yd2Var.c).a(j2, 1, iA, 0, null);
                        } else {
                            int iZ5 = lopVarG3.z();
                            if (iZ5 == 0 && !yd2Var.e) {
                                int iA2 = lopVarG3.a();
                                byte[] bArr4 = new byte[iA2];
                                lopVarG3.k(bArr4, 0, iA2);
                                o0 o0VarE = wv7.E(new xb4(bArr4, iA2, (byte) 1), false);
                                nud nudVar4 = new nud();
                                nudVar4.n = b4l.n("video/x-flv");
                                nudVar4.o = b4l.n("audio/mp4a-latm");
                                nudVar4.k = o0VarE.c;
                                nudVar4.I = o0VarE.b;
                                nudVar4.K = o0VarE.a;
                                nudVar4.r = Collections.singletonList(bArr4);
                                yjx.s(nudVar4, jbzVar3);
                                yd2Var.e = true;
                            } else if (yd2Var.f != 10 || iZ5 == 1) {
                                int iA3 = lopVarG3.a();
                                jbzVar3.g(iA3, lopVarG3);
                                ((jbz) yd2Var.c).a(j2, 1, iA3, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        if (ayuVar.d == -9223372036854775807L) {
                            j3 = -this.m;
                        } else {
                            j3 = 0;
                        }
                        this.i = j3;
                    }
                    this.j = 4;
                    this.g = (byte) 2;
                    if (z3) {
                        return 0;
                    }
                }
                j2 = j;
                s = this.k;
                if (s == 8) {
                    int i15 = 4;
                    if (s != 9) {
                        if (s == 18) {
                        }
                        d7cVar.H(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (s == 18) {
                        }
                        d7cVar.H(this.l);
                        z = false;
                        z3 = false;
                    }
                } else {
                    int i16 = 4;
                    if (s != 9) {
                        if (s == 18) {
                        }
                        d7cVar.H(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (s == 18) {
                        }
                        d7cVar.H(this.l);
                        z = false;
                        z3 = false;
                    }
                }
                if (!this.h) {
                    this.h = true;
                    if (ayuVar.d == -9223372036854775807L) {
                        j3 = -this.m;
                    } else {
                        j3 = 0;
                    }
                    this.i = j3;
                }
                this.j = 4;
                this.g = (byte) 2;
                if (z3) {
                    return 0;
                }
            }
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        lop lopVar = this.a;
        ym8 ym8Var = (ym8) d7cVar;
        ym8Var.g(lopVar.a, 0, 3, false);
        lopVar.M(0);
        if (lopVar.C() == 4607062) {
            ym8Var.g(lopVar.a, 0, 2, false);
            lopVar.M(0);
            if ((lopVar.G() & 250) == 0) {
                ym8Var.g(lopVar.a, 0, 4, false);
                lopVar.M(0);
                int iM = lopVar.m();
                ym8Var.g = 0;
                ym8Var.a(iM, false);
                ym8Var.g(lopVar.a, 0, 4, false);
                lopVar.M(0);
                if (lopVar.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.f = e7cVar;
    }

    public final lop g(d7c d7cVar) {
        int i = this.l;
        lop lopVar = this.d;
        byte[] bArr = lopVar.a;
        if (i > bArr.length) {
            lopVar.K(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            lopVar.M(0);
        }
        lopVar.L(this.l);
        d7cVar.readFully(lopVar.a, 0, this.l);
        return lopVar;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
