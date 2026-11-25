package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fzx {
    public final g4y a;
    public final LinkedHashMap b;
    public final HashMap c;
    public long d;
    public final e6x e;
    public final g1s f;

    public fzx(g4y g4yVar) {
        g4yVar.getClass();
        this.a = g4yVar;
        this.b = new LinkedHashMap();
        this.c = new HashMap();
        e6x e6xVarO = al6.O(null);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
    }

    public final Long a(i1y i1yVar) {
        Long l = (Long) this.c.get(i1yVar);
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        ((duy) this.a).getClass();
        return Long.valueOf(SystemClock.elapsedRealtime() - jLongValue);
    }

    public final ezx b() {
        return (ezx) this.e.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:3:0x0001, B:4:0x0016, B:6:0x001c, B:8:0x0031, B:11:0x004b, B:13:0x0064, B:29:0x0082, B:30:0x0087, B:31:0x0088, B:37:0x00a7, B:40:0x00b7, B:33:0x009f, B:18:0x006e, B:21:0x0074), top: B:45:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    public final synchronized ezx c() {
        byte b;
        azx yyxVar;
        try {
            Set setKeySet = this.b.keySet();
            setKeySet.getClass();
            for (i1y i1yVar : CollectionsKt.M0(setKeySet)) {
                dzx dzxVar = (dzx) sjk.c(i1yVar, this.b);
                if (dzxVar.b == czx.RUNNING) {
                    LinkedHashMap linkedHashMap = this.b;
                    czx czxVar = czx.ABORTED;
                    i1yVar.getClass();
                    linkedHashMap.put(i1yVar, dzx.a(dzxVar, czxVar, a(i1yVar), null, null, 25));
                }
            }
            ((duy) this.a).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            ezx ezxVar = (ezx) this.e.getValue();
            azx azxVar = ezxVar != null ? ezxVar.a : null;
            if (azxVar == null) {
                b = -1;
            } else if (azxVar instanceof yyx) {
                b = 0;
            } else {
                b = azxVar instanceof zyx ? (byte) 1 : (byte) -2;
            }
            if (b == -1) {
                if (ezxVar != null) {
                    yyxVar = ezxVar.a;
                } else {
                    yyxVar = null;
                }
            } else if (b == 0) {
                Collection collectionValues = this.b.values();
                collectionValues.getClass();
                yyxVar = new yyx(CollectionsKt.M0(collectionValues));
            } else {
                if (b != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                if (ezxVar != null) {
                    yyxVar = ezxVar.a;
                } else {
                    yyxVar = null;
                }
            }
            if (ezxVar == null || yyxVar == null) {
                this.e.l(null);
                return new ezx(new zyx(bzx.UNKNOWN), -1L, Long.valueOf(jElapsedRealtime));
            }
            ezx ezxVarA = ezx.a(ezxVar, yyxVar, Long.valueOf(jElapsedRealtime), 2);
            this.e.m(null, ezxVarA);
            return ezxVarA;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(bzx bzxVar) {
        Object value;
        ezx ezxVar;
        try {
            bzxVar.getClass();
            e6x e6xVar = this.e;
            do {
                value = e6xVar.getValue();
                ezxVar = (ezx) value;
            } while (!e6xVar.k(value, ezxVar != null ? ezx.a(ezxVar, new zyx(bzxVar), null, 6) : null));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(ArrayList arrayList) {
        try {
            this.b.clear();
            this.c.clear();
            ((duy) this.a).getClass();
            this.d = SystemClock.elapsedRealtime();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                i1y i1yVar = (i1y) it.next();
                this.b.put(i1yVar, new dzx(i1yVar, czx.NOT_RUN, null, null, y9a.b));
            }
            e6x e6xVar = this.e;
            ((duy) this.a).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Collection collectionValues = this.b.values();
            collectionValues.getClass();
            e6xVar.m(null, new ezx(new yyx(CollectionsKt.M0(collectionValues)), jCurrentTimeMillis, null));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void f(i1y i1yVar, Throwable th) {
        Object value;
        ezx ezxVarA;
        try {
            i1yVar.getClass();
            th.getClass();
            dzx dzxVar = (dzx) this.b.get(i1yVar);
            if (dzxVar == null) {
                return;
            }
            this.b.put(i1yVar, dzx.a(dzxVar, czx.FAILED, a(i1yVar), tos.a.b(th.getClass()).A() + ": " + th.getMessage(), null, 17));
            e6x e6xVar = this.e;
            do {
                value = e6xVar.getValue();
                ezx ezxVar = (ezx) value;
                ezxVarA = null;
                if (ezxVar != null) {
                    Collection collectionValues = this.b.values();
                    collectionValues.getClass();
                    ezxVarA = ezx.a(ezxVar, new yyx(CollectionsKt.M0(collectionValues)), null, 6);
                }
            } while (!e6xVar.k(value, ezxVarA));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void g(i1y i1yVar, String str) {
        Object value;
        ezx ezxVarA;
        try {
            i1yVar.getClass();
            str.getClass();
            dzx dzxVar = (dzx) this.b.get(i1yVar);
            if (dzxVar == null) {
                return;
            }
            this.b.put(i1yVar, dzx.a(dzxVar, null, null, null, CollectionsKt.t0(dzxVar.e, str), 15));
            e6x e6xVar = this.e;
            do {
                value = e6xVar.getValue();
                ezx ezxVar = (ezx) value;
                ezxVarA = null;
                if (ezxVar != null) {
                    Collection collectionValues = this.b.values();
                    collectionValues.getClass();
                    ezxVarA = ezx.a(ezxVar, new yyx(CollectionsKt.M0(collectionValues)), null, 6);
                }
            } while (!e6xVar.k(value, ezxVarA));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void h(i1y i1yVar) {
        Object value;
        ezx ezxVarA;
        try {
            i1yVar.getClass();
            dzx dzxVar = (dzx) this.b.get(i1yVar);
            if (dzxVar == null) {
                return;
            }
            HashMap map = this.c;
            ((duy) this.a).getClass();
            map.put(i1yVar, Long.valueOf(SystemClock.elapsedRealtime()));
            this.b.put(i1yVar, dzx.a(dzxVar, czx.RUNNING, null, null, null, 29));
            e6x e6xVar = this.e;
            do {
                value = e6xVar.getValue();
                ezx ezxVar = (ezx) value;
                ezxVarA = null;
                if (ezxVar != null) {
                    Collection collectionValues = this.b.values();
                    collectionValues.getClass();
                    ezxVarA = ezx.a(ezxVar, new yyx(CollectionsKt.M0(collectionValues)), null, 6);
                }
            } while (!e6xVar.k(value, ezxVarA));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(i1y i1yVar) {
        Object value;
        ezx ezxVarA;
        try {
            i1yVar.getClass();
            dzx dzxVar = (dzx) this.b.get(i1yVar);
            if (dzxVar == null) {
                return;
            }
            this.b.put(i1yVar, dzx.a(dzxVar, dzxVar.e.isEmpty() ? czx.SUCCESS : czx.PARTIAL_FAILURE, a(i1yVar), null, null, 25));
            e6x e6xVar = this.e;
            do {
                value = e6xVar.getValue();
                ezx ezxVar = (ezx) value;
                ezxVarA = null;
                if (ezxVar != null) {
                    Collection collectionValues = this.b.values();
                    collectionValues.getClass();
                    ezxVarA = ezx.a(ezxVar, new yyx(CollectionsKt.M0(collectionValues)), null, 6);
                }
            } while (!e6xVar.k(value, ezxVarA));
        } catch (Throwable th) {
            throw th;
        }
    }
}
