package defpackage;

import io.opentelemetry.api.trace.StatusCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l1v implements vtw {
    public static final Logger v = Logger.getLogger(l1v.class.getName());
    public final wu2 a;
    public final mt2 b;
    public final mt2 c;
    public final dvw d;
    public final tuw e;
    public final t01 f;
    public final ou2 g;
    public final ut2 h;
    public final long i;
    public final Runnable j;
    public String l;
    public qb2 m;
    public ArrayList n;
    public long s;
    public Thread u;
    public final Object k = new Object();
    public int o = 0;
    public nt2 r = nt2.d;
    public ArrayList p = null;
    public int q = 0;
    public k1v t = k1v.NOT_ENDED;

    public l1v(mt2 mt2Var, String str, ut2 ut2Var, tuw tuwVar, mt2 mt2Var2, wu2 wu2Var, dvw dvwVar, t01 t01Var, ou2 ou2Var, qb2 qb2Var, long j, Runnable runnable) {
        this.b = mt2Var;
        this.h = ut2Var;
        this.c = mt2Var2;
        this.l = str;
        this.e = tuwVar;
        this.d = dvwVar;
        this.g = ou2Var;
        this.f = t01Var;
        this.i = j;
        this.m = qb2Var;
        this.a = wu2Var;
        this.j = runnable;
    }

    @Override // defpackage.vtw
    public final void E(mt2 mt2Var, o42 o42Var) {
        if (mt2Var == null || !mt2Var.f) {
            return;
        }
        wu2 wu2Var = this.a;
        wu2Var.getClass();
        wu2Var.getClass();
        kt2 kt2VarA = qdi.a(mt2Var, sao.B(o42Var));
        synchronized (this.k) {
            try {
                if (!b()) {
                    v.log(Level.FINE, "Calling addLink() on an ended Span.");
                    return;
                }
                ArrayList arrayList = this.p;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.p = arrayList;
                }
                if (arrayList.size() < this.a.c) {
                    this.p.add(kt2VarA);
                }
                this.q++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vtw
    public final vtw H(StatusCode statusCode, String str) {
        if (statusCode == null) {
            return this;
        }
        synchronized (this.k) {
            try {
                if (!b()) {
                    v.log(Level.FINE, "Calling setStatus() on an ended Span.");
                    return this;
                }
                if (this.r.a == StatusCode.OK) {
                    v.log(Level.FINE, "Calling setStatus() on a Span that is already set to OK.");
                    return this;
                }
                if (statusCode == StatusCode.UNSET) {
                    v.log(Level.FINE, "Ignoring call to setStatus() with status UNSET.");
                    return this;
                }
                if (statusCode != StatusCode.ERROR) {
                    v.log(Level.FINE, "Ignoring setStatus() description since status is not ERROR.");
                    str = null;
                }
                this.r = e9x.a(statusCode, str);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vtw
    public final mt2 a() {
        return this.b;
    }

    public final boolean b() {
        k1v k1vVar = this.t;
        if (k1vVar != k1v.NOT_ENDED) {
            return k1vVar == k1v.ENDING && Thread.currentThread() == this.u;
        }
        return true;
    }

    @Override // defpackage.vtw
    public final boolean c() {
        boolean z;
        synchronized (this.k) {
            z = this.t != k1v.ENDED;
        }
        return z;
    }

    @Override // defpackage.vtw
    public final vtw d(String str) {
        if (str == null) {
            return this;
        }
        synchronized (this.k) {
            try {
                if (b()) {
                    this.l = str;
                    return this;
                }
                v.log(Level.FINE, "Calling updateName() on an ended Span.");
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final xu2 e() {
        List listUnmodifiableList;
        pb2 pb2VarH;
        xu2 xu2Var;
        synchronized (this.k) {
            ArrayList arrayList = this.p;
            List listUnmodifiableList2 = (arrayList == null || arrayList.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(this.p);
            ArrayList arrayList2 = this.n;
            if (arrayList2 == null) {
                listUnmodifiableList = Collections.EMPTY_LIST;
            } else {
                listUnmodifiableList = this.t == k1v.ENDED ? Collections.unmodifiableList(arrayList2) : Collections.unmodifiableList(new ArrayList(this.n));
            }
            List list = listUnmodifiableList;
            qb2 qb2Var = this.m;
            if (qb2Var == null || qb2Var.isEmpty()) {
                pb2VarH = o42.e;
            } else {
                k1v k1vVar = this.t;
                k1v k1vVar2 = k1v.ENDED;
                qb2 qb2Var2 = this.m;
                pb2VarH = qb2Var2;
                if (k1vVar != k1vVar2) {
                    pb2VarH = qb2Var2.h();
                }
            }
            pb2 pb2Var = pb2VarH;
            qb2 qb2Var3 = this.m;
            xu2Var = new xu2(this, listUnmodifiableList2, list, pb2Var, qb2Var3 == null ? 0 : qb2Var3.g(), this.o, this.q, this.r, this.l, this.s, this.t == k1v.ENDED);
        }
        return xu2Var;
    }

    @Override // defpackage.vtw
    public final vtw g(iwg iwgVar, Object obj) {
        if (iwgVar.b.isEmpty() || obj == null) {
            return this;
        }
        synchronized (this.k) {
            try {
                if (!b()) {
                    v.log(Level.FINE, "Calling setAttribute() on an ended Span.");
                    return this;
                }
                qb2 qb2VarE = this.m;
                if (qb2VarE == null) {
                    wu2 wu2Var = this.a;
                    long j = wu2Var.a;
                    wu2Var.getClass();
                    qb2VarE = qb2.e(j);
                    this.m = qb2VarE;
                }
                qb2VarE.put(iwgVar, obj);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vtw
    public final vtw n(String str, o42 o42Var, long j) {
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (str == null || timeUnit == null) {
            return this;
        }
        int size = o42Var.size();
        this.a.getClass();
        it2 it2VarA = it2.a(size, j, sao.B(o42Var), str);
        synchronized (this.k) {
            try {
                if (!b()) {
                    v.log(Level.FINE, "Calling addEvent() on an ended Span.");
                    return this;
                }
                ArrayList arrayList = this.n;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.n = arrayList;
                }
                if (arrayList.size() < this.a.b) {
                    this.n.add(it2VarA);
                }
                this.o++;
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String toString() {
        String str;
        String strValueOf;
        String strValueOf2;
        long j;
        long j2;
        long j3;
        synchronized (this.k) {
            str = this.l;
            strValueOf = String.valueOf(this.m);
            strValueOf2 = String.valueOf(this.r);
            j = this.o;
            j2 = this.s;
            j3 = this.q;
        }
        StringBuilder sb = new StringBuilder("SdkSpan{traceId=");
        sb.append(this.b.a);
        sb.append(", spanId=");
        sb.append(this.b.b);
        sb.append(", parentSpanContext=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(str);
        sb.append(", kind=");
        sb.append(this.e);
        sb.append(", attributes=");
        sb.append(strValueOf);
        sb.append(", status=");
        sh5.t(j, strValueOf2, ", totalRecordedEvents=", sb);
        u.B(j3, ", totalRecordedLinks=", ", startEpochNanos=", sb);
        sb.append(this.i);
        return hza.c(j2, ", endEpochNanos=", "}", sb);
    }

    @Override // defpackage.vtw
    public final void y(long j) {
        long nanos;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (j == 0) {
            t01 t01Var = this.f;
            nanos = t01Var.a + (((dr4) t01Var.c).s() - t01Var.b);
        } else {
            nanos = timeUnit.toNanos(j);
        }
        synchronized (this.k) {
            try {
                if (this.t != k1v.NOT_ENDED) {
                    v.log(Level.FINE, "Calling end() on an ended or ending Span.");
                    return;
                }
                this.s = nanos;
                this.u = Thread.currentThread();
                this.t = k1v.ENDING;
                this.j.run();
                dvw dvwVar = this.d;
                if (dvwVar instanceof q5c) {
                    q5c q5cVar = (q5c) dvwVar;
                    if (q5cVar.O()) {
                        q5cVar.M(this);
                    }
                }
                synchronized (this.k) {
                    this.t = k1v.ENDED;
                    this.u = null;
                }
                if (this.d.x()) {
                    this.d.g0(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
