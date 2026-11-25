package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q9g extends wgj {
    public static final s4f d = new s4f(24);
    public static final s4f e = new s4f(25);
    public final o9g c;

    public q9g(o9g o9gVar) {
        this.c = o9gVar;
    }

    public static xj1 b0(lop lopVar, int i, int i2) {
        int iT0;
        String strConcat;
        int iZ = lopVar.z();
        Charset charsetQ0 = q0(iZ);
        int i3 = i - 1;
        byte[] bArr = new byte[i3];
        lopVar.k(bArr, 0, i3);
        if (i2 == 2) {
            strConcat = "image/" + yqk.G(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iT0 = 2;
        } else {
            iT0 = t0(0, bArr);
            String strG = yqk.G(new String(bArr, 0, iT0, StandardCharsets.ISO_8859_1));
            strConcat = strG.indexOf(47) == -1 ? "image/".concat(strG) : strG;
        }
        int i4 = bArr[iT0 + 1] & 255;
        int i5 = iT0 + 2;
        int iS0 = s0(bArr, i5, iZ);
        String str = new String(bArr, i5, iS0 - i5, charsetQ0);
        int iP0 = p0(iZ) + iS0;
        return new xj1(i4, strConcat, str, i3 <= iP0 ? va20.b : Arrays.copyOfRange(bArr, iP0, i3));
    }

    public static wh4 c0(lop lopVar, int i, int i2, boolean z, int i3, o9g o9gVar) throws Throwable {
        int i4 = lopVar.b;
        int iT0 = t0(i4, lopVar.a);
        String str = new String(lopVar.a, i4, iT0 - i4, StandardCharsets.ISO_8859_1);
        lopVar.M(iT0 + 1);
        int iM = lopVar.m();
        int iM2 = lopVar.m();
        if (iM > iM2) {
            return null;
        }
        long jB = lopVar.B();
        if (jB == 4294967295L) {
            jB = -1;
        }
        long jB2 = lopVar.B();
        long j = jB2 == 4294967295L ? -1L : jB2;
        ArrayList arrayList = new ArrayList();
        int i5 = i4 + i;
        while (lopVar.b < i5) {
            r9g r9gVarF0 = f0(i2, lopVar, z, i3, o9gVar);
            if (r9gVarF0 != null) {
                arrayList.add(r9gVarF0);
            }
        }
        return new wh4(str, iM, iM2, jB, j, (r9g[]) arrayList.toArray(new r9g[0]));
    }

    public static yh4 d0(lop lopVar, int i, int i2, boolean z, int i3, o9g o9gVar) throws Throwable {
        int i4 = lopVar.b;
        int iT0 = t0(i4, lopVar.a);
        String str = new String(lopVar.a, i4, iT0 - i4, StandardCharsets.ISO_8859_1);
        lopVar.M(iT0 + 1);
        int iZ = lopVar.z();
        boolean z2 = (iZ & 2) != 0;
        boolean z3 = (iZ & 1) != 0;
        int iZ2 = lopVar.z();
        String[] strArr = new String[iZ2];
        for (int i5 = 0; i5 < iZ2; i5++) {
            int i6 = lopVar.b;
            int iT1 = t0(i6, lopVar.a);
            strArr[i5] = new String(lopVar.a, i6, iT1 - i6, StandardCharsets.ISO_8859_1);
            lopVar.M(iT1 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i7 = i4 + i;
        while (lopVar.b < i7) {
            r9g r9gVarF0 = f0(i2, lopVar, z, i3, o9gVar);
            if (r9gVarF0 != null) {
                arrayList.add(r9gVarF0);
            }
        }
        return new yh4(str, z2, z3, strArr, (r9g[]) arrayList.toArray(new r9g[0]));
    }

    public static u15 e0(int i, lop lopVar) {
        if (i < 4) {
            return null;
        }
        int iZ = lopVar.z();
        Charset charsetQ0 = q0(iZ);
        byte[] bArr = new byte[3];
        lopVar.k(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i2 = i - 4;
        byte[] bArr2 = new byte[i2];
        lopVar.k(bArr2, 0, i2);
        int iS0 = s0(bArr2, 0, iZ);
        String str2 = new String(bArr2, 0, iS0, charsetQ0);
        int iP0 = p0(iZ) + iS0;
        return new u15(str, str2, j0(bArr2, iP0, s0(bArr2, iP0, iZ), charsetQ0));
    }

    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x021c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0222  */
    /* JADX WARN: Code duplicated, block: B:185:0x022f A[Catch: all -> 0x0216, Exception -> 0x0218, OutOfMemoryError -> 0x021a, TRY_LEAVE, TryCatch #8 {Exception -> 0x0218, OutOfMemoryError -> 0x021a, all -> 0x0216, blocks: (B:171:0x0211, B:184:0x022a, B:185:0x022f), top: B:199:0x01ff }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0251  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0251, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [r9g] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [lop] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [lop] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [lop] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static r9g f0(int i, lop lopVar, boolean z, int i2, o9g o9gVar) throws Throwable {
        int iD;
        int i3;
        ?? r1;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        ?? r9;
        int i4;
        int i5;
        ?? r2;
        Throwable th;
        ?? r3;
        ?? r12;
        ?? r10;
        ?? r11;
        lop lopVar2;
        Object eb3Var;
        int i6 = i;
        int iZ = lopVar.z();
        int iZ2 = lopVar.z();
        int iZ3 = lopVar.z();
        int iZ4 = i6 >= 3 ? lopVar.z() : 0;
        if (i6 == 4) {
            iD = lopVar.D();
            if (!z) {
                iD = (((iD >> 24) & 255) << 21) | (iD & 255) | (((iD >> 8) & 255) << 7) | (((iD >> 16) & 255) << 14);
            }
        } else {
            iD = i6 == 3 ? lopVar.D() : lopVar.C();
        }
        int iU0 = iD;
        int iG = i6 >= 3 ? lopVar.G() : 0;
        if (iZ == 0 && iZ2 == 0 && iZ3 == 0 && iZ4 == 0 && iU0 == 0 && iG == 0) {
            lopVar.M(lopVar.c);
            return null;
        }
        int i7 = lopVar.b + iU0;
        if (i7 > lopVar.c) {
            sm30.I("Id3Decoder", "Frame size exceeds remaining tag data");
            lopVar.M(lopVar.c);
            return null;
        }
        if (o9gVar != null) {
            boolean zB = o9gVar.b(i6, iZ, iZ2, iZ3, iZ4);
            i6 = i6;
            r1 = iZ;
            i3 = iZ2;
            if (!zB) {
                lopVar.M(i7);
                return null;
            }
        } else {
            i3 = iZ2;
            r1 = iZ;
        }
        if (i6 == 3) {
            z2 = (iG & 128) != 0;
            z5 = (iG & 64) != 0;
            z6 = false;
            z4 = (iG & 32) != 0;
            z3 = z2;
        } else if (i6 == 4) {
            boolean z7 = (iG & 64) != 0;
            boolean z8 = (iG & 8) != 0;
            z5 = (iG & 4) != 0;
            z6 = (iG & 2) != 0;
            z3 = (iG & 1) != 0;
            boolean z9 = z8;
            z4 = z7;
            z2 = z9;
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
        }
        if (z2 || z5) {
            sm30.I("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            lopVar.M(i7);
            return null;
        }
        if (z4) {
            iU0--;
            lopVar.N(1);
        }
        if (z3) {
            iU0 -= 4;
            lopVar.N(4);
        }
        if (z6) {
            iU0 = u0(iU0, lopVar);
        }
        try {
            try {
                if (r1 == 84 && i3 == 88 && iZ3 == 88 && (i6 == 2 || iZ4 == 88)) {
                    eb3Var = m0(iU0, lopVar);
                } else if (r1 == 84) {
                    eb3Var = k0(iU0, lopVar, r0(i6, r1, i3, iZ3, iZ4));
                } else if (r1 == 87 && i3 == 88 && iZ3 == 88 && (i6 == 2 || iZ4 == 88)) {
                    eb3Var = o0(iU0, lopVar);
                } else {
                    if (r1 != 87) {
                        if (r1 == 80 && i3 == 82 && iZ3 == 73 && iZ4 == 86) {
                            eb3Var = i0(iU0, lopVar);
                        } else {
                            th = null;
                            try {
                                if (r1 != 71 || i3 != 69 || iZ3 != 79 || (iZ4 != 66 && i6 != 2)) {
                                    if (i6 == 2) {
                                        if (r1 == 80 && i3 == 73 && iZ3 == 67) {
                                            eb3Var = b0(lopVar, iU0, i6);
                                        } else if (r1 != 67 && i3 == 79 && iZ3 == 77 && (iZ4 == 77 || i6 == 2)) {
                                            eb3Var = e0(iU0, lopVar);
                                        } else if (r1 != 67 && i3 == 72 && iZ3 == 65 && iZ4 == 80) {
                                            int i8 = iU0;
                                            iU0 = i3;
                                            i3 = i8;
                                            r11 = r1;
                                            i4 = iZ3;
                                            i5 = iZ4;
                                            try {
                                                eb3Var = c0(lopVar, i3, i6, z, i2, o9gVar);
                                                i6 = i;
                                                r1 = lopVar;
                                            } catch (Exception e2) {
                                                e = e2;
                                                i6 = i;
                                                r2 = lopVar;
                                                r9 = r11;
                                                r2.M(i7);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e3) {
                                                e = e3;
                                                i6 = i;
                                                r2 = lopVar;
                                                r9 = r11;
                                                r2.M(i7);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r3 = lopVar;
                                                r3.M(i7);
                                                throw th;
                                            }
                                        } else {
                                            int i9 = iU0;
                                            iU0 = i3;
                                            i3 = i9;
                                            r11 = r1;
                                            i4 = iZ3;
                                            i5 = iZ4;
                                            try {
                                                if (r11 != 67 && iU0 == 84 && i4 == 79 && i5 == 67) {
                                                    i6 = i;
                                                    lop lopVar3 = lopVar;
                                                    eb3Var = d0(lopVar3, i3, i6, z, i2, o9gVar);
                                                    r1 = lopVar3;
                                                } else {
                                                    i6 = i;
                                                    lopVar2 = lopVar;
                                                    if (r11 != 77 && iU0 == 76 && i4 == 76 && i5 == 84) {
                                                        eb3Var = h0(i3, lopVar2);
                                                        r1 = lopVar2;
                                                    } else {
                                                        String strR0 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                        byte[] bArr = new byte[i3];
                                                        lopVar2.k(bArr, 0, i3);
                                                        eb3Var = new eb3(strR0, bArr);
                                                        r1 = lopVar2;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                r2 = r1;
                                                r9 = r11;
                                                r2.M(i7);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (OutOfMemoryError e5) {
                                                e = e5;
                                                r2 = r1;
                                                r9 = r11;
                                                r2.M(i7);
                                                r12 = th;
                                                r10 = r9;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r3 = r1;
                                                r3.M(i7);
                                                throw th;
                                            }
                                        }
                                    } else if (r1 == 65 && i3 == 80 && iZ3 == 73 && iZ4 == 67) {
                                        eb3Var = b0(lopVar, iU0, i6);
                                    } else {
                                        if (r1 != 67) {
                                        }
                                        if (r1 != 67) {
                                            int i10 = iU0;
                                            iU0 = i3;
                                            i3 = i10;
                                            r11 = r1;
                                            i4 = iZ3;
                                            i5 = iZ4;
                                            if (r11 != 67) {
                                                i6 = i;
                                                lopVar2 = lopVar;
                                                if (r11 != 77) {
                                                    String strR1 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr2 = new byte[i3];
                                                    lopVar2.k(bArr2, 0, i3);
                                                    eb3Var = new eb3(strR1, bArr2);
                                                    r1 = lopVar2;
                                                } else {
                                                    String strR2 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr3 = new byte[i3];
                                                    lopVar2.k(bArr3, 0, i3);
                                                    eb3Var = new eb3(strR2, bArr3);
                                                    r1 = lopVar2;
                                                }
                                            } else {
                                                i6 = i;
                                                lopVar2 = lopVar;
                                                if (r11 != 77) {
                                                    String strR3 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr4 = new byte[i3];
                                                    lopVar2.k(bArr4, 0, i3);
                                                    eb3Var = new eb3(strR3, bArr4);
                                                    r1 = lopVar2;
                                                } else {
                                                    String strR4 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr5 = new byte[i3];
                                                    lopVar2.k(bArr5, 0, i3);
                                                    eb3Var = new eb3(strR4, bArr5);
                                                    r1 = lopVar2;
                                                }
                                            }
                                        } else {
                                            int i11 = iU0;
                                            iU0 = i3;
                                            i3 = i11;
                                            r11 = r1;
                                            i4 = iZ3;
                                            i5 = iZ4;
                                            if (r11 != 67) {
                                                i6 = i;
                                                lopVar2 = lopVar;
                                                if (r11 != 77) {
                                                    String strR5 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr6 = new byte[i3];
                                                    lopVar2.k(bArr6, 0, i3);
                                                    eb3Var = new eb3(strR5, bArr6);
                                                    r1 = lopVar2;
                                                } else {
                                                    String strR6 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr7 = new byte[i3];
                                                    lopVar2.k(bArr7, 0, i3);
                                                    eb3Var = new eb3(strR6, bArr7);
                                                    r1 = lopVar2;
                                                }
                                            } else {
                                                i6 = i;
                                                lopVar2 = lopVar;
                                                if (r11 != 77) {
                                                    String strR7 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr8 = new byte[i3];
                                                    lopVar2.k(bArr8, 0, i3);
                                                    eb3Var = new eb3(strR7, bArr8);
                                                    r1 = lopVar2;
                                                } else {
                                                    String strR8 = r0(i6, r11 == true ? 1 : 0, iU0, i4, i5);
                                                    byte[] bArr9 = new byte[i3];
                                                    lopVar2.k(bArr9, 0, i3);
                                                    eb3Var = new eb3(strR8, bArr9);
                                                    r1 = lopVar2;
                                                }
                                            }
                                        }
                                    }
                                    if (r12 == 0) {
                                        sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
                                    }
                                    return r12;
                                }
                                eb3Var = g0(iU0, lopVar);
                                int i12 = iU0;
                                iU0 = i3;
                                i3 = i12;
                                r11 = r1;
                                i4 = iZ3;
                                i5 = iZ4;
                                r1 = lopVar;
                            } catch (Exception e6) {
                                e = e6;
                                int i13 = iU0;
                                iU0 = i3;
                                i3 = i13;
                                r9 = r1;
                                i4 = iZ3;
                                i5 = iZ4;
                                r2 = lopVar;
                                r2.M(i7);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
                                }
                                return r12;
                            } catch (OutOfMemoryError e7) {
                                e = e7;
                                int i14 = iU0;
                                iU0 = i3;
                                i3 = i14;
                                r9 = r1;
                                i4 = iZ3;
                                i5 = iZ4;
                                r2 = lopVar;
                                r2.M(i7);
                                r12 = th;
                                r10 = r9;
                                if (r12 == 0) {
                                    sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
                                }
                                return r12;
                            }
                        }
                        r1.M(i7);
                        r12 = eb3Var;
                        e = th;
                        r10 = r11;
                        if (r12 == 0) {
                            sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
                        }
                        return r12;
                    }
                    eb3Var = n0(iU0, lopVar, r0(i6, r1, i3, iZ3, iZ4));
                }
                int i15 = iU0;
                iU0 = i3;
                i3 = i15;
                r11 = r1;
                i4 = iZ3;
                i5 = iZ4;
                r1 = lopVar;
                th = null;
                r1.M(i7);
                r12 = eb3Var;
                e = th;
                r10 = r11;
            } catch (Throwable th4) {
                th = th4;
                r3 = lopVar;
            }
        } catch (Exception e8) {
            e = e8;
            int i16 = iU0;
            iU0 = i3;
            i3 = i16;
            r9 = r1;
            i4 = iZ3;
            i5 = iZ4;
            r2 = lopVar;
            th = null;
            r2.M(i7);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
            }
            return r12;
        } catch (OutOfMemoryError e9) {
            e = e9;
            int i17 = iU0;
            iU0 = i3;
            i3 = i17;
            r9 = r1;
            i4 = iZ3;
            i5 = iZ4;
            r2 = lopVar;
            th = null;
            r2.M(i7);
            r12 = th;
            r10 = r9;
            if (r12 == 0) {
                sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
            }
            return r12;
        }
        if (r12 == 0) {
            sm30.J("Id3Decoder", "Failed to decode frame: id=" + r0(i6, r10, iU0, i4, i5) + ", frameSize=" + i3, e);
        }
        return r12;
    }

    public static fke g0(int i, lop lopVar) {
        int iZ = lopVar.z();
        Charset charsetQ0 = q0(iZ);
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        lopVar.k(bArr, 0, i2);
        int iT0 = t0(0, bArr);
        String strN = b4l.n(new String(bArr, 0, iT0, StandardCharsets.ISO_8859_1));
        int i3 = iT0 + 1;
        int iS0 = s0(bArr, i3, iZ);
        String strJ0 = j0(bArr, i3, iS0, charsetQ0);
        int iP0 = p0(iZ) + iS0;
        int iS1 = s0(bArr, iP0, iZ);
        String strJ1 = j0(bArr, iP0, iS1, charsetQ0);
        int iP1 = p0(iZ) + iS1;
        return new fke(strN, strJ0, strJ1, i2 <= iP1 ? va20.b : Arrays.copyOfRange(bArr, iP1, i2));
    }

    public static u4l h0(int i, lop lopVar) {
        int iG = lopVar.G();
        int iC = lopVar.C();
        int iC2 = lopVar.C();
        int iZ = lopVar.z();
        int iZ2 = lopVar.z();
        xb4 xb4Var = new xb4((byte) 1);
        xb4Var.l(lopVar);
        int i2 = ((i - 10) * 8) / (iZ + iZ2);
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iG2 = xb4Var.g(iZ);
            int iG3 = xb4Var.g(iZ2);
            iArr[i3] = iG2;
            iArr2[i3] = iG3;
        }
        return new u4l(iArr, iG, iC, iArr2, iC2);
    }

    public static x5r i0(int i, lop lopVar) {
        byte[] bArr = new byte[i];
        lopVar.k(bArr, 0, i);
        int iT0 = t0(0, bArr);
        String str = new String(bArr, 0, iT0, StandardCharsets.ISO_8859_1);
        int i2 = iT0 + 1;
        return new x5r(str, i <= i2 ? va20.b : Arrays.copyOfRange(bArr, i2, i));
    }

    public static String j0(byte[] bArr, int i, int i2, Charset charset) {
        return (i2 <= i || i2 > bArr.length) ? "" : new String(bArr, i, i2 - i, charset);
    }

    public static zly k0(int i, lop lopVar, String str) {
        if (i < 1) {
            return null;
        }
        int iZ = lopVar.z();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        lopVar.k(bArr, 0, i2);
        return new zly(str, null, l0(bArr, iZ, 0));
    }

    public static cqs l0(byte[] bArr, int i, int i2) {
        if (i2 >= bArr.length) {
            return sfg.z("");
        }
        nfg nfgVarS = sfg.s();
        int iS0 = s0(bArr, i2, i);
        while (i2 < iS0) {
            nfgVarS.b(new String(bArr, i2, iS0 - i2, q0(i)));
            i2 = p0(i) + iS0;
            iS0 = s0(bArr, i2, i);
        }
        cqs cqsVarG = nfgVarS.g();
        return cqsVarG.isEmpty() ? sfg.z("") : cqsVarG;
    }

    public static zly m0(int i, lop lopVar) {
        if (i < 1) {
            return null;
        }
        int iZ = lopVar.z();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        lopVar.k(bArr, 0, i2);
        int iS0 = s0(bArr, 0, iZ);
        return new zly("TXXX", new String(bArr, 0, iS0, q0(iZ)), l0(bArr, iZ, p0(iZ) + iS0));
    }

    public static bq10 n0(int i, lop lopVar, String str) {
        byte[] bArr = new byte[i];
        lopVar.k(bArr, 0, i);
        return new bq10(str, null, new String(bArr, 0, t0(0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static bq10 o0(int i, lop lopVar) {
        if (i < 1) {
            return null;
        }
        int iZ = lopVar.z();
        int i2 = i - 1;
        byte[] bArr = new byte[i2];
        lopVar.k(bArr, 0, i2);
        int iS0 = s0(bArr, 0, iZ);
        String str = new String(bArr, 0, iS0, q0(iZ));
        int iP0 = p0(iZ) + iS0;
        return new bq10("WXXX", str, j0(bArr, iP0, t0(iP0, bArr), StandardCharsets.ISO_8859_1));
    }

    public static int p0(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    public static Charset q0(int i) {
        if (i == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i != 2) {
            return i != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    public static String r0(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    public static int s0(byte[] bArr, int i, int i2) {
        int iT0 = t0(i, bArr);
        if (i2 == 0 || i2 == 3) {
            return iT0;
        }
        while (iT0 < bArr.length - 1) {
            if ((iT0 - i) % 2 == 0 && bArr[iT0 + 1] == 0) {
                return iT0;
            }
            iT0 = t0(iT0 + 1, bArr);
        }
        return bArr.length;
    }

    public static int t0(int i, byte[] bArr) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    public static int u0(int i, lop lopVar) {
        byte[] bArr = lopVar.a;
        int i2 = lopVar.b;
        int i3 = i2;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i2 + i) {
                return i;
            }
            if ((bArr[i3] & 255) == 255 && bArr[i4] == 0) {
                System.arraycopy(bArr, i3 + 2, bArr, i4, (i - (i3 - i2)) - 2);
                i--;
            }
            i3 = i4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007a A[PHI: r3
  0x007a: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0087, B:33:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean v0(lop lopVar, int i, int i2, boolean z) {
        int iC;
        long jC;
        int iG;
        int i3;
        int i4 = lopVar.b;
        while (true) {
            try {
                boolean z2 = true;
                if (lopVar.a() < i2) {
                    lopVar.M(i4);
                    return true;
                }
                if (i >= 3) {
                    iC = lopVar.m();
                    jC = lopVar.B();
                    iG = lopVar.G();
                } else {
                    iC = lopVar.C();
                    jC = lopVar.C();
                    iG = 0;
                }
                if (iC == 0 && jC == 0 && iG == 0) {
                    lopVar.M(i4);
                    return true;
                }
                if (i == 4 && !z) {
                    if ((8421504 & jC) != 0) {
                        lopVar.M(i4);
                        return false;
                    }
                    jC = (((jC >> 24) & 255) << 21) | (jC & 255) | (((jC >> 8) & 255) << 7) | (((jC >> 16) & 255) << 14);
                }
                if (i == 4) {
                    i3 = (iG & 64) != 0 ? 1 : 0;
                    if ((iG & 1) == 0) {
                        z2 = false;
                    }
                } else if (i == 3) {
                    i3 = (iG & 32) != 0 ? 1 : 0;
                    if ((iG & 128) == 0) {
                        z2 = false;
                    }
                } else {
                    i3 = 0;
                    z2 = false;
                }
                if (z2) {
                    i3 += 4;
                }
                if (jC < i3) {
                    lopVar.M(i4);
                    return false;
                }
                if (lopVar.a() < jC) {
                    lopVar.M(i4);
                    return false;
                }
                lopVar.N((int) jC);
            } catch (Throwable th) {
                lopVar.M(i4);
                throw th;
            }
        }
    }

    @Override // defpackage.wgj
    public final f2l D(t2l t2lVar, ByteBuffer byteBuffer) {
        return a0(byteBuffer.limit(), byteBuffer.array());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cb A[SYNTHETIC] */
    public final f2l a0(int i, byte[] bArr) {
        p9g p9gVar;
        short s;
        int i2;
        int iU0;
        r9g r9gVarF0;
        ArrayList arrayList = new ArrayList();
        lop lopVar = new lop(bArr, i);
        boolean z = false;
        if (lopVar.a() < 10) {
            sm30.I("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iC = lopVar.C();
            if (iC != 4801587) {
                sm30.I("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iC))));
            } else {
                int iZ = lopVar.z();
                if (iZ >= 2 && iZ <= 4) {
                    lopVar.N(1);
                    int iZ2 = lopVar.z();
                    int iY = lopVar.y();
                    if (iZ == 2) {
                        if ((iZ2 & 64) != 0) {
                            sm30.I("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                        if (p9gVar == null) {
                            return null;
                        }
                        s = p9gVar.a;
                        int i3 = lopVar.b;
                        i2 = s == 2 ? 6 : 10;
                        iU0 = p9gVar.c;
                        if (p9gVar.b) {
                            iU0 = u0(iU0, lopVar);
                        }
                        lopVar.L(i3 + iU0);
                        if (!v0(lopVar, s, i2, false)) {
                            if (s == 4 || !v0(lopVar, 4, i2, true)) {
                                cy3.q(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                                return null;
                            }
                            z = true;
                        }
                        while (lopVar.a() >= i2) {
                            r9gVarF0 = f0(s, lopVar, z, i2, this.c);
                            if (r9gVarF0 != null) {
                                arrayList.add(r9gVarF0);
                            }
                        }
                        return new f2l(arrayList);
                    }
                    if (iZ == 3) {
                        if ((iZ2 & 64) != 0) {
                            int iM = lopVar.m();
                            lopVar.N(iM);
                            iY -= iM + 4;
                        }
                    } else if (iZ == 4) {
                        if ((iZ2 & 64) != 0) {
                            int iY2 = lopVar.y();
                            lopVar.N(iY2 - 4);
                            iY -= iY2;
                        }
                        if ((iZ2 & 16) != 0) {
                            iY -= 10;
                        }
                    }
                    p9gVar = new p9g(iZ, iY, iZ < 4 && (iZ2 & 128) != 0);
                    if (p9gVar == null) {
                        return null;
                    }
                    s = p9gVar.a;
                    int i4 = lopVar.b;
                    if (s == 2) {
                    }
                    iU0 = p9gVar.c;
                    if (p9gVar.b) {
                        iU0 = u0(iU0, lopVar);
                    }
                    lopVar.L(i4 + iU0);
                    if (!v0(lopVar, s, i2, false)) {
                        if (s == 4) {
                        }
                        cy3.q(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
                        return null;
                    }
                    while (lopVar.a() >= i2) {
                        r9gVarF0 = f0(s, lopVar, z, i2, this.c);
                        if (r9gVarF0 != null) {
                            arrayList.add(r9gVarF0);
                        }
                    }
                    return new f2l(arrayList);
                }
                cy3.q(iZ, "Skipped ID3 tag with unsupported majorVersion=", "Id3Decoder");
            }
        }
        p9gVar = null;
        if (p9gVar == null) {
            return null;
        }
        s = p9gVar.a;
        int i5 = lopVar.b;
        if (s == 2) {
        }
        iU0 = p9gVar.c;
        if (p9gVar.b) {
            iU0 = u0(iU0, lopVar);
        }
        lopVar.L(i5 + iU0);
        if (!v0(lopVar, s, i2, false)) {
            if (s == 4) {
            }
            cy3.q(s, "Failed to validate ID3 tag with majorVersion=", "Id3Decoder");
            return null;
        }
        while (lopVar.a() >= i2) {
            r9gVarF0 = f0(s, lopVar, z, i2, this.c);
            if (r9gVarF0 != null) {
                arrayList.add(r9gVarF0);
            }
        }
        return new f2l(arrayList);
    }
}
