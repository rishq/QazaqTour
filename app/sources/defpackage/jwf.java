package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.a;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jwf implements v1j, a2j, rlv, e7c, pgu {
    public static final Set i1 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public hwf A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public int F;
    public a G;
    public a H;
    public boolean I;
    public hbz J;
    public Set K;
    public int[] L;
    public int M;
    public boolean N;
    public boolean[] O;
    public boolean[] P;
    public long Q;
    public long R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public boolean W;
    public long X;
    public DrmInitData Y;
    public jvf Z;
    public final String b;
    public final int c;
    public final kvf d;
    public final gvf e;
    public final mq50 f;
    public final a g;
    public final nt9 h;
    public final kt9 i;
    public final pv5 j;
    public final mq50 k;
    public final kt9 l;
    public final boolean m;
    public final wgw n;
    public final ArrayList o;
    public final List p;
    public final gwf q;
    public final gwf r;
    public final Handler s;
    public final ArrayList t;
    public final Map u;
    public nl4 v;
    public iwf[] w;
    public int[] x;
    public final HashSet y;
    public final SparseIntArray z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [gwf] */
    /* JADX WARN: Type inference failed for: r2v14, types: [gwf] */
    public jwf(String str, int i, kvf kvfVar, gvf gvfVar, Map map, mq50 mq50Var, long j, a aVar, nt9 nt9Var, kt9 kt9Var, pv5 pv5Var, kt9 kt9Var2, int i2, exs exsVar) {
        this.b = str;
        this.c = i;
        this.d = kvfVar;
        this.e = gvfVar;
        this.u = map;
        this.f = mq50Var;
        this.g = aVar;
        this.h = nt9Var;
        this.i = kt9Var;
        this.j = pv5Var;
        this.l = kt9Var2;
        this.m = i2;
        this.k = exsVar != null ? new mq50(exsVar) : new mq50("Loader:HlsSampleStreamWrapper");
        wgw wgwVar = new wgw((byte) 9);
        wgwVar.d = null;
        final byte b = 0;
        wgwVar.c = false;
        wgwVar.e = null;
        this.n = wgwVar;
        this.x = new int[0];
        Set set = i1;
        this.y = new HashSet(set.size());
        this.z = new SparseIntArray(set.size());
        this.w = new iwf[0];
        this.P = new boolean[0];
        this.O = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.o = arrayList;
        this.p = Collections.unmodifiableList(arrayList);
        this.t = new ArrayList();
        this.q = new Runnable(this) { // from class: gwf
            public final /* synthetic */ jwf c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                jwf jwfVar = this.c;
                switch (b2) {
                    case 0:
                        jwfVar.F();
                        break;
                    default:
                        for (iwf iwfVar : jwfVar.w) {
                            iwfVar.A(jwfVar.V);
                        }
                        jwfVar.D = true;
                        jwfVar.F();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new Runnable(this) { // from class: gwf
            public final /* synthetic */ jwf c;

            {
                this.c = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                jwf jwfVar = this.c;
                switch (b3) {
                    case 0:
                        jwfVar.F();
                        break;
                    default:
                        for (iwf iwfVar : jwfVar.w) {
                            iwfVar.A(jwfVar.V);
                        }
                        jwfVar.D = true;
                        jwfVar.F();
                        break;
                }
            }
        };
        this.s = va20.q(null);
        this.Q = j;
        this.R = j;
        this.V = Long.MIN_VALUE;
    }

    public static int C(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static eh9 x(int i, int i2) {
        sm30.I("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new eh9();
    }

    public static a z(a aVar, a aVar2, boolean z) {
        String strB;
        if (aVar == null) {
            return aVar2;
        }
        String str = aVar.l;
        String strD = aVar2.p;
        int iH = b4l.h(strD);
        if (va20.u(iH, str) == 1) {
            strB = va20.v(iH, str);
            strD = b4l.d(strB);
        } else {
            strB = b4l.b(str, strD);
        }
        nud nudVarA = aVar2.a();
        nudVarA.a = aVar.a;
        nudVarA.b = aVar.b;
        nudVarA.c = sfg.u(aVar.c);
        nudVarA.d = aVar.d;
        nudVarA.e = aVar.e;
        nudVarA.f = aVar.f;
        nudVarA.i = z ? aVar.i : -1;
        nudVarA.j = z ? aVar.j : -1;
        nudVarA.k = strB;
        if (iH == 2) {
            nudVarA.v = aVar.w;
            nudVarA.w = aVar.x;
            nudVarA.a(aVar.B);
        }
        if (strD != null) {
            nudVarA.o = b4l.n(strD);
        }
        int i = aVar.J;
        if (i != -1 && iH == 1) {
            nudVarA.I = i;
        }
        f2l f2lVarB = aVar.m;
        if (f2lVarB != null) {
            f2l f2lVar = aVar2.m;
            if (f2lVar != null) {
                f2lVarB = f2lVar.b(f2lVarB);
            }
            nudVarA.l = f2lVarB;
        }
        return new a(nudVarA);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:65:0x0105 A[Catch: all -> 0x011d, TryCatch #1 {, blocks: (B:63:0x00f9, B:65:0x0105, B:67:0x0115), top: B:89:0x00f9 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void A(int i) {
        kl8 kl8Var;
        mq50 mq50Var;
        kl8 kl8Var2;
        kl8 kl8Var3;
        ArrayList arrayList = this.o;
        boolean z = true;
        ln1.F(!this.k.v());
        int i2 = i;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (w(i2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        long j = B().h;
        jvf jvfVar = (jvf) arrayList.get(i2);
        int size = arrayList.size();
        String str = va20.a;
        if (i2 < 0 || size > arrayList.size() || i2 > size) {
            qfu.e();
            return;
        }
        if (i2 != size) {
            arrayList.subList(i2, size).clear();
        }
        int i3 = 0;
        while (i3 < this.w.length) {
            int iE = jvfVar.e(i3);
            iwf iwfVar = this.w[i3];
            ngu nguVar = iwfVar.a;
            long jK = iwfVar.k(iE);
            int i4 = nguVar.b;
            ln1.w(jK <= nguVar.a ? z : false);
            nguVar.a = jK;
            if (jK != 0) {
                kl8 kl8Var4 = (kl8) nguVar.e;
                if (jK == kl8Var4.b) {
                    kl8Var = (kl8) nguVar.e;
                    if (((g30) kl8Var.d) != null) {
                        mq50Var = (mq50) nguVar.c;
                        synchronized (mq50Var) {
                            ((qo8) mq50Var.e).c.f(kl8Var);
                            kl8Var2 = kl8Var;
                            while (kl8Var2 != null) {
                                g30 g30Var = (g30) kl8Var2.d;
                                g30Var.getClass();
                                mq50Var.A(g30Var);
                                kl8Var2 = (kl8) kl8Var2.e;
                                if (kl8Var2 != null || ((g30) kl8Var2.d) == null) {
                                    kl8Var2 = null;
                                }
                            }
                        }
                        kl8Var.d = null;
                        kl8Var.e = null;
                    }
                    kl8 kl8Var5 = new kl8(nguVar.a, i4);
                    nguVar.e = kl8Var5;
                    nguVar.f = kl8Var5;
                    nguVar.g = kl8Var5;
                } else {
                    while (true) {
                        long j2 = nguVar.a;
                        long j3 = kl8Var4.c;
                        kl8Var3 = (kl8) kl8Var4.e;
                        if (j2 <= j3) {
                            break;
                        } else {
                            kl8Var4 = kl8Var3;
                        }
                    }
                    kl8Var3.getClass();
                    if (((g30) kl8Var3.d) != null) {
                        mq50 mq50Var2 = (mq50) nguVar.c;
                        synchronized (mq50Var2) {
                            ((qo8) mq50Var2.e).c.f(kl8Var3);
                            kl8 kl8Var6 = kl8Var3;
                            while (kl8Var6 != null) {
                                g30 g30Var2 = (g30) kl8Var6.d;
                                g30Var2.getClass();
                                mq50Var2.A(g30Var2);
                                kl8Var6 = (kl8) kl8Var6.e;
                                if (kl8Var6 == null || ((g30) kl8Var6.d) == null) {
                                    kl8Var6 = null;
                                }
                            }
                        }
                        kl8Var3.d = null;
                        kl8Var3.e = null;
                    }
                    kl8 kl8Var7 = new kl8(kl8Var4.c, i4);
                    kl8Var4.e = kl8Var7;
                    if (nguVar.a == kl8Var4.c) {
                        kl8Var4 = kl8Var7;
                    }
                    nguVar.g = kl8Var4;
                    if (((kl8) nguVar.f) == kl8Var3) {
                        nguVar.f = kl8Var7;
                    }
                }
            } else {
                kl8Var = (kl8) nguVar.e;
                if (((g30) kl8Var.d) != null) {
                    mq50Var = (mq50) nguVar.c;
                    synchronized (mq50Var) {
                        ((qo8) mq50Var.e).c.f(kl8Var);
                        kl8Var2 = kl8Var;
                        while (kl8Var2 != null) {
                            g30 g30Var3 = (g30) kl8Var2.d;
                            g30Var3.getClass();
                            mq50Var.A(g30Var3);
                            kl8Var2 = (kl8) kl8Var2.e;
                            if (kl8Var2 != null) {
                            }
                            kl8Var2 = null;
                        }
                        kl8Var.d = null;
                        kl8Var.e = null;
                    }
                }
                kl8 kl8Var8 = new kl8(nguVar.a, i4);
                nguVar.e = kl8Var8;
                nguVar.f = kl8Var8;
                nguVar.g = kl8Var8;
            }
            i3++;
            z = true;
        }
        if (arrayList.isEmpty()) {
            this.R = Math.max(this.Q, jvfVar.g);
        } else {
            ((jvf) si3.C(arrayList)).J = true;
        }
        this.U = false;
        kt9 kt9Var = this.l;
        jqk jqkVar = new jqk(1, this.B, null, 3, null, va20.c0(jvfVar.g), va20.c0(j));
        ark arkVar = kt9Var.b;
        arkVar.getClass();
        kt9Var.a(new v90(kt9Var, arkVar, jqkVar, (byte) 15));
    }

    public final jvf B() {
        return (jvf) u.f(1, this.o);
    }

    public final boolean D() {
        return this.R != -9223372036854775807L;
    }

    @Override // defpackage.e7c
    public final void E() {
        this.W = true;
        this.s.post(this.r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        int i;
        if (!this.I && this.L == null && this.D) {
            int i2 = 0;
            for (iwf iwfVar : this.w) {
                if (iwfVar.r() == null) {
                    return;
                }
            }
            hbz hbzVar = this.J;
            if (hbzVar != null) {
                int i3 = hbzVar.a;
                int[] iArr = new int[i3];
                this.L = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        iwf[] iwfVarArr = this.w;
                        if (i5 >= iwfVarArr.length) {
                            break;
                        }
                        a aVarR = iwfVarArr[i5].r();
                        aVarR.getClass();
                        a aVar = this.J.a(i4).d[0];
                        String str = aVarR.p;
                        String str2 = aVar.p;
                        int iH = b4l.h(str);
                        if (iH != 3) {
                            if (iH == b4l.h(str2)) {
                                this.L[i4] = i5;
                                break;
                            }
                            i5++;
                        } else {
                            if (Objects.equals(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || aVarR.P == aVar.P)) {
                                this.L[i4] = i5;
                                break;
                                break;
                            }
                            i5++;
                        }
                    }
                }
                Iterator it = this.t.iterator();
                while (it.hasNext()) {
                    ((fwf) it.next()).f();
                }
                return;
            }
            int length = this.w.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                a aVarR2 = this.w[i6].r();
                aVarR2.getClass();
                String str3 = aVarR2.p;
                if (b4l.m(str3)) {
                    i9 = 2;
                } else if (!b4l.i(str3)) {
                    i9 = b4l.l(str3) ? 3 : -2;
                }
                if (C(i9) > C(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            gbz gbzVar = this.e.i;
            int i10 = gbzVar.a;
            this.M = -1;
            this.L = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.L[i11] = i11;
            }
            gbz[] gbzVarArr = new gbz[length];
            int i12 = 0;
            while (i12 < length) {
                a aVarR3 = this.w[i12].r();
                aVarR3.getClass();
                a aVar2 = this.g;
                String str4 = this.b;
                if (i12 == i7) {
                    a[] aVarArr = new a[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        a aVarD = gbzVar.d[i13];
                        if (i8 == 1 && aVar2 != null) {
                            aVarD = aVarD.d(aVar2);
                        }
                        aVarArr[i13] = i10 == 1 ? aVarR3.d(aVarD) : z(aVarD, aVarR3, true);
                    }
                    gbzVarArr[i12] = new gbz(str4, aVarArr);
                    this.M = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !b4l.i(aVarR3.p)) {
                        aVar2 = null;
                    }
                    StringBuilder sbV = d6e.v(str4, ":muxed:");
                    sbV.append(i12 < i7 ? i12 : i12 - 1);
                    String string = sbV.toString();
                    i = 0;
                    nud nudVarA = z(aVar2, aVarR3, false).a();
                    nudVarA.m = str4;
                    gbzVarArr[i12] = new gbz(string, new a(nudVarA));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.J = y(gbzVarArr);
            ln1.F(this.K == null ? 1 : i14);
            this.K = Collections.EMPTY_SET;
            this.E = true;
            this.d.v();
        }
    }

    public final void G() throws IOException {
        mq50 mq50Var = this.k;
        IOException iOException = (IOException) mq50Var.e;
        if (iOException != null) {
            throw iOException;
        }
        w1j w1jVar = (w1j) mq50Var.d;
        if (w1jVar != null) {
            int i = w1jVar.b;
            IOException iOException2 = w1jVar.f;
            if (iOException2 != null && w1jVar.g > i) {
                throw iOException2;
            }
        }
        gvf gvfVar = this.e;
        BehindLiveWindowException behindLiveWindowException = gvfVar.o;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = gvfVar.p;
        if (uri == null || !uri.equals(gvfVar.q)) {
            return;
        }
        gvfVar.g.k(gvfVar.p);
    }

    public final void H(gbz[] gbzVarArr, int... iArr) {
        this.J = y(gbzVarArr);
        this.K = new HashSet();
        for (int i : iArr) {
            this.K.add(this.J.a(i));
        }
        this.M = 0;
        this.s.post(new vke(this.d, (byte) 3));
        this.E = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [iwf[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [iwf[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [jbz] */
    /* JADX WARN: Type inference failed for: r5v4, types: [iwf, qgu] */
    /* JADX WARN: Type inference failed for: r5v6, types: [eh9] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.e7c
    public final jbz I(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        Set set = i1;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.y;
        SparseIntArray sparseIntArray = this.z;
        ?? iwfVar = 0;
        iwfVar = 0;
        if (zContains) {
            ln1.w(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.x[i3] = i;
                }
                iwfVar = this.x[i3] == i ? this.w[i3] : x(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.w;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.x[i4] == i) {
                    iwfVar = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (iwfVar == 0) {
            if (this.W) {
                return x(i, i2);
            }
            int length = this.w.length;
            boolean z = i2 == 1 || i2 == 2;
            iwfVar = new iwf(this.f, this.h, this.i, this.u);
            iwfVar.t = this.Q;
            if (z) {
                iwfVar.L = this.Y;
                iwfVar.C = true;
            }
            long j = this.X;
            if (iwfVar.I != j) {
                iwfVar.I = j;
                iwfVar.C = true;
            }
            jvf jvfVar = this.Z;
            if (jvfVar != null) {
                iwfVar.F = jvfVar.k;
            }
            iwfVar.f = this;
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.x, i5);
            this.x = iArrCopyOf;
            iArrCopyOf[length] = i;
            iwf[] iwfVarArr = this.w;
            String str = va20.a;
            ?? CopyOf = Arrays.copyOf(iwfVarArr, iwfVarArr.length + 1);
            CopyOf[iwfVarArr.length] = iwfVar;
            this.w = (iwf[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.P, i5);
            this.P = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.N |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (C(i2) > C(this.B)) {
                this.C = length;
                this.B = i2;
            }
            this.O = Arrays.copyOf(this.O, i5);
        }
        if (i2 != 5) {
            return iwfVar;
        }
        hwf hwfVar = this.A;
        if (hwfVar != null) {
            return hwfVar;
        }
        hwf hwfVar2 = new hwf(iwfVar, this.m ? 1 : 0);
        this.A = hwfVar2;
        return hwfVar2;
    }

    public final void J() {
        for (iwf iwfVar : this.w) {
            iwfVar.x(this.S);
        }
        this.S = false;
    }

    public final boolean K(long j, boolean z) {
        jvf jvfVar;
        boolean z2;
        this.Q = j;
        if (D()) {
            this.R = j;
            return true;
        }
        boolean z3 = this.e.r;
        ArrayList arrayList = this.o;
        if (!z3) {
            jvfVar = null;
            break;
        }
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                jvfVar = null;
                break;
            }
            jvfVar = (jvf) arrayList.get(i);
            if (jvfVar.g == j) {
                break;
            }
            i++;
        }
        if (this.D && !z && !arrayList.isEmpty()) {
            int length = this.w.length;
            for (int i2 = 0; i2 < length; i2++) {
                iwf iwfVar = this.w[i2];
                if (jvfVar != null) {
                    z2 = iwfVar.y(jvfVar.e(i2));
                } else {
                    long jC = c();
                    z2 = iwfVar.z(j, jC == Long.MIN_VALUE || j < jC);
                }
                if (z2 || (!this.P[i2] && this.N)) {
                }
            }
            return false;
        }
        this.R = j;
        this.U = false;
        arrayList.clear();
        mq50 mq50Var = this.k;
        if (!mq50Var.v()) {
            mq50Var.e = null;
            J();
            return true;
        }
        if (this.D) {
            for (iwf iwfVar2 : this.w) {
                iwfVar2.j();
            }
        }
        mq50Var.a();
        return true;
    }

    @Override // defpackage.v1j
    public final void b(x1j x1jVar, long j, long j2, boolean z) {
        nl4 nl4Var = (nl4) x1jVar;
        this.v = null;
        xzi xziVar = new xzi(nl4Var.a, nl4Var.b, j);
        a8x a8xVar = nl4Var.i;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        this.j.getClass();
        this.l.b(yziVar, nl4Var.c, this.c, nl4Var.d, nl4Var.e, nl4Var.f, nl4Var.g, nl4Var.h);
        if (z) {
            return;
        }
        if (D() || this.F == 0) {
            J();
        }
        if (this.F > 0) {
            this.d.b(this);
        }
    }

    @Override // defpackage.rlv
    public final long c() {
        if (D()) {
            return this.R;
        }
        if (this.U) {
            return Long.MIN_VALUE;
        }
        return B().h;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        return this.k.v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.v1j
    public final void g(x1j x1jVar, long j, long j2) {
        nl4 nl4Var = (nl4) x1jVar;
        this.v = null;
        if (nl4Var instanceof cvf) {
            cvf cvfVar = (cvf) nl4Var;
            byte[] bArr = cvfVar.j;
            gvf gvfVar = this.e;
            gvfVar.n = bArr;
            z340 z340Var = gvfVar.k;
            Uri uri = cvfVar.b.a;
            byte[] bArr2 = cvfVar.l;
            bArr2.getClass();
            c3e c3eVar = (c3e) z340Var.c;
            uri.getClass();
        }
        xzi xziVar = new xzi(nl4Var.a, nl4Var.b, j);
        a8x a8xVar = nl4Var.i;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        this.j.getClass();
        this.l.c(yziVar, nl4Var.c, this.c, nl4Var.d, nl4Var.e, nl4Var.f, nl4Var.g, nl4Var.h);
        if (this.E) {
            this.d.b(this);
            return;
        }
        l2j l2jVar = new l2j();
        l2jVar.a = this.Q;
        q(new m2j(l2jVar));
    }

    @Override // defpackage.a2j
    public final void i() {
        for (iwf iwfVar : this.w) {
            iwfVar.x(true);
            pxm pxmVar = iwfVar.h;
            if (pxmVar != null) {
                pxmVar.A(iwfVar.e);
                iwfVar.h = null;
                iwfVar.g = null;
            }
        }
    }

    @Override // defpackage.v1j
    public final void p(x1j x1jVar, long j, long j2, int i) {
        nl4 nl4Var = (nl4) x1jVar;
        xzi xziVar = new xzi(nl4Var.a, nl4Var.b, j);
        if (i != 0) {
            a8x a8xVar = nl4Var.i;
            xziVar.f = a8xVar.d;
            xziVar.g = a8xVar.e;
            xziVar.c = j2;
            xziVar.d = a8xVar.c;
        }
        this.l.f(new yzi(xziVar), nl4Var.c, this.c, nl4Var.d, nl4Var.e, nl4Var.f, nl4Var.g, nl4Var.h, i);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x023e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0251  */
    /* JADX WARN: Code duplicated, block: B:118:0x026a  */
    /* JADX WARN: Code duplicated, block: B:119:0x0275  */
    /* JADX WARN: Code duplicated, block: B:121:0x027b  */
    /* JADX WARN: Code duplicated, block: B:123:0x027f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0287  */
    /* JADX WARN: Code duplicated, block: B:126:0x028b  */
    /* JADX WARN: Code duplicated, block: B:131:0x02af  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:151:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:153:0x0301  */
    /* JADX WARN: Code duplicated, block: B:155:0x0308  */
    /* JADX WARN: Code duplicated, block: B:160:0x0312  */
    /* JADX WARN: Code duplicated, block: B:161:0x0315  */
    /* JADX WARN: Code duplicated, block: B:163:0x0319  */
    /* JADX WARN: Code duplicated, block: B:165:0x031e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0326  */
    /* JADX WARN: Code duplicated, block: B:170:0x032b  */
    /* JADX WARN: Code duplicated, block: B:172:0x032f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:178:0x033b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0359  */
    /* JADX WARN: Code duplicated, block: B:181:0x035d  */
    /* JADX WARN: Code duplicated, block: B:183:0x036b  */
    /* JADX WARN: Code duplicated, block: B:184:0x036d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0391  */
    /* JADX WARN: Code duplicated, block: B:188:0x0396  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:192:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:194:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:195:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:197:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:198:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:201:0x03d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:202:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:203:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:205:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:206:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:209:0x0410  */
    /* JADX WARN: Code duplicated, block: B:210:0x041a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0422  */
    /* JADX WARN: Code duplicated, block: B:215:0x0438  */
    /* JADX WARN: Code duplicated, block: B:217:0x043e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x0457  */
    /* JADX WARN: Code duplicated, block: B:228:0x0460  */
    /* JADX WARN: Code duplicated, block: B:231:0x0466  */
    /* JADX WARN: Code duplicated, block: B:234:0x046d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x047a  */
    /* JADX WARN: Code duplicated, block: B:243:0x0482  */
    /* JADX WARN: Code duplicated, block: B:246:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:250:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:252:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:255:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:257:0x04f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:260:0x04fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:262:0x0500  */
    /* JADX WARN: Code duplicated, block: B:267:0x051d  */
    /* JADX WARN: Code duplicated, block: B:269:0x0521  */
    /* JADX WARN: Code duplicated, block: B:271:0x052a A[EDGE_INSN: B:271:0x052a->B:290:0x057a BREAK  A[LOOP:3: B:281:0x0553->B:289:0x0575], PHI: r34
  0x052a: PHI (r34v3 java.util.ArrayList) = (r34v0 java.util.ArrayList), (r34v0 java.util.ArrayList), (r34v0 java.util.ArrayList), (r34v1 java.util.ArrayList) binds: [B:270:0x0528, B:277:0x0547, B:279:0x054b, B:313:0x052a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:272:0x052d  */
    /* JADX WARN: Code duplicated, block: B:274:0x0537  */
    /* JADX WARN: Code duplicated, block: B:275:0x0543  */
    /* JADX WARN: Code duplicated, block: B:278:0x0549  */
    /* JADX WARN: Code duplicated, block: B:292:0x0591 A[LOOP:1: B:291:0x058f->B:292:0x0591, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:295:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:297:0x05be  */
    /* JADX WARN: Code duplicated, block: B:301:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:312:0x05c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0123  */
    /* JADX WARN: Code duplicated, block: B:71:0x0137  */
    /* JADX WARN: Code duplicated, block: B:73:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:78:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0177  */
    /* JADX WARN: Code duplicated, block: B:84:0x0182  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0191  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        long jMax;
        long j;
        long j2;
        long j3;
        List list;
        long j4;
        List list2;
        long jMax2;
        long j5;
        long j6;
        long jMax3;
        z340 z340Var;
        int i;
        ArrayList arrayList;
        long j7;
        z340 z340Var2;
        int i2;
        jvf jvfVar;
        int iQ;
        boolean z;
        Uri uriB;
        ivf ivfVar;
        String str;
        uvf uvfVarC;
        long j8;
        long j9;
        long jLongValue;
        int iIntValue;
        int iIntValue2;
        int i3;
        uvf uvfVar;
        fvf fvfVarF;
        String str2;
        boolean z2;
        long j10;
        fvf fvfVarF2;
        wgw wgwVar;
        boolean z3;
        svf svfVar;
        long j11;
        Uri uriA0;
        cvf cvfVarG;
        String str3;
        Uri uriA1;
        cvf cvfVarG2;
        boolean z4;
        boolean z5;
        d98 d98Var;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i4;
        boolean z6;
        byte[] bArrD;
        d98 rwVar;
        rvf rvfVar;
        j98 j98Var;
        d98 d98Var2;
        boolean z7;
        int i5;
        q9g q9gVar;
        lop lopVar;
        lp3 lp3Var;
        SparseArray sparseArray;
        pvy pvyVar;
        j98 j98Var2;
        boolean z8;
        boolean z9;
        lp3 lp3Var2;
        boolean z10;
        byte[] bArrD2;
        d98 rwVar2;
        String str4;
        Uri uriB2;
        ln8 ln8Var;
        boolean z11;
        nl4 nl4Var;
        Uri uri;
        boolean z12;
        long j12;
        jvf jvfVar2;
        ArrayList arrayList2;
        nfg nfgVarS;
        int i6;
        int i7;
        ln8 ln8Var2;
        long j13;
        ArrayList arrayList3 = this.o;
        wgw wgwVar2 = this.n;
        mq50 mq50Var = this.k;
        if (this.U || mq50Var.v()) {
            return false;
        }
        if (((IOException) mq50Var.e) != null) {
            return false;
        }
        long j14 = -9223372036854775807L;
        if (D()) {
            List list3 = Collections.EMPTY_LIST;
            long j15 = this.R;
            for (iwf iwfVar : this.w) {
                iwfVar.t = this.R;
            }
            list = list3;
            j = -9223372036854775807L;
            j2 = j15;
            j3 = j2;
        } else {
            List list4 = this.p;
            jvf jvfVarB = B();
            boolean z13 = jvfVarB.H;
            long j16 = jvfVarB.g;
            if (z13 && jvfVarB.f()) {
                long j17 = jvfVarB.K;
                jMax = j17 != -9223372036854775807L ? j16 + j17 : -9223372036854775807L;
            } else {
                jMax = Math.max(this.Q, j16);
            }
            long jMax4 = this.Q;
            if (this.D) {
                iwf[] iwfVarArr = this.w;
                int length = iwfVarArr.length;
                int i8 = 0;
                while (i8 < length) {
                    iwf iwfVar2 = iwfVarArr[i8];
                    synchronized (iwfVar2) {
                        j4 = j14;
                        list2 = list4;
                        jMax2 = Math.max(iwfVar2.v, iwfVar2.n(iwfVar2.s));
                    }
                    jMax4 = Math.max(jMax4, jMax2);
                    i8++;
                    j14 = j4;
                    list4 = list2;
                }
            }
            j = j14;
            j2 = jMax;
            j3 = jMax4;
            list = list4;
        }
        wgwVar2.d = null;
        wgwVar2.c = false;
        wgwVar2.e = null;
        gvf gvfVar = this.e;
        boolean z14 = this.E || !list.isEmpty();
        z340 z340Var3 = gvfVar.k;
        ewf[] ewfVarArr = gvfVar.e;
        mn8 mn8Var = gvfVar.g;
        jvf jvfVar3 = list.isEmpty() ? null : (jvf) si3.C(list);
        int iA = jvfVar3 == null ? -1 : gvfVar.i.a(jvfVar3.d);
        List list5 = list;
        long j18 = m2jVar.a;
        long jMax5 = j2 - j18;
        long j19 = gvfVar.t;
        long j20 = j19 != j ? j19 - j18 : j;
        if (jvfVar3 != null && !gvfVar.r) {
            j5 = j20;
            long j21 = jvfVar3.h - jvfVar3.g;
            j6 = j18;
            jMax5 = Math.max(0L, jMax5 - j21);
            if (j5 != j) {
                jMax3 = Math.max(0L, j5 - j21);
            }
            dpk[] dpkVarArrB = gvfVar.b(jvfVar3, j2);
            if (iA != -1) {
                x2b x2bVar = gvfVar.s;
                z340Var = z340Var3;
                i = iA;
                boolean z15 = x2bVar.a(x2bVar.l(iA), SystemClock.elapsedRealtime());
                arrayList = arrayList3;
                j7 = j2;
                boolean z16 = z15;
                z340Var2 = z340Var;
                i2 = i;
                jvfVar = jvfVar3;
                gvfVar.s.m(j6, jMax5, jMax3, list5, dpkVarArrB);
                iQ = gvfVar.s.q();
                if (i2 != iQ) {
                    z = true;
                } else {
                    z = false;
                }
                uriB = ewfVarArr[iQ].b();
                ivfVar = gvfVar.h;
                if (ivfVar == null && ivfVar.c) {
                    str = ewfVarArr[iQ].d;
                } else {
                    str = null;
                }
                if (mn8Var.i(uriB)) {
                    uvfVarC = mn8Var.c(true, uriB);
                    uvfVarC.getClass();
                    gvfVar.r = uvfVarC.c;
                    if (uvfVarC.o) {
                        j8 = j;
                    } else {
                        j8 = (uvfVarC.h + uvfVarC.u) - mn8Var.w;
                    }
                    gvfVar.t = j8;
                    j9 = uvfVarC.h - mn8Var.w;
                    Pair pairE = gvfVar.e(jvfVar, z, uvfVarC, j9, j7);
                    jLongValue = ((Long) pairE.first).longValue();
                    iIntValue = ((Integer) pairE.second).intValue();
                    if (z || z16 || jvfVar == null || (jLongValue >= uvfVarC.k && ((fvfVarF = gvf.f(uvfVarC, jLongValue, iIntValue)) == null || j9 + ((svf) fvfVarF.d).f >= j3))) {
                        iIntValue2 = iIntValue;
                        uvfVar = uvfVarC;
                        i3 = iQ;
                    } else {
                        uriB = ewfVarArr[i2].b();
                        uvf uvfVarC2 = mn8Var.c(true, uriB);
                        uvfVarC2.getClass();
                        j9 = uvfVarC2.h - mn8Var.w;
                        Pair pairE2 = gvfVar.e(jvfVar, false, uvfVarC2, j9, j7);
                        jLongValue = ((Long) pairE2.first).longValue();
                        iIntValue2 = ((Integer) pairE2.second).intValue();
                        i3 = i2;
                        uvfVar = uvfVarC2;
                    }
                    str2 = uvfVar.a;
                    z2 = uvfVar.c;
                    j10 = uvfVar.k;
                    sfg sfgVar = uvfVar.r;
                    if (i3 != i2 && i2 != -1) {
                        uriB2 = ewfVarArr[i2].b();
                        ln8Var = (ln8) mn8Var.e.get(uriB2);
                        if (ln8Var != null) {
                            HashMap map2 = ln8Var.b;
                            ln1.F(map2.containsKey(uriB2));
                            kn8 kn8Var = (kn8) map2.get(uriB2);
                            kn8Var.getClass();
                            kn8Var.m = false;
                        }
                    }
                    if (jLongValue < j10) {
                        gvfVar.o = new BehindLiveWindowException();
                        wgwVar = wgwVar2;
                    } else {
                        fvfVarF2 = gvf.f(uvfVar, jLongValue, iIntValue2);
                        if (fvfVarF2 == null) {
                            wgwVar = wgwVar2;
                        } else if (uvfVar.o) {
                            wgwVar = wgwVar2;
                            if (!z14 || sfgVar.isEmpty()) {
                                wgwVar.c = true;
                            } else {
                                fvfVarF2 = new fvf((svf) si3.C(sfgVar), (j10 + ((long) sfgVar.size())) - 1, -1);
                            }
                        } else {
                            wgwVar = wgwVar2;
                            wgwVar.e = uriB;
                            r19.q = uriB;
                        }
                        z3 = fvfVarF2.b;
                        svfVar = (svf) fvfVarF2.d;
                        r19.q = null;
                        SystemClock.elapsedRealtime();
                        rvf rvfVar2 = svfVar.c;
                        j11 = svfVar.f;
                        uriA0 = (rvfVar2 != null || (str4 = rvfVar2.h) == null) ? null : t2j.a0(uvfVar.a, str4);
                        cvfVarG = r19.g(uriA0, i3, true);
                        wgwVar.d = cvfVarG;
                        if (cvfVarG == null) {
                            str3 = svfVar.h;
                            if (str3 == null) {
                                uriA1 = null;
                            } else {
                                uriA1 = t2j.a0(uvfVar.a, str3);
                            }
                            cvfVarG2 = r19.g(uriA1, i3, false);
                            wgwVar.d = cvfVarG2;
                            if (cvfVarG2 == null) {
                                if (svfVar instanceof pvf) {
                                    z4 = z2;
                                } else if (!((pvf) svfVar).m || (fvfVarF2.a == 0 && z2)) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (jvfVar == 0) {
                                    AtomicInteger atomicInteger = jvf.M;
                                } else {
                                    if (uriB.equals(jvfVar.m) || !jvfVar.H) {
                                        z5 = z4 || j9 + j11 < j7;
                                    }
                                    if (z5 || !z3) {
                                        in8 in8Var = r19.a;
                                        d98Var = r19.b;
                                        a aVar = r19.f[i3];
                                        List list6 = r19.j;
                                        int iS = r19.s.s();
                                        Object objJ = r19.s.j();
                                        boolean z17 = r19.m;
                                        qvy qvyVar = r19.d;
                                        if (uriA1 == null) {
                                            bArr = null;
                                        } else {
                                            bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                        }
                                        if (uriA0 == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                        }
                                        tiq tiqVar = r19.l;
                                        AtomicInteger atomicInteger2 = jvf.M;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriA2 = t2j.a0(str2, svfVar.b);
                                        fvf fvfVar = fvfVarF2;
                                        wgw wgwVar3 = wgwVar;
                                        long j22 = svfVar.j;
                                        long j23 = svfVar.k;
                                        if (z3 != 0) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        ln1.B(uriA2, "The uri must be set.");
                                        j98 j98Var3 = new j98(uriA2, 0L, 1, null, map, j22, j23, null, i4);
                                        if (bArr != null) {
                                            z6 = true;
                                        } else {
                                            z6 = false;
                                        }
                                        if (z6) {
                                            String str5 = svfVar.i;
                                            str5.getClass();
                                            bArrD = jvf.d(str5);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            rwVar = new rw(d98Var, bArr, bArrD);
                                        } else {
                                            rwVar = d98Var;
                                        }
                                        rvfVar = svfVar.c;
                                        if (rvfVar != null) {
                                            if (bArr2 != null) {
                                                z10 = true;
                                            } else {
                                                z10 = false;
                                            }
                                            if (z10) {
                                                String str6 = rvfVar.i;
                                                str6.getClass();
                                                bArrD2 = jvf.d(str6);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            Uri uriA3 = t2j.a0(str2, rvfVar.b);
                                            long j24 = rvfVar.j;
                                            boolean z18 = z10;
                                            long j25 = rvfVar.k;
                                            ln1.B(uriA3, "The uri must be set.");
                                            j98 j98Var4 = new j98(uriA3, 0L, 1, null, map, j24, j25, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                            } else {
                                                rwVar2 = d98Var;
                                            }
                                            d98Var2 = rwVar2;
                                            z7 = z18;
                                            j98Var = j98Var4;
                                        } else {
                                            j98Var = null;
                                            d98Var2 = null;
                                            z7 = false;
                                        }
                                        long j26 = j9 + j11;
                                        long j27 = j26 + svfVar.d;
                                        i5 = uvfVar.j + svfVar.e;
                                        if (jvfVar != 0) {
                                            j98Var2 = jvfVar.q;
                                            if (j98Var != j98Var2 || (j98Var != null && j98Var2 != null && j98Var.a.equals(j98Var2.a) && j98Var.f == j98Var2.f)) {
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (uriB.equals(jvfVar.m) || !jvfVar.H) {
                                                z9 = false;
                                            } else {
                                                z9 = true;
                                            }
                                            q9gVar = jvfVar.y;
                                            lopVar = jvfVar.z;
                                            if (z8 || !z9 || jvfVar.J || jvfVar.l != i5) {
                                                lp3Var2 = null;
                                            } else {
                                                lp3Var2 = jvfVar.C;
                                            }
                                            lp3Var = lp3Var2;
                                        } else {
                                            q9gVar = new q9g(null);
                                            lopVar = new lop(10);
                                            lp3Var = null;
                                        }
                                        q9g q9gVar2 = q9gVar;
                                        lop lopVar2 = lopVar;
                                        long j28 = fvfVar.c;
                                        int i9 = fvfVar.a;
                                        boolean z19 = !z3;
                                        boolean z20 = svfVar.l;
                                        sparseArray = (SparseArray) qvyVar.c;
                                        pvyVar = (pvy) sparseArray.get(i5);
                                        if (pvyVar == null) {
                                            pvyVar = new pvy(9223372036854775806L);
                                            sparseArray.put(i5, pvyVar);
                                        }
                                        jvf jvfVar4 = new jvf(in8Var, rwVar, j98Var3, aVar, z6, d98Var2, j98Var, z7, uriB, list6, iS, objJ, j26, j27, j28, i9, z19, i5, z20, z17, pvyVar, svfVar.g, lp3Var, q9gVar2, lopVar2, z5, z4, tiqVar, str);
                                        wgwVar = wgwVar3;
                                        wgwVar.d = jvfVar4;
                                    }
                                }
                                if (z5) {
                                    in8 in8Var2 = r19.a;
                                    d98Var = r19.b;
                                    a aVar2 = r19.f[i3];
                                    List list7 = r19.j;
                                    int iS2 = r19.s.s();
                                    Object objJ2 = r19.s.j();
                                    boolean z110 = r19.m;
                                    qvy qvyVar2 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar2 = r19.l;
                                    AtomicInteger atomicInteger3 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA4 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar2 = fvfVarF2;
                                    wgw wgwVar4 = wgwVar;
                                    long j29 = svfVar.j;
                                    long j210 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA4, "The uri must be set.");
                                    j98 j98Var5 = new j98(uriA4, 0L, 1, null, map, j29, j210, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str7 = svfVar.i;
                                        str7.getClass();
                                        bArrD = jvf.d(str7);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str8 = rvfVar.i;
                                            str8.getClass();
                                            bArrD2 = jvf.d(str8);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA5 = t2j.a0(str2, rvfVar.b);
                                        long j211 = rvfVar.j;
                                        boolean z111 = z10;
                                        long j212 = rvfVar.k;
                                        ln1.B(uriA5, "The uri must be set.");
                                        j98 j98Var6 = new j98(uriA5, 0L, 1, null, map, j211, j212, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z111;
                                        j98Var = j98Var6;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j213 = j9 + j11;
                                    long j214 = j213 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar3 = q9gVar;
                                    lop lopVar3 = lopVar;
                                    long j215 = fvfVar2.c;
                                    int i10 = fvfVar2.a;
                                    boolean z112 = !z3;
                                    boolean z21 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar2.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar5 = new jvf(in8Var2, rwVar, j98Var5, aVar2, z6, d98Var2, j98Var, z7, uriB, list7, iS2, objJ2, j213, j214, j215, i10, z112, i5, z21, z110, pvyVar, svfVar.g, lp3Var, q9gVar3, lopVar3, z5, z4, tiqVar2, str);
                                    wgwVar = wgwVar4;
                                    wgwVar.d = jvfVar5;
                                } else {
                                    in8 in8Var3 = r19.a;
                                    d98Var = r19.b;
                                    a aVar3 = r19.f[i3];
                                    List list8 = r19.j;
                                    int iS3 = r19.s.s();
                                    Object objJ3 = r19.s.j();
                                    boolean z113 = r19.m;
                                    qvy qvyVar3 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar3 = r19.l;
                                    AtomicInteger atomicInteger4 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA6 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar3 = fvfVarF2;
                                    wgw wgwVar5 = wgwVar;
                                    long j216 = svfVar.j;
                                    long j217 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA6, "The uri must be set.");
                                    j98 j98Var7 = new j98(uriA6, 0L, 1, null, map, j216, j217, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str9 = svfVar.i;
                                        str9.getClass();
                                        bArrD = jvf.d(str9);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str10 = rvfVar.i;
                                            str10.getClass();
                                            bArrD2 = jvf.d(str10);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA7 = t2j.a0(str2, rvfVar.b);
                                        long j218 = rvfVar.j;
                                        boolean z114 = z10;
                                        long j219 = rvfVar.k;
                                        ln1.B(uriA7, "The uri must be set.");
                                        j98 j98Var8 = new j98(uriA7, 0L, 1, null, map, j218, j219, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z114;
                                        j98Var = j98Var8;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j2110 = j9 + j11;
                                    long j2111 = j2110 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar4 = q9gVar;
                                    lop lopVar4 = lopVar;
                                    long j2112 = fvfVar3.c;
                                    int i11 = fvfVar3.a;
                                    boolean z115 = !z3;
                                    boolean z22 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar3.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar6 = new jvf(in8Var3, rwVar, j98Var7, aVar3, z6, d98Var2, j98Var, z7, uriB, list8, iS3, objJ3, j2110, j2111, j2112, i11, z115, i5, z22, z113, pvyVar, svfVar.g, lp3Var, q9gVar4, lopVar4, z5, z4, tiqVar3, str);
                                    wgwVar = wgwVar5;
                                    wgwVar.d = jvfVar6;
                                }
                            }
                        }
                    }
                } else {
                    wgwVar2.e = uriB;
                    gvfVar.q = uriB;
                    wgwVar = wgwVar2;
                }
                z11 = wgwVar.c;
                nl4Var = (nl4) wgwVar.d;
                uri = (Uri) wgwVar.e;
                if (nl4Var != null) {
                    j13 = this.V;
                    if (j13 != Long.MIN_VALUE || nl4Var.g < j13) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                } else {
                    z12 = false;
                }
                if (!z11) {
                    j12 = -9223372036854775807L;
                } else {
                    if (z12) {
                        if (nl4Var == null) {
                            if (uri != null || (ln8Var2 = (ln8) ((lvf) this.d.b).c.e.get(uri)) == null) {
                                return false;
                            }
                            ln8Var2.e(true, uri);
                            return false;
                        }
                        if (nl4Var instanceof jvf) {
                            jvfVar2 = (jvf) nl4Var;
                            if (!arrayList.isEmpty()) {
                                arrayList2 = arrayList;
                                break;
                            }
                            if (!B().f()) {
                                A(arrayList.size() - 1);
                            }
                            if (!jvfVar2.n || !jvfVar2.L) {
                                arrayList2 = arrayList;
                                break;
                            }
                            int size = arrayList.size() - 1;
                            while (true) {
                                if (size < 0) {
                                    arrayList2 = arrayList;
                                    break;
                                }
                                arrayList2 = arrayList;
                                long j30 = ((jvf) arrayList2.get(size)).g;
                                long j31 = jvfVar2.g;
                                if (j30 < j31) {
                                    break;
                                }
                                if (j30 == j31 && w(size)) {
                                    A(size);
                                    jvfVar2.L = false;
                                    break;
                                }
                                size--;
                                arrayList = arrayList2;
                            }
                            this.Z = jvfVar2;
                            this.G = jvfVar2.d;
                            this.R = j;
                            arrayList2.add(jvfVar2);
                            nfgVarS = sfg.s();
                            for (iwf iwfVar3 : this.w) {
                                nfgVarS.b(Integer.valueOf(iwfVar3.q + iwfVar3.p));
                            }
                            cqs cqsVarG = nfgVarS.g();
                            jvfVar2.D = this;
                            jvfVar2.I = cqsVarG;
                            for (iwf iwfVar4 : this.w) {
                                iwfVar4.getClass();
                                iwfVar4.F = jvfVar2.k;
                                if (jvfVar2.L) {
                                    iwfVar4.J = true;
                                }
                            }
                        }
                        this.v = nl4Var;
                        mq50Var.D(nl4Var, this, this.j.g(nl4Var.c));
                        return true;
                    }
                    j12 = j;
                }
                this.R = j12;
                this.U = true;
                return true;
            }
            z340Var = z340Var3;
            i = iA;
            arrayList = arrayList3;
            j7 = j2;
            boolean z116 = z15;
            z340Var2 = z340Var;
            i2 = i;
            jvfVar = jvfVar3;
            gvfVar.s.m(j6, jMax5, jMax3, list5, dpkVarArrB);
            iQ = gvfVar.s.q();
            if (i2 != iQ) {
                z = true;
            } else {
                z = false;
            }
            uriB = ewfVarArr[iQ].b();
            ivfVar = gvfVar.h;
            if (ivfVar == null) {
                str = null;
            } else {
                str = null;
            }
            if (mn8Var.i(uriB)) {
                wgwVar2.e = uriB;
                gvfVar.q = uriB;
                wgwVar = wgwVar2;
            } else {
                uvfVarC = mn8Var.c(true, uriB);
                uvfVarC.getClass();
                gvfVar.r = uvfVarC.c;
                if (uvfVarC.o) {
                    j8 = j;
                } else {
                    j8 = (uvfVarC.h + uvfVarC.u) - mn8Var.w;
                }
                gvfVar.t = j8;
                j9 = uvfVarC.h - mn8Var.w;
                Pair pairE3 = gvfVar.e(jvfVar, z, uvfVarC, j9, j7);
                jLongValue = ((Long) pairE3.first).longValue();
                iIntValue = ((Integer) pairE3.second).intValue();
                if (z) {
                    iIntValue2 = iIntValue;
                    uvfVar = uvfVarC;
                    i3 = iQ;
                } else {
                    uriB = ewfVarArr[i2].b();
                    uvf uvfVarC3 = mn8Var.c(true, uriB);
                    uvfVarC3.getClass();
                    j9 = uvfVarC3.h - mn8Var.w;
                    Pair pairE4 = gvfVar.e(jvfVar, false, uvfVarC3, j9, j7);
                    jLongValue = ((Long) pairE4.first).longValue();
                    iIntValue2 = ((Integer) pairE4.second).intValue();
                    i3 = i2;
                    uvfVar = uvfVarC3;
                }
                str2 = uvfVar.a;
                z2 = uvfVar.c;
                j10 = uvfVar.k;
                sfg sfgVar2 = uvfVar.r;
                if (i3 != i2) {
                    uriB2 = ewfVarArr[i2].b();
                    ln8Var = (ln8) mn8Var.e.get(uriB2);
                    if (ln8Var != null) {
                        HashMap map3 = ln8Var.b;
                        ln1.F(map3.containsKey(uriB2));
                        kn8 kn8Var2 = (kn8) map3.get(uriB2);
                        kn8Var2.getClass();
                        kn8Var2.m = false;
                    }
                }
                if (jLongValue < j10) {
                    gvfVar.o = new BehindLiveWindowException();
                    wgwVar = wgwVar2;
                } else {
                    fvfVarF2 = gvf.f(uvfVar, jLongValue, iIntValue2);
                    if (fvfVarF2 == null) {
                        wgwVar = wgwVar2;
                    } else if (uvfVar.o) {
                        wgwVar = wgwVar2;
                        wgwVar.e = uriB;
                        r19.q = uriB;
                    } else {
                        wgwVar = wgwVar2;
                        if (z14) {
                        }
                        wgwVar.c = true;
                    }
                    z3 = fvfVarF2.b;
                    svfVar = (svf) fvfVarF2.d;
                    r19.q = null;
                    SystemClock.elapsedRealtime();
                    rvf rvfVar3 = svfVar.c;
                    j11 = svfVar.f;
                    if (rvfVar3 != null) {
                    }
                    cvfVarG = r19.g(uriA0, i3, true);
                    wgwVar.d = cvfVarG;
                    if (cvfVarG == null) {
                        str3 = svfVar.h;
                        if (str3 == null) {
                            uriA1 = null;
                        } else {
                            uriA1 = t2j.a0(uvfVar.a, str3);
                        }
                        cvfVarG2 = r19.g(uriA1, i3, false);
                        wgwVar.d = cvfVarG2;
                        if (cvfVarG2 == null) {
                            if (svfVar instanceof pvf) {
                                z4 = z2;
                            } else if (((pvf) svfVar).m) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (jvfVar == 0) {
                                AtomicInteger atomicInteger5 = jvf.M;
                            } else {
                                if (uriB.equals(jvfVar.m)) {
                                    if (z4) {
                                    }
                                } else if (z4) {
                                }
                                if (z5) {
                                    in8 in8Var4 = r19.a;
                                    d98Var = r19.b;
                                    a aVar4 = r19.f[i3];
                                    List list9 = r19.j;
                                    int iS4 = r19.s.s();
                                    Object objJ4 = r19.s.j();
                                    boolean z117 = r19.m;
                                    qvy qvyVar4 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar4 = r19.l;
                                    AtomicInteger atomicInteger6 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA8 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar4 = fvfVarF2;
                                    wgw wgwVar6 = wgwVar;
                                    long j2113 = svfVar.j;
                                    long j2114 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA8, "The uri must be set.");
                                    j98 j98Var9 = new j98(uriA8, 0L, 1, null, map, j2113, j2114, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str11 = svfVar.i;
                                        str11.getClass();
                                        bArrD = jvf.d(str11);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str12 = rvfVar.i;
                                            str12.getClass();
                                            bArrD2 = jvf.d(str12);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA9 = t2j.a0(str2, rvfVar.b);
                                        long j2115 = rvfVar.j;
                                        boolean z118 = z10;
                                        long j2116 = rvfVar.k;
                                        ln1.B(uriA9, "The uri must be set.");
                                        j98 j98Var10 = new j98(uriA9, 0L, 1, null, map, j2115, j2116, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z118;
                                        j98Var = j98Var10;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j2117 = j9 + j11;
                                    long j2118 = j2117 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar5 = q9gVar;
                                    lop lopVar5 = lopVar;
                                    long j2119 = fvfVar4.c;
                                    int i12 = fvfVar4.a;
                                    boolean z119 = !z3;
                                    boolean z23 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar4.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar7 = new jvf(in8Var4, rwVar, j98Var9, aVar4, z6, d98Var2, j98Var, z7, uriB, list9, iS4, objJ4, j2117, j2118, j2119, i12, z119, i5, z23, z117, pvyVar, svfVar.g, lp3Var, q9gVar5, lopVar5, z5, z4, tiqVar4, str);
                                    wgwVar = wgwVar6;
                                    wgwVar.d = jvfVar7;
                                } else {
                                    in8 in8Var5 = r19.a;
                                    d98Var = r19.b;
                                    a aVar5 = r19.f[i3];
                                    List list10 = r19.j;
                                    int iS5 = r19.s.s();
                                    Object objJ5 = r19.s.j();
                                    boolean z1110 = r19.m;
                                    qvy qvyVar5 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar5 = r19.l;
                                    AtomicInteger atomicInteger7 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA10 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar5 = fvfVarF2;
                                    wgw wgwVar7 = wgwVar;
                                    long j21110 = svfVar.j;
                                    long j21111 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA10, "The uri must be set.");
                                    j98 j98Var11 = new j98(uriA10, 0L, 1, null, map, j21110, j21111, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str13 = svfVar.i;
                                        str13.getClass();
                                        bArrD = jvf.d(str13);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str14 = rvfVar.i;
                                            str14.getClass();
                                            bArrD2 = jvf.d(str14);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA11 = t2j.a0(str2, rvfVar.b);
                                        long j21112 = rvfVar.j;
                                        boolean z1111 = z10;
                                        long j21113 = rvfVar.k;
                                        ln1.B(uriA11, "The uri must be set.");
                                        j98 j98Var12 = new j98(uriA11, 0L, 1, null, map, j21112, j21113, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z1111;
                                        j98Var = j98Var12;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j21114 = j9 + j11;
                                    long j21115 = j21114 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar6 = q9gVar;
                                    lop lopVar6 = lopVar;
                                    long j21116 = fvfVar5.c;
                                    int i13 = fvfVar5.a;
                                    boolean z1112 = !z3;
                                    boolean z24 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar5.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar8 = new jvf(in8Var5, rwVar, j98Var11, aVar5, z6, d98Var2, j98Var, z7, uriB, list10, iS5, objJ5, j21114, j21115, j21116, i13, z1112, i5, z24, z1110, pvyVar, svfVar.g, lp3Var, q9gVar6, lopVar6, z5, z4, tiqVar5, str);
                                    wgwVar = wgwVar7;
                                    wgwVar.d = jvfVar8;
                                }
                            }
                            if (z5) {
                                in8 in8Var6 = r19.a;
                                d98Var = r19.b;
                                a aVar6 = r19.f[i3];
                                List list11 = r19.j;
                                int iS6 = r19.s.s();
                                Object objJ6 = r19.s.j();
                                boolean z1113 = r19.m;
                                qvy qvyVar6 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar6 = r19.l;
                                AtomicInteger atomicInteger8 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA12 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar6 = fvfVarF2;
                                wgw wgwVar8 = wgwVar;
                                long j21117 = svfVar.j;
                                long j21118 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA12, "The uri must be set.");
                                j98 j98Var13 = new j98(uriA12, 0L, 1, null, map, j21117, j21118, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str15 = svfVar.i;
                                    str15.getClass();
                                    bArrD = jvf.d(str15);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str16 = rvfVar.i;
                                        str16.getClass();
                                        bArrD2 = jvf.d(str16);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA13 = t2j.a0(str2, rvfVar.b);
                                    long j21119 = rvfVar.j;
                                    boolean z1114 = z10;
                                    long j211110 = rvfVar.k;
                                    ln1.B(uriA13, "The uri must be set.");
                                    j98 j98Var14 = new j98(uriA13, 0L, 1, null, map, j21119, j211110, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z1114;
                                    j98Var = j98Var14;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j211111 = j9 + j11;
                                long j211112 = j211111 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar7 = q9gVar;
                                lop lopVar7 = lopVar;
                                long j211113 = fvfVar6.c;
                                int i14 = fvfVar6.a;
                                boolean z1115 = !z3;
                                boolean z25 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar6.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar9 = new jvf(in8Var6, rwVar, j98Var13, aVar6, z6, d98Var2, j98Var, z7, uriB, list11, iS6, objJ6, j211111, j211112, j211113, i14, z1115, i5, z25, z1113, pvyVar, svfVar.g, lp3Var, q9gVar7, lopVar7, z5, z4, tiqVar6, str);
                                wgwVar = wgwVar8;
                                wgwVar.d = jvfVar9;
                            } else {
                                in8 in8Var7 = r19.a;
                                d98Var = r19.b;
                                a aVar7 = r19.f[i3];
                                List list12 = r19.j;
                                int iS7 = r19.s.s();
                                Object objJ7 = r19.s.j();
                                boolean z1116 = r19.m;
                                qvy qvyVar7 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar7 = r19.l;
                                AtomicInteger atomicInteger9 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA14 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar7 = fvfVarF2;
                                wgw wgwVar9 = wgwVar;
                                long j211114 = svfVar.j;
                                long j211115 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA14, "The uri must be set.");
                                j98 j98Var15 = new j98(uriA14, 0L, 1, null, map, j211114, j211115, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str17 = svfVar.i;
                                    str17.getClass();
                                    bArrD = jvf.d(str17);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str18 = rvfVar.i;
                                        str18.getClass();
                                        bArrD2 = jvf.d(str18);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA15 = t2j.a0(str2, rvfVar.b);
                                    long j211116 = rvfVar.j;
                                    boolean z1117 = z10;
                                    long j211117 = rvfVar.k;
                                    ln1.B(uriA15, "The uri must be set.");
                                    j98 j98Var16 = new j98(uriA15, 0L, 1, null, map, j211116, j211117, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z1117;
                                    j98Var = j98Var16;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j211118 = j9 + j11;
                                long j211119 = j211118 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar8 = q9gVar;
                                lop lopVar8 = lopVar;
                                long j2111110 = fvfVar7.c;
                                int i15 = fvfVar7.a;
                                boolean z1118 = !z3;
                                boolean z26 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar7.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar10 = new jvf(in8Var7, rwVar, j98Var15, aVar7, z6, d98Var2, j98Var, z7, uriB, list12, iS7, objJ7, j211118, j211119, j2111110, i15, z1118, i5, z26, z1116, pvyVar, svfVar.g, lp3Var, q9gVar8, lopVar8, z5, z4, tiqVar7, str);
                                wgwVar = wgwVar9;
                                wgwVar.d = jvfVar10;
                            }
                        }
                    }
                }
            }
            z11 = wgwVar.c;
            nl4Var = (nl4) wgwVar.d;
            uri = (Uri) wgwVar.e;
            if (nl4Var != null) {
                j13 = this.V;
                if (j13 != Long.MIN_VALUE) {
                    z12 = false;
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            if (!z11) {
                j12 = -9223372036854775807L;
            } else {
                if (z12) {
                    if (nl4Var == null) {
                        if (uri != null) {
                        }
                        return false;
                    }
                    if (nl4Var instanceof jvf) {
                        jvfVar2 = (jvf) nl4Var;
                        if (!arrayList.isEmpty()) {
                            arrayList2 = arrayList;
                            break;
                        }
                        if (!B().f()) {
                            A(arrayList.size() - 1);
                        }
                        if (!jvfVar2.n) {
                            arrayList2 = arrayList;
                            break;
                        }
                        arrayList2 = arrayList;
                        break;
                        this.Z = jvfVar2;
                        this.G = jvfVar2.d;
                        this.R = j;
                        arrayList2.add(jvfVar2);
                        nfgVarS = sfg.s();
                        while (i6 < r5) {
                            nfgVarS.b(Integer.valueOf(iwfVar3.q + iwfVar3.p));
                        }
                        cqs cqsVarG2 = nfgVarS.g();
                        jvfVar2.D = this;
                        jvfVar2.I = cqsVarG2;
                        while (i7 < r4) {
                            iwfVar4.getClass();
                            iwfVar4.F = jvfVar2.k;
                            if (jvfVar2.L) {
                                iwfVar4.J = true;
                            }
                        }
                    }
                    this.v = nl4Var;
                    mq50Var.D(nl4Var, this, this.j.g(nl4Var.c));
                    return true;
                }
                j12 = j;
            }
            this.R = j12;
            this.U = true;
            return true;
        }
        j5 = j20;
        j6 = j18;
        jMax3 = j5;
        dpk[] dpkVarArrB2 = gvfVar.b(jvfVar3, j2);
        if (iA != -1) {
            x2b x2bVar2 = gvfVar.s;
            z340Var = z340Var3;
            i = iA;
            if (x2bVar2.a(x2bVar2.l(iA), SystemClock.elapsedRealtime())) {
            }
            arrayList = arrayList3;
            j7 = j2;
            boolean z1119 = z15;
            z340Var2 = z340Var;
            i2 = i;
            jvfVar = jvfVar3;
            gvfVar.s.m(j6, jMax5, jMax3, list5, dpkVarArrB2);
            iQ = gvfVar.s.q();
            if (i2 != iQ) {
                z = true;
            } else {
                z = false;
            }
            uriB = ewfVarArr[iQ].b();
            ivfVar = gvfVar.h;
            if (ivfVar == null) {
                str = null;
            } else {
                str = null;
            }
            if (mn8Var.i(uriB)) {
                wgwVar2.e = uriB;
                gvfVar.q = uriB;
                wgwVar = wgwVar2;
            } else {
                uvfVarC = mn8Var.c(true, uriB);
                uvfVarC.getClass();
                gvfVar.r = uvfVarC.c;
                if (uvfVarC.o) {
                    j8 = j;
                } else {
                    j8 = (uvfVarC.h + uvfVarC.u) - mn8Var.w;
                }
                gvfVar.t = j8;
                j9 = uvfVarC.h - mn8Var.w;
                Pair pairE5 = gvfVar.e(jvfVar, z, uvfVarC, j9, j7);
                jLongValue = ((Long) pairE5.first).longValue();
                iIntValue = ((Integer) pairE5.second).intValue();
                if (z) {
                    iIntValue2 = iIntValue;
                    uvfVar = uvfVarC;
                    i3 = iQ;
                } else {
                    uriB = ewfVarArr[i2].b();
                    uvf uvfVarC4 = mn8Var.c(true, uriB);
                    uvfVarC4.getClass();
                    j9 = uvfVarC4.h - mn8Var.w;
                    Pair pairE6 = gvfVar.e(jvfVar, false, uvfVarC4, j9, j7);
                    jLongValue = ((Long) pairE6.first).longValue();
                    iIntValue2 = ((Integer) pairE6.second).intValue();
                    i3 = i2;
                    uvfVar = uvfVarC4;
                }
                str2 = uvfVar.a;
                z2 = uvfVar.c;
                j10 = uvfVar.k;
                sfg sfgVar3 = uvfVar.r;
                if (i3 != i2) {
                    uriB2 = ewfVarArr[i2].b();
                    ln8Var = (ln8) mn8Var.e.get(uriB2);
                    if (ln8Var != null) {
                        HashMap map4 = ln8Var.b;
                        ln1.F(map4.containsKey(uriB2));
                        kn8 kn8Var3 = (kn8) map4.get(uriB2);
                        kn8Var3.getClass();
                        kn8Var3.m = false;
                    }
                }
                if (jLongValue < j10) {
                    gvfVar.o = new BehindLiveWindowException();
                    wgwVar = wgwVar2;
                } else {
                    fvfVarF2 = gvf.f(uvfVar, jLongValue, iIntValue2);
                    if (fvfVarF2 == null) {
                        wgwVar = wgwVar2;
                    } else if (uvfVar.o) {
                        wgwVar = wgwVar2;
                        wgwVar.e = uriB;
                        r19.q = uriB;
                    } else {
                        wgwVar = wgwVar2;
                        if (z14) {
                        }
                        wgwVar.c = true;
                    }
                    z3 = fvfVarF2.b;
                    svfVar = (svf) fvfVarF2.d;
                    r19.q = null;
                    SystemClock.elapsedRealtime();
                    rvf rvfVar4 = svfVar.c;
                    j11 = svfVar.f;
                    if (rvfVar4 != null) {
                    }
                    cvfVarG = r19.g(uriA0, i3, true);
                    wgwVar.d = cvfVarG;
                    if (cvfVarG == null) {
                        str3 = svfVar.h;
                        if (str3 == null) {
                            uriA1 = null;
                        } else {
                            uriA1 = t2j.a0(uvfVar.a, str3);
                        }
                        cvfVarG2 = r19.g(uriA1, i3, false);
                        wgwVar.d = cvfVarG2;
                        if (cvfVarG2 == null) {
                            if (svfVar instanceof pvf) {
                                z4 = z2;
                            } else if (((pvf) svfVar).m) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                            if (jvfVar == 0) {
                                AtomicInteger atomicInteger10 = jvf.M;
                            } else {
                                if (uriB.equals(jvfVar.m)) {
                                    if (z4) {
                                    }
                                } else if (z4) {
                                }
                                if (z5) {
                                    in8 in8Var8 = r19.a;
                                    d98Var = r19.b;
                                    a aVar8 = r19.f[i3];
                                    List list13 = r19.j;
                                    int iS8 = r19.s.s();
                                    Object objJ8 = r19.s.j();
                                    boolean z11110 = r19.m;
                                    qvy qvyVar8 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar8 = r19.l;
                                    AtomicInteger atomicInteger11 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA16 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar8 = fvfVarF2;
                                    wgw wgwVar10 = wgwVar;
                                    long j2111111 = svfVar.j;
                                    long j2111112 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA16, "The uri must be set.");
                                    j98 j98Var17 = new j98(uriA16, 0L, 1, null, map, j2111111, j2111112, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str19 = svfVar.i;
                                        str19.getClass();
                                        bArrD = jvf.d(str19);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str110 = rvfVar.i;
                                            str110.getClass();
                                            bArrD2 = jvf.d(str110);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA17 = t2j.a0(str2, rvfVar.b);
                                        long j2111113 = rvfVar.j;
                                        boolean z11111 = z10;
                                        long j2111114 = rvfVar.k;
                                        ln1.B(uriA17, "The uri must be set.");
                                        j98 j98Var18 = new j98(uriA17, 0L, 1, null, map, j2111113, j2111114, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z11111;
                                        j98Var = j98Var18;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j2111115 = j9 + j11;
                                    long j2111116 = j2111115 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar9 = q9gVar;
                                    lop lopVar9 = lopVar;
                                    long j2111117 = fvfVar8.c;
                                    int i16 = fvfVar8.a;
                                    boolean z11112 = !z3;
                                    boolean z27 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar8.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar11 = new jvf(in8Var8, rwVar, j98Var17, aVar8, z6, d98Var2, j98Var, z7, uriB, list13, iS8, objJ8, j2111115, j2111116, j2111117, i16, z11112, i5, z27, z11110, pvyVar, svfVar.g, lp3Var, q9gVar9, lopVar9, z5, z4, tiqVar8, str);
                                    wgwVar = wgwVar10;
                                    wgwVar.d = jvfVar11;
                                } else {
                                    in8 in8Var9 = r19.a;
                                    d98Var = r19.b;
                                    a aVar9 = r19.f[i3];
                                    List list14 = r19.j;
                                    int iS9 = r19.s.s();
                                    Object objJ9 = r19.s.j();
                                    boolean z11113 = r19.m;
                                    qvy qvyVar9 = r19.d;
                                    if (uriA1 == null) {
                                        bArr = null;
                                    } else {
                                        bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                    }
                                    if (uriA0 == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                    }
                                    tiq tiqVar9 = r19.l;
                                    AtomicInteger atomicInteger12 = jvf.M;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriA18 = t2j.a0(str2, svfVar.b);
                                    fvf fvfVar9 = fvfVarF2;
                                    wgw wgwVar11 = wgwVar;
                                    long j2111118 = svfVar.j;
                                    long j2111119 = svfVar.k;
                                    if (z3 != 0) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    ln1.B(uriA18, "The uri must be set.");
                                    j98 j98Var19 = new j98(uriA18, 0L, 1, null, map, j2111118, j2111119, null, i4);
                                    if (bArr != null) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (z6) {
                                        String str111 = svfVar.i;
                                        str111.getClass();
                                        bArrD = jvf.d(str111);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        rwVar = new rw(d98Var, bArr, bArrD);
                                    } else {
                                        rwVar = d98Var;
                                    }
                                    rvfVar = svfVar.c;
                                    if (rvfVar != null) {
                                        if (bArr2 != null) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            String str112 = rvfVar.i;
                                            str112.getClass();
                                            bArrD2 = jvf.d(str112);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriA19 = t2j.a0(str2, rvfVar.b);
                                        long j21111110 = rvfVar.j;
                                        boolean z11114 = z10;
                                        long j21111111 = rvfVar.k;
                                        ln1.B(uriA19, "The uri must be set.");
                                        j98 j98Var110 = new j98(uriA19, 0L, 1, null, map, j21111110, j21111111, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                        } else {
                                            rwVar2 = d98Var;
                                        }
                                        d98Var2 = rwVar2;
                                        z7 = z11114;
                                        j98Var = j98Var110;
                                    } else {
                                        j98Var = null;
                                        d98Var2 = null;
                                        z7 = false;
                                    }
                                    long j21111112 = j9 + j11;
                                    long j21111113 = j21111112 + svfVar.d;
                                    i5 = uvfVar.j + svfVar.e;
                                    if (jvfVar != 0) {
                                        j98Var2 = jvfVar.q;
                                        if (j98Var != j98Var2) {
                                            z8 = true;
                                        } else {
                                            z8 = true;
                                        }
                                        if (uriB.equals(jvfVar.m)) {
                                            z9 = false;
                                        } else {
                                            z9 = false;
                                        }
                                        q9gVar = jvfVar.y;
                                        lopVar = jvfVar.z;
                                        if (z8) {
                                            lp3Var2 = null;
                                        } else {
                                            lp3Var2 = null;
                                        }
                                        lp3Var = lp3Var2;
                                    } else {
                                        q9gVar = new q9g(null);
                                        lopVar = new lop(10);
                                        lp3Var = null;
                                    }
                                    q9g q9gVar10 = q9gVar;
                                    lop lopVar10 = lopVar;
                                    long j21111114 = fvfVar9.c;
                                    int i17 = fvfVar9.a;
                                    boolean z11115 = !z3;
                                    boolean z28 = svfVar.l;
                                    sparseArray = (SparseArray) qvyVar9.c;
                                    pvyVar = (pvy) sparseArray.get(i5);
                                    if (pvyVar == null) {
                                        pvyVar = new pvy(9223372036854775806L);
                                        sparseArray.put(i5, pvyVar);
                                    }
                                    jvf jvfVar12 = new jvf(in8Var9, rwVar, j98Var19, aVar9, z6, d98Var2, j98Var, z7, uriB, list14, iS9, objJ9, j21111112, j21111113, j21111114, i17, z11115, i5, z28, z11113, pvyVar, svfVar.g, lp3Var, q9gVar10, lopVar10, z5, z4, tiqVar9, str);
                                    wgwVar = wgwVar11;
                                    wgwVar.d = jvfVar12;
                                }
                            }
                            if (z5) {
                                in8 in8Var10 = r19.a;
                                d98Var = r19.b;
                                a aVar10 = r19.f[i3];
                                List list15 = r19.j;
                                int iS10 = r19.s.s();
                                Object objJ10 = r19.s.j();
                                boolean z11116 = r19.m;
                                qvy qvyVar10 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar10 = r19.l;
                                AtomicInteger atomicInteger13 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA110 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar10 = fvfVarF2;
                                wgw wgwVar12 = wgwVar;
                                long j21111115 = svfVar.j;
                                long j21111116 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA110, "The uri must be set.");
                                j98 j98Var111 = new j98(uriA110, 0L, 1, null, map, j21111115, j21111116, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str113 = svfVar.i;
                                    str113.getClass();
                                    bArrD = jvf.d(str113);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str114 = rvfVar.i;
                                        str114.getClass();
                                        bArrD2 = jvf.d(str114);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA111 = t2j.a0(str2, rvfVar.b);
                                    long j21111117 = rvfVar.j;
                                    boolean z11117 = z10;
                                    long j21111118 = rvfVar.k;
                                    ln1.B(uriA111, "The uri must be set.");
                                    j98 j98Var112 = new j98(uriA111, 0L, 1, null, map, j21111117, j21111118, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z11117;
                                    j98Var = j98Var112;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j21111119 = j9 + j11;
                                long j211111110 = j21111119 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar11 = q9gVar;
                                lop lopVar11 = lopVar;
                                long j211111111 = fvfVar10.c;
                                int i18 = fvfVar10.a;
                                boolean z11118 = !z3;
                                boolean z29 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar10.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar13 = new jvf(in8Var10, rwVar, j98Var111, aVar10, z6, d98Var2, j98Var, z7, uriB, list15, iS10, objJ10, j21111119, j211111110, j211111111, i18, z11118, i5, z29, z11116, pvyVar, svfVar.g, lp3Var, q9gVar11, lopVar11, z5, z4, tiqVar10, str);
                                wgwVar = wgwVar12;
                                wgwVar.d = jvfVar13;
                            } else {
                                in8 in8Var11 = r19.a;
                                d98Var = r19.b;
                                a aVar11 = r19.f[i3];
                                List list16 = r19.j;
                                int iS11 = r19.s.s();
                                Object objJ11 = r19.s.j();
                                boolean z11119 = r19.m;
                                qvy qvyVar11 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar11 = r19.l;
                                AtomicInteger atomicInteger14 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA112 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar11 = fvfVarF2;
                                wgw wgwVar13 = wgwVar;
                                long j211111112 = svfVar.j;
                                long j211111113 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA112, "The uri must be set.");
                                j98 j98Var113 = new j98(uriA112, 0L, 1, null, map, j211111112, j211111113, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str115 = svfVar.i;
                                    str115.getClass();
                                    bArrD = jvf.d(str115);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str116 = rvfVar.i;
                                        str116.getClass();
                                        bArrD2 = jvf.d(str116);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA113 = t2j.a0(str2, rvfVar.b);
                                    long j211111114 = rvfVar.j;
                                    boolean z111110 = z10;
                                    long j211111115 = rvfVar.k;
                                    ln1.B(uriA113, "The uri must be set.");
                                    j98 j98Var114 = new j98(uriA113, 0L, 1, null, map, j211111114, j211111115, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z111110;
                                    j98Var = j98Var114;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j211111116 = j9 + j11;
                                long j211111117 = j211111116 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar12 = q9gVar;
                                lop lopVar12 = lopVar;
                                long j211111118 = fvfVar11.c;
                                int i19 = fvfVar11.a;
                                boolean z111111 = !z3;
                                boolean z210 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar11.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar14 = new jvf(in8Var11, rwVar, j98Var113, aVar11, z6, d98Var2, j98Var, z7, uriB, list16, iS11, objJ11, j211111116, j211111117, j211111118, i19, z111111, i5, z210, z11119, pvyVar, svfVar.g, lp3Var, q9gVar12, lopVar12, z5, z4, tiqVar11, str);
                                wgwVar = wgwVar13;
                                wgwVar.d = jvfVar14;
                            }
                        }
                    }
                }
            }
            z11 = wgwVar.c;
            nl4Var = (nl4) wgwVar.d;
            uri = (Uri) wgwVar.e;
            if (nl4Var != null) {
                j13 = this.V;
                if (j13 != Long.MIN_VALUE) {
                    z12 = false;
                } else {
                    z12 = false;
                }
            } else {
                z12 = false;
            }
            if (!z11) {
                j12 = -9223372036854775807L;
            } else {
                if (z12) {
                    if (nl4Var == null) {
                        if (uri != null) {
                        }
                        return false;
                    }
                    if (nl4Var instanceof jvf) {
                        jvfVar2 = (jvf) nl4Var;
                        if (!arrayList.isEmpty()) {
                            arrayList2 = arrayList;
                            break;
                        }
                        if (!B().f()) {
                            A(arrayList.size() - 1);
                        }
                        if (!jvfVar2.n) {
                            arrayList2 = arrayList;
                            break;
                        }
                        arrayList2 = arrayList;
                        break;
                        this.Z = jvfVar2;
                        this.G = jvfVar2.d;
                        this.R = j;
                        arrayList2.add(jvfVar2);
                        nfgVarS = sfg.s();
                        while (i6 < r5) {
                            nfgVarS.b(Integer.valueOf(iwfVar3.q + iwfVar3.p));
                        }
                        cqs cqsVarG3 = nfgVarS.g();
                        jvfVar2.D = this;
                        jvfVar2.I = cqsVarG3;
                        while (i7 < r4) {
                            iwfVar4.getClass();
                            iwfVar4.F = jvfVar2.k;
                            if (jvfVar2.L) {
                                iwfVar4.J = true;
                            }
                        }
                    }
                    this.v = nl4Var;
                    mq50Var.D(nl4Var, this, this.j.g(nl4Var.c));
                    return true;
                }
                j12 = j;
            }
            this.R = j12;
            this.U = true;
            return true;
        }
        z340Var = z340Var3;
        i = iA;
        arrayList = arrayList3;
        j7 = j2;
        boolean z11120 = z15;
        z340Var2 = z340Var;
        i2 = i;
        jvfVar = jvfVar3;
        gvfVar.s.m(j6, jMax5, jMax3, list5, dpkVarArrB2);
        iQ = gvfVar.s.q();
        if (i2 != iQ) {
            z = true;
        } else {
            z = false;
        }
        uriB = ewfVarArr[iQ].b();
        ivfVar = gvfVar.h;
        if (ivfVar == null) {
            str = null;
        } else {
            str = null;
        }
        if (mn8Var.i(uriB)) {
            wgwVar2.e = uriB;
            gvfVar.q = uriB;
            wgwVar = wgwVar2;
        } else {
            uvfVarC = mn8Var.c(true, uriB);
            uvfVarC.getClass();
            gvfVar.r = uvfVarC.c;
            if (uvfVarC.o) {
                j8 = j;
            } else {
                j8 = (uvfVarC.h + uvfVarC.u) - mn8Var.w;
            }
            gvfVar.t = j8;
            j9 = uvfVarC.h - mn8Var.w;
            Pair pairE7 = gvfVar.e(jvfVar, z, uvfVarC, j9, j7);
            jLongValue = ((Long) pairE7.first).longValue();
            iIntValue = ((Integer) pairE7.second).intValue();
            if (z) {
                iIntValue2 = iIntValue;
                uvfVar = uvfVarC;
                i3 = iQ;
            } else {
                uriB = ewfVarArr[i2].b();
                uvf uvfVarC5 = mn8Var.c(true, uriB);
                uvfVarC5.getClass();
                j9 = uvfVarC5.h - mn8Var.w;
                Pair pairE8 = gvfVar.e(jvfVar, false, uvfVarC5, j9, j7);
                jLongValue = ((Long) pairE8.first).longValue();
                iIntValue2 = ((Integer) pairE8.second).intValue();
                i3 = i2;
                uvfVar = uvfVarC5;
            }
            str2 = uvfVar.a;
            z2 = uvfVar.c;
            j10 = uvfVar.k;
            sfg sfgVar4 = uvfVar.r;
            if (i3 != i2) {
                uriB2 = ewfVarArr[i2].b();
                ln8Var = (ln8) mn8Var.e.get(uriB2);
                if (ln8Var != null) {
                    HashMap map5 = ln8Var.b;
                    ln1.F(map5.containsKey(uriB2));
                    kn8 kn8Var4 = (kn8) map5.get(uriB2);
                    kn8Var4.getClass();
                    kn8Var4.m = false;
                }
            }
            if (jLongValue < j10) {
                gvfVar.o = new BehindLiveWindowException();
                wgwVar = wgwVar2;
            } else {
                fvfVarF2 = gvf.f(uvfVar, jLongValue, iIntValue2);
                if (fvfVarF2 == null) {
                    wgwVar = wgwVar2;
                } else if (uvfVar.o) {
                    wgwVar = wgwVar2;
                    wgwVar.e = uriB;
                    r19.q = uriB;
                } else {
                    wgwVar = wgwVar2;
                    if (z14) {
                    }
                    wgwVar.c = true;
                }
                z3 = fvfVarF2.b;
                svfVar = (svf) fvfVarF2.d;
                r19.q = null;
                SystemClock.elapsedRealtime();
                rvf rvfVar5 = svfVar.c;
                j11 = svfVar.f;
                if (rvfVar5 != null) {
                }
                cvfVarG = r19.g(uriA0, i3, true);
                wgwVar.d = cvfVarG;
                if (cvfVarG == null) {
                    str3 = svfVar.h;
                    if (str3 == null) {
                        uriA1 = null;
                    } else {
                        uriA1 = t2j.a0(uvfVar.a, str3);
                    }
                    cvfVarG2 = r19.g(uriA1, i3, false);
                    wgwVar.d = cvfVarG2;
                    if (cvfVarG2 == null) {
                        if (svfVar instanceof pvf) {
                            z4 = z2;
                        } else if (((pvf) svfVar).m) {
                            z4 = true;
                        } else {
                            z4 = true;
                        }
                        if (jvfVar == 0) {
                            AtomicInteger atomicInteger15 = jvf.M;
                        } else {
                            if (uriB.equals(jvfVar.m)) {
                                if (z4) {
                                }
                            } else if (z4) {
                            }
                            if (z5) {
                                in8 in8Var12 = r19.a;
                                d98Var = r19.b;
                                a aVar12 = r19.f[i3];
                                List list17 = r19.j;
                                int iS12 = r19.s.s();
                                Object objJ12 = r19.s.j();
                                boolean z111112 = r19.m;
                                qvy qvyVar12 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar12 = r19.l;
                                AtomicInteger atomicInteger16 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA114 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar12 = fvfVarF2;
                                wgw wgwVar14 = wgwVar;
                                long j211111119 = svfVar.j;
                                long j2111111110 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA114, "The uri must be set.");
                                j98 j98Var115 = new j98(uriA114, 0L, 1, null, map, j211111119, j2111111110, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str117 = svfVar.i;
                                    str117.getClass();
                                    bArrD = jvf.d(str117);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str118 = rvfVar.i;
                                        str118.getClass();
                                        bArrD2 = jvf.d(str118);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA115 = t2j.a0(str2, rvfVar.b);
                                    long j2111111111 = rvfVar.j;
                                    boolean z111113 = z10;
                                    long j2111111112 = rvfVar.k;
                                    ln1.B(uriA115, "The uri must be set.");
                                    j98 j98Var116 = new j98(uriA115, 0L, 1, null, map, j2111111111, j2111111112, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z111113;
                                    j98Var = j98Var116;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j2111111113 = j9 + j11;
                                long j2111111114 = j2111111113 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar13 = q9gVar;
                                lop lopVar13 = lopVar;
                                long j2111111115 = fvfVar12.c;
                                int i110 = fvfVar12.a;
                                boolean z111114 = !z3;
                                boolean z211 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar12.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar15 = new jvf(in8Var12, rwVar, j98Var115, aVar12, z6, d98Var2, j98Var, z7, uriB, list17, iS12, objJ12, j2111111113, j2111111114, j2111111115, i110, z111114, i5, z211, z111112, pvyVar, svfVar.g, lp3Var, q9gVar13, lopVar13, z5, z4, tiqVar12, str);
                                wgwVar = wgwVar14;
                                wgwVar.d = jvfVar15;
                            } else {
                                in8 in8Var13 = r19.a;
                                d98Var = r19.b;
                                a aVar13 = r19.f[i3];
                                List list18 = r19.j;
                                int iS13 = r19.s.s();
                                Object objJ13 = r19.s.j();
                                boolean z111115 = r19.m;
                                qvy qvyVar13 = r19.d;
                                if (uriA1 == null) {
                                    bArr = null;
                                } else {
                                    bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                                }
                                if (uriA0 == null) {
                                    bArr2 = null;
                                } else {
                                    bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                                }
                                tiq tiqVar13 = r19.l;
                                AtomicInteger atomicInteger17 = jvf.M;
                                map = Collections.EMPTY_MAP;
                                Uri uriA116 = t2j.a0(str2, svfVar.b);
                                fvf fvfVar13 = fvfVarF2;
                                wgw wgwVar15 = wgwVar;
                                long j2111111116 = svfVar.j;
                                long j2111111117 = svfVar.k;
                                if (z3 != 0) {
                                    i4 = 8;
                                } else {
                                    i4 = 0;
                                }
                                ln1.B(uriA116, "The uri must be set.");
                                j98 j98Var117 = new j98(uriA116, 0L, 1, null, map, j2111111116, j2111111117, null, i4);
                                if (bArr != null) {
                                    z6 = true;
                                } else {
                                    z6 = false;
                                }
                                if (z6) {
                                    String str119 = svfVar.i;
                                    str119.getClass();
                                    bArrD = jvf.d(str119);
                                } else {
                                    bArrD = null;
                                }
                                if (bArr != null) {
                                    bArrD.getClass();
                                    rwVar = new rw(d98Var, bArr, bArrD);
                                } else {
                                    rwVar = d98Var;
                                }
                                rvfVar = svfVar.c;
                                if (rvfVar != null) {
                                    if (bArr2 != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (z10) {
                                        String str1110 = rvfVar.i;
                                        str1110.getClass();
                                        bArrD2 = jvf.d(str1110);
                                    } else {
                                        bArrD2 = null;
                                    }
                                    Uri uriA117 = t2j.a0(str2, rvfVar.b);
                                    long j2111111118 = rvfVar.j;
                                    boolean z111116 = z10;
                                    long j2111111119 = rvfVar.k;
                                    ln1.B(uriA117, "The uri must be set.");
                                    j98 j98Var118 = new j98(uriA117, 0L, 1, null, map, j2111111118, j2111111119, null, 0);
                                    if (bArr2 != null) {
                                        bArrD2.getClass();
                                        rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                    } else {
                                        rwVar2 = d98Var;
                                    }
                                    d98Var2 = rwVar2;
                                    z7 = z111116;
                                    j98Var = j98Var118;
                                } else {
                                    j98Var = null;
                                    d98Var2 = null;
                                    z7 = false;
                                }
                                long j21111111110 = j9 + j11;
                                long j21111111111 = j21111111110 + svfVar.d;
                                i5 = uvfVar.j + svfVar.e;
                                if (jvfVar != 0) {
                                    j98Var2 = jvfVar.q;
                                    if (j98Var != j98Var2) {
                                        z8 = true;
                                    } else {
                                        z8 = true;
                                    }
                                    if (uriB.equals(jvfVar.m)) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    q9gVar = jvfVar.y;
                                    lopVar = jvfVar.z;
                                    if (z8) {
                                        lp3Var2 = null;
                                    } else {
                                        lp3Var2 = null;
                                    }
                                    lp3Var = lp3Var2;
                                } else {
                                    q9gVar = new q9g(null);
                                    lopVar = new lop(10);
                                    lp3Var = null;
                                }
                                q9g q9gVar14 = q9gVar;
                                lop lopVar14 = lopVar;
                                long j21111111112 = fvfVar13.c;
                                int i111 = fvfVar13.a;
                                boolean z111117 = !z3;
                                boolean z212 = svfVar.l;
                                sparseArray = (SparseArray) qvyVar13.c;
                                pvyVar = (pvy) sparseArray.get(i5);
                                if (pvyVar == null) {
                                    pvyVar = new pvy(9223372036854775806L);
                                    sparseArray.put(i5, pvyVar);
                                }
                                jvf jvfVar16 = new jvf(in8Var13, rwVar, j98Var117, aVar13, z6, d98Var2, j98Var, z7, uriB, list18, iS13, objJ13, j21111111110, j21111111111, j21111111112, i111, z111117, i5, z212, z111115, pvyVar, svfVar.g, lp3Var, q9gVar14, lopVar14, z5, z4, tiqVar13, str);
                                wgwVar = wgwVar15;
                                wgwVar.d = jvfVar16;
                            }
                        }
                        if (z5) {
                            in8 in8Var14 = r19.a;
                            d98Var = r19.b;
                            a aVar14 = r19.f[i3];
                            List list19 = r19.j;
                            int iS14 = r19.s.s();
                            Object objJ14 = r19.s.j();
                            boolean z111118 = r19.m;
                            qvy qvyVar14 = r19.d;
                            if (uriA1 == null) {
                                bArr = null;
                            } else {
                                bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                            }
                            if (uriA0 == null) {
                                bArr2 = null;
                            } else {
                                bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                            }
                            tiq tiqVar14 = r19.l;
                            AtomicInteger atomicInteger18 = jvf.M;
                            map = Collections.EMPTY_MAP;
                            Uri uriA118 = t2j.a0(str2, svfVar.b);
                            fvf fvfVar14 = fvfVarF2;
                            wgw wgwVar16 = wgwVar;
                            long j21111111113 = svfVar.j;
                            long j21111111114 = svfVar.k;
                            if (z3 != 0) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            ln1.B(uriA118, "The uri must be set.");
                            j98 j98Var119 = new j98(uriA118, 0L, 1, null, map, j21111111113, j21111111114, null, i4);
                            if (bArr != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                String str1111 = svfVar.i;
                                str1111.getClass();
                                bArrD = jvf.d(str1111);
                            } else {
                                bArrD = null;
                            }
                            if (bArr != null) {
                                bArrD.getClass();
                                rwVar = new rw(d98Var, bArr, bArrD);
                            } else {
                                rwVar = d98Var;
                            }
                            rvfVar = svfVar.c;
                            if (rvfVar != null) {
                                if (bArr2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    String str1112 = rvfVar.i;
                                    str1112.getClass();
                                    bArrD2 = jvf.d(str1112);
                                } else {
                                    bArrD2 = null;
                                }
                                Uri uriA119 = t2j.a0(str2, rvfVar.b);
                                long j21111111115 = rvfVar.j;
                                boolean z111119 = z10;
                                long j21111111116 = rvfVar.k;
                                ln1.B(uriA119, "The uri must be set.");
                                j98 j98Var1110 = new j98(uriA119, 0L, 1, null, map, j21111111115, j21111111116, null, 0);
                                if (bArr2 != null) {
                                    bArrD2.getClass();
                                    rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                } else {
                                    rwVar2 = d98Var;
                                }
                                d98Var2 = rwVar2;
                                z7 = z111119;
                                j98Var = j98Var1110;
                            } else {
                                j98Var = null;
                                d98Var2 = null;
                                z7 = false;
                            }
                            long j21111111117 = j9 + j11;
                            long j21111111118 = j21111111117 + svfVar.d;
                            i5 = uvfVar.j + svfVar.e;
                            if (jvfVar != 0) {
                                j98Var2 = jvfVar.q;
                                if (j98Var != j98Var2) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                if (uriB.equals(jvfVar.m)) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                q9gVar = jvfVar.y;
                                lopVar = jvfVar.z;
                                if (z8) {
                                    lp3Var2 = null;
                                } else {
                                    lp3Var2 = null;
                                }
                                lp3Var = lp3Var2;
                            } else {
                                q9gVar = new q9g(null);
                                lopVar = new lop(10);
                                lp3Var = null;
                            }
                            q9g q9gVar15 = q9gVar;
                            lop lopVar15 = lopVar;
                            long j21111111119 = fvfVar14.c;
                            int i112 = fvfVar14.a;
                            boolean z1111110 = !z3;
                            boolean z213 = svfVar.l;
                            sparseArray = (SparseArray) qvyVar14.c;
                            pvyVar = (pvy) sparseArray.get(i5);
                            if (pvyVar == null) {
                                pvyVar = new pvy(9223372036854775806L);
                                sparseArray.put(i5, pvyVar);
                            }
                            jvf jvfVar17 = new jvf(in8Var14, rwVar, j98Var119, aVar14, z6, d98Var2, j98Var, z7, uriB, list19, iS14, objJ14, j21111111117, j21111111118, j21111111119, i112, z1111110, i5, z213, z111118, pvyVar, svfVar.g, lp3Var, q9gVar15, lopVar15, z5, z4, tiqVar14, str);
                            wgwVar = wgwVar16;
                            wgwVar.d = jvfVar17;
                        } else {
                            in8 in8Var15 = r19.a;
                            d98Var = r19.b;
                            a aVar15 = r19.f[i3];
                            List list110 = r19.j;
                            int iS15 = r19.s.s();
                            Object objJ15 = r19.s.j();
                            boolean z1111111 = r19.m;
                            qvy qvyVar15 = r19.d;
                            if (uriA1 == null) {
                                bArr = null;
                            } else {
                                bArr = (byte[]) ((c3e) z340Var2.c).get(uriA1);
                            }
                            if (uriA0 == null) {
                                bArr2 = null;
                            } else {
                                bArr2 = (byte[]) ((c3e) z340Var2.c).get(uriA0);
                            }
                            tiq tiqVar15 = r19.l;
                            AtomicInteger atomicInteger19 = jvf.M;
                            map = Collections.EMPTY_MAP;
                            Uri uriA1110 = t2j.a0(str2, svfVar.b);
                            fvf fvfVar15 = fvfVarF2;
                            wgw wgwVar17 = wgwVar;
                            long j211111111110 = svfVar.j;
                            long j211111111111 = svfVar.k;
                            if (z3 != 0) {
                                i4 = 8;
                            } else {
                                i4 = 0;
                            }
                            ln1.B(uriA1110, "The uri must be set.");
                            j98 j98Var1111 = new j98(uriA1110, 0L, 1, null, map, j211111111110, j211111111111, null, i4);
                            if (bArr != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                String str1113 = svfVar.i;
                                str1113.getClass();
                                bArrD = jvf.d(str1113);
                            } else {
                                bArrD = null;
                            }
                            if (bArr != null) {
                                bArrD.getClass();
                                rwVar = new rw(d98Var, bArr, bArrD);
                            } else {
                                rwVar = d98Var;
                            }
                            rvfVar = svfVar.c;
                            if (rvfVar != null) {
                                if (bArr2 != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    String str1114 = rvfVar.i;
                                    str1114.getClass();
                                    bArrD2 = jvf.d(str1114);
                                } else {
                                    bArrD2 = null;
                                }
                                Uri uriA1111 = t2j.a0(str2, rvfVar.b);
                                long j211111111112 = rvfVar.j;
                                boolean z1111112 = z10;
                                long j211111111113 = rvfVar.k;
                                ln1.B(uriA1111, "The uri must be set.");
                                j98 j98Var1112 = new j98(uriA1111, 0L, 1, null, map, j211111111112, j211111111113, null, 0);
                                if (bArr2 != null) {
                                    bArrD2.getClass();
                                    rwVar2 = new rw(d98Var, bArr2, bArrD2);
                                } else {
                                    rwVar2 = d98Var;
                                }
                                d98Var2 = rwVar2;
                                z7 = z1111112;
                                j98Var = j98Var1112;
                            } else {
                                j98Var = null;
                                d98Var2 = null;
                                z7 = false;
                            }
                            long j211111111114 = j9 + j11;
                            long j211111111115 = j211111111114 + svfVar.d;
                            i5 = uvfVar.j + svfVar.e;
                            if (jvfVar != 0) {
                                j98Var2 = jvfVar.q;
                                if (j98Var != j98Var2) {
                                    z8 = true;
                                } else {
                                    z8 = true;
                                }
                                if (uriB.equals(jvfVar.m)) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                q9gVar = jvfVar.y;
                                lopVar = jvfVar.z;
                                if (z8) {
                                    lp3Var2 = null;
                                } else {
                                    lp3Var2 = null;
                                }
                                lp3Var = lp3Var2;
                            } else {
                                q9gVar = new q9g(null);
                                lopVar = new lop(10);
                                lp3Var = null;
                            }
                            q9g q9gVar16 = q9gVar;
                            lop lopVar16 = lopVar;
                            long j211111111116 = fvfVar15.c;
                            int i113 = fvfVar15.a;
                            boolean z1111113 = !z3;
                            boolean z214 = svfVar.l;
                            sparseArray = (SparseArray) qvyVar15.c;
                            pvyVar = (pvy) sparseArray.get(i5);
                            if (pvyVar == null) {
                                pvyVar = new pvy(9223372036854775806L);
                                sparseArray.put(i5, pvyVar);
                            }
                            jvf jvfVar18 = new jvf(in8Var15, rwVar, j98Var1111, aVar15, z6, d98Var2, j98Var, z7, uriB, list110, iS15, objJ15, j211111111114, j211111111115, j211111111116, i113, z1111113, i5, z214, z1111111, pvyVar, svfVar.g, lp3Var, q9gVar16, lopVar16, z5, z4, tiqVar15, str);
                            wgwVar = wgwVar17;
                            wgwVar.d = jvfVar18;
                        }
                    }
                }
            }
        }
        z11 = wgwVar.c;
        nl4Var = (nl4) wgwVar.d;
        uri = (Uri) wgwVar.e;
        if (nl4Var != null) {
            j13 = this.V;
            if (j13 != Long.MIN_VALUE) {
                z12 = false;
            } else {
                z12 = false;
            }
        } else {
            z12 = false;
        }
        if (!z11) {
            j12 = -9223372036854775807L;
        } else {
            if (z12) {
                if (nl4Var == null) {
                    if (uri != null) {
                    }
                    return false;
                }
                if (nl4Var instanceof jvf) {
                    jvfVar2 = (jvf) nl4Var;
                    if (!arrayList.isEmpty()) {
                        arrayList2 = arrayList;
                        break;
                    }
                    if (!B().f()) {
                        A(arrayList.size() - 1);
                    }
                    if (!jvfVar2.n) {
                        arrayList2 = arrayList;
                        break;
                    }
                    arrayList2 = arrayList;
                    break;
                    this.Z = jvfVar2;
                    this.G = jvfVar2.d;
                    this.R = j;
                    arrayList2.add(jvfVar2);
                    nfgVarS = sfg.s();
                    while (i6 < r5) {
                        nfgVarS.b(Integer.valueOf(iwfVar3.q + iwfVar3.p));
                    }
                    cqs cqsVarG4 = nfgVarS.g();
                    jvfVar2.D = this;
                    jvfVar2.I = cqsVarG4;
                    while (i7 < r4) {
                        iwfVar4.getClass();
                        iwfVar4.F = jvfVar2.k;
                        if (jvfVar2.L) {
                            iwfVar4.J = true;
                        }
                    }
                }
                this.v = nl4Var;
                mq50Var.D(nl4Var, this, this.j.g(nl4Var.c));
                return true;
            }
            j12 = j;
        }
        this.R = j12;
        this.U = true;
        return true;
    }

    @Override // defpackage.rlv
    public final long r() {
        long j;
        ArrayList arrayList = this.o;
        if (this.U) {
            return Long.MIN_VALUE;
        }
        if (D()) {
            return this.R;
        }
        long jMax = this.Q;
        jvf jvfVarB = B();
        if (!jvfVarB.H) {
            jvfVarB = arrayList.size() > 1 ? (jvf) u.f(2, arrayList) : null;
        }
        if (jvfVarB != null) {
            jMax = Math.max(jMax, jvfVarB.h);
        }
        if (this.D) {
            for (iwf iwfVar : this.w) {
                synchronized (iwfVar) {
                    j = iwfVar.w;
                }
                jMax = Math.max(jMax, j);
            }
        }
        return jMax;
    }

    @Override // defpackage.pgu
    public final void s() {
        this.s.post(this.q);
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        mq50 mq50Var = this.k;
        if (((IOException) mq50Var.e) == null && !D()) {
            boolean zV = mq50Var.v();
            boolean z = false;
            gvf gvfVar = this.e;
            ArrayList arrayList = this.o;
            List list = this.p;
            if (zV) {
                nl4 nl4Var = this.v;
                nl4Var.getClass();
                if (!(nl4Var instanceof jvf) || w(arrayList.size() - 1)) {
                    long j2 = this.V;
                    if (j2 == Long.MIN_VALUE || nl4Var.g < j2) {
                        if (!(gvfVar.o == null ? gvfVar.s.d(j, nl4Var, list) : false)) {
                            return;
                        }
                    }
                    mq50Var.a();
                    return;
                }
                return;
            }
            int size = list.size();
            while (size > 0 && gvfVar.c((jvf) list.get(size - 1)) == 2) {
                size--;
            }
            if (size < list.size()) {
                A(size);
            }
            int iMin = Math.min(arrayList.size(), (gvfVar.o != null || gvfVar.s.length() < 2) ? list.size() : gvfVar.s.u(list, j));
            if (this.V != Long.MIN_VALUE) {
                while (iMin > 0 && ((jvf) arrayList.get(iMin - 1)).g >= this.V) {
                    iMin--;
                    z = true;
                }
            }
            if (iMin < arrayList.size()) {
                A(iMin);
            }
            if (z) {
                this.R = -9223372036854775807L;
                this.U = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x010e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0125  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0157  */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:86:0x019b  */
    @Override // defpackage.v1j
    public final tsg u(x1j x1jVar, long j, long j2, IOException iOException, int i) {
        vzi vziVar;
        boolean z;
        long j3;
        boolean zA;
        boolean z2;
        int iL;
        long jH;
        boolean z3;
        tsg tsgVar;
        int i2;
        boolean z4;
        tsg tsgVar2;
        ArrayList arrayList;
        boolean z5;
        int i3;
        nl4 nl4Var = (nl4) x1jVar;
        gvf gvfVar = this.e;
        ivf ivfVar = gvfVar.h;
        boolean z6 = nl4Var instanceof jvf;
        if (z6 && !((jvf) nl4Var).f() && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i3 = ((HttpDataSource$InvalidResponseCodeException) iOException).d) == 410 || i3 == 404)) {
            return mq50.g;
        }
        long j4 = nl4Var.i.c;
        xzi xziVar = new xzi(nl4Var.a, nl4Var.b, j);
        a8x a8xVar = nl4Var.i;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = j4;
        yzi yziVar = new yzi(xziVar);
        va20.c0(nl4Var.g);
        va20.c0(nl4Var.h);
        kz2 kz2Var = new kz2(iOException, i, (byte) 6);
        boolean z7 = nl4Var instanceof jvf;
        if (z7) {
            vziVar = gvfVar.a(((jvf) nl4Var).m);
        } else {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int length = gvfVar.s.length();
            boolean z8 = ivfVar != null && ivfVar.c;
            vziVar = new vzi(1, 0, length, gvfVar.d(jElapsedRealtime, z8), z8);
        }
        this.j.getClass();
        wzi wziVarF = pv5.f(vziVar, kz2Var);
        if (wziVarF != null) {
            byte b = wziVarF.a;
            if (ivfVar == null || !ivfVar.c) {
                ivfVar = null;
            }
            int i4 = wziVarF.b;
            z = z6;
            j3 = j4;
            long j5 = i4;
            if (b == 1) {
                if (ivfVar != null) {
                    gvfVar.s.c();
                    zA = ivfVar.a(j5);
                } else if (z7) {
                    mn8 mn8Var = gvfVar.g;
                    Uri uri = ((jvf) nl4Var).m;
                    ln8 ln8Var = (ln8) mn8Var.e.get(uri);
                    zA = ln8Var != null ? ln8Var.a(uri, j5, null) : false;
                }
                z2 = zA;
            } else {
                if (b != 2) {
                    k530.f(fbu.f(b, "Invalid fallback selection type: "));
                    return null;
                }
                int iA = gvfVar.i.a(nl4Var.d);
                if (iA != -1 && (iL = gvfVar.s.l(iA)) != -1) {
                    zA = gvfVar.s.h(iL, j5);
                    z2 = zA;
                }
            }
            if (z2) {
                if (z && j3 == 0) {
                    arrayList = this.o;
                    if (((jvf) arrayList.remove(arrayList.size() - 1)) == nl4Var) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ln1.F(z5);
                    if (arrayList.isEmpty()) {
                        this.R = this.Q;
                    } else {
                        ((jvf) si3.C(arrayList)).J = true;
                    }
                }
                tsgVar = mq50.h;
                z3 = false;
            } else {
                jH = pv5.h(kz2Var);
                if (jH != -9223372036854775807L) {
                    z3 = false;
                    tsgVar = new tsg(0, jH);
                } else {
                    z3 = false;
                    tsgVar = mq50.i;
                }
            }
            i2 = tsgVar.a;
            if (i2 != 0 || i2 == 1) {
                z4 = true;
            } else {
                z4 = z3;
            }
            tsgVar2 = tsgVar;
            this.l.d(yziVar, nl4Var.c, this.c, nl4Var.d, nl4Var.e, nl4Var.f, nl4Var.g, nl4Var.h, iOException, !z4);
            if (!z4) {
                this.v = null;
            }
            if (z2) {
                if (!this.E) {
                    l2j l2jVar = new l2j();
                    l2jVar.a = this.Q;
                    q(new m2j(l2jVar));
                    return tsgVar2;
                }
                this.d.b(this);
            }
            return tsgVar2;
        }
        z = z6;
        j3 = j4;
        z2 = false;
        if (z2) {
            if (z) {
                arrayList = this.o;
                if (((jvf) arrayList.remove(arrayList.size() - 1)) == nl4Var) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ln1.F(z5);
                if (arrayList.isEmpty()) {
                    this.R = this.Q;
                } else {
                    ((jvf) si3.C(arrayList)).J = true;
                }
            }
            tsgVar = mq50.h;
            z3 = false;
        } else {
            jH = pv5.h(kz2Var);
            if (jH != -9223372036854775807L) {
                z3 = false;
                tsgVar = new tsg(0, jH);
            } else {
                z3 = false;
                tsgVar = mq50.i;
            }
        }
        i2 = tsgVar.a;
        if (i2 != 0) {
            z4 = true;
        } else {
            z4 = true;
        }
        tsgVar2 = tsgVar;
        this.l.d(yziVar, nl4Var.c, this.c, nl4Var.d, nl4Var.e, nl4Var.f, nl4Var.g, nl4Var.h, iOException, !z4);
        if (!z4) {
            this.v = null;
        }
        if (z2) {
            if (!this.E) {
                l2j l2jVar2 = new l2j();
                l2jVar2.a = this.Q;
                q(new m2j(l2jVar2));
                return tsgVar2;
            }
            this.d.b(this);
        }
        return tsgVar2;
    }

    public final void v() {
        ln1.F(this.E);
        this.J.getClass();
        this.K.getClass();
    }

    public final boolean w(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.o;
            if (i2 >= arrayList.size()) {
                jvf jvfVar = (jvf) arrayList.get(i);
                for (int i3 = 0; i3 < this.w.length; i3++) {
                    if (this.w[i3].o() > jvfVar.e(i3)) {
                        return false;
                    }
                }
                return true;
            }
            if (((jvf) arrayList.get(i2)).L) {
                return false;
            }
            i2++;
        }
    }

    public final hbz y(gbz[] gbzVarArr) {
        for (int i = 0; i < gbzVarArr.length; i++) {
            gbz gbzVar = gbzVarArr[i];
            a[] aVarArr = new a[gbzVar.a];
            for (int i2 = 0; i2 < gbzVar.a; i2++) {
                a aVar = gbzVar.d[i2];
                int iC = this.h.c(aVar);
                nud nudVarA = aVar.a();
                nudVarA.S = iC;
                aVarArr[i2] = new a(nudVarA);
            }
            gbzVarArr[i] = new gbz(gbzVar.b, aVarArr);
        }
        return new hbz(gbzVarArr);
    }

    @Override // defpackage.e7c
    public final void m(vav vavVar) {
    }
}
