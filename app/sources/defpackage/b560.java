package defpackage;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class b560 extends e560 {
    public static final i1i p = new i1i(b560.class, (byte) 3);
    public j160 m;
    public final boolean n;
    public final boolean o;

    public b560(j160 j160Var, boolean z, boolean z2) {
        int size = j160Var.size();
        this.i = null;
        this.j = size;
        this.m = j160Var;
        this.n = z;
        this.o = z2;
    }

    @Override // defpackage.x460
    public final String b() {
        j160 j160Var = this.m;
        return j160Var != null ? "futures=".concat(j160Var.toString()) : super.b();
    }

    @Override // defpackage.x460
    public final void c() {
        j160 j160Var = this.m;
        x(1);
        if ((j160Var != null) && (this.b instanceof o460)) {
            boolean zM = m();
            wx30 wx30VarN = j160Var.n();
            while (wx30VarN.hasNext()) {
                ((Future) wx30VarN.next()).cancel(zM);
            }
        }
    }

    public final void r(j160 j160Var) {
        int iA = e560.k.a(this);
        int i = 0;
        oz50.o("Less than 0 remaining futures", iA >= 0);
        if (iA == 0) {
            if (j160Var != null) {
                wx30 wx30VarN = j160Var.n();
                while (wx30VarN.hasNext()) {
                    Future future = (Future) wx30VarN.next();
                    if (!future.isCancelled()) {
                        try {
                            u(i, pc50.a(future));
                        } catch (ExecutionException e) {
                            s(e.getCause());
                        } catch (Throwable th) {
                            s(th);
                        }
                    }
                    i++;
                }
            }
            this.i = null;
            v();
            x(2);
        }
    }

    public final void s(Throwable th) {
        th.getClass();
        if (this.n && !e(th)) {
            Set set = this.i;
            if (set == null) {
                Set setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
                setNewSetFromMap.getClass();
                if (!(this.b instanceof o460)) {
                    Throwable thG = g();
                    Objects.requireNonNull(thG);
                    while (thG != null && setNewSetFromMap.add(thG)) {
                        thG = thG.getCause();
                    }
                }
                e560.k.c(this, setNewSetFromMap);
                Set set2 = this.i;
                Objects.requireNonNull(set2);
                set = set2;
            }
            Throwable cause = th;
            while (true) {
                if (cause == null) {
                    p.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", true != (th instanceof Error) ? "Got more than one input Future failure. Logging failures after the first" : "Input Future failed with Error", th);
                    return;
                } else if (!set.add(cause)) {
                    break;
                } else {
                    cause = cause.getCause();
                }
            }
        }
        if (th instanceof Error) {
            p.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", "Input Future failed with Error", th);
        }
    }

    public final void t(int i, lpi lpiVar) {
        try {
            if (lpiVar.isCancelled()) {
                this.m = null;
                cancel(false);
            } else {
                try {
                    u(i, pc50.a(lpiVar));
                } catch (ExecutionException e) {
                    s(e.getCause());
                } catch (Throwable th) {
                    s(th);
                }
            }
            r(null);
        } catch (Throwable th2) {
            r(null);
            throw th2;
        }
    }

    public abstract void v();

    public final void w() {
        b560 b560Var;
        Objects.requireNonNull(this.m);
        if (this.m.isEmpty()) {
            v();
            return;
        }
        j160 j160Var = this.m;
        if (!this.n) {
            j160 j160Var2 = true != this.o ? null : j160Var;
            m650 m650Var = new m650((Object) this, (Object) j160Var2, (byte) 10);
            wx30 wx30VarN = j160Var.n();
            while (wx30VarN.hasNext()) {
                lpi lpiVar = (lpi) wx30VarN.next();
                if (lpiVar.isDone()) {
                    r(j160Var2);
                } else {
                    lpiVar.k(m650Var, y560.zza);
                }
            }
            return;
        }
        wx30 wx30VarN2 = j160Var.n();
        int i = 0;
        while (true) {
            int i2 = i;
            if (!wx30VarN2.hasNext()) {
                return;
            }
            lpi lpiVar2 = (lpi) wx30VarN2.next();
            i = i2 + 1;
            if (lpiVar2.isDone()) {
                this.t(i2, lpiVar2);
                b560Var = this;
            } else {
                b560Var = this;
                lpiVar2.k(new hm1((Object) b560Var, i2, (Object) lpiVar2, (byte) 10, false), y560.zza);
            }
            this = b560Var;
        }
    }

    public abstract void x(int i);

    public void u(int i, Object obj) {
    }
}
