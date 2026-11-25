package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzr;
import com.google.android.gms.internal.ads.zzs;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hw30 implements cs30 {
    public static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final r670 K;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public es30 F;
    public xs30[] G;
    public xs30[] H;
    public boolean I;
    public final jx30 a;
    public final byte b;
    public final List c;
    public final byte[] h;
    public final rd50 i;
    public final uy2 n;
    public g260 o;
    public byte p;
    public int q;
    public long r;
    public int s;
    public rd50 t;
    public long u;
    public int v;
    public long w;
    public long x;
    public long y;
    public gw30 z;
    public final ne20 j = new ne20((byte) 5);
    public final rd50 k = new rd50(16);
    public final rd50 e = new rd50(cm60.s);
    public final rd50 f = new rd50(6);
    public final rd50 g = new rd50();
    public final ArrayDeque l = new ArrayDeque();
    public final ArrayDeque m = new ArrayDeque();
    public final SparseArray d = new SparseArray();

    static {
        r570 r570Var = new r570();
        r570Var.c("application/x-emsg");
        K = new r670(r570Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hw30(jx30 jx30Var, int i, g260 g260Var) {
        this.a = jx30Var;
        this.b = i;
        this.c = Collections.unmodifiableList(g260Var);
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new rd50(bArr);
        m160 m160Var = o160.c;
        this.o = g260.f;
        this.x = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.y = -9223372036854775807L;
        this.F = es30.n1;
        this.G = new xs30[0];
        this.H = new xs30[0];
        this.n = new uy2(new qvy(this, (byte) 10));
    }

    public static zzs a(ArrayList arrayList) {
        int i;
        UUID uuid;
        gfz gfzVar;
        int size = arrayList.size();
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < size) {
            ok50 ok50Var = (ok50) arrayList.get(i2);
            if (ok50Var.c == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = ok50Var.d.a;
                rd50 rd50Var = new rd50(bArr);
                if (rd50Var.c < 32) {
                    i = i2;
                    gfzVar = null;
                    uuid = null;
                } else {
                    rd50Var.j(0);
                    int iN = rd50Var.n();
                    int iO = rd50Var.o();
                    if (iO != iN) {
                        uwm.T("PsshAtomUtil", "Advertised atom size (" + iO + ") does not match buffer size: " + iN);
                    } else {
                        int iO2 = rd50Var.o();
                        if (iO2 != 1886614376) {
                            n830.i(iO2, "Atom type is not pssh: ", "PsshAtomUtil");
                        } else {
                            int iA = cw30.a(rd50Var.o());
                            if (iA > 1) {
                                n830.i(iA, "Unsupported pssh version: ", "PsshAtomUtil");
                            } else {
                                UUID uuid2 = new UUID(rd50Var.A(), rd50Var.A());
                                if (iA == 1) {
                                    int iW = rd50Var.w();
                                    UUID[] uuidArr = new UUID[iW];
                                    int i3 = 0;
                                    while (i3 < iW) {
                                        uuidArr[i3] = new UUID(rd50Var.A(), rd50Var.A());
                                        i3++;
                                        i2 = i2;
                                    }
                                }
                                i = i2;
                                uuid = null;
                                int iW2 = rd50Var.w();
                                int iN2 = rd50Var.n();
                                if (iW2 != iN2) {
                                    uwm.T("PsshAtomUtil", "Atom data size (" + iW2 + ") does not match the bytes left: " + iN2);
                                    gfzVar = null;
                                } else {
                                    rd50Var.f(new byte[iW2], 0, iW2);
                                    gfzVar = new gfz(uuid2, (byte) 7);
                                }
                            }
                        }
                    }
                    i = i2;
                    gfzVar = null;
                    uuid = null;
                }
                UUID uuid3 = gfzVar == null ? uuid : (UUID) gfzVar.c;
                if (uuid3 == null) {
                    uwm.T("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new zzr(uuid3, "video/mp4", bArr));
                }
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new zzs(null, false, (zzr[]) arrayList2.toArray(new zzr[0]));
    }

    public static void b(rd50 rd50Var, int i, fbz fbzVar) throws zzaz {
        rd50Var.j(i + 8);
        int iO = rd50Var.o();
        byte[] bArr = cw30.a;
        if ((iO & 1) != 0) {
            throw zzaz.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iO & 2) != 0;
        int iW = rd50Var.w();
        if (iW == 0) {
            Arrays.fill(fbzVar.k, 0, fbzVar.d, false);
            return;
        }
        int i2 = fbzVar.d;
        rd50 rd50Var2 = (rd50) fbzVar.q;
        if (iW != i2) {
            throw zzaz.a(null, "Senc sample count " + iW + " is different from fragment sample count" + i2);
        }
        Arrays.fill(fbzVar.k, 0, iW, z);
        rd50Var2.g(rd50Var.n());
        fbzVar.j = true;
        fbzVar.l = true;
        rd50Var.f(rd50Var2.a, 0, rd50Var2.c);
        rd50Var2.j(0);
        fbzVar.l = false;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0349  */
    public final void c(long j) throws zzaz {
        dw30 dw30Var;
        dw30 dw30Var2;
        int i;
        int i2;
        boolean z;
        int iO;
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty() || ((ek50) arrayDeque.peek()).d != j) {
                break;
            }
            ek50 ek50Var = (ek50) arrayDeque.pop();
            int i3 = ek50Var.c;
            ArrayList arrayList = ek50Var.f;
            ArrayList arrayList2 = ek50Var.e;
            int i4 = 12;
            SparseArray sparseArray = this.d;
            if (i3 == 1836019574) {
                zzs zzsVarA = a(arrayList2);
                ek50 ek50VarG = ek50Var.g(1836475768);
                ek50VarG.getClass();
                ArrayList arrayList3 = ek50VarG.e;
                SparseArray sparseArray2 = new SparseArray();
                int size = arrayList3.size();
                long jB = -9223372036854775807L;
                int i5 = 0;
                while (i5 < size) {
                    ok50 ok50Var = (ok50) arrayList3.get(i5);
                    int i6 = ok50Var.c;
                    rd50 rd50Var = ok50Var.d;
                    if (i6 == 1953654136) {
                        rd50Var.j(i4);
                        Pair pairCreate = Pair.create(Integer.valueOf(rd50Var.o()), new dw30(rd50Var.o() - 1, rd50Var.o(), rd50Var.o(), rd50Var.o()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (dw30) pairCreate.second);
                    } else if (i6 == 1835362404) {
                        rd50Var.j(8);
                        jB = cw30.a(rd50Var.o()) == 0 ? rd50Var.B() : rd50Var.C();
                    }
                    i5++;
                    i4 = 12;
                }
                ArrayList arrayListD = cw30.d(ek50Var, new is30(), jB, zzsVarA, false, false, new ew30((byte) 0));
                int size2 = arrayListD.size();
                if (sparseArray.size() == 0) {
                    String strV = s7j.V(arrayListD);
                    for (int i7 = 0; i7 < size2; i7++) {
                        vw30 vw30Var = (vw30) arrayListD.get(i7);
                        tw30 tw30Var = vw30Var.a;
                        es30 es30Var = this.F;
                        int i8 = tw30Var.b;
                        int i9 = tw30Var.a;
                        long j2 = tw30Var.e;
                        xs30 xs30VarV = es30Var.v(i7, i8);
                        xs30VarV.getClass();
                        if (sparseArray2.size() == 1) {
                            dw30Var = (dw30) sparseArray2.valueAt(0);
                        } else {
                            dw30Var = (dw30) sparseArray2.get(i9);
                            dw30Var.getClass();
                        }
                        sparseArray.put(i9, new gw30(xs30VarV, vw30Var, dw30Var, strV));
                        this.x = Math.max(this.x, j2);
                    }
                    this.F.u();
                } else {
                    i150.f(sparseArray.size() == size2);
                    for (int i10 = 0; i10 < size2; i10++) {
                        vw30 vw30Var2 = (vw30) arrayListD.get(i10);
                        int i11 = vw30Var2.a.a;
                        gw30 gw30Var = (gw30) sparseArray.get(i11);
                        if (sparseArray2.size() == 1) {
                            dw30Var2 = (dw30) sparseArray2.valueAt(0);
                        } else {
                            dw30Var2 = (dw30) sparseArray2.get(i11);
                            dw30Var2.getClass();
                        }
                        gw30Var.d(vw30Var2, dw30Var2);
                    }
                }
            } else {
                long j3 = -9223372036854775807L;
                if (i3 == 1836019558) {
                    int size3 = arrayList.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        ek50 ek50Var2 = (ek50) arrayList.get(i12);
                        int i13 = ek50Var2.c;
                        ArrayList arrayList4 = ek50Var2.e;
                        if (i13 == 1953653094) {
                            ok50 ok50VarH = ek50Var2.h(1952868452);
                            ok50VarH.getClass();
                            rd50 rd50Var2 = ok50VarH.d;
                            rd50Var2.j(8);
                            int iO2 = rd50Var2.o();
                            byte[] bArr = cw30.a;
                            gw30 gw30Var2 = (gw30) sparseArray.get(rd50Var2.o());
                            if (gw30Var2 == null) {
                                gw30Var2 = null;
                            } else {
                                fbz fbzVar = gw30Var2.b;
                                if ((iO2 & 1) != 0) {
                                    long jC = rd50Var2.C();
                                    fbzVar.a = jC;
                                    fbzVar.b = jC;
                                }
                                dw30 dw30Var3 = gw30Var2.e;
                                fbzVar.o = new dw30((iO2 & 2) != 0 ? rd50Var2.o() - 1 : dw30Var3.a, (iO2 & 8) != 0 ? rd50Var2.o() : dw30Var3.b, (iO2 & 16) != 0 ? rd50Var2.o() : dw30Var3.c, (iO2 & 32) != 0 ? rd50Var2.o() : dw30Var3.d);
                            }
                            if (gw30Var2 != null) {
                                fbz fbzVar2 = gw30Var2.b;
                                long j4 = fbzVar2.m;
                                boolean z2 = fbzVar2.n;
                                gw30Var2.e();
                                gw30Var2.m = true;
                                ok50 ok50VarH2 = ek50Var2.h(1952867444);
                                if (ok50VarH2 != null) {
                                    rd50 rd50Var3 = ok50VarH2.d;
                                    rd50Var3.j(8);
                                    fbzVar2.m = cw30.a(rd50Var3.o()) == 1 ? rd50Var3.C() : rd50Var3.B();
                                    fbzVar2.n = true;
                                } else {
                                    fbzVar2.m = j4;
                                    fbzVar2.n = z2;
                                }
                                int size4 = arrayList4.size();
                                int i14 = 0;
                                int i15 = 0;
                                int i16 = 0;
                                while (true) {
                                    i = 1953658222;
                                    if (i14 >= size4) {
                                        break;
                                    }
                                    ok50 ok50Var2 = (ok50) arrayList4.get(i14);
                                    int i17 = size3;
                                    if (ok50Var2.c == 1953658222) {
                                        rd50 rd50Var4 = ok50Var2.d;
                                        rd50Var4.j(12);
                                        int iW = rd50Var4.w();
                                        if (iW > 0) {
                                            i16 += iW;
                                            i15++;
                                        }
                                    }
                                    i14++;
                                    size3 = i17;
                                }
                                size3 = size3;
                                gw30Var2.h = 0;
                                gw30Var2.g = 0;
                                gw30Var2.f = 0;
                                fbzVar2.c = i15;
                                fbzVar2.d = i16;
                                if (fbzVar2.f.length < i15) {
                                    fbzVar2.e = new long[i15];
                                    fbzVar2.f = new int[i15];
                                }
                                if (fbzVar2.g.length < i16) {
                                    int i18 = (i16 * 125) / 100;
                                    fbzVar2.g = new int[i18];
                                    fbzVar2.h = new long[i18];
                                    fbzVar2.i = new boolean[i18];
                                    fbzVar2.k = new boolean[i18];
                                }
                                int i19 = 0;
                                int i20 = 0;
                                int i21 = 0;
                                while (true) {
                                    long j5 = 0;
                                    if (i19 >= size4) {
                                        i12 = i12;
                                        arrayList = arrayList;
                                        arrayList2 = arrayList2;
                                        tw30 tw30Var2 = gw30Var2.d.a;
                                        dw30 dw30Var4 = (dw30) fbzVar2.o;
                                        dw30Var4.getClass();
                                        uw30 uw30Var = tw30Var2.l[dw30Var4.a];
                                        ok50 ok50VarH3 = ek50Var2.h(1935763834);
                                        if (ok50VarH3 != null) {
                                            uw30Var.getClass();
                                            short s = uw30Var.d;
                                            rd50 rd50Var5 = ok50VarH3.d;
                                            rd50Var5.j(8);
                                            if ((rd50Var5.o() & 1) == 1) {
                                                rd50Var5.k(8);
                                            }
                                            int iT = rd50Var5.t();
                                            int iW2 = rd50Var5.w();
                                            int i22 = fbzVar2.d;
                                            if (iW2 > i22) {
                                                throw zzaz.a(null, "Saiz sample count " + iW2 + " is greater than fragment sample count" + i22);
                                            }
                                            if (iT == 0) {
                                                boolean[] zArr = fbzVar2.k;
                                                i2 = 0;
                                                for (int i23 = 0; i23 < iW2; i23++) {
                                                    int iT2 = rd50Var5.t();
                                                    i2 += iT2;
                                                    zArr[i23] = iT2 > s;
                                                }
                                                z = false;
                                            } else {
                                                i2 = iT * iW2;
                                                z = false;
                                                Arrays.fill(fbzVar2.k, 0, iW2, iT > s);
                                            }
                                            Arrays.fill(fbzVar2.k, iW2, fbzVar2.d, z);
                                            if (i2 > 0) {
                                                ((rd50) fbzVar2.q).g(i2);
                                                fbzVar2.j = true;
                                                fbzVar2.l = true;
                                            }
                                        }
                                        ok50 ok50VarH4 = ek50Var2.h(1935763823);
                                        if (ok50VarH4 != null) {
                                            rd50 rd50Var6 = ok50VarH4.d;
                                            rd50Var6.j(8);
                                            int iO3 = rd50Var6.o();
                                            if ((iO3 & 1) == 1) {
                                                rd50Var6.k(8);
                                            }
                                            int iW3 = rd50Var6.w();
                                            if (iW3 != 1) {
                                                throw zzaz.a(null, "Unexpected saio entry count: " + iW3);
                                            }
                                            fbzVar2.b += cw30.a(iO3) == 0 ? rd50Var6.B() : rd50Var6.C();
                                        }
                                        byte[] bArr2 = null;
                                        ok50 ok50VarH5 = ek50Var2.h(1936027235);
                                        if (ok50VarH5 != null) {
                                            b(ok50VarH5.d, 0, fbzVar2);
                                        }
                                        String str = uw30Var != null ? uw30Var.b : null;
                                        rd50 rd50Var7 = null;
                                        rd50 rd50Var8 = null;
                                        for (int i24 = 0; i24 < arrayList4.size(); i24++) {
                                            ok50 ok50Var3 = (ok50) arrayList4.get(i24);
                                            rd50 rd50Var9 = ok50Var3.d;
                                            int i25 = ok50Var3.c;
                                            if (i25 == 1935828848) {
                                                rd50Var9.j(12);
                                                if (rd50Var9.o() == 1936025959) {
                                                    rd50Var7 = rd50Var9;
                                                }
                                            } else if (i25 == 1936158820) {
                                                rd50Var9.j(12);
                                                if (rd50Var9.o() == 1936025959) {
                                                    rd50Var8 = rd50Var9;
                                                }
                                            }
                                        }
                                        if (rd50Var7 != null && rd50Var8 != null) {
                                            rd50Var7.j(8);
                                            int iA = cw30.a(rd50Var7.o());
                                            rd50Var7.k(4);
                                            if (iA == 1) {
                                                rd50Var7.k(4);
                                            }
                                            if (rd50Var7.o() != 1) {
                                                throw zzaz.b("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            rd50Var8.j(8);
                                            int iA2 = cw30.a(rd50Var8.o());
                                            rd50Var8.k(4);
                                            if (iA2 == 1) {
                                                if (rd50Var8.B() == 0) {
                                                    throw zzaz.b("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (iA2 >= 2) {
                                                rd50Var8.k(4);
                                            }
                                            if (rd50Var8.B() != 1) {
                                                throw zzaz.b("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            rd50Var8.k(1);
                                            int iT3 = rd50Var8.t();
                                            int i26 = (iT3 & 240) >> 4;
                                            int i27 = iT3 & 15;
                                            if (rd50Var8.t() == 1) {
                                                int iT4 = rd50Var8.t();
                                                byte[] bArr3 = new byte[16];
                                                rd50Var8.f(bArr3, 0, 16);
                                                if (iT4 == 0) {
                                                    int iT5 = rd50Var8.t();
                                                    bArr2 = new byte[iT5];
                                                    rd50Var8.f(bArr2, 0, iT5);
                                                }
                                                fbzVar2.j = true;
                                                fbzVar2.p = new uw30(true, str, iT4, bArr3, i26, i27, bArr2);
                                            }
                                        }
                                        int size5 = arrayList4.size();
                                        for (int i28 = 0; i28 < size5; i28++) {
                                            ok50 ok50Var4 = (ok50) arrayList4.get(i28);
                                            if (ok50Var4.c == 1970628964) {
                                                rd50 rd50Var10 = ok50Var4.d;
                                                rd50Var10.j(8);
                                                byte[] bArr4 = this.h;
                                                rd50Var10.f(bArr4, 0, 16);
                                                if (Arrays.equals(bArr4, J)) {
                                                    b(rd50Var10, 16, fbzVar2);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    ok50 ok50Var5 = (ok50) arrayList4.get(i19);
                                    if (ok50Var5.c == i) {
                                        int i29 = i20 + 1;
                                        rd50 rd50Var11 = ok50Var5.d;
                                        rd50Var11.j(8);
                                        int iO4 = rd50Var11.o();
                                        tw30 tw30Var3 = gw30Var2.d.a;
                                        dw30 dw30Var5 = (dw30) fbzVar2.o;
                                        int i30 = vi50.a;
                                        fbzVar2.f[i20] = rd50Var11.w();
                                        long[] jArr = fbzVar2.e;
                                        long j6 = fbzVar2.a;
                                        jArr[i20] = j6;
                                        if ((iO4 & 1) != 0) {
                                            jArr[i20] = j6 + ((long) rd50Var11.o());
                                        }
                                        boolean z3 = (iO4 & 4) != 0;
                                        int iO5 = dw30Var5.d;
                                        if (z3) {
                                            iO5 = rd50Var11.o();
                                        }
                                        boolean z4 = z3;
                                        int i31 = iO4 & 256;
                                        int i32 = iO4 & 512;
                                        int i33 = iO4 & 1024;
                                        int i34 = iO4 & 2048;
                                        long[] jArr2 = tw30Var3.i;
                                        int i35 = iO5;
                                        long[] jArr3 = tw30Var3.j;
                                        if (jArr2 != null && jArr2.length == 1 && jArr3 != null) {
                                            long j7 = jArr2[0];
                                            if (j7 == 0) {
                                                j5 = jArr3[0];
                                            } else {
                                                long j8 = tw30Var3.d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                if (vi50.v(j7, 1000000L, j8, roundingMode) + vi50.v(jArr3[0], 1000000L, tw30Var3.c, roundingMode) >= tw30Var3.e) {
                                                    j5 = jArr3[0];
                                                }
                                            }
                                        }
                                        int[] iArr = fbzVar2.g;
                                        long[] jArr4 = fbzVar2.h;
                                        boolean[] zArr2 = fbzVar2.i;
                                        int i36 = fbzVar2.f[i20] + i21;
                                        long j9 = tw30Var3.c;
                                        long j10 = fbzVar2.m;
                                        while (i21 < i36) {
                                            int iO6 = i31 != 0 ? rd50Var11.o() : dw30Var5.b;
                                            if (iO6 < 0) {
                                                throw zzaz.a(null, "Unexpected negative value: " + iO6);
                                            }
                                            int iO7 = i32 != 0 ? rd50Var11.o() : dw30Var5.c;
                                            if (iO7 < 0) {
                                                throw zzaz.a(null, "Unexpected negative value: " + iO7);
                                            }
                                            if (i33 != 0) {
                                                iO = rd50Var11.o();
                                            } else if (i21 != 0) {
                                                iO = dw30Var5.d;
                                            } else if (z4) {
                                                iO = i35;
                                                i21 = 0;
                                            } else {
                                                i21 = 0;
                                                iO = dw30Var5.d;
                                            }
                                            int i37 = i29;
                                            int i38 = i34;
                                            long jV = vi50.v((((long) (i34 != 0 ? rd50Var11.o() : 0)) + j10) - j5, 1000000L, j9, RoundingMode.DOWN);
                                            jArr4[i21] = jV;
                                            if (!fbzVar2.n) {
                                                jArr4[i21] = jV + gw30Var2.d.h;
                                            }
                                            iArr[i21] = iO7;
                                            zArr2[i21] = ((iO >> 16) & 1) == 0;
                                            j10 += (long) iO6;
                                            i21++;
                                            i36 = i36;
                                            dw30Var5 = dw30Var5;
                                            i29 = i37;
                                            i34 = i38;
                                        }
                                        fbzVar2.m = j10;
                                        i21 = i36;
                                        i20 = i29;
                                    }
                                    i19++;
                                    i12 = i12;
                                    arrayList = arrayList;
                                    arrayList2 = arrayList2;
                                    size4 = size4;
                                    i = 1953658222;
                                }
                            }
                            i12++;
                            j3 = j3;
                            size3 = size3;
                            arrayList = arrayList;
                            arrayList2 = arrayList2;
                        } else {
                            j3 = j3;
                        }
                        i12++;
                        j3 = j3;
                        size3 = size3;
                        arrayList = arrayList;
                        arrayList2 = arrayList2;
                    }
                    long j11 = j3;
                    zzs zzsVarA2 = a(arrayList2);
                    if (zzsVarA2 != null) {
                        int size6 = sparseArray.size();
                        for (int i39 = 0; i39 < size6; i39++) {
                            gw30 gw30Var3 = (gw30) sparseArray.valueAt(i39);
                            tw30 tw30Var4 = gw30Var3.d.a;
                            dw30 dw30Var6 = (dw30) gw30Var3.b.o;
                            int i40 = vi50.a;
                            uw30 uw30Var2 = tw30Var4.l[dw30Var6.a];
                            zzs zzsVarA3 = zzsVarA2.a(uw30Var2 != null ? uw30Var2.b : null);
                            r670 r670Var = gw30Var3.d.a.g;
                            String str2 = gw30Var3.j;
                            r670Var.getClass();
                            r570 r570Var = new r570(r670Var);
                            r570Var.a(str2);
                            r570Var.p = zzsVarA3;
                            gw30Var3.a.f(new r670(r570Var));
                        }
                    }
                    if (this.w != j11) {
                        int size7 = sparseArray.size();
                        for (int i41 = 0; i41 < size7; i41++) {
                            gw30 gw30Var4 = (gw30) sparseArray.valueAt(i41);
                            long j12 = this.w;
                            int i42 = gw30Var4.f;
                            while (true) {
                                fbz fbzVar3 = gw30Var4.b;
                                if (i42 >= fbzVar3.d || fbzVar3.h[i42] > j12) {
                                    break;
                                }
                                if (fbzVar3.i[i42]) {
                                    gw30Var4.i = i42;
                                }
                                i42++;
                            }
                        }
                        this.w = j11;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((ek50) arrayDeque.peek()).f.add(ek50Var);
                }
            }
        }
        this.p = (byte) 0;
        this.s = 0;
    }

    @Override // defpackage.cs30
    public final /* synthetic */ List k() {
        return this.o;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:106:0x0204  */
    /* JADX WARN: Code duplicated, block: B:126:0x025c  */
    /* JADX WARN: Code duplicated, block: B:129:0x026c  */
    /* JADX WARN: Code duplicated, block: B:137:0x028b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0296  */
    /* JADX WARN: Code duplicated, block: B:141:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:144:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:157:0x0306  */
    /* JADX WARN: Code duplicated, block: B:160:0x0311  */
    /* JADX WARN: Code duplicated, block: B:161:0x0316  */
    /* JADX WARN: Code duplicated, block: B:165:0x032b  */
    /* JADX WARN: Code duplicated, block: B:167:0x033e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0347  */
    /* JADX WARN: Code duplicated, block: B:173:0x035b  */
    /* JADX WARN: Code duplicated, block: B:455:0x01ad A[EDGE_INSN: B:455:0x01ad->B:87:0x01ad BREAK  A[LOOP:4: B:84:0x019c->B:86:0x01a2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x01af A[EDGE_INSN: B:460:0x01af->B:88:0x01af BREAK  A[LOOP:7: B:90:0x01c1->B:134:0x0279], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:463:0x0279 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c A[LOOP:4: B:84:0x019c->B:86:0x01a2, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a2 A[LOOP:4: B:84:0x019c->B:86:0x01a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d7  */
    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) throws zzaz, EOFException, InterruptedIOException {
        uy2 uy2Var;
        ArrayDeque arrayDeque;
        String strE;
        String strE2;
        long jV;
        long jB;
        long j;
        long jV2;
        long jC;
        long jC2;
        gw30 gw30Var;
        vw30 vw30Var;
        int i;
        long j2;
        r670 r670Var;
        rd50 rd50Var;
        byte[] bArr;
        int i2;
        gw30 gw30Var2;
        int i3;
        int i4;
        int i5;
        ArrayDeque arrayDeque2;
        int iD;
        int i6;
        boolean z;
        int I;
        int i7;
        int iO;
        ArrayDeque arrayDeque3;
        int iA;
        uw30 uw30VarC;
        ws30 ws30Var;
        long j3;
        fw30 fw30Var;
        long j4;
        long j5;
        int i8;
        int i9;
        int i10;
        int iB;
        loop0: while (true) {
            while (true) {
                byte b = this.p;
                uy2Var = this.n;
                ArrayDeque arrayDeque4 = this.l;
                SparseArray sparseArray = this.d;
                if (b == 0) {
                    int i11 = this.s;
                    rd50 rd50Var2 = this.k;
                    if (i11 == 0) {
                        if (!((tr30) ds30Var).A(rd50Var2.a, 0, 8, true)) {
                            uy2Var.t(0);
                            return -1;
                        }
                        this.s = 8;
                        rd50Var2.j(0);
                        this.r = rd50Var2.B();
                        this.q = rd50Var2.o();
                    }
                    long j6 = this.r;
                    if (j6 == 1) {
                        ((tr30) ds30Var).A(rd50Var2.a, 8, 8, false);
                        this.s += 8;
                        this.r = rd50Var2.C();
                    } else if (j6 == 0) {
                        long j7 = ((tr30) ds30Var).d;
                        if (j7 == -1) {
                            j7 = !arrayDeque4.isEmpty() ? ((ek50) arrayDeque4.peek()).d : -1L;
                        }
                        if (j7 != -1) {
                            this.r = (j7 - ((tr30) ds30Var).e) + ((long) this.s);
                        }
                    }
                    long j8 = this.r;
                    long j9 = this.s;
                    if (j8 < j9) {
                        throw zzaz.b("Atom size less than header length (unsupported).");
                    }
                    long j10 = ((tr30) ds30Var).e - j9;
                    int i12 = this.q;
                    if ((i12 == 1836019558 || i12 == 1835295092) && !this.I) {
                        this.F.w(new gs30(this.x, j10));
                        this.I = true;
                    }
                    if (this.q == 1836019558) {
                        int size = sparseArray.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            fbz fbzVar = ((gw30) sparseArray.valueAt(i13)).b;
                            fbzVar.b = j10;
                            fbzVar.a = j10;
                        }
                    }
                    int i14 = this.q;
                    if (i14 == 1835295092) {
                        this.z = null;
                        this.u = j10 + this.r;
                        this.p = (byte) 2;
                        break;
                    }
                    if (i14 == 1836019574 || i14 == 1953653099 || i14 == 1835297121 || i14 == 1835626086 || i14 == 1937007212 || i14 == 1836019558 || i14 == 1953653094 || i14 == 1836475768 || i14 == 1701082227) {
                        long j11 = (((tr30) ds30Var).e + this.r) - 8;
                        arrayDeque4.push(new ek50(i14, j11));
                        if (this.r != this.s) {
                            this.p = (byte) 0;
                            this.s = 0;
                            break;
                        }
                        c(j11);
                        break;
                    }
                    if (i14 != 1751411826 && i14 != 1835296868 && i14 != 1836476516 && i14 != 1936286840 && i14 != 1937011556 && i14 != 1937011827 && i14 != 1668576371 && i14 != 1937011555 && i14 != 1937011578 && i14 != 1937013298 && i14 != 1937007471 && i14 != 1668232756 && i14 != 1937011571 && i14 != 1952867444 && i14 != 1952868452 && i14 != 1953196132 && i14 != 1953654136 && i14 != 1953658222 && i14 != 1886614376 && i14 != 1935763834 && i14 != 1935763823 && i14 != 1936027235 && i14 != 1970628964 && i14 != 1935828848 && i14 != 1936158820 && i14 != 1701606260 && i14 != 1835362404 && i14 != 1701671783) {
                        if (this.r > 2147483647L) {
                            throw zzaz.b("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.t = null;
                        this.p = (byte) 1;
                        break;
                    }
                    if (this.s != 8) {
                        throw zzaz.b("Leaf atom defines extended atom size (unsupported).");
                    }
                    if (this.r > 2147483647L) {
                        throw zzaz.b("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    rd50 rd50Var3 = new rd50((int) this.r);
                    System.arraycopy(rd50Var2.a, 0, rd50Var3.a, 0, 8);
                    this.t = rd50Var3;
                    this.p = (byte) 1;
                    break;
                }
                arrayDeque = this.m;
                if (b == 1) {
                    long j12 = this.r - ((long) this.s);
                    rd50 rd50Var4 = this.t;
                    int i15 = (int) j12;
                    if (rd50Var4 != null) {
                        ((tr30) ds30Var).A(rd50Var4.a, 8, i15, false);
                        int i16 = this.q;
                        ok50 ok50Var = new ok50(i16, rd50Var4);
                        long j13 = ((tr30) ds30Var).e;
                        if (!arrayDeque4.isEmpty()) {
                            ((ek50) arrayDeque4.peek()).e.add(ok50Var);
                        } else if (i16 == 1936286840) {
                            rd50Var4.j(8);
                            int iA2 = cw30.a(rd50Var4.o());
                            rd50Var4.k(4);
                            long jB2 = rd50Var4.B();
                            if (iA2 == 0) {
                                jC = rd50Var4.B();
                                jC2 = rd50Var4.B();
                            } else {
                                jC = rd50Var4.C();
                                jC2 = rd50Var4.C();
                            }
                            long j14 = jC2 + j13;
                            long j15 = jC;
                            long jV3 = vi50.v(j15, 1000000L, jB2, RoundingMode.DOWN);
                            rd50Var4.k(2);
                            int iX = rd50Var4.x();
                            int[] iArr = new int[iX];
                            long[] jArr = new long[iX];
                            long[] jArr2 = new long[iX];
                            long[] jArr3 = new long[iX];
                            long jV4 = jV3;
                            int i17 = 0;
                            while (i17 < iX) {
                                int iO2 = rd50Var4.o();
                                if ((iO2 & Level.ALL_INT) != 0) {
                                    throw zzaz.a(null, "Unhandled indirect reference");
                                }
                                long jB3 = rd50Var4.B();
                                iArr[i17] = iO2 & Integer.MAX_VALUE;
                                jArr[i17] = j14;
                                jArr3[i17] = jV4;
                                j15 += jB3;
                                jV4 = vi50.v(j15, 1000000L, jB2, RoundingMode.DOWN);
                                jArr2[i17] = jV4 - jArr3[i17];
                                rd50Var4.k(4);
                                j14 += (long) iArr[i17];
                                i17++;
                                jV3 = jV3;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jV3), new sr30(iArr, jArr, jArr2, jArr3));
                            this.y = ((Long) pairCreate.first).longValue();
                            this.F.w((rs30) pairCreate.second);
                            this.I = true;
                        } else if (i16 == 1701671783 && this.G.length != 0) {
                            rd50Var4.j(8);
                            int iA3 = cw30.a(rd50Var4.o());
                            if (iA3 == 0) {
                                strE = rd50Var4.E();
                                strE.getClass();
                                strE2 = rd50Var4.E();
                                strE2.getClass();
                                long jB4 = rd50Var4.B();
                                long jB5 = rd50Var4.B();
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long jV5 = vi50.v(jB5, 1000000L, jB4, roundingMode);
                                long j16 = this.y;
                                long j17 = j16 != -9223372036854775807L ? j16 + jV5 : -9223372036854775807L;
                                jV = vi50.v(rd50Var4.B(), 1000L, jB4, roundingMode);
                                jB = rd50Var4.B();
                                long j18 = j17;
                                j = jV5;
                                jV2 = j18;
                            } else if (iA3 != 1) {
                                n830.i(iA3, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long jB6 = rd50Var4.B();
                                long jC3 = rd50Var4.C();
                                RoundingMode roundingMode2 = RoundingMode.DOWN;
                                jV2 = vi50.v(jC3, 1000000L, jB6, roundingMode2);
                                long jV6 = vi50.v(rd50Var4.B(), 1000L, jB6, roundingMode2);
                                long jB7 = rd50Var4.B();
                                strE = rd50Var4.E();
                                strE.getClass();
                                strE2 = rd50Var4.E();
                                strE2.getClass();
                                jB = jB7;
                                jV = jV6;
                                j = -9223372036854775807L;
                            }
                            byte[] bArr2 = new byte[rd50Var4.n()];
                            rd50Var4.f(bArr2, 0, rd50Var4.n());
                            ne20 ne20Var = this.j;
                            DataOutputStream dataOutputStream = (DataOutputStream) ne20Var.d;
                            ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) ne20Var.c;
                            byteArrayOutputStream.reset();
                            try {
                                dataOutputStream.writeBytes(strE);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeBytes(strE2);
                                dataOutputStream.writeByte(0);
                                dataOutputStream.writeLong(jV);
                                dataOutputStream.writeLong(jB);
                                dataOutputStream.write(bArr2);
                                dataOutputStream.flush();
                                rd50 rd50Var5 = new rd50(byteArrayOutputStream.toByteArray());
                                int iN = rd50Var5.n();
                                for (xs30 xs30Var : this.G) {
                                    rd50Var5.j(0);
                                    xs30Var.b(iN, rd50Var5);
                                }
                                if (jV2 == -9223372036854775807L) {
                                    arrayDeque.addLast(new fw30(iN, j, true));
                                    this.v += iN;
                                } else if (arrayDeque.isEmpty()) {
                                    for (xs30 xs30Var2 : this.G) {
                                        xs30Var2.c(jV2, 1, iN, 0, null);
                                    }
                                } else {
                                    arrayDeque.addLast(new fw30(iN, jV2, false));
                                    this.v += iN;
                                }
                            } catch (IOException e) {
                                i1f.q(e);
                                return 0;
                            }
                        }
                    } else {
                        ((tr30) ds30Var).e(i15);
                    }
                    c(((tr30) ds30Var).e);
                    break;
                }
                long j19 = Long.MAX_VALUE;
                if (b != 2) {
                    gw30Var = this.z;
                    if (gw30Var != null) {
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    gw30 gw30Var3 = null;
                    for (int i18 = 0; i18 < size2; i18++) {
                        gw30 gw30Var4 = (gw30) sparseArray.valueAt(i18);
                        boolean z2 = gw30Var4.m;
                        fbz fbzVar2 = gw30Var4.b;
                        if ((z2 || gw30Var4.f != gw30Var4.d.b) && (!z2 || gw30Var4.h != fbzVar2.c)) {
                            long j20 = !z2 ? gw30Var4.d.c[gw30Var4.f] : fbzVar2.e[gw30Var4.h];
                            if (j20 < j19) {
                                j19 = j20;
                                gw30Var3 = gw30Var4;
                            }
                        }
                    }
                    if (gw30Var3 != null) {
                        int i19 = (int) ((!gw30Var3.m ? gw30Var3.d.c[gw30Var3.f] : gw30Var3.b.e[gw30Var3.h]) - ((tr30) ds30Var).e);
                        if (i19 < 0) {
                            uwm.T("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            i19 = 0;
                        }
                        ((tr30) ds30Var).e(i19);
                        this.z = gw30Var3;
                        gw30Var = gw30Var3;
                        break loop0;
                    }
                    int i20 = (int) (this.u - ((tr30) ds30Var).e);
                    if (i20 < 0) {
                        throw zzaz.a(null, "Offset to end of mdat was negative.");
                    }
                    ((tr30) ds30Var).e(i20);
                    this.p = (byte) 0;
                    this.s = 0;
                } else {
                    int size3 = sparseArray.size();
                    gw30 gw30Var5 = null;
                    for (int i21 = 0; i21 < size3; i21++) {
                        fbz fbzVar3 = ((gw30) sparseArray.valueAt(i21)).b;
                        if (fbzVar3.l) {
                            long j21 = fbzVar3.b;
                            if (j21 < j19) {
                                gw30Var5 = (gw30) sparseArray.valueAt(i21);
                                j19 = j21;
                            }
                        }
                    }
                    if (gw30Var5 == null) {
                        this.p = (byte) 3;
                    } else {
                        int i22 = (int) (j19 - ((tr30) ds30Var).e);
                        if (i22 < 0) {
                            throw zzaz.a(null, "Offset to encryption data was negative.");
                        }
                        tr30 tr30Var = (tr30) ds30Var;
                        tr30Var.e(i22);
                        fbz fbzVar4 = gw30Var5.b;
                        rd50 rd50Var6 = (rd50) fbzVar4.q;
                        tr30Var.A(rd50Var6.a, 0, rd50Var6.c, false);
                        ((rd50) fbzVar4.q).j(0);
                        fbzVar4.l = false;
                    }
                }
            }
        }
        xs30 xs30Var3 = gw30Var.a;
        fbz fbzVar5 = gw30Var.b;
        if (this.p != 3) {
            vw30Var = gw30Var.d;
            tw30 tw30Var = vw30Var.a;
            i = tw30Var.k;
            if (gw30Var.m) {
                j2 = fbzVar5.h[gw30Var.f];
            } else {
                j2 = vw30Var.f[gw30Var.f];
            }
            r670Var = tw30Var.g;
            if (i == 0) {
                rd50Var = this.f;
                bArr = rd50Var.a;
                bArr[0] = 0;
                bArr[1] = 0;
                bArr[2] = 0;
                i2 = 4 - i;
                while (true) {
                    gw30Var2 = gw30Var;
                    if (this.B < this.A) {
                        break;
                    }
                    i3 = this.C;
                    if (i3 == 0) {
                        if (this.H.length <= 0 || !this.D) {
                            I = cm60.I(r670Var);
                            if (i + I > this.A - this.B) {
                                i7 = 0;
                            } else {
                                i7 = I;
                            }
                        } else {
                            i7 = 0;
                        }
                        i5 = i;
                        arrayDeque2 = arrayDeque;
                        ((tr30) ds30Var).A(bArr, i2, i + i7, false);
                        rd50Var.j(0);
                        iO = rd50Var.o();
                        if (iO >= 0) {
                            throw zzaz.a(null, "Invalid NAL length");
                        }
                        this.C = iO - i7;
                        rd50 rd50Var7 = this.e;
                        rd50Var7.j(0);
                        xs30Var3.b(4, rd50Var7);
                        this.B += 4;
                        this.A += i2;
                        if (this.H.length > 0 || i7 <= 0) {
                            i4 = i2;
                        } else {
                            byte b2 = bArr[4];
                            String str = r670Var.m;
                            String str2 = r670Var.j;
                            if (Objects.equals(str, "video/avc") || x540.g(str2, "video/avc")) {
                                i4 = i2;
                                if ((b2 & 31) != 6) {
                                }
                                this.E = z;
                                xs30Var3.b(i7, rd50Var);
                                this.B += i7;
                                if (i7 <= 0 && !this.D && cm60.R(bArr, i7, r670Var)) {
                                    this.D = true;
                                }
                            } else {
                                i4 = i2;
                            }
                            boolean z3 = (Objects.equals(r670Var.m, "video/hevc") || x540.g(str2, "video/hevc")) && ((b2 & 126) >> 1) == 39;
                            this.E = z3;
                            xs30Var3.b(i7, rd50Var);
                            this.B += i7;
                            if (i7 <= 0) {
                            }
                        }
                        this.E = z3;
                        xs30Var3.b(i7, rd50Var);
                        this.B += i7;
                        if (i7 <= 0) {
                        }
                    } else {
                        i4 = i2;
                        i5 = i;
                        arrayDeque2 = arrayDeque;
                        if (this.E) {
                            rd50 rd50Var8 = this.g;
                            rd50Var8.g(i3);
                            ((tr30) ds30Var).A(rd50Var8.a, 0, this.C, false);
                            xs30Var3.b(this.C, rd50Var8);
                            iD = this.C;
                            int iJ = cm60.J(rd50Var8.c, rd50Var8.a);
                            rd50Var8.j(0);
                            rd50Var8.i(iJ);
                            i6 = r670Var.o;
                            if (i6 == -1) {
                                if (uy2Var.a != 0) {
                                    uy2Var.a = 0;
                                    uy2Var.t(0);
                                }
                            } else if (uy2Var.a != i6) {
                                if (i6 >= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                i150.f(z);
                                uy2Var.a = i6;
                                uy2Var.t(i6);
                            }
                            uy2Var.s(j2, rd50Var8);
                            if ((gw30Var2.a() & 4) != 0) {
                                uy2Var.t(0);
                            }
                        } else {
                            iD = xs30Var3.d(ds30Var, i3, false);
                        }
                        this.B += iD;
                        this.C -= iD;
                    }
                    gw30Var = gw30Var2;
                    i2 = i4;
                    i = i5;
                    arrayDeque = arrayDeque2;
                }
            } else {
                while (true) {
                    i9 = this.B;
                    i10 = this.A;
                    if (i9 < i10) {
                        break;
                    }
                    this.B += xs30Var3.d(ds30Var, i10 - i9, false);
                }
                gw30Var2 = gw30Var;
            }
            arrayDeque3 = arrayDeque;
            iA = gw30Var2.a();
            if (!this.D) {
                iA |= 67108864;
            }
            int i23 = iA;
            uw30VarC = gw30Var2.c();
            if (uw30VarC != null) {
                ws30Var = uw30VarC.c;
            } else {
                ws30Var = null;
            }
            j3 = j2;
            xs30Var3.c(j3, i23, this.A, 0, ws30Var);
            while (!arrayDeque3.isEmpty()) {
                fw30Var = (fw30) arrayDeque3.removeFirst();
                this.v -= fw30Var.c;
                j4 = fw30Var.a;
                if (fw30Var.b) {
                    j4 += j3;
                }
                j5 = j4;
                for (xs30 xs30Var4 : this.G) {
                    xs30Var4.c(j5, 1, fw30Var.c, this.v, null);
                }
            }
            if (!gw30Var2.f()) {
                this.z = null;
            }
        } else {
            this.A = !gw30Var.m ? gw30Var.d.d[gw30Var.f] : fbzVar5.g[gw30Var.f];
            r670 r670Var2 = gw30Var.d.a.g;
            if (!Objects.equals(r670Var2.m, "video/avc")) {
                Objects.equals(r670Var2.m, "video/hevc");
            }
            this.D = true;
            if (gw30Var.f < gw30Var.i) {
                ((tr30) ds30Var).e(this.A);
                uw30 uw30VarC2 = gw30Var.c();
                if (uw30VarC2 != null) {
                    rd50 rd50Var9 = (rd50) fbzVar5.q;
                    short s = uw30VarC2.d;
                    if (s != 0) {
                        rd50Var9.k(s);
                    }
                    int i24 = gw30Var.f;
                    if (fbzVar5.j && fbzVar5.k[i24]) {
                        rd50Var9.k(rd50Var9.x() * 6);
                    }
                }
                if (!gw30Var.f()) {
                    this.z = null;
                }
            } else {
                if (gw30Var.d.a.h) {
                    this.A -= 8;
                    ((tr30) ds30Var).e(8);
                }
                boolean zEquals = "audio/ac4".equals(gw30Var.d.a.g.m);
                int i25 = this.A;
                if (zEquals) {
                    this.B = gw30Var.b(i25, 7);
                    int i26 = this.A;
                    rd50 rd50Var10 = this.i;
                    nh60.D(i26, rd50Var10);
                    xs30Var3.b(7, rd50Var10);
                    iB = this.B + 7;
                    this.B = iB;
                } else {
                    iB = gw30Var.b(i25, 0);
                    this.B = iB;
                }
                this.A += iB;
                this.p = (byte) 4;
                this.C = 0;
                vw30Var = gw30Var.d;
                tw30 tw30Var2 = vw30Var.a;
                i = tw30Var2.k;
                if (gw30Var.m) {
                    j2 = vw30Var.f[gw30Var.f];
                } else {
                    j2 = fbzVar5.h[gw30Var.f];
                }
                r670Var = tw30Var2.g;
                if (i == 0) {
                    rd50Var = this.f;
                    bArr = rd50Var.a;
                    bArr[0] = 0;
                    bArr[1] = 0;
                    bArr[2] = 0;
                    i2 = 4 - i;
                    while (true) {
                        gw30Var2 = gw30Var;
                        if (this.B < this.A) {
                            break;
                            break;
                        }
                        i3 = this.C;
                        if (i3 == 0) {
                            if (this.H.length <= 0) {
                                I = cm60.I(r670Var);
                                if (i + I > this.A - this.B) {
                                    i7 = 0;
                                } else {
                                    i7 = I;
                                }
                            } else {
                                I = cm60.I(r670Var);
                                if (i + I > this.A - this.B) {
                                    i7 = 0;
                                } else {
                                    i7 = I;
                                }
                            }
                            i5 = i;
                            arrayDeque2 = arrayDeque;
                            ((tr30) ds30Var).A(bArr, i2, i + i7, false);
                            rd50Var.j(0);
                            iO = rd50Var.o();
                            if (iO >= 0) {
                                throw zzaz.a(null, "Invalid NAL length");
                            }
                            this.C = iO - i7;
                            rd50 rd50Var11 = this.e;
                            rd50Var11.j(0);
                            xs30Var3.b(4, rd50Var11);
                            this.B += 4;
                            this.A += i2;
                            if (this.H.length > 0) {
                                i4 = i2;
                            } else {
                                i4 = i2;
                            }
                            this.E = z3;
                            xs30Var3.b(i7, rd50Var);
                            this.B += i7;
                            if (i7 <= 0) {
                            }
                        } else {
                            i4 = i2;
                            i5 = i;
                            arrayDeque2 = arrayDeque;
                            if (this.E) {
                                rd50 rd50Var12 = this.g;
                                rd50Var12.g(i3);
                                ((tr30) ds30Var).A(rd50Var12.a, 0, this.C, false);
                                xs30Var3.b(this.C, rd50Var12);
                                iD = this.C;
                                int iJ2 = cm60.J(rd50Var12.c, rd50Var12.a);
                                rd50Var12.j(0);
                                rd50Var12.i(iJ2);
                                i6 = r670Var.o;
                                if (i6 == -1) {
                                    if (uy2Var.a != 0) {
                                        uy2Var.a = 0;
                                        uy2Var.t(0);
                                    }
                                } else if (uy2Var.a != i6) {
                                    if (i6 >= 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    i150.f(z);
                                    uy2Var.a = i6;
                                    uy2Var.t(i6);
                                }
                                uy2Var.s(j2, rd50Var12);
                                if ((gw30Var2.a() & 4) != 0) {
                                    uy2Var.t(0);
                                }
                            } else {
                                iD = xs30Var3.d(ds30Var, i3, false);
                            }
                            this.B += iD;
                            this.C -= iD;
                        }
                        gw30Var = gw30Var2;
                        i2 = i4;
                        i = i5;
                        arrayDeque = arrayDeque2;
                    }
                } else {
                    while (true) {
                        i9 = this.B;
                        i10 = this.A;
                        if (i9 < i10) {
                            break;
                            break;
                        }
                        this.B += xs30Var3.d(ds30Var, i10 - i9, false);
                    }
                    gw30Var2 = gw30Var;
                }
                arrayDeque3 = arrayDeque;
                iA = gw30Var2.a();
                if (!this.D) {
                    iA |= 67108864;
                }
                int i27 = iA;
                uw30VarC = gw30Var2.c();
                if (uw30VarC != null) {
                    ws30Var = uw30VarC.c;
                } else {
                    ws30Var = null;
                }
                j3 = j2;
                xs30Var3.c(j3, i27, this.A, 0, ws30Var);
                while (!arrayDeque3.isEmpty()) {
                    fw30Var = (fw30) arrayDeque3.removeFirst();
                    this.v -= fw30Var.c;
                    j4 = fw30Var.a;
                    if (fw30Var.b) {
                        j4 += j3;
                    }
                    j5 = j4;
                    while (i8 < r3) {
                        xs30Var4.c(j5, 1, fw30Var.c, this.v, null);
                    }
                }
                if (!gw30Var2.f()) {
                    this.z = null;
                }
            }
        }
        this.p = (byte) 3;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((gw30) sparseArray.valueAt(i)).e();
        }
        this.m.clear();
        this.v = 0;
        ((PriorityQueue) this.n.e).clear();
        this.w = j2;
        this.l.clear();
        this.p = (byte) 0;
        this.s = 0;
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        g260 g260VarV;
        vs30 vs30VarB0 = gn1.b0(ds30Var, true, false);
        if (vs30VarB0 != null) {
            g260VarV = o160.v(vs30VarB0);
        } else {
            m160 m160Var = o160.c;
            g260VarV = g260.f;
        }
        this.o = g260VarV;
        return vs30VarB0 == null;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        if ((this.b & HttpConstants.SP) == 0) {
            es30Var = new tnt(es30Var, this.a);
        }
        this.F = es30Var;
        int i = 0;
        this.p = (byte) 0;
        this.s = 0;
        xs30[] xs30VarArr = new xs30[2];
        this.G = xs30VarArr;
        xs30[] xs30VarArr2 = (xs30[]) vi50.g(0, xs30VarArr);
        this.G = xs30VarArr2;
        for (xs30 xs30Var : xs30VarArr2) {
            xs30Var.f(K);
        }
        List list = this.c;
        this.H = new xs30[list.size()];
        int i2 = 100;
        while (i < this.H.length) {
            int i3 = i2 + 1;
            xs30 xs30VarV = this.F.v(i2, 3);
            xs30VarV.f((r670) list.get(i));
            this.H[i] = xs30VarV;
            i++;
            i2 = i3;
        }
    }
}
