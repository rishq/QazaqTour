package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException;
import androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException;
import ch.qos.logback.classic.Level;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tir implements uqk, e7c, v1j, a2j, pgu {
    public static final Map U;
    public static final a V;
    public boolean A;
    public zdk B;
    public vav C;
    public long D;
    public boolean E;
    public int F;
    public final long G = Long.MIN_VALUE;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public int L;
    public final ArrayList M;
    public boolean N;
    public long O;
    public long P;
    public boolean Q;
    public int R;
    public boolean S;
    public boolean T;
    public final Uri b;
    public final d98 c;
    public final nt9 d;
    public final pv5 e;
    public final kt9 f;
    public final kt9 g;
    public final wir h;
    public final mq50 i;
    public final long j;
    public final a k;
    public final long l;
    public final mq50 m;
    public final pl40 n;
    public final wo5 o;
    public final nir p;
    public final nir q;
    public final Handler r;
    public tqk s;
    public l9g t;
    public pir[] u;
    public qgu[] v;
    public sir[] w;
    public boolean x;
    public boolean y;
    public boolean z;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        U = Collections.unmodifiableMap(map);
        nud nudVar = new nud();
        nudVar.a = "icy";
        nudVar.o = b4l.n("application/x-icy");
        V = new a(nudVar);
    }

    public tir(Uri uri, d98 d98Var, pl40 pl40Var, nt9 nt9Var, kt9 kt9Var, pv5 pv5Var, kt9 kt9Var2, wir wirVar, mq50 mq50Var, int i, a aVar, long j, exs exsVar) {
        this.b = uri;
        this.c = d98Var;
        this.d = nt9Var;
        this.g = kt9Var;
        this.e = pv5Var;
        this.f = kt9Var2;
        this.h = wirVar;
        this.i = mq50Var;
        this.j = i;
        this.k = aVar;
        this.m = exsVar != null ? new mq50(exsVar) : new mq50("ProgressiveMediaPeriod");
        this.n = pl40Var;
        this.l = j;
        this.o = new wo5(0);
        this.p = new nir(this, (byte) 1);
        this.q = new nir(this, (byte) 2);
        this.r = va20.q(null);
        this.w = new sir[0];
        this.v = new qgu[0];
        this.u = new pir[0];
        this.M = new ArrayList();
        this.P = -9223372036854775807L;
        this.F = 1;
    }

    public final void A(int i) {
        v();
        zdk zdkVar = this.B;
        boolean[] zArr = (boolean[]) zdkVar.e;
        if (zArr[i]) {
            return;
        }
        a aVar = ((hbz) zdkVar.b).a(i).d[0];
        kt9 kt9Var = this.f;
        kt9Var.a(new qoi(kt9Var, new jqk(1, b4l.h(aVar.p), aVar, 0, null, va20.c0(this.O), -9223372036854775807L), (byte) 11));
        zArr[i] = true;
    }

    public final void B(int i) {
        v();
        if (this.Q) {
            if ((!this.z || ((boolean[]) this.B.c)[i]) && !this.v[i].s(false)) {
                this.P = 0L;
                this.Q = false;
                this.I = true;
                this.O = 0L;
                this.R = 0;
                for (qgu qguVar : this.v) {
                    qguVar.x(false);
                }
                tqk tqkVar = this.s;
                tqkVar.getClass();
                tqkVar.b(this);
            }
        }
    }

    public final jbz C(sir sirVar) {
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            if (sirVar.equals(this.w[i])) {
                return this.v[i];
            }
        }
        if (this.x) {
            sm30.I("ProgressiveMediaPeriod", "Extractor added new track (id=" + sirVar.a + ") after finishing tracks.");
            return new eh9();
        }
        qgu qguVar = new qgu(this.i, this.d, this.g);
        pir pirVar = new pir(qguVar);
        qguVar.f = this;
        int i2 = length + 1;
        sir[] sirVarArr = (sir[]) Arrays.copyOf(this.w, i2);
        sirVarArr[length] = sirVar;
        String str = va20.a;
        this.w = sirVarArr;
        qgu[] qguVarArr = (qgu[]) Arrays.copyOf(this.v, i2);
        qguVarArr[length] = qguVar;
        this.v = qguVarArr;
        pir[] pirVarArr = (pir[]) Arrays.copyOf(this.u, i2);
        pirVarArr[length] = pirVar;
        this.u = pirVarArr;
        return pirVar;
    }

    public final void D(vav vavVar) {
        this.C = this.t == null ? vavVar : new yw2(-9223372036854775807L);
        this.D = vavVar.g();
        boolean z = !this.N && vavVar.g() == -9223372036854775807L;
        this.E = z;
        this.F = z ? 7 : 1;
        if (this.y) {
            this.h.t(this.D, vavVar, z);
        } else {
            z();
        }
    }

    @Override // defpackage.e7c
    public final void E() {
        this.x = true;
        this.r.post(this.p);
    }

    public final void F() {
        qir qirVar = new qir(this, this.b, this.c, this.n, this, this.o);
        if (this.y) {
            ln1.F(y());
            long j = this.G;
            if (j == Long.MIN_VALUE) {
                j = this.D;
            }
            if (j != -9223372036854775807L && this.P > j) {
                this.S = true;
                this.P = -9223372036854775807L;
                return;
            }
            vav vavVar = this.C;
            vavVar.getClass();
            long j2 = vavVar.b(this.P).a.b;
            long j3 = this.P;
            qirVar.g.b = j2;
            qirVar.j = j3;
            qirVar.i = true;
            qirVar.m = false;
            for (qgu qguVar : this.v) {
                qguVar.t = this.P;
            }
            this.P = -9223372036854775807L;
        }
        this.R = w();
        this.m.D(qirVar, this, this.e.g(this.F));
    }

    public final boolean G() {
        return this.I || y();
    }

    @Override // defpackage.e7c
    public final jbz I(int i, int i2) {
        return C(new sir(i, false));
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01fe  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r6v12, types: [boolean] */
    @Override // defpackage.uqk
    public final long a(x2b[] x2bVarArr, boolean[] zArr, rgu[] rguVarArr, boolean[] zArr2, long j) {
        ?? r11;
        boolean z;
        ArrayList arrayList;
        x2b x2bVar;
        Object obj;
        x2b[] x2bVarArr2 = x2bVarArr;
        long jE = j;
        v();
        zdk zdkVar = this.B;
        hbz hbzVar = (hbz) zdkVar.b;
        boolean[] zArr3 = (boolean[]) zdkVar.d;
        int i = this.L;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            r11 = 1;
            if (i3 >= x2bVarArr2.length) {
                z = false;
                break;
            }
            x2b x2bVar2 = x2bVarArr2[i3];
            if (x2bVar2 != null && Objects.equals(hbzVar.a(hbzVar.b(x2bVar2.n())).d[0].p, "application/x-itut-t35")) {
                z = true;
                break;
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            int length = x2bVarArr2.length;
            arrayList = this.M;
            if (i4 >= length) {
                break;
            }
            ?? r12 = rguVarArr[i4];
            if (r12 != 0 && (x2bVarArr2[i4] == null || !zArr[i4] || (z && (r12 instanceof i1l)))) {
                if (r12 instanceof i1l) {
                    i1l i1lVar = (i1l) r12;
                    arrayList.remove(i1lVar);
                    int i5 = i1lVar.a.a;
                    ln1.F(zArr3[i5]);
                    this.L--;
                    zArr3[i5] = false;
                    int i6 = i1lVar.b.a;
                    ln1.F(zArr3[i6]);
                    this.L--;
                    zArr3[i6] = false;
                } else {
                    int i7 = ((rir) r12).a;
                    ln1.F(zArr3[i7]);
                    this.L--;
                    zArr3[i7] = false;
                }
                rguVarArr[i4] = 0;
            }
            i4++;
        }
        boolean z2 = !this.H ? jE == 0 || this.A : i != 0;
        int i8 = 0;
        boolean z3 = false;
        while (i8 < x2bVarArr2.length) {
            if (rguVarArr[i8] != 0 || (x2bVar = x2bVarArr2[i8]) == null) {
                zArr3 = zArr3;
                hbzVar = hbzVar;
            } else {
                ln1.F(x2bVar.length() == r11 ? r11 : i2);
                ln1.F(x2bVar.f(i2) == 0 ? r11 : i2);
                int iB = hbzVar.b(x2bVar.n());
                ln1.F(!zArr3[iB]);
                boolean z4 = r11;
                this.L++;
                zArr3[iB] = z4;
                z3 |= x2bVar.r().v;
                int i9 = i2;
                rir rirVar = new rir(this, iB, x2bVar.r().v);
                if (Build.VERSION.SDK_INT < 37 || z || !b4l.m(x2bVar.r().p)) {
                    obj = rirVar;
                    break;
                }
                int i10 = i9;
                while (true) {
                    if (i10 >= hbzVar.a) {
                        obj = rirVar;
                        break;
                    }
                    if (gs4.e(hbzVar.a(i10).d[i9])) {
                        ln1.F(!zArr3[i10]);
                        this.L++;
                        zArr3[i10] = z4;
                        i1l i1lVar2 = new i1l(rirVar, new rir(this, i10, i9), x2bVar.r());
                        arrayList.add(i1lVar2);
                        obj = i1lVar2;
                        break;
                    }
                    i10++;
                    i9 = 0;
                }
                rguVarArr[i8] = obj;
                zArr2[i8] = z4;
                if (!z2) {
                    qgu qguVar = this.v[iB];
                    z2 = (qguVar.o() == 0 || qguVar.z(jE, z4)) ? false : true;
                }
            }
            i8++;
            x2bVarArr2 = x2bVarArr;
            zArr3 = zArr3;
            hbzVar = hbzVar;
            i2 = 0;
            r11 = 1;
        }
        if (this.J || !this.H) {
            this.J = z3;
        }
        if (this.L == 0) {
            this.Q = false;
            this.I = false;
            this.J = false;
            mq50 mq50Var = this.m;
            if (mq50Var.v()) {
                for (qgu qguVar2 : this.v) {
                    qguVar2.j();
                }
                mq50Var.a();
            } else {
                boolean z5 = false;
                this.S = false;
                qgu[] qguVarArr = this.v;
                int length2 = qguVarArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    qguVarArr[i11].x(z5);
                    i11++;
                    z5 = false;
                }
            }
        } else if (z2) {
            jE = e(jE);
            for (int i12 = 0; i12 < rguVarArr.length; i12++) {
                ?? r1 = rguVarArr[i12];
                if (r1 != 0) {
                    zArr2[i12] = true;
                    if (r1 instanceof i1l) {
                        i1l i1lVar3 = (i1l) r1;
                        i1lVar3.e.clear();
                        i1lVar3.g = null;
                        i1lVar3.h = -9223372036854775807L;
                        i1lVar3.i = false;
                        i1lVar3.j = false;
                        i1lVar3.d.g();
                    }
                }
            }
        }
        this.H = true;
        return jE;
    }

    @Override // defpackage.v1j
    public final void b(x1j x1jVar, long j, long j2, boolean z) {
        qir qirVar = (qir) x1jVar;
        a8x a8xVar = qirVar.c;
        xzi xziVar = new xzi(qirVar.a, qirVar.k, j);
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        this.e.getClass();
        this.f.b(yziVar, 1, -1, null, 0, null, qirVar.j, this.D);
        if (z) {
            return;
        }
        for (qgu qguVar : this.v) {
            qguVar.x(false);
        }
        if (this.L > 0) {
            tqk tqkVar = this.s;
            tqkVar.getClass();
            tqkVar.b(this);
        }
    }

    @Override // defpackage.rlv
    public final long c() {
        return r();
    }

    @Override // defpackage.uqk
    public final long d(long j, wav wavVar) {
        v();
        if (!this.C.d()) {
            return 0L;
        }
        uav uavVarB = this.C.b(j);
        return wavVar.a(j, uavVarB.a.a, uavVarB.b.a);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[LOOP:2: B:60:0x00d4->B:61:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ee A[LOOP:3: B:65:0x00ec->B:66:0x00ee, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x00d1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:64:0x00e4, please report this as an issue */
    @Override // defpackage.uqk
    public final long e(long j) {
        int i;
        int i2;
        long j2;
        int i3;
        Iterator it = this.M.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            i1l i1lVar = (i1l) it.next();
            i1lVar.e.clear();
            i1lVar.g = null;
            i1lVar.h = -9223372036854775807L;
            i1lVar.i = false;
            i1lVar.j = false;
            i1lVar.d.g();
        }
        v();
        boolean[] zArr = (boolean[]) this.B.c;
        if (!this.C.d()) {
            j = 0;
        }
        this.I = false;
        boolean z = this.O == j;
        this.O = j;
        if (y()) {
            this.P = j;
            return j;
        }
        if (this.F == 7 || !(this.S || this.m.v())) {
            this.Q = false;
            this.P = j;
            this.S = false;
            this.J = false;
            if (this.m.v()) {
                this.m.e = null;
                for (qgu qguVar : this.v) {
                    qguVar.x(false);
                }
                break;
            }
            for (qgu qguVar2 : this.v) {
                qguVar2.j();
            }
            this.m.a();
            return j;
        }
        int length = this.v.length;
        for (int i4 = 0; i4 < length; i4++) {
            qgu qguVar3 = this.v[i4];
            if (!this.u[i4].d.get()) {
                if (this.A) {
                    qguVar3.y(qguVar3.q);
                } else {
                    synchronized (qguVar3) {
                        j2 = qguVar3.p == 0 ? Long.MIN_VALUE : qguVar3.n[qguVar3.r];
                    }
                    if (j2 != Long.MIN_VALUE && j <= j2 && (i3 = qguVar3.q) == 0 && z) {
                        qguVar3.y(i3);
                    } else if (!qguVar3.z(j, this.S) && (zArr[i4] || !this.z)) {
                        this.Q = false;
                        this.P = j;
                        this.S = false;
                        this.J = false;
                        if (this.m.v()) {
                            this.m.e = null;
                            while (i2 < r0) {
                                qguVar.x(false);
                            }
                            break;
                            break;
                        }
                        while (i < r1) {
                            qguVar2.j();
                        }
                        this.m.a();
                        return j;
                    }
                }
            }
        }
        return j;
    }

    @Override // defpackage.rlv
    public final boolean f() {
        boolean z;
        if (this.S || !this.m.v()) {
            return false;
        }
        wo5 wo5Var = this.o;
        synchronized (wo5Var) {
            z = wo5Var.b;
        }
        return z;
    }

    @Override // defpackage.v1j
    public final void g(x1j x1jVar, long j, long j2) {
        qir qirVar = (qir) x1jVar;
        if (this.D == -9223372036854775807L && this.C != null) {
            long jX = x(true);
            long j3 = jX == Long.MIN_VALUE ? 0L : jX + 10000;
            this.D = j3;
            this.h.t(j3, this.C, this.E);
        }
        a8x a8xVar = qirVar.c;
        xzi xziVar = new xzi(qirVar.a, qirVar.k, j);
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        this.e.getClass();
        this.f.c(yziVar, 1, -1, null, 0, null, qirVar.j, this.D);
        this.S = true;
        tqk tqkVar = this.s;
        tqkVar.getClass();
        tqkVar.b(this);
    }

    @Override // defpackage.uqk
    public final long h() {
        if (!this.K && this.J) {
            this.J = false;
            return this.O;
        }
        if (!this.I) {
            return -9223372036854775807L;
        }
        if (!this.S && w() <= this.R) {
            return -9223372036854775807L;
        }
        this.I = false;
        return this.O;
    }

    @Override // defpackage.a2j
    public final void i() {
        for (qgu qguVar : this.v) {
            qguVar.x(true);
            pxm pxmVar = qguVar.h;
            if (pxmVar != null) {
                pxmVar.A(qguVar.e);
                qguVar.h = null;
                qguVar.g = null;
            }
        }
        pl40 pl40Var = this.n;
        c7c c7cVar = (c7c) pl40Var.d;
        if (c7cVar != null) {
            c7cVar.release();
            pl40Var.d = null;
        }
        pl40Var.e = null;
    }

    @Override // defpackage.uqk
    public final void j() {
        this.K = true;
    }

    @Override // defpackage.uqk
    public final void k() throws IOException {
        int iG = this.e.g(this.F);
        mq50 mq50Var = this.m;
        IOException iOException = (IOException) mq50Var.e;
        if (iOException != null) {
            throw iOException;
        }
        w1j w1jVar = (w1j) mq50Var.d;
        if (w1jVar != null) {
            if (iG == Integer.MIN_VALUE) {
                iG = w1jVar.b;
            }
            IOException iOException2 = w1jVar.f;
            if (iOException2 != null && w1jVar.g > iG) {
                throw iOException2;
            }
        }
        if (this.S && !this.y) {
            throw ParserException.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // defpackage.uqk
    public final void l(long j) {
        if (this.A) {
            return;
        }
        v();
        if (y()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.B.d;
        int length = this.v.length;
        for (int i = 0; i < length; i++) {
            this.v[i].i(j, zArr[i]);
        }
    }

    @Override // defpackage.e7c
    public final void m(vav vavVar) {
        this.r.post(new c9i(this, vavVar, (byte) 28));
    }

    @Override // defpackage.uqk
    public final void n(tqk tqkVar, long j) {
        this.s = tqkVar;
        a aVar = this.k;
        if (aVar == null) {
            this.o.c();
            F();
        } else {
            I(0, 3).d(aVar);
            D(new iig(-9223372036854775807L, new long[]{0}, new long[]{0}));
            E();
            this.P = j;
        }
    }

    @Override // defpackage.uqk
    public final hbz o() {
        v();
        return (hbz) this.B.b;
    }

    @Override // defpackage.v1j
    public final void p(x1j x1jVar, long j, long j2, int i) {
        qir qirVar = (qir) x1jVar;
        a8x a8xVar = qirVar.c;
        xzi xziVar = new xzi(qirVar.a, qirVar.k, j);
        if (i != 0) {
            xziVar.f = a8xVar.d;
            xziVar.g = a8xVar.e;
            xziVar.c = j2;
            xziVar.d = a8xVar.c;
        }
        this.f.f(new yzi(xziVar), 1, -1, null, 0, null, qirVar.j, this.D, i);
    }

    @Override // defpackage.rlv
    public final boolean q(m2j m2jVar) {
        if (this.S) {
            return false;
        }
        mq50 mq50Var = this.m;
        if (((IOException) mq50Var.e) != null || this.Q) {
            return false;
        }
        if ((this.y || this.k != null) && this.L == 0) {
            return false;
        }
        boolean zC = this.o.c();
        if (mq50Var.v()) {
            return zC;
        }
        F();
        return true;
    }

    @Override // defpackage.rlv
    public final long r() {
        long jX;
        boolean z;
        long j;
        v();
        if (this.S || this.L == 0) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.P;
        }
        if (this.z) {
            int length = this.v.length;
            jX = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                zdk zdkVar = this.B;
                if (((boolean[]) zdkVar.c)[i] && ((boolean[]) zdkVar.d)[i]) {
                    qgu qguVar = this.v[i];
                    synchronized (qguVar) {
                        z = qguVar.z;
                    }
                    if (z) {
                        continue;
                    } else {
                        qgu qguVar2 = this.v[i];
                        synchronized (qguVar2) {
                            j = qguVar2.w;
                        }
                        jX = Math.min(jX, j);
                    }
                }
            }
        } else {
            jX = Long.MAX_VALUE;
        }
        if (jX == Long.MAX_VALUE) {
            jX = x(false);
        }
        return jX == Long.MIN_VALUE ? this.O : jX;
    }

    @Override // defpackage.pgu
    public final void s() {
        this.r.post(this.p);
    }

    @Override // defpackage.rlv
    public final void t(long j) {
        boolean z;
        if (this.L <= 0 || y()) {
            return;
        }
        boolean z2 = false;
        if (this.G != Long.MIN_VALUE) {
            v();
            boolean z3 = true;
            int i = 0;
            while (true) {
                qgu[] qguVarArr = this.v;
                if (i >= qguVarArr.length) {
                    break;
                }
                zdk zdkVar = this.B;
                if (((boolean[]) zdkVar.d)[i] && (((boolean[]) zdkVar.c)[i] || !this.z)) {
                    qgu qguVar = qguVarArr[i];
                    synchronized (qguVar) {
                        z = qguVar.x != -1;
                    }
                    z3 &= z;
                }
                i++;
            }
            z2 = z3;
        }
        if (z2) {
            this.S = true;
        }
    }

    @Override // defpackage.v1j
    public final tsg u(x1j x1jVar, long j, long j2, IOException iOException, int i) {
        long jMin;
        tsg tsgVar;
        vav vavVar;
        qir qirVar = (qir) x1jVar;
        a8x a8xVar = qirVar.c;
        xzi xziVar = new xzi(qirVar.a, qirVar.k, j);
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        yzi yziVar = new yzi(xziVar);
        String str = va20.a;
        this.e.getClass();
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i - 1) * 1000, Level.TRACE_INT);
                break;
            }
            if ((cause instanceof ParserException) || (cause instanceof FileNotFoundException) || (cause instanceof HttpDataSource$CleartextNotPermittedException) || (cause instanceof Loader$UnexpectedLoaderException) || ((cause instanceof DataSourceException) && ((DataSourceException) cause).b == 2008)) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            tsgVar = mq50.i;
        } else {
            int iW = w();
            int i2 = iW > this.R ? 1 : 0;
            if (this.N || !((vavVar = this.C) == null || vavVar.g() == -9223372036854775807L)) {
                this.R = iW;
            } else if (!this.y || G()) {
                this.I = this.y;
                this.O = 0L;
                this.R = 0;
                for (qgu qguVar : this.v) {
                    qguVar.x(false);
                }
                qirVar.g.b = 0L;
                qirVar.j = 0L;
                qirVar.i = true;
                qirVar.m = false;
            } else {
                this.Q = true;
                tsgVar = mq50.h;
            }
            tsgVar = new tsg(i2, jMin);
        }
        int i3 = tsgVar.a;
        this.f.d(yziVar, 1, -1, null, 0, null, qirVar.j, this.D, iOException, !(i3 == 0 || i3 == 1));
        return tsgVar;
    }

    public final void v() {
        ln1.F(this.y);
        this.B.getClass();
        this.C.getClass();
    }

    public final int w() {
        int i = 0;
        for (qgu qguVar : this.v) {
            i += qguVar.q + qguVar.p;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x001c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public final long x(boolean z) {
        qgu qguVar;
        long jMax = Long.MIN_VALUE;
        for (int i = 0; i < this.v.length; i++) {
            if (z) {
                qguVar = this.v[i];
                synchronized (qguVar) {
                    jMax = Math.max(jMax, qguVar.w);
                }
            } else {
                zdk zdkVar = this.B;
                zdkVar.getClass();
                if (((boolean[]) zdkVar.d)[i]) {
                    qguVar = this.v[i];
                    synchronized (qguVar) {
                    }
                    jMax = Math.max(jMax, qguVar.w);
                } else {
                    continue;
                }
            }
        }
        return jMax;
    }

    public final boolean y() {
        return this.P != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z() {
        f2l f2lVarA;
        char c;
        long j = this.l;
        if (this.T || this.y || !this.x || this.C == null) {
            return;
        }
        char c2 = 0;
        for (qgu qguVar : this.v) {
            if (qguVar.r() == null) {
                return;
            }
        }
        wo5 wo5Var = this.o;
        synchronized (wo5Var) {
            wo5Var.b = false;
        }
        int length = this.v.length;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            char c3 = 1;
            if (i2 >= length) {
                break;
            }
            a aVarR = this.v[i2].r();
            aVarR.getClass();
            int iH = b4l.h(aVarR.p);
            if (iH == 1) {
                c = 3;
            } else if (iH == 2) {
                c = 4;
            } else if (iH != 3) {
                c = iH != 4 ? (char) 0 : (char) 2;
            } else {
                c = 1;
            }
            if (i == 1) {
                c3 = 3;
            } else if (i == 2) {
                c3 = 4;
            } else if (i != 3) {
                c3 = i != 4 ? (char) 0 : (char) 2;
            }
            if (c > c3) {
                i3 = i2;
                i = iH;
            }
            i2++;
        }
        gbz[] gbzVarArr = new gbz[length];
        boolean[] zArr = new boolean[length];
        int i4 = 0;
        while (i4 < length) {
            a aVarR2 = this.v[i4].r();
            aVarR2.getClass();
            String str = aVarR2.p;
            boolean zI = b4l.i(str);
            boolean z = (zI || b4l.m(str)) ? true : c2;
            zArr[i4] = z;
            char c4 = c2;
            this.z = (this.z ? 1 : 0) | (z ? 1 : 0);
            this.A = (j != -9223372036854775807L && length == 1 && b4l.k(str)) ? 1 : c4;
            l9g l9gVar = this.t;
            if (l9gVar != null) {
                int i5 = l9gVar.a;
                if (zI || this.w[i4].b) {
                    f2l f2lVar = aVarR2.m;
                    if (f2lVar == null) {
                        e2l[] e2lVarArr = new e2l[1];
                        e2lVarArr[c4] = l9gVar;
                        f2lVarA = new f2l(e2lVarArr);
                    } else {
                        e2l[] e2lVarArr2 = new e2l[1];
                        e2lVarArr2[c4] = l9gVar;
                        f2lVarA = f2lVar.a(e2lVarArr2);
                    }
                    nud nudVarA = aVarR2.a();
                    nudVarA.l = f2lVarA;
                    aVarR2 = new a(nudVarA);
                }
                if (zI && aVarR2.i == -1 && aVarR2.j == -1 && i5 != -1) {
                    nud nudVarA2 = aVarR2.a();
                    nudVarA2.i = i5;
                    aVarR2 = new a(nudVarA2);
                }
            }
            int iC = this.d.c(aVarR2);
            nud nudVarA3 = aVarR2.a();
            nudVarA3.S = iC;
            a aVar = new a(nudVarA3);
            if (i4 != i3) {
                nud nudVarA4 = aVar.a();
                nudVarA4.m = Integer.toString(i3);
                aVar = new a(nudVarA4);
            }
            gbzVarArr[i4] = new gbz(Integer.toString(i4), aVar);
            this.v[i4].A(this.G);
            i4++;
            c2 = c4;
        }
        this.B = new zdk(new hbz(gbzVarArr), zArr);
        if (this.A && this.D == -9223372036854775807L) {
            this.D = j;
            this.C = new oir(this, this.C);
        }
        this.h.t(this.D, this.C, this.E);
        this.y = true;
        tqk tqkVar = this.s;
        tqkVar.getClass();
        tqkVar.i(this);
    }
}
