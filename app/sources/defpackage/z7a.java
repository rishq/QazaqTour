package defpackage;

import io.embrace.android.embracesdk.internal.config.instrumented.schema.OtelLimitsConfig;
import io.embrace.android.embracesdk.spans.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z7a implements s7a {
    public final k3l a;
    public final boolean b;
    public cf7 c;
    public final AtomicReference d;
    public volatile long e;
    public volatile long f;
    public final s9j g;
    public String h;
    public volatile k92 i;
    public final Object j;
    public ArrayList k;
    public ArrayList l;
    public ArrayList m;
    public ArrayList n;
    public final ConcurrentHashMap o;
    public final ConcurrentHashMap p;
    public volatile int q;
    public volatile int r;
    public volatile int s;
    public volatile int t;
    public final qi6 u;
    public final s7a v;

    public z7a(cf7 cf7Var, k3l k3lVar) {
        this.a = k3lVar;
        boolean z = cf7Var.b;
        this.b = z;
        this.c = cf7Var;
        this.d = new AtomicReference(null);
        Long l = (Long) cf7Var.e;
        this.e = l != null ? l.longValue() : 0L;
        this.g = (s9j) cf7Var.d;
        this.h = ((pl40) k3lVar.e).z((String) cf7Var.i, z);
        this.i = d9x.b;
        this.j = new Object();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(((ArrayList) cf7Var.j).size());
        for (q6a q6aVar : (ArrayList) cf7Var.j) {
            concurrentHashMap.put(q6aVar.getKey(), q6aVar.getValue());
        }
        this.o = concurrentHashMap;
        this.p = new ConcurrentHashMap();
        qi6 qi6Var = (qi6) cf7Var.h;
        this.u = qi6Var;
        y8o y8oVar = (y8o) cf7Var.g;
        qi6Var.getClass();
        y8oVar.getClass();
        this.v = (s7a) qi6Var.a(khg.q0(y8oVar));
        if (((suw) cf7Var.f) == null) {
            suw suwVar = suw.SERVER;
        }
    }

    public final LinkedHashMap A(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), (String) ((mth) this.a.g).invoke(entry.getKey(), entry.getValue()));
        }
        return linkedHashMap;
    }

    @Override // defpackage.v7a
    public final auw a() {
        wtw wtwVar = (wtw) this.d.get();
        if (wtwVar != null) {
            return wtwVar.a();
        }
        return null;
    }

    public final void b(String str, String str2) {
        str.getClass();
        str2.getClass();
        int maxSystemAttributeCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxSystemAttributeCount();
        if (this.o.containsKey(str) || this.o.size() < maxSystemAttributeCount) {
            synchronized (this.o) {
                if (!this.o.containsKey(str) && this.o.size() >= maxSystemAttributeCount) {
                    Unit unit = Unit.a;
                }
                this.o.put(str, str2);
                ((euw) this.a.d).t();
                return;
            }
        }
        ((g8a) this.a.h).c("span_attribute", vq1.DROP);
    }

    @Override // defpackage.v7a
    public final boolean c() {
        wtw wtwVar = (wtw) this.d.get();
        return wtwVar != null && wtwVar.c();
    }

    @Override // defpackage.v7a
    public final boolean d(String str) {
        str.getClass();
        if (!StringsKt.T(str)) {
            synchronized (this.d) {
                if ((this.d.get() != null) && !c()) {
                    Unit unit = Unit.a;
                }
                this.h = ((pl40) this.a.e).z(str, this.b);
                wtw wtwVar = (wtw) this.d.get();
                if (wtwVar != null) {
                    wtwVar.setName(this.h);
                }
                ((euw) this.a.d).t();
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.s7a
    public final void e(k92 k92Var) {
        k92Var.getClass();
        wtw wtwVar = (wtw) this.d.get();
        if (wtwVar != null) {
            synchronized (this.d) {
                wtwVar.e(k92Var);
                this.i = k92Var;
                ((euw) this.a.d).t();
                Unit unit = Unit.a;
            }
        }
    }

    @Override // defpackage.v7a
    public final String f() {
        auw auwVarA = a();
        if (auwVarA != null) {
            return auwVarA.f();
        }
        return null;
    }

    @Override // defpackage.s7a
    public final Long g() {
        Long lValueOf = Long.valueOf(this.e);
        if (lValueOf.longValue() > 0) {
            return lValueOf;
        }
        return null;
    }

    @Override // defpackage.v7a
    public final v7a getParent() {
        return this.v;
    }

    @Override // defpackage.s7a
    public final String h() {
        auw auwVarA;
        wtw wtwVar = (wtw) this.d.get();
        if (wtwVar == null || (auwVarA = wtwVar.a()) == null) {
            return null;
        }
        return u.k("00-", auwVarA.d(), "-", auwVarA.f(), "-01");
    }

    @Override // defpackage.s7a
    public final boolean i(auw auwVar, hta htaVar, Map map) {
        int maxSystemLinkCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxSystemLinkCount();
        if (c() && this.s < maxSystemLinkCount) {
            synchronized (this.j) {
                if (this.s < maxSystemLinkCount && c()) {
                    bqj bqjVar = new bqj(map.size() + 1);
                    bqjVar.put("emb.link_type", htaVar.b);
                    bqjVar.putAll(map);
                    e7a e7aVar = new e7a(auwVar, bqjVar.b());
                    ArrayList arrayList = this.m;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.m = arrayList;
                    }
                    arrayList.add(e7aVar);
                    this.s++;
                    ((euw) this.a.d).t();
                    return true;
                }
                Unit unit = Unit.a;
            }
        }
        ((g8a) this.a.h).c("span_link", vq1.DROP);
        return false;
    }

    @Override // defpackage.s7a
    public final void j(String str, String str2) {
        str.getClass();
        str2.getClass();
        b(str, str2);
    }

    @Override // defpackage.v7a
    public final boolean k(Long l) {
        if (this.d.get() != null) {
            return false;
        }
        long jM = l != null ? iym.M(l.longValue()) : this.e;
        if (jM <= 0) {
            jM = ((xp30) this.a.c).E() / 1000000;
        }
        synchronized (this.d) {
            cf7 cf7Var = this.c;
            if (cf7Var == null) {
                return false;
            }
            paz pazVar = (paz) cf7Var.c;
            String str = (String) cf7Var.i;
            qi6 qi6Var = (qi6) cf7Var.h;
            suw suwVar = (suw) cf7Var.f;
            if (suwVar == null) {
                suwVar = suw.INTERNAL;
            }
            Long lValueOf = Long.valueOf(TimeUnit.MILLISECONDS.toNanos(jM));
            if ((16 & 2) != 0) {
                qi6Var = null;
            }
            if ((16 & 4) != 0) {
                suwVar = suw.INTERNAL;
            }
            if ((16 & 8) != 0) {
                lValueOf = null;
            }
            wtw wtwVarA = pazVar.a(str, qi6Var, suwVar, lValueOf);
            if (!wtwVarA.c()) {
                return false;
            }
            this.d.set(wtwVarA);
            this.c = null;
            euw euwVar = (euw) this.a.d;
            String strF = f();
            if (strF != null) {
                ((ConcurrentHashMap) euwVar.c).putIfAbsent(strF, this);
            }
            wtwVarA.setName(this.h);
            this.e = jM;
            ((euw) this.a.d).t();
            Unit unit = Unit.a;
            return true;
        }
    }

    @Override // defpackage.v7a
    public final nq2 l() {
        s9j s9jVar = this.g;
        s9jVar.getClass();
        return Intrinsics.f(s9jVar, pvw.b) ? nq2.ON_BACKGROUND : nq2.NONE;
    }

    @Override // defpackage.s7a
    public final boolean m(hta htaVar, Long l) {
        boolean z = false;
        if (!c()) {
            return false;
        }
        long jM = l != null ? iym.M(l.longValue()) : ((xp30) this.a.c).E() / 1000000;
        synchronized (this.d) {
            try {
                if (!c()) {
                    return false;
                }
                wtw wtwVar = (wtw) this.d.get();
                if (wtwVar != null) {
                    String strF = f();
                    if (strF != null) {
                        ((sxn) this.a.f).invoke(strF);
                    }
                    if (htaVar != null) {
                        e(x7a.a);
                        wtwVar.s("emb.error_code", htaVar.b);
                    } else if (this.i instanceof b9x) {
                        wtwVar.s("emb.error_code", "failure");
                    }
                    v(wtwVar);
                    w(wtwVar);
                    x(wtwVar);
                    wtwVar.r(TimeUnit.MILLISECONDS.toNanos(jM));
                    boolean zC = c();
                    z = !zC;
                    if (!zC) {
                        this.f = jM;
                        ((euw) this.a.d).t();
                        synchronized (this.j) {
                            this.k = null;
                            this.l = null;
                            this.m = null;
                            this.n = null;
                            Unit unit = Unit.a;
                        }
                    }
                    Unit unit2 = Unit.a;
                }
                return z;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.v7a
    public final boolean n(auw auwVar, LinkedHashMap linkedHashMap) {
        int maxCustomLinkCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxCustomLinkCount();
        if (c() && this.t < maxCustomLinkCount) {
            synchronized (this.j) {
                if (this.t < maxCustomLinkCount && c()) {
                    e7a e7aVar = new e7a(auwVar, linkedHashMap);
                    ArrayList arrayList = this.n;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.n = arrayList;
                    }
                    arrayList.add(e7aVar);
                    this.t++;
                    ((euw) this.a.d).t();
                    return true;
                }
                Unit unit = Unit.a;
            }
        }
        ((g8a) this.a.h).c("span_link", vq1.DROP);
        return false;
    }

    @Override // defpackage.v7a
    public final boolean o(String str, Long l, Map map) {
        str.getClass();
        map.getClass();
        int maxCustomEventCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxCustomEventCount();
        if (c() && this.r < maxCustomEventCount) {
            synchronized (this.j) {
                try {
                    if (this.r < maxCustomEventCount && c()) {
                        k3l k3lVar = this.a;
                        w7a w7aVarE = ((pl40) k3lVar.e).e(str, l != null ? iym.M(l.longValue()) : ((xp30) k3lVar.c).E() / 1000000, this.b, map);
                        ArrayList arrayList = this.l;
                        if (arrayList == null) {
                            arrayList = new ArrayList(4);
                            this.l = arrayList;
                        }
                        arrayList.add(w7aVarE);
                        this.r++;
                        ((euw) this.a.d).t();
                        return true;
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ((g8a) this.a.h).c("span_event", vq1.DROP);
        return false;
    }

    @Override // defpackage.s7a
    public final boolean p(String str, Long l, Map map) {
        int maxSystemEventCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxSystemEventCount();
        if (c() && this.q < maxSystemEventCount) {
            synchronized (this.j) {
                if (this.q < maxSystemEventCount && c()) {
                    pl40 pl40Var = (pl40) this.a.e;
                    long jM = iym.M(l.longValue());
                    boolean z = this.b;
                    if (map == null) {
                        map = aaa.b;
                        map.getClass();
                    }
                    w7a w7aVarE = pl40Var.e(str, jM, z, map);
                    ArrayList arrayList = this.k;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.k = arrayList;
                    }
                    arrayList.add(w7aVarE);
                    this.q++;
                    ((euw) this.a.d).t();
                    return true;
                }
                Unit unit = Unit.a;
            }
        }
        ((g8a) this.a.h).c("span_event", vq1.DROP);
        return false;
    }

    @Override // defpackage.v7a
    public final boolean q(String str, String str2) {
        str.getClass();
        str2.getClass();
        int maxCustomAttributeCount = ((OtelLimitsConfig) ((pl40) this.a.e).c).getMaxCustomAttributeCount();
        if (this.p.size() < maxCustomAttributeCount && !StringsKt.T(str)) {
            synchronized (this.p) {
                if (this.p.size() < maxCustomAttributeCount && c()) {
                    Pair pairX = ((pl40) this.a.e).x(str, str2, this.b);
                    this.p.put(pairX.b, pairX.c);
                    ((euw) this.a.d).t();
                    return true;
                }
                Unit unit = Unit.a;
            }
        }
        ((g8a) this.a.h).c("span_attribute", vq1.DROP);
        return false;
    }

    @Override // defpackage.s7a
    public final boolean r(q6a q6aVar) {
        q6aVar.getClass();
        return Intrinsics.f(this.o.get(q6aVar.getKey()), q6aVar.getValue());
    }

    @Override // defpackage.v7a
    public final boolean s(ErrorCode errorCode, Long l) {
        return m(errorCode != null ? d8j.T(errorCode) : null, l);
    }

    @Override // defpackage.s7a
    public final xtw snapshot() {
        String strF;
        String str;
        List listM0;
        List listM1;
        List listM2;
        List listM3;
        if (f() == null || this.e <= 0) {
            return null;
        }
        auw auwVarA = a();
        String strD = auwVarA != null ? auwVarA.d() : null;
        String strF2 = f();
        s7a s7aVar = this.v;
        if (s7aVar == null || (strF = s7aVar.f()) == null) {
            strF = "0000000000000000";
        }
        String str2 = strF;
        synchronized (this.d) {
            str = this.h;
        }
        long j = this.e;
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        Long lValueOf2 = lValueOf != null ? Long.valueOf(TimeUnit.MILLISECONDS.toNanos(lValueOf.longValue())) : null;
        long j2 = this.f;
        Long lValueOf3 = Long.valueOf(j2);
        if (j2 <= 0) {
            lValueOf3 = null;
        }
        Long lValueOf4 = lValueOf3 != null ? Long.valueOf(TimeUnit.MILLISECONDS.toNanos(lValueOf3.longValue())) : null;
        utw utwVarJ = nw4.J(this.i);
        synchronized (this.j) {
            try {
                ArrayList arrayList = this.k;
                listM0 = arrayList != null ? CollectionsKt.M0(arrayList) : null;
                if (listM0 == null) {
                    listM0 = y9a.b;
                }
                ArrayList arrayList2 = this.l;
                listM1 = arrayList2 != null ? CollectionsKt.M0(arrayList2) : null;
                if (listM1 == null) {
                    listM1 = y9a.b;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList<w7a> arrayListS0 = CollectionsKt.s0(listM0, y(listM1));
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayListS0));
        for (w7a w7aVar : arrayListS0) {
            w7aVar.getClass();
            arrayList3.add(new juw(w7aVar.a, Long.valueOf(w7aVar.b), f9j.C(w7aVar.c)));
        }
        ConcurrentHashMap concurrentHashMap = this.o;
        ArrayList arrayList4 = new ArrayList(concurrentHashMap.size());
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            arrayList4.add(new ka2((String) entry.getKey(), (String) entry.getValue()));
        }
        ArrayList arrayListS1 = CollectionsKt.s0(arrayList4, f9j.C(A(this.p)));
        synchronized (this.j) {
            try {
                ArrayList arrayList5 = this.m;
                listM2 = arrayList5 != null ? CollectionsKt.M0(arrayList5) : null;
                if (listM2 == null) {
                    listM2 = y9a.b;
                }
                ArrayList arrayList6 = this.n;
                listM3 = arrayList6 != null ? CollectionsKt.M0(arrayList6) : null;
                if (listM3 == null) {
                    listM3 = y9a.b;
                }
                Unit unit2 = Unit.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList<e7a> arrayListS2 = CollectionsKt.s0(listM2, z(listM3));
        ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayListS2));
        for (e7a e7aVar : arrayListS2) {
            e7aVar.getClass();
            String strF3 = e7aVar.a.f();
            auw auwVar = e7aVar.a;
            arrayList7.add(new edi(strF3, auwVar.d(), f9j.C(e7aVar.b), Boolean.valueOf(auwVar.a())));
        }
        return new xtw(strD, strF2, str2, str, lValueOf2, lValueOf4, utwVarJ, arrayList3, arrayListS1, arrayList7);
    }

    @Override // defpackage.s7a
    public final qi6 t() {
        wtw wtwVar = (wtw) this.d.get();
        if (wtwVar != null) {
            return this.u.c(wtwVar);
        }
        return null;
    }

    @Override // defpackage.s7a
    public final s9j u() {
        return this.g;
    }

    public final void v(wtw wtwVar) {
        for (Map.Entry entry : this.o.entrySet()) {
            wtwVar.s((String) entry.getKey(), (String) entry.getValue());
        }
        for (Map.Entry entry2 : A(this.p).entrySet()) {
            wtwVar.s((String) entry2.getKey(), (String) entry2.getValue());
        }
    }

    public final void w(wtw wtwVar) {
        List listM0;
        List listM1;
        synchronized (this.j) {
            try {
                ArrayList arrayList = this.k;
                listM0 = arrayList != null ? CollectionsKt.M0(arrayList) : null;
                if (listM0 == null) {
                    listM0 = y9a.b;
                }
                ArrayList arrayList2 = this.l;
                listM1 = arrayList2 != null ? CollectionsKt.M0(arrayList2) : null;
                if (listM1 == null) {
                    listM1 = y9a.b;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        for (w7a w7aVar : CollectionsKt.s0(listM0, y(listM1))) {
            wtwVar.A(w7aVar.a, Long.valueOf(w7aVar.b), new y7a(((pl40) this.a.e).y(w7aVar.c, this.b, null), (byte) 0));
        }
    }

    public final void x(wtw wtwVar) {
        List listM0;
        List listM1;
        synchronized (this.j) {
            try {
                ArrayList arrayList = this.m;
                listM0 = arrayList != null ? CollectionsKt.M0(arrayList) : null;
                if (listM0 == null) {
                    listM0 = y9a.b;
                }
                ArrayList arrayList2 = this.n;
                listM1 = arrayList2 != null ? CollectionsKt.M0(arrayList2) : null;
                if (listM1 == null) {
                    listM1 = y9a.b;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        for (e7a e7aVar : CollectionsKt.s0(listM0, z(listM1))) {
            wtwVar.v(e7aVar.a, new y7a(((pl40) this.a.e).y(e7aVar.b, false, null), (byte) 1));
        }
    }

    public final ArrayList y(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w7a w7aVar = (w7a) it.next();
            String str = w7aVar.a;
            long j = w7aVar.b / 1000000;
            LinkedHashMap linkedHashMapA = A(w7aVar.c);
            str.getClass();
            arrayList.add(new w7a(str, linkedHashMapA, TimeUnit.MILLISECONDS.toNanos(j)));
        }
        return arrayList;
    }

    public final ArrayList z(List list) {
        List<e7a> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (e7a e7aVar : list2) {
            arrayList.add(new e7a(e7aVar.a, A(e7aVar.b)));
        }
        return arrayList;
    }
}
