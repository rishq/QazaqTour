package defpackage;

import android.util.LongSparseArray;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import ch.qos.logback.core.util.FileSize;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nmk implements c7c {
    public static final byte[] r0 = {49, 10, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, HttpConstants.SP, 45, 45, 62, HttpConstants.SP, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, 48, 48, 10};
    public static final byte[] s0;
    public static final byte[] t0;
    public static final byte[] u0;
    public static final UUID v0;
    public static final Map w0;
    public jmk A;
    public mmk B;
    public boolean C;
    public int D;
    public long E;
    public final SparseArray F;
    public boolean G;
    public long H;
    public int I;
    public long J;
    public long K;
    public int L;
    public boolean M;
    public long N;
    public long O;
    public long P;
    public boolean Q;
    public long R;
    public boolean S;
    public long T;
    public boolean U;
    public byte V;
    public long W;
    public long X;
    public int Y;
    public int Z;
    public final lm8 a;
    public int[] a0;
    public final dd20 b;
    public int b0;
    public final SparseArray c;
    public int c0;
    public final LongSparseArray d;
    public int d0;
    public final boolean e;
    public int e0;
    public final boolean f;
    public boolean f0;
    public final boolean g;
    public long g0;
    public final iox h;
    public int h0;
    public final lop i;
    public int i0;
    public final lop j;
    public int j0;
    public final lop k;
    public boolean k0;
    public final lop l;
    public boolean l0;
    public final lop m;
    public boolean m0;
    public final lop n;
    public short n0;
    public final lop o;
    public byte o0;
    public final lop p;
    public boolean p0;
    public final lop q;
    public e7c q0;
    public final lop r;
    public ByteBuffer s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public boolean y;
    public boolean z;

    static {
        String str = va20.a;
        s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        t0 = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, HttpConstants.COLON, HttpConstants.SP, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COMMA};
        u0 = new byte[]{87, 69, 66, 86, 84, 84, 10, 10, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, 46, 48, 48, 48, HttpConstants.SP, 45, 45, 62, HttpConstants.SP, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, 46, 48, 48, 48, 10};
        v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        rr4.z(0, map, "htc_video_rotA-000", 90, "htc_video_rotA-090");
        rr4.z(180, map, "htc_video_rotA-180", 270, "htc_video_rotA-270");
        w0 = Collections.unmodifiableMap(map);
    }

    public nmk(iox ioxVar, int i) {
        lm8 lm8Var = new lm8((byte) 0);
        this.u = -1L;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        this.L = -1;
        this.N = -1L;
        this.O = -1L;
        this.P = -1L;
        this.R = -1L;
        this.T = -9223372036854775807L;
        this.a = lm8Var;
        lm8Var.g = new ecf(this, (byte) 9);
        this.h = ioxVar;
        this.F = new SparseArray();
        this.e = (i & 1) == 0;
        this.g = (i & 2) == 0;
        this.f = (i & 4) == 0;
        this.b = new dd20((byte) 0);
        this.d = new LongSparseArray();
        this.c = new SparseArray();
        this.k = new lop(4);
        this.l = new lop(ByteBuffer.allocate(4).putInt(-1).array());
        this.m = new lop(4);
        this.i = new lop(kf60.k);
        this.j = new lop(4);
        this.n = new lop();
        this.o = new lop();
        this.p = new lop(8);
        this.q = new lop();
        this.r = new lop();
        this.a0 = new int[1];
        this.z = true;
    }

    public static byte[] j(long j, long j2, String str) {
        ln1.w(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        String str2 = String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2)));
        String str3 = va20.a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        int i = 0;
        this.U = false;
        boolean zA = true;
        while (zA && !this.U) {
            zA = this.a.a(d7cVar);
            if (zA) {
                long position = d7cVar.getPosition();
                if (this.Q) {
                    this.R = position;
                    s5dVar.b = this.P;
                    this.Q = false;
                    return 1;
                }
                if (this.S) {
                    long j = this.R;
                    if (j != -1) {
                        s5dVar.b = j;
                        this.R = -1L;
                        return 1;
                    }
                }
                long position2 = d7cVar.getPosition();
                if (this.M) {
                    this.O = position2;
                    s5dVar.b = this.N;
                    this.M = false;
                    return 1;
                }
                if (this.C) {
                    long j2 = this.O;
                    if (j2 != -1) {
                        s5dVar.b = j2;
                        this.O = -1L;
                        return 1;
                    }
                } else {
                    continue;
                }
            }
        }
        if (zA) {
            return 0;
        }
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return -1;
            }
            mmk mmkVar = (mmk) sparseArray.valueAt(i);
            mmkVar.d0.getClass();
            vz00 vz00Var = mmkVar.W;
            if (vz00Var != null) {
                vz00Var.a(mmkVar.d0, mmkVar.l);
            }
            i++;
        }
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        kz2 kz2Var = new kz2((byte) 9);
        lop lopVar = (lop) kz2Var.d;
        ym8 ym8Var = (ym8) d7cVar;
        long j = ym8Var.d;
        long j2 = FileSize.KB_COEFFICIENT;
        if (j != -1 && j <= FileSize.KB_COEFFICIENT) {
            j2 = j;
        }
        int i = (int) j2;
        ym8Var.g(lopVar.a, 0, 4, false);
        kz2Var.c = 4;
        for (long jB = lopVar.B(); jB != 440786851; jB = ((jB << 8) & (-256)) | ((long) (lopVar.a[0] & 255))) {
            int i2 = kz2Var.c + 1;
            kz2Var.c = i2;
            if (i2 == i) {
                return false;
            }
            ym8Var.g(lopVar.a, 0, 1, false);
        }
        long j3 = kz2Var.j(ym8Var);
        long j4 = kz2Var.c;
        if (j3 != Long.MIN_VALUE && (j == -1 || j4 + j3 < j)) {
            while (true) {
                long j5 = kz2Var.c;
                long j6 = j4 + j3;
                if (j5 < j6) {
                    if (kz2Var.j(ym8Var) == Long.MIN_VALUE) {
                        break;
                    }
                    long j7 = kz2Var.j(ym8Var);
                    if (j7 < 0 || j7 > 2147483647L) {
                        break;
                    }
                    if (j7 != 0) {
                        int i3 = (int) j7;
                        ym8Var.a(i3, false);
                        kz2Var.c += i3;
                    }
                } else if (j5 == j6) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        lm8 lm8Var = this.a;
        lm8Var.c = (byte) 0;
        lm8Var.b.clear();
        dd20 dd20Var = (dd20) lm8Var.f;
        dd20Var.b = false;
        dd20Var.c = 0;
        dd20 dd20Var2 = this.b;
        dd20Var2.b = false;
        dd20Var2.c = 0;
        o();
        this.G = false;
        this.H = -9223372036854775807L;
        this.I = -1;
        this.J = -1L;
        this.K = -1L;
        if (!this.C) {
            this.F.clear();
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                return;
            }
            vz00 vz00Var = ((mmk) sparseArray.valueAt(i)).W;
            if (vz00Var != null) {
                vz00Var.b = false;
                vz00Var.c = 0;
            }
            i++;
        }
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        if (this.g) {
            e7cVar = new rc2(e7cVar, this.h);
        }
        this.q0 = e7cVar;
    }

    public final void g(int i) {
        if (this.G) {
            return;
        }
        throw ParserException.a("Element " + i + " must be in a Cues", null);
    }

    public final void h(int i) {
        if (this.B != null) {
            return;
        }
        throw ParserException.a("Element " + i + " must be in a TrackEntry", null);
    }

    public final void i(mmk mmkVar, long j, int i, int i2, int i3) {
        byte[] bArrJ;
        int i4;
        int i5;
        vz00 vz00Var = mmkVar.W;
        if (vz00Var != null) {
            vz00Var.b(mmkVar.d0, j, i, i2, i3, mmkVar.l);
        } else {
            if ("S_TEXT/UTF8".equals(mmkVar.c) || "S_TEXT/ASS".equals(mmkVar.c) || "S_TEXT/SSA".equals(mmkVar.c) || "S_TEXT/WEBVTT".equals(mmkVar.c)) {
                if (this.Z > 1) {
                    sm30.I("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.X;
                    if (j2 == -9223372036854775807L) {
                        sm30.I("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        String str = mmkVar.c;
                        lop lopVar = this.o;
                        byte[] bArr = lopVar.a;
                        str.getClass();
                        switch (str) {
                            case "S_TEXT/ASS":
                            case "S_TEXT/SSA":
                                bArrJ = j(j2, 10000L, "%01d:%02d:%02d:%02d");
                                i4 = 21;
                                break;
                            case "S_TEXT/WEBVTT":
                                bArrJ = j(j2, 1000L, "%02d:%02d:%02d.%03d");
                                i4 = 25;
                                break;
                            case "S_TEXT/UTF8":
                                bArrJ = j(j2, 1000L, "%02d:%02d:%02d,%03d");
                                i4 = 19;
                                break;
                            default:
                                qfu.e();
                                return;
                        }
                        System.arraycopy(bArrJ, 0, bArr, i4, bArrJ.length);
                        for (int i6 = lopVar.b; i6 < lopVar.c; i6++) {
                            if (lopVar.a[i6] == 0) {
                                lopVar.L(i6);
                                mmkVar.d0.g(lopVar.c, lopVar);
                                i5 = i2 + lopVar.c;
                            }
                        }
                        mmkVar.d0.g(lopVar.c, lopVar);
                        i5 = i2 + lopVar.c;
                    }
                }
                i5 = i2;
            } else {
                i5 = i2;
            }
            if ((i & 268435456) != 0) {
                int i7 = this.Z;
                lop lopVar2 = this.r;
                if (i7 > 1) {
                    lopVar2.J(0);
                } else {
                    int i8 = lopVar2.c;
                    mmkVar.d0.b(lopVar2, i8, 2);
                    i5 += i8;
                }
            }
            mmkVar.d0.a(j, i, i5, i3, mmkVar.l);
        }
        this.U = true;
    }

    public final jmk k(int i) throws ParserException {
        jmk jmkVar = this.A;
        if (jmkVar != null) {
            return jmkVar;
        }
        throw ParserException.a("Element " + i + " must be in an EditionEntry", null);
    }

    public final void l() {
        if (!this.z) {
            return;
        }
        if (this.P != -1 && !this.S) {
            return;
        }
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.c;
            if (i >= sparseArray.size()) {
                e7c e7cVar = this.q0;
                e7cVar.getClass();
                e7cVar.E();
                this.z = false;
                return;
            }
            if (((mmk) sparseArray.valueAt(i)).X) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void m() {
        if (this.C) {
            return;
        }
        if (this.e && this.N != -1) {
            this.M = true;
            return;
        }
        e7c e7cVar = this.q0;
        e7cVar.getClass();
        e7cVar.m(new yw2(this.x));
        this.C = true;
    }

    public final void n(d7c d7cVar, int i) {
        lop lopVar = this.k;
        if (lopVar.c >= i) {
            return;
        }
        byte[] bArr = lopVar.a;
        if (bArr.length < i) {
            lopVar.c(Math.max(bArr.length * 2, i));
        }
        byte[] bArr2 = lopVar.a;
        int i2 = lopVar.c;
        d7cVar.readFully(bArr2, i2, i - i2);
        lopVar.L(i);
    }

    public final void o() {
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.n0 = (short) 0;
        this.o0 = (byte) 0;
        this.p0 = false;
        this.n.J(0);
    }

    public final long p(long j) throws ParserException {
        long j2 = this.v;
        if (j2 == -9223372036854775807L) {
            throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
        }
        String str = va20.a;
        return va20.X(j, j2, 1000L, RoundingMode.DOWN);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x016f  */
    /* JADX WARN: Code duplicated, block: B:76:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0188  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public final void q(mmk mmkVar) {
        long j;
        char c;
        long j2;
        long j3;
        long j4;
        long j5;
        f2l f2lVar;
        fsy fsyVar;
        boolean z;
        f2l f2lVarA;
        long j6 = 0;
        int i = 1;
        char c2 = 0;
        if (!mmkVar.Y) {
            LongSparseArray longSparseArray = this.d;
            if (longSparseArray.size() != 0) {
                ArrayList arrayList = new ArrayList(longSparseArray.size());
                for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
                    jmk jmkVar = (jmk) longSparseArray.valueAt(i2);
                    long j7 = jmkVar.e;
                    if (j7 == 0 || j7 == mmkVar.e) {
                        long j8 = jmkVar.b;
                        String str = va20.a;
                        if (j8 != -9223372036854775807L && j8 != Long.MIN_VALUE) {
                            j8 /= 1000000;
                        }
                        long j9 = j8;
                        long j10 = jmkVar.c;
                        if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
                            j10 /= 1000000;
                        }
                        arrayList.add(new xh4(j9, j10, jmkVar.d, jmkVar.f != null ? new pnh(jmkVar.g, jmkVar.f) : null));
                    }
                }
                if (!arrayList.isEmpty()) {
                    a aVar = mmkVar.e0;
                    aVar.getClass();
                    nud nudVarA = aVar.a();
                    f2l f2lVar2 = mmkVar.e0.m;
                    nudVarA.l = f2lVar2 != null ? f2lVar2.a((e2l[]) arrayList.toArray(new vh4[0])) : new f2l(arrayList);
                    mmkVar.e0 = new a(nudVarA);
                    mmkVar.Y = true;
                }
            }
        }
        long j11 = this.x;
        long j12 = this.u;
        long j13 = this.t;
        if (mmkVar.f != 2) {
            return;
        }
        List list = (List) this.F.get(mmkVar.d);
        if (mmkVar.Z || list == null || list.isEmpty()) {
            return;
        }
        if (!list.isEmpty()) {
            int iMin = Math.min(list.size(), 20);
            double d = 0.0d;
            j = -9223372036854775807L;
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (i3 >= iMin) {
                    c = c2;
                    break;
                }
                long j14 = j6;
                kmk kmkVar = (kmk) list.get(i3);
                char c3 = c2;
                long j15 = j11;
                long j16 = kmkVar.b;
                c = c3;
                int i5 = i;
                long j17 = kmkVar.d;
                long j18 = j12;
                long j19 = kmkVar.c;
                if (j16 > 10000000) {
                    break;
                }
                if (i3 < list.size() - i5) {
                    kmk kmkVar2 = (kmk) list.get(i3 + 1);
                    j3 = j13;
                    j4 = (kmkVar2.c + kmkVar2.d) - (j19 + j17);
                    j5 = kmkVar2.b - j16;
                } else {
                    j3 = j13;
                    j4 = (j18 + j3) - (j19 + j17);
                    j5 = j15 - j16;
                }
                if (j5 > j14) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i4 = i3;
                        d = d2;
                    }
                }
                i3++;
                c2 = c;
                j6 = j14;
                j11 = j15;
                j12 = j18;
                j13 = j3;
                i = 1;
            }
            if (i4 != -1) {
                j2 = ((kmk) list.get(i4)).b;
            }
            if (j2 != j) {
                a aVar2 = mmkVar.e0;
                aVar2.getClass();
                f2lVar = aVar2.m;
                fsyVar = new fsy(j2);
                if (f2lVar == null) {
                    z = true;
                    e2l[] e2lVarArr = new e2l[1];
                    e2lVarArr[c] = fsyVar;
                    f2lVarA = new f2l(e2lVarArr);
                } else {
                    z = true;
                    e2l[] e2lVarArr2 = new e2l[1];
                    e2lVarArr2[c] = fsyVar;
                    f2lVarA = f2lVar.a(e2lVarArr2);
                }
                nud nudVarA2 = mmkVar.e0.a();
                nudVarA2.l = f2lVarA;
                mmkVar.e0 = new a(nudVarA2);
                mmkVar.Z = z;
            }
        }
        j = -9223372036854775807L;
        c = 0;
        j2 = j;
        if (j2 != j) {
            a aVar3 = mmkVar.e0;
            aVar3.getClass();
            f2lVar = aVar3.m;
            fsyVar = new fsy(j2);
            if (f2lVar == null) {
                z = true;
                e2l[] e2lVarArr3 = new e2l[1];
                e2lVarArr3[c] = fsyVar;
                f2lVarA = new f2l(e2lVarArr3);
            } else {
                z = true;
                e2l[] e2lVarArr4 = new e2l[1];
                e2lVarArr4[c] = fsyVar;
                f2lVarA = f2lVar.a(e2lVarArr4);
            }
            nud nudVarA3 = mmkVar.e0.a();
            nudVarA3.l = f2lVarA;
            mmkVar.e0 = new a(nudVarA3);
            mmkVar.Z = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0188  */
    /* JADX WARN: Type inference failed for: r6v64, types: [int, short] */
    public final int r(d7c d7cVar, mmk mmkVar, int i, boolean z) {
        int iC;
        int iC2;
        int i2;
        boolean z2;
        short s;
        if ("S_TEXT/UTF8".equals(mmkVar.c)) {
            s(d7cVar, r0, i);
            int i3 = this.i0;
            o();
            return i3;
        }
        if ("S_TEXT/ASS".equals(mmkVar.c) || "S_TEXT/SSA".equals(mmkVar.c)) {
            s(d7cVar, t0, i);
            int i4 = this.i0;
            o();
            return i4;
        }
        if ("S_TEXT/WEBVTT".equals(mmkVar.c)) {
            s(d7cVar, u0, i);
            int i5 = this.i0;
            o();
            return i5;
        }
        if (mmkVar.X) {
            mmkVar.e0.getClass();
            a aVarC0 = v5g.c0(d7cVar, i, mmkVar.e0);
            mmkVar.e0 = aVarC0;
            mmkVar.d0.d(aVarC0);
            mmkVar.X = false;
            l();
        }
        jbz jbzVar = mmkVar.d0;
        boolean z3 = this.k0;
        lop lopVar = this.n;
        int i6 = 2;
        if (!z3) {
            boolean z4 = mmkVar.j;
            lop lopVar2 = this.k;
            if (z4) {
                this.d0 &= -1073741825;
                if (!this.l0) {
                    d7cVar.readFully(lopVar2.a, 0, 1);
                    this.h0++;
                    byte b = lopVar2.a[0];
                    if ((b & 128) == 128) {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                    this.o0 = b;
                    this.l0 = true;
                }
                byte b2 = this.o0;
                if ((b2 & 1) != 1) {
                    i2 = 2;
                } else {
                    boolean z5 = (b2 & 2) == 2;
                    this.d0 |= Pow2.MAX_POW2;
                    if (!this.p0) {
                        lop lopVar3 = this.p;
                        d7cVar.readFully(lopVar3.a, 0, 8);
                        this.h0 += 8;
                        this.p0 = true;
                        lopVar2.a[0] = (byte) ((z5 ? 128 : 0) | 8);
                        lopVar2.M(0);
                        jbzVar.b(lopVar2, 1, 1);
                        this.i0++;
                        lopVar3.M(0);
                        jbzVar.b(lopVar3, 8, 1);
                        this.i0 += 8;
                    }
                    if (z5) {
                        if (!this.m0) {
                            d7cVar.readFully(lopVar2.a, 0, 1);
                            this.h0++;
                            lopVar2.M(0);
                            this.n0 = lopVar2.z();
                            this.m0 = true;
                        }
                        int i7 = this.n0 * 4;
                        lopVar2.J(i7);
                        d7cVar.readFully(lopVar2.a, 0, i7);
                        this.h0 += i7;
                        short s2 = (short) ((this.n0 / 2) + 1);
                        int i8 = (s2 * 6) + 2;
                        ByteBuffer byteBuffer = this.s;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.s = ByteBuffer.allocate(i8);
                        }
                        this.s.position(0);
                        this.s.putShort(s2);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            s = this.n0;
                            if (i9 >= s) {
                                break;
                            }
                            int iD = lopVar2.D();
                            int i11 = i9 % 2;
                            int i12 = i6;
                            ByteBuffer byteBuffer2 = this.s;
                            if (i11 == 0) {
                                byteBuffer2.putShort((short) (iD - i10));
                            } else {
                                byteBuffer2.putInt(iD - i10);
                            }
                            i9++;
                            i10 = iD;
                            i6 = i12;
                        }
                        i2 = i6;
                        int i13 = (i - this.h0) - i10;
                        int i14 = s % 2;
                        ByteBuffer byteBuffer3 = this.s;
                        if (i14 == 1) {
                            byteBuffer3.putInt(i13);
                        } else {
                            byteBuffer3.putShort((short) i13);
                            this.s.putInt(0);
                        }
                        byte[] bArrArray = this.s.array();
                        lop lopVar4 = this.q;
                        lopVar4.K(i8, bArrArray);
                        jbzVar.b(lopVar4, i8, 1);
                        this.i0 += i8;
                    } else {
                        i2 = 2;
                    }
                }
            } else {
                i2 = 2;
                byte[] bArr = mmkVar.k;
                if (bArr != null) {
                    lopVar.K(bArr.length, bArr);
                }
            }
            if ("A_OPUS".equals(mmkVar.c)) {
                z2 = z;
            } else {
                z2 = mmkVar.h > 0;
            }
            if (z2) {
                this.d0 |= 268435456;
                this.r.J(0);
                int i15 = (lopVar.c + i) - this.h0;
                lopVar2.J(4);
                byte[] bArr2 = lopVar2.a;
                bArr2[0] = (byte) ((i15 >> 24) & 255);
                bArr2[1] = (byte) ((i15 >> 16) & 255);
                bArr2[i2] = (byte) ((i15 >> 8) & 255);
                bArr2[3] = (byte) (i15 & 255);
                jbzVar.b(lopVar2, 4, i2);
                this.i0 += 4;
            }
            this.k0 = true;
        }
        int i16 = i + lopVar.c;
        if (!"V_MPEG4/ISO/AVC".equals(mmkVar.c) && !"V_MPEGH/ISO/HEVC".equals(mmkVar.c)) {
            if (mmkVar.W != null) {
                ln1.F(lopVar.c == 0);
                mmkVar.W.c(d7cVar);
            }
            while (true) {
                int i17 = this.h0;
                if (i17 >= i16) {
                    break;
                }
                int i18 = i16 - i17;
                int iA = lopVar.a();
                if (iA > 0) {
                    iC2 = Math.min(i18, iA);
                    jbzVar.g(iC2, lopVar);
                } else {
                    iC2 = jbzVar.c(d7cVar, i18, false);
                }
                this.h0 += iC2;
                this.i0 += iC2;
            }
        } else {
            lop lopVar5 = this.j;
            byte[] bArr3 = lopVar5.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i19 = mmkVar.f0;
            int i20 = 4 - i19;
            while (this.h0 < i16) {
                int i21 = this.j0;
                if (i21 == 0) {
                    int iMin = Math.min(i19, lopVar.a());
                    d7cVar.readFully(bArr3, i20 + iMin, i19 - iMin);
                    if (iMin > 0) {
                        lopVar.k(bArr3, i20, iMin);
                    }
                    this.h0 += i19;
                    lopVar5.M(0);
                    this.j0 = lopVar5.D();
                    lop lopVar6 = this.i;
                    lopVar6.M(0);
                    jbzVar.g(4, lopVar6);
                    this.i0 += 4;
                } else {
                    int iA2 = lopVar.a();
                    if (iA2 > 0) {
                        iC = Math.min(i21, iA2);
                        jbzVar.g(iC, lopVar);
                    } else {
                        iC = jbzVar.c(d7cVar, i21, false);
                    }
                    this.h0 += iC;
                    this.i0 += iC;
                    this.j0 -= iC;
                }
            }
        }
        if ("A_VORBIS".equals(mmkVar.c)) {
            lop lopVar7 = this.l;
            lopVar7.M(0);
            jbzVar.g(4, lopVar7);
            this.i0 += 4;
        }
        int i22 = this.i0;
        o();
        return i22;
    }

    public final void s(d7c d7cVar, byte[] bArr, int i) {
        int length = bArr.length + i;
        lop lopVar = this.o;
        byte[] bArr2 = lopVar.a;
        if (bArr2.length < length) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + i);
            lopVar.getClass();
            lopVar.K(bArrCopyOf.length, bArrCopyOf);
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        d7cVar.readFully(lopVar.a, bArr.length, i);
        lopVar.M(0);
        lopVar.L(length);
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
