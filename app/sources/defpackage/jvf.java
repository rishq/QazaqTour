package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jvf extends nl4 {
    public static final AtomicInteger M = new AtomicInteger();
    public final boolean A;
    public final boolean B;
    public lp3 C;
    public jwf D;
    public int E;
    public boolean F;
    public volatile boolean G;
    public boolean H;
    public sfg I;
    public boolean J;
    public long K;
    public boolean L;
    public final long j;
    public final int k;
    public final int l;
    public final Uri m;
    public final boolean n;
    public final int o;
    public final d98 p;
    public final j98 q;
    public final lp3 r;
    public final boolean s;
    public final boolean t;
    public final pvy u;
    public final in8 v;
    public final List w;
    public final DrmInitData x;
    public final q9g y;
    public final lop z;

    public jvf(in8 in8Var, d98 d98Var, j98 j98Var, a aVar, boolean z, d98 d98Var2, j98 j98Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, pvy pvyVar, DrmInitData drmInitData, lp3 lp3Var, q9g q9gVar, lop lopVar, boolean z6, boolean z7, tiq tiqVar, String str) {
        super(d98Var, j98Var, 1, aVar, i, obj, j, j2, str);
        aVar.getClass();
        this.j = j3;
        this.A = z;
        this.o = i2;
        this.K = z3 ? j2 - j : -9223372036854775807L;
        this.l = i3;
        this.q = j98Var2;
        this.p = d98Var2;
        this.F = j98Var2 != null;
        this.B = z2;
        this.m = uri;
        this.s = z5;
        this.u = pvyVar;
        this.t = z4;
        this.v = in8Var;
        this.w = list;
        this.x = drmInitData;
        this.r = lp3Var;
        this.y = q9gVar;
        this.z = lopVar;
        this.L = z6;
        this.n = z7;
        ofg ofgVar = sfg.c;
        this.I = cqs.f;
        this.k = M.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (yqk.G(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // defpackage.x1j
    public final void a() {
        lp3 lp3Var;
        this.D.getClass();
        if (this.C == null && (lp3Var = this.r) != null) {
            c7c c7cVarD = ((c7c) lp3Var.c).d();
            if ((c7cVarD instanceof yz00) || (c7cVarD instanceof i0e)) {
                this.C = this.r;
                this.F = false;
            }
        }
        j98 j98Var = this.q;
        d98 d98Var = this.p;
        if (this.F) {
            d98Var.getClass();
            j98Var.getClass();
            c(d98Var, j98Var, this.B, false);
            this.E = 0;
            this.F = false;
        }
        if (this.G) {
            return;
        }
        if (!this.t) {
            c(this.i, this.b, this.A, true);
        }
        this.H = !this.G;
    }

    @Override // defpackage.x1j
    public final void b() {
        this.G = true;
    }

    public final void c(d98 d98Var, j98 j98Var, boolean z, boolean z2) {
        j98 j98VarC;
        boolean z3;
        long j;
        int i = this.E;
        if (z) {
            z3 = i != 0;
            j98VarC = j98Var;
        } else {
            long j2 = i;
            long j3 = j98Var.g;
            j98VarC = j98Var.c(j2, j3 == -1 ? -1L : j3 - j2);
            z3 = false;
        }
        try {
            ym8 ym8VarG = g(d98Var, j98VarC, z2);
            if (z3) {
                ym8VarG.f(this.E, false);
            }
            while (!this.G && ((c7c) this.C.c).a(ym8VarG, lp3.g) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & 16384) == 0) {
                            long j4 = j98Var.g;
                            if (j4 != -1 && ym8VarG.e >= j98Var.f + j4) {
                                throw ParserException.a(null, e);
                            }
                            throw e;
                        }
                        ((c7c) this.C.c).c(0L, 0L);
                        j = ym8VarG.e;
                    }
                } catch (Throwable th) {
                    this.E = (int) (ym8VarG.e - j98Var.f);
                    throw th;
                }
            }
            j = ym8VarG.e;
            this.E = (int) (j - j98Var.f);
            k4q.C(d98Var);
        } catch (Throwable th2) {
            k4q.C(d98Var);
            throw th2;
        }
    }

    public final int e(int i) {
        ln1.F(!this.L);
        if (i >= this.I.size()) {
            return 0;
        }
        return ((Integer) this.I.get(i)).intValue();
    }

    public final boolean f() {
        return this.K != -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ym8 g(d98 d98Var, j98 j98Var, boolean z) throws IOException {
        int i;
        ym8 ym8Var;
        long jT;
        long j;
        lp3 lp3Var;
        lp3 lp3Var2;
        int i2;
        Object p6Var;
        boolean zB;
        iox ioxVar;
        int i3;
        int i4;
        boolean z2;
        Object iclVar;
        e2l e2lVar;
        long jE = d98Var.e(j98Var);
        long j2 = this.g;
        pvy pvyVar = this.u;
        if (z) {
            try {
                pvyVar.g(j2, this.s);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        ym8 ym8Var2 = new ym8(d98Var, j98Var.f, jE);
        int i5 = 1;
        int i6 = 0;
        if (this.C == null) {
            lop lopVar = this.z;
            ym8Var2.g = 0;
            try {
                lopVar.J(10);
                ym8Var2.g(lopVar.a, 0, 10, false);
                if (lopVar.C() != 4801587) {
                    jT = -9223372036854775807L;
                    ym8Var = null;
                } else {
                    lopVar.N(3);
                    int iY = lopVar.y();
                    int i7 = iY + 10;
                    byte[] bArr = lopVar.a;
                    if (i7 > bArr.length) {
                        lopVar.J(i7);
                        System.arraycopy(bArr, 0, lopVar.a, 0, 10);
                    }
                    ym8Var2.g(lopVar.a, 10, iY, false);
                    f2l f2lVarA0 = this.y.a0(iY, lopVar.a);
                    if (f2lVarA0 == null) {
                        jT = -9223372036854775807L;
                        ym8Var = null;
                    } else {
                        e2l[] e2lVarArr = f2lVarA0.a;
                        int length = e2lVarArr.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length) {
                                ym8Var = null;
                                e2lVar = null;
                                break;
                            }
                            e2l e2lVar2 = e2lVarArr[i8];
                            ym8Var = null;
                            if (x5r.class.isAssignableFrom(e2lVar2.getClass())) {
                                e2lVar = (e2l) x5r.class.cast(e2lVar2);
                                if (!((x5r) e2lVar).b.equals("com.apple.streaming.transportStreamTimestamp")) {
                                    e2lVar = null;
                                }
                            } else {
                                e2lVar = null;
                            }
                            if (e2lVar != null) {
                                break;
                            }
                            i8++;
                        }
                        x5r x5rVar = (x5r) e2lVar;
                        if (x5rVar == null) {
                            jT = -9223372036854775807L;
                        } else {
                            System.arraycopy(x5rVar.c, 0, lopVar.a, 0, 8);
                            lopVar.M(0);
                            lopVar.L(8);
                            jT = lopVar.t() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused2) {
                ym8Var = null;
            }
            ym8Var2.g = 0;
            lp3 lp3Var3 = this.r;
            if (lp3Var3 != null) {
                pvy pvyVar2 = (pvy) lp3Var3.e;
                c7c c7cVar = (c7c) lp3Var3.c;
                c7c c7cVarD = c7cVar.d();
                ln1.F(!((c7cVarD instanceof yz00) || (c7cVarD instanceof i0e)));
                boolean z3 = c7cVar.d() == c7cVar;
                Class<?> cls = c7cVar.getClass();
                if (!z3) {
                    k530.f(mcj.Z("Can't recreate wrapped extractors. Outer type: %s", cls));
                    return ym8Var;
                }
                if (c7cVar instanceof b230) {
                    iclVar = new b230(((a) lp3Var3.d).d, pvyVar2, (iox) lp3Var3.f, lp3Var3.b);
                } else if (c7cVar instanceof dv) {
                    iclVar = new dv(0);
                } else if (c7cVar instanceof p6) {
                    iclVar = new p6();
                } else if (c7cVar instanceof r6) {
                    iclVar = new r6();
                } else {
                    if (!(c7cVar instanceof icl)) {
                        k530.f("Unexpected extractor type for recreation: ".concat(c7cVar.getClass().getSimpleName()));
                        return ym8Var;
                    }
                    iclVar = new icl(0);
                }
                lp3Var2 = new lp3(iclVar, (a) lp3Var3.d, pvyVar2, (iox) lp3Var3.f, lp3Var3.b);
                i = 0;
                j2 = j2;
                j = 0;
            } else {
                Uri uri = j98Var.a;
                Map mapH = d98Var.h();
                in8 in8Var = this.v;
                in8Var.getClass();
                a aVar = this.d;
                int I = c0f.I(aVar.p);
                List list = (List) mapH.get("Content-Type");
                int I2 = c0f.I((list == null || list.isEmpty()) ? ym8Var : (String) list.get(0));
                int iJ = c0f.J(uri);
                int i9 = 7;
                ArrayList arrayList = new ArrayList(7);
                in8.d(I, arrayList);
                in8.d(I2, arrayList);
                in8.d(iJ, arrayList);
                for (int i10 = 0; i10 < 7; i10++) {
                    in8.d(in8.d[i10], arrayList);
                }
                ym8Var2.g = 0;
                Object obj = ym8Var;
                int i11 = 0;
                while (true) {
                    if (i11 >= arrayList.size()) {
                        i = i6;
                        j2 = j2;
                        j = 0;
                        obj.getClass();
                        lp3Var = new lp3((c7c) obj, aVar, pvyVar, (ir5) in8Var.c, in8Var.a);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i11)).intValue();
                    if (iIntValue == 0) {
                        i11 = i11;
                        j2 = j2;
                        iIntValue = iIntValue;
                        i2 = i9;
                        aVar = aVar;
                        I = I;
                        arrayList = arrayList;
                        j = 0;
                        p6Var = new p6();
                    } else if (iIntValue == i5) {
                        i11 = i11;
                        j2 = j2;
                        iIntValue = iIntValue;
                        i2 = i9;
                        aVar = aVar;
                        I = I;
                        arrayList = arrayList;
                        j = 0;
                        p6Var = new r6();
                    } else if (iIntValue == 2) {
                        i11 = i11;
                        j2 = j2;
                        iIntValue = iIntValue;
                        i2 = i9;
                        aVar = aVar;
                        I = I;
                        arrayList = arrayList;
                        j = 0;
                        p6Var = new dv(0);
                    } else if (iIntValue != i9) {
                        List listSingletonList = this.w;
                        iox ioxVar2 = iox.R0;
                        if (iIntValue == 8) {
                            i11 = i11;
                            j2 = j2;
                            iIntValue = iIntValue;
                            aVar = aVar;
                            I = I;
                            arrayList = arrayList;
                            j = 0;
                            i2 = 7;
                            ir5 ir5Var = (ir5) in8Var.c;
                            boolean z4 = in8Var.a;
                            byte b = in8Var.b;
                            if (z4) {
                                ioxVar = ir5Var;
                                i3 = 4;
                            } else {
                                i3 = 36;
                                ioxVar = ioxVar2;
                            }
                            byte[] bArr2 = i0e.O;
                            int i12 = (b & 1) != 0 ? 64 : 0;
                            if ((b & 2) != 0) {
                                i12 |= 128;
                            }
                            int i13 = i3 | i12;
                            if (listSingletonList == null) {
                                ofg ofgVar = sfg.c;
                                listSingletonList = cqs.f;
                            }
                            p6Var = new i0e(ioxVar, i13, pvyVar, listSingletonList);
                        } else if (iIntValue != 11) {
                            if (iIntValue != 13) {
                                p6Var = ym8Var;
                                j = 0;
                            } else {
                                p6Var = new b230(aVar.d, pvyVar, (ir5) in8Var.c, in8Var.a);
                                j = 0;
                            }
                            i2 = 7;
                        } else {
                            i11 = i11;
                            ir5 ir5Var2 = (ir5) in8Var.c;
                            boolean z5 = in8Var.a;
                            if (listSingletonList != null) {
                                i4 = 48;
                            } else {
                                nud nudVar = new nud();
                                nudVar.o = b4l.n("application/cea-608");
                                listSingletonList = Collections.singletonList(new a(nudVar));
                                i4 = 16;
                            }
                            String str = aVar.l;
                            if (TextUtils.isEmpty(str)) {
                                z2 = z5;
                            } else {
                                boolean z6 = z5;
                                if (b4l.b(str, "audio/mp4a-latm") == null) {
                                    i4 |= 2;
                                }
                                z2 = z6;
                                if (b4l.b(str, "video/avc") == null) {
                                    i4 |= 4;
                                    z2 = z6;
                                }
                            }
                            if (z2 != 0) {
                                ioxVar2 = ir5Var2;
                            }
                            iIntValue = iIntValue;
                            arrayList = arrayList;
                            j2 = j2;
                            aVar = aVar;
                            j = 0;
                            i2 = 7;
                            I = I;
                            pvy pvyVar3 = pvyVar;
                            pvyVar = pvyVar3;
                            p6Var = new yz00(2, !z2, ioxVar2, pvyVar3, new hs8(i4, listSingletonList));
                        }
                    } else {
                        i11 = i11;
                        j2 = j2;
                        iIntValue = iIntValue;
                        i2 = i9;
                        aVar = aVar;
                        I = I;
                        arrayList = arrayList;
                        j = 0;
                        p6Var = new icl(0L);
                    }
                    p6Var.getClass();
                    c7c c7cVar2 = (c7c) p6Var;
                    try {
                        zB = c7cVar2.b(ym8Var2);
                        i = 0;
                        ym8Var2.g = 0;
                    } catch (EOFException unused3) {
                        i = 0;
                        ym8Var2.g = 0;
                        zB = false;
                    } catch (Throwable th) {
                        ym8Var2.g = 0;
                        throw th;
                    }
                    if (zB) {
                        lp3Var = new lp3(c7cVar2, aVar, pvyVar, (ir5) in8Var.c, in8Var.a);
                        break;
                    }
                    aVar = aVar;
                    if (obj == null && (iIntValue == I || iIntValue == I2 || iIntValue == iJ || iIntValue == 11)) {
                        obj = c7cVar2;
                    }
                    i11++;
                    I = I;
                    j2 = j2;
                    arrayList = arrayList;
                    i9 = i2;
                    i6 = i;
                    i5 = 1;
                }
                lp3Var2 = lp3Var;
            }
            lp3 lp3Var4 = lp3Var2;
            this.C = lp3Var4;
            c7c c7cVarD2 = ((c7c) lp3Var4.c).d();
            if ((c7cVarD2 instanceof dv) || (c7cVarD2 instanceof p6) || (c7cVarD2 instanceof r6) || (c7cVarD2 instanceof icl)) {
                jwf jwfVar = this.D;
                long jB = jT != -9223372036854775807L ? pvyVar.b(jT) : j2;
                if (jwfVar.X != jB) {
                    jwfVar.X = jB;
                    iwf[] iwfVarArr = jwfVar.w;
                    int length2 = iwfVarArr.length;
                    for (int i14 = i; i14 < length2; i14++) {
                        iwf iwfVar = iwfVarArr[i14];
                        if (iwfVar.I != jB) {
                            iwfVar.I = jB;
                            iwfVar.C = true;
                        }
                    }
                }
            } else {
                jwf jwfVar2 = this.D;
                if (jwfVar2.X != j) {
                    jwfVar2.X = j;
                    iwf[] iwfVarArr2 = jwfVar2.w;
                    int length3 = iwfVarArr2.length;
                    for (int i15 = i; i15 < length3; i15++) {
                        iwf iwfVar2 = iwfVarArr2[i15];
                        if (iwfVar2.I != j) {
                            iwfVar2.I = j;
                            iwfVar2.C = true;
                        }
                    }
                }
            }
            this.D.y.clear();
            ((c7c) this.C.c).f(this.D);
        } else {
            i = 0;
        }
        jwf jwfVar3 = this.D;
        DrmInitData drmInitData = jwfVar3.Y;
        DrmInitData drmInitData2 = this.x;
        if (!Objects.equals(drmInitData, drmInitData2)) {
            jwfVar3.Y = drmInitData2;
            int i16 = i;
            while (true) {
                iwf[] iwfVarArr3 = jwfVar3.w;
                if (i16 >= iwfVarArr3.length) {
                    break;
                }
                if (jwfVar3.P[i16]) {
                    iwf iwfVar3 = iwfVarArr3[i16];
                    iwfVar3.L = drmInitData2;
                    iwfVar3.C = true;
                }
                i16++;
            }
        }
        return ym8Var2;
    }
}
