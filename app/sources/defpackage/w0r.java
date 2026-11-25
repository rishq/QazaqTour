package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w0r implements yzh {
    public final int a;
    public final tuc b;
    public final Function1 c;
    public b96 d;
    public chx e;
    public bhx f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Object j;
    public boolean k;
    public q6d l;
    public boolean m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public final /* synthetic */ rc2 r;

    public w0r(rc2 rc2Var, int i, tuc tucVar, Function1 function1) {
        this.r = rc2Var;
        this.a = i;
        this.b = tucVar;
        this.c = function1;
        kuy.a.getClass();
        mal.a.getClass();
        this.p = mal.a();
    }

    @Override // defpackage.yzh
    public final void a() {
        this.m = true;
    }

    public final void b() {
        bhx bhxVar = this.f;
        if (bhxVar != null) {
            bhxVar.cancel();
        }
        this.f = null;
        chx chxVar = this.e;
        if (chxVar != null) {
            chxVar.dispose();
        }
        this.e = null;
        this.l = null;
    }

    public final boolean c(jox joxVar) {
        boolean zD;
        if (!this.r.b) {
            return false;
        }
        if (this.m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(joxVar);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(joxVar);
        }
        j61.z0(-1L, "compose:lazy:prefetch:execute:item");
        return zD;
    }

    @Override // defpackage.yzh
    public final void cancel() {
        if (this.h) {
            return;
        }
        this.h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01eb  */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    public final boolean d(jox joxVar) {
        ?? r12;
        int i = this.a;
        long j = i;
        j61.z0(j, "compose:lazy:prefetch:execute:item");
        jzh jzhVar = (jzh) ((izh) this.r.c).b.invoke();
        if (!this.h) {
            int iA = jzhVar.a();
            if (i >= 0 && i < iA) {
                Object objE = jzhVar.e(i);
                Object obj = this.j;
                if (obj != null && !objE.equals(obj)) {
                    b();
                    return false;
                }
                Object objC = jzhVar.c(i);
                tuc tucVar = this.b;
                ww2 ww2Var = (ww2) tucVar.d;
                if (tucVar.c != objC || ww2Var == null) {
                    nhl nhlVar = (nhl) tucVar.b;
                    Object objG = nhlVar.g(objC);
                    Object obj2 = objG;
                    if (objG == null) {
                        ww2 ww2Var2 = new ww2();
                        ww2Var2.e = -1;
                        nhlVar.l(objC, ww2Var2);
                        obj2 = ww2Var2;
                    }
                    ww2Var = (ww2) obj2;
                    tucVar.c = objC;
                    tucVar.d = ww2Var;
                }
                e();
                long jA = joxVar.a();
                this.n = jA;
                kuy.a.getClass();
                mal.a.getClass();
                this.p = mal.a();
                this.o = 0L;
                j61.z0(jA, "compose:lazy:prefetch:available_time_nanos");
                if (!e()) {
                    if (g(this.n, ww2Var.a + ww2Var.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objE, objC, ww2Var);
                            Unit unit = Unit.a;
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f != null) {
                    if (!g(this.n, ww2Var.c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        bhx bhxVar = this.f;
                        if (bhxVar == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.e = bhxVar.apply();
                        this.f = null;
                        this.i = true;
                        Unit unit2 = Unit.a;
                        Trace.endSection();
                        h();
                        ww2Var.c = ww2.a(this.o, ww2Var.c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                if (!this.k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        chx chxVar = this.e;
                        if (chxVar == null) {
                            throw d6e.x("Should precompose before resolving nested prefetch states");
                        }
                        els elsVar = new els();
                        chxVar.c(new f3b(elsVar, (byte) 2));
                        List list = (List) elsVar.b;
                        this.l = list != null ? new q6d(this, list) : null;
                        this.k = true;
                        Unit unit3 = Unit.a;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                q6d q6dVar = this.l;
                if (q6dVar != null) {
                    int i2 = ww2Var.e;
                    boolean z = this.m;
                    List[] listArr = (List[]) q6dVar.e;
                    int i3 = q6dVar.a;
                    List list2 = q6dVar.d;
                    if (i3 < list2.size()) {
                        if (((w0r) q6dVar.f).h) {
                            jmg.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list2.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                ((zzh) list2.get(i4)).d = i2;
                            }
                            Unit unit4 = Unit.a;
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (q6dVar.a < list2.size()) {
                                try {
                                    if (listArr[q6dVar.a] == null) {
                                        if (joxVar.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i5 = q6dVar.a;
                                        zzh zzhVar = (zzh) list2.get(i5);
                                        Function1 function1 = zzhVar.a;
                                        xzh xzhVar = new xzh(zzhVar, zzhVar.d);
                                        function1.invoke(xzhVar);
                                        ArrayList arrayList = xzhVar.b;
                                        zzhVar.f = arrayList.size();
                                        listArr[i5] = arrayList;
                                    }
                                    List list3 = listArr[q6dVar.a];
                                    list3.getClass();
                                    while (q6dVar.b < list3.size()) {
                                        w0r w0rVar = (w0r) list3.get(q6dVar.b);
                                        if (z) {
                                            w0r w0rVar2 = w0rVar != null ? w0rVar : null;
                                            if (w0rVar2 != null) {
                                                r12 = 1;
                                                w0rVar2.m = true;
                                            } else {
                                                r12 = 1;
                                            }
                                        } else {
                                            r12 = 1;
                                        }
                                        q6dVar.c = r12;
                                        if (w0rVar.c(joxVar)) {
                                            Trace.endSection();
                                            return r12;
                                        }
                                        q6dVar.b += r12;
                                    }
                                    q6dVar.b = 0;
                                    q6dVar.a++;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Unit unit5 = Unit.a;
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                q6d q6dVar2 = this.l;
                if (q6dVar2 != null && q6dVar2.c) {
                    h();
                    j61.z0(j, "compose:lazy:prefetch:execute:item");
                    q6d q6dVar3 = this.l;
                    if (q6dVar3 != null) {
                        q6dVar3.c = false;
                    }
                }
                b96 b96Var = this.d;
                if (!this.g && b96Var != null) {
                    if (!g(this.n, ww2Var.d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = b96Var.a;
                        if (this.h) {
                            jmg.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.g) {
                            jmg.a("Request was already measured!");
                        }
                        this.g = true;
                        chx chxVar2 = this.e;
                        if (chxVar2 == null) {
                            throw d6e.x("performComposition() must be called before performMeasure()");
                        }
                        int iA2 = chxVar2.a();
                        for (int i6 = 0; i6 < iA2; i6++) {
                            chxVar2.d(i6, j2);
                        }
                        Unit unit6 = Unit.a;
                        Trace.endSection();
                        h();
                        ww2Var.d = ww2.a(this.o, ww2Var.d);
                        Function1 function2 = this.c;
                        if (function2 != null) {
                            function2.invoke(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                q6d q6dVar4 = this.l;
                if (this.g && this.k && q6dVar4 != null) {
                    List list4 = q6dVar4.d;
                    List list5 = list4;
                    int size2 = list5.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i7 = 0; i7 < size2; i7++) {
                        iMin = Math.min(iMin, ((zzh) list4.get(i7)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i8 = ww2Var.e;
                    ww2Var.e = i8 == -1 ? iMin : ((i8 * 3) + iMin) / 4;
                    int size3 = list5.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size3; i9++) {
                        iMin2 = Math.min(iMin2, ((zzh) list4.get(i9)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        ww2Var.d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        bhx bhxVar;
        return this.i || ((bhxVar = this.f) != null && bhxVar.b());
    }

    public final void f(Object obj, Object obj2, ww2 ww2Var) {
        bhx ijcVar;
        bhx bhxVar = this.f;
        if (bhxVar == null) {
            rc2 rc2Var = this.r;
            Function2 function2A = ((izh) rc2Var.c).a(this.a, obj, obj2);
            pvh pvhVarA = ((ehx) rc2Var.d).a();
            if (pvhVarA.b.I()) {
                pvhVarA.l(obj, function2A, true);
                ijcVar = new ijc(pvhVarA, obj);
            } else {
                ijcVar = new tab(pvhVarA, obj);
            }
            bhxVar = ijcVar;
            this.f = bhxVar;
            this.j = obj;
        }
        this.q = false;
        while (!bhxVar.b() && !this.q) {
            bhxVar.a(new qoi(this, ww2Var, (byte) 18));
        }
        h();
        boolean z = this.q;
        long j = this.o;
        if (z) {
            ww2Var.b = ww2.a(j, ww2Var.b);
        } else {
            ww2Var.a = ww2.a(j, ww2Var.a);
        }
    }

    public final boolean g(long j, long j2) {
        if (this.m) {
            j2 = 0;
        }
        return j > j2;
    }

    public final void h() {
        long jH;
        kuy.a.getClass();
        mal.a.getClass();
        long jA = mal.a();
        long j = this.p;
        cv9 cv9Var = cv9.NANOSECONDS;
        cv9Var.getClass();
        long j2 = Long.MAX_VALUE;
        if (((j - 1) | 1) != Long.MAX_VALUE) {
            jH = (1 | (jA - 1)) == Long.MAX_VALUE ? zti.H(jA) : zti.O(jA, j, cv9Var);
        } else if (jA == j) {
            wu9.c.getClass();
            jH = 0;
        } else {
            jH = wu9.s(zti.H(j));
        }
        long j3 = jH >> 1;
        vu9 vu9Var = wu9.c;
        if ((((int) jH) & 1) == 0) {
            j2 = j3;
        } else if (j3 <= 9223372036854L) {
            j2 = j3 < -9223372036854L ? Long.MIN_VALUE : j3 * 1000000;
        }
        this.o = j2;
        long j4 = this.n - j2;
        this.n = j4;
        this.p = jA;
        j61.z0(j4, "compose:lazy:prefetch:available_time_nanos");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.a);
        sb.append(", constraints = ");
        sb.append(this.d);
        sb.append(", isComposed = ");
        sb.append(e());
        sb.append(", isMeasured = ");
        sb.append(this.g);
        sb.append(", isCanceled = ");
        return u.m(" }", sb, this.h);
    }
}
