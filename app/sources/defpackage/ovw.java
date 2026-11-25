package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ovw {
    public static final long a = roy.g(14);
    public static final long b = roy.g(0);
    public static final long c = vz4.i;
    public static final wly d;

    static {
        long j = vz4.b;
        d = j != 16 ? new l05(j) : jy9.I;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0185  */
    /* JADX WARN: Code duplicated, block: B:107:0x018a  */
    /* JADX WARN: Code duplicated, block: B:108:0x018d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0191  */
    /* JADX WARN: Code duplicated, block: B:111:0x0194  */
    /* JADX WARN: Code duplicated, block: B:113:0x0198  */
    /* JADX WARN: Code duplicated, block: B:114:0x019b  */
    /* JADX WARN: Code duplicated, block: B:116:0x019e  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:129:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:132:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:13:0x004b A[PHI: r19
  0x004b: PHI (r19v5 jy9) = 
  (r19v0 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
  (r19v6 jy9)
 binds: [B:6:0x0034, B:35:0x0092, B:44:0x00b2, B:41:0x00a8, B:38:0x009e, B:33:0x0086, B:30:0x007c, B:25:0x006d, B:22:0x0067, B:19:0x005d, B:11:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:140:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01df  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:14:0x004d A[PHI: r15 r19
  0x004d: PHI (r15v6 s73) = (r15v7 s73), (r15v9 s73), (r15v9 s73), (r15v10 s73) binds: [B:13:0x004b, B:57:0x00dc, B:52:0x00cd, B:47:0x00be] A[DONT_GENERATE, DONT_INLINE]
  0x004d: PHI (r19v4 jy9) = (r19v5 jy9), (r19v6 jy9), (r19v6 jy9), (r19v6 jy9) binds: [B:13:0x004b, B:57:0x00dc, B:52:0x00cd, B:47:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x004f A[PHI: r15 r19
  0x004f: PHI (r15v5 s73) = (r15v6 s73), (r15v9 s73) binds: [B:14:0x004d, B:63:0x00f0] A[DONT_GENERATE, DONT_INLINE]
  0x004f: PHI (r19v3 jy9) = (r19v4 jy9), (r19v6 jy9) binds: [B:14:0x004d, B:63:0x00f0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:70:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:0x010e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:80:0x0127  */
    /* JADX WARN: Code duplicated, block: B:81:0x012a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x013a  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0143  */
    /* JADX WARN: Code duplicated, block: B:94:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x016e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173 A[ADDED_TO_REGION] */
    public static final nvw a(nvw nvwVar, long j, yl3 yl3Var, float f, long j2, grd grdVar, crd crdVar, drd drdVar, gqd gqdVar, String str, long j3, s73 s73Var, xly xlyVar, w7j w7jVar, long j4, ujy ujyVar, fwv fwvVar, hzg hzgVar, vbh vbhVar) {
        jy9 jy9Var;
        s73 s73Var2;
        vbh vbhVar2;
        fwv fwvVar2;
        wly l05Var;
        wly wlyVar;
        boolean z;
        long j5;
        grd grdVar2;
        crd crdVar2;
        xly xlyVar2;
        w7j w7jVar2;
        long j6;
        ujy ujyVar2;
        fwv fwvVar3;
        vbh vbhVar3;
        long jP;
        long j7;
        drd drdVar2 = drdVar;
        gqd gqdVar2 = gqdVar;
        String str2 = str;
        long j8 = j3;
        jy9 jy9Var2 = jy9.I;
        soy[] soyVarArr = qoy.b;
        long j9 = j2 & 1095216660480L;
        if (j9 != 0) {
            jy9Var = jy9Var2;
            if (!qoy.a(j2, nvwVar.b)) {
                s73Var2 = s73Var;
                fwvVar2 = fwvVar;
                vbhVar2 = vbhVar;
            }
            if (yl3Var != null) {
                if (yl3Var instanceof wrw) {
                    jP = d3j.P(((wrw) yl3Var).a, f);
                    if (jP != 16) {
                        l05Var = new l05(jP);
                    } else {
                        l05Var = jy9Var;
                    }
                } else {
                    if (yl3Var instanceof dwv) {
                        k530.a();
                        return null;
                    }
                    l05Var = new am3((dwv) yl3Var, f);
                }
            } else if (j != 16) {
                l05Var = new l05(j);
            } else {
                l05Var = jy9Var;
            }
            wlyVar = nvwVar.a;
            wlyVar.getClass();
            z = l05Var instanceof am3;
            if (!z && (wlyVar instanceof am3)) {
                am3 am3Var = (am3) l05Var;
                l05Var = new am3(am3Var.b, d3j.v(am3Var.c, new lxx(wlyVar, (byte) 2)));
            } else if ((z || (wlyVar instanceof am3)) && ((!z && (wlyVar instanceof am3)) || l05Var.equals(jy9Var))) {
            }
            if (gqdVar2 == null) {
                gqdVar2 = nvwVar.f;
            }
            if (j9 == 0) {
                j5 = nvwVar.b;
            } else {
                j5 = j2;
            }
            if (grdVar == null) {
                grdVar2 = nvwVar.c;
            } else {
                grdVar2 = grdVar;
            }
            if (crdVar == null) {
                crdVar2 = nvwVar.d;
            } else {
                crdVar2 = crdVar;
            }
            if (drdVar2 == null) {
                drdVar2 = nvwVar.e;
            }
            if (str2 == null) {
                str2 = nvwVar.g;
            }
            if ((j8 & 1095216660480L) == 0) {
                j8 = nvwVar.h;
            }
            if (s73Var2 == null) {
                s73Var2 = nvwVar.i;
            }
            if (xlyVar == null) {
                xlyVar2 = nvwVar.j;
            } else {
                xlyVar2 = xlyVar;
            }
            if (w7jVar == null) {
                w7jVar2 = nvwVar.k;
            } else {
                w7jVar2 = w7jVar;
            }
            if (j4 != 16) {
                j6 = j4;
            } else {
                j6 = nvwVar.l;
            }
            long j10 = j6;
            if (ujyVar == null) {
                ujyVar2 = nvwVar.m;
            } else {
                ujyVar2 = ujyVar;
            }
            if (fwvVar2 == null) {
                fwvVar3 = nvwVar.n;
            } else {
                fwvVar3 = fwvVar2;
            }
            if (vbhVar2 == null) {
                vbhVar3 = nvwVar.o;
            } else {
                vbhVar3 = vbhVar2;
            }
            return new nvw(l05Var, j5, grdVar2, crdVar2, drdVar2, gqdVar2, str2, j8, s73Var2, xlyVar2, w7jVar2, j10, ujyVar2, fwvVar3, hzgVar, vbhVar3);
        }
        jy9Var = jy9Var2;
        if (yl3Var != null || j == 16) {
            if ((crdVar != null || crdVar.equals(nvwVar.d)) && ((grdVar == null || grdVar.equals(nvwVar.c)) && ((gqdVar2 == null || gqdVar2 == nvwVar.f) && (((j8 & 1095216660480L) == 0 || qoy.a(j8, nvwVar.h)) && ((ujyVar == null || ujyVar.equals(nvwVar.m)) && Intrinsics.f(yl3Var, nvwVar.a.r()) && ((yl3Var == null || f == nvwVar.a.b()) && ((drdVar2 == null || drdVar2.equals(nvwVar.e)) && (str2 == null || str2.equals(nvwVar.g))))))))) {
                if (s73Var != null) {
                    s73Var2 = s73Var;
                    if (s73Var2.equals(nvwVar.i)) {
                    }
                } else {
                    s73Var2 = s73Var;
                }
                if (xlyVar != null || xlyVar.equals(nvwVar.j)) {
                    if (w7jVar != null || w7jVar.equals(nvwVar.k)) {
                        if (j4 != 16) {
                            j7 = nvwVar.l;
                            int i = vz4.k;
                            if (l610.a(j4, j7)) {
                            }
                            vbhVar2 = vbhVar;
                        }
                        fwvVar2 = fwvVar;
                        if (fwvVar2 != null || fwvVar2.equals(nvwVar.n)) {
                            vbhVar2 = vbhVar;
                            if (vbhVar2 != null || vbhVar2.equals(nvwVar.o)) {
                                return nvwVar;
                            }
                        } else {
                            vbhVar2 = vbhVar;
                        }
                    }
                    fwvVar2 = fwvVar;
                    vbhVar2 = vbhVar;
                }
            } else {
                s73Var2 = s73Var;
            }
            fwvVar2 = fwvVar;
            vbhVar2 = vbhVar;
        } else {
            long jE = nvwVar.a.e();
            int i2 = vz4.k;
            if (l610.a(j, jE)) {
                if (crdVar != null) {
                    if (s73Var != null) {
                        s73Var2 = s73Var;
                        if (s73Var2.equals(nvwVar.i)) {
                            fwvVar2 = fwvVar;
                            vbhVar2 = vbhVar;
                        }
                    } else {
                        s73Var2 = s73Var;
                    }
                    if (xlyVar != null) {
                    }
                    if (w7jVar != null) {
                    }
                    if (j4 != 16) {
                        j7 = nvwVar.l;
                        int i3 = vz4.k;
                        if (l610.a(j4, j7)) {
                            fwvVar2 = fwvVar;
                        }
                        vbhVar2 = vbhVar;
                    }
                    fwvVar2 = fwvVar;
                    if (fwvVar2 != null) {
                    }
                    vbhVar2 = vbhVar;
                    if (vbhVar2 != null) {
                    }
                    return nvwVar;
                }
                if (s73Var != null) {
                    s73Var2 = s73Var;
                    if (s73Var2.equals(nvwVar.i)) {
                        fwvVar2 = fwvVar;
                        vbhVar2 = vbhVar;
                    }
                } else {
                    s73Var2 = s73Var;
                }
                if (xlyVar != null) {
                }
                if (w7jVar != null) {
                }
                if (j4 != 16) {
                    j7 = nvwVar.l;
                    int i4 = vz4.k;
                    if (l610.a(j4, j7)) {
                        fwvVar2 = fwvVar;
                    }
                    vbhVar2 = vbhVar;
                }
                fwvVar2 = fwvVar;
                if (fwvVar2 != null) {
                }
                vbhVar2 = vbhVar;
                if (vbhVar2 != null) {
                }
                return nvwVar;
            }
            s73Var2 = s73Var;
            fwvVar2 = fwvVar;
            vbhVar2 = vbhVar;
        }
        if (yl3Var != null) {
            if (yl3Var instanceof wrw) {
                jP = d3j.P(((wrw) yl3Var).a, f);
                if (jP != 16) {
                    l05Var = new l05(jP);
                } else {
                    l05Var = jy9Var;
                }
            } else {
                if (yl3Var instanceof dwv) {
                    k530.a();
                    return null;
                }
                l05Var = new am3((dwv) yl3Var, f);
            }
        } else if (j != 16) {
            l05Var = new l05(j);
        } else {
            l05Var = jy9Var;
        }
        wlyVar = nvwVar.a;
        wlyVar.getClass();
        z = l05Var instanceof am3;
        if (!z) {
            l05Var = z ? wlyVar : wlyVar;
        } else if (z) {
        }
        if (gqdVar2 == null) {
            gqdVar2 = nvwVar.f;
        }
        if (j9 == 0) {
            j5 = nvwVar.b;
        } else {
            j5 = j2;
        }
        if (grdVar == null) {
            grdVar2 = nvwVar.c;
        } else {
            grdVar2 = grdVar;
        }
        if (crdVar == null) {
            crdVar2 = nvwVar.d;
        } else {
            crdVar2 = crdVar;
        }
        if (drdVar2 == null) {
            drdVar2 = nvwVar.e;
        }
        if (str2 == null) {
            str2 = nvwVar.g;
        }
        if ((j8 & 1095216660480L) == 0) {
            j8 = nvwVar.h;
        }
        if (s73Var2 == null) {
            s73Var2 = nvwVar.i;
        }
        if (xlyVar == null) {
            xlyVar2 = nvwVar.j;
        } else {
            xlyVar2 = xlyVar;
        }
        if (w7jVar == null) {
            w7jVar2 = nvwVar.k;
        } else {
            w7jVar2 = w7jVar;
        }
        if (j4 != 16) {
            j6 = j4;
        } else {
            j6 = nvwVar.l;
        }
        long j11 = j6;
        if (ujyVar == null) {
            ujyVar2 = nvwVar.m;
        } else {
            ujyVar2 = ujyVar;
        }
        if (fwvVar2 == null) {
            fwvVar3 = nvwVar.n;
        } else {
            fwvVar3 = fwvVar2;
        }
        if (vbhVar2 == null) {
            vbhVar3 = nvwVar.o;
        } else {
            vbhVar3 = vbhVar2;
        }
        return new nvw(l05Var, j5, grdVar2, crdVar2, drdVar2, gqdVar2, str2, j8, s73Var2, xlyVar2, w7jVar2, j11, ujyVar2, fwvVar3, hzgVar, vbhVar3);
    }
}
