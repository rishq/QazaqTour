package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qgn<T> implements njn {
    public static vjn G(long j, TimeUnit timeUnit) {
        qvu qvuVar = awu.b;
        cn1.d0(timeUnit, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        return new vjn(Math.max(j, 0L), timeUnit, qvuVar);
    }

    public static qgn i(ga3 ga3Var, qgn qgnVar, qgn qgnVar2) {
        cn1.d0(qgnVar, "source1 is null");
        cn1.d0(qgnVar2, "source2 is null");
        return j(new njn[]{qgnVar, qgnVar2}, new un8((Object) ga3Var, (byte) 15), egd.b);
    }

    public static qgn j(njn[] njnVarArr, x3e x3eVar, int i) {
        if (njnVarArr.length == 0) {
            return whn.b;
        }
        cn1.u0(i, "bufferSize");
        return new zgn(njnVarArr, null, x3eVar, i << 1);
    }

    public static qgn k(qgn qgnVar, njn njnVar) {
        return l(qgnVar, njnVar);
    }

    public static qgn l(njn... njnVarArr) {
        int length = njnVarArr.length;
        qgn qgnVarU = whn.b;
        if (length == 0) {
            return qgnVarU;
        }
        byte b = 3;
        if (njnVarArr.length == 1) {
            njn njnVar = njnVarArr[0];
            cn1.d0(njnVar, "source is null");
            return njnVar instanceof qgn ? (qgn) njnVar : new we5(njnVar, b);
        }
        if (njnVarArr.length != 0) {
            qgnVarU = njnVarArr.length == 1 ? u(njnVarArr[0]) : new vf3(njnVarArr, b);
        }
        return new ehn(qgnVarU, egd.b, tta.BOUNDARY);
    }

    public static we5 p(Throwable th) {
        cn1.d0(th, "exception is null");
        return new we5(new j5e(th), (byte) 2);
    }

    public static vf3 t(Iterable iterable) {
        cn1.d0(iterable, "source is null");
        return new vf3(iterable, (byte) 4);
    }

    public static oin u(Object obj) {
        cn1.d0(obj, "item is null");
        return new oin(obj);
    }

    public final ljn A() {
        return new ljn(this, null, (byte) 0);
    }

    public final qgn B(Object obj) {
        cn1.d0(obj, "item is null");
        return l(u(obj), this);
    }

    public final cj9 C(r96 r96Var, r96 r96Var2, wb wbVar, r96 r96Var3) {
        cn1.d0(r96Var, "onNext is null");
        cn1.d0(r96Var2, "onError is null");
        cn1.d0(wbVar, "onComplete is null");
        vnh vnhVar = new vnh(r96Var, r96Var2, wbVar);
        b(vnhVar);
        return vnhVar;
    }

    public void D(mzn mznVar) {
        v9a.complete(mznVar);
    }

    public final qhn E(qvu qvuVar) {
        cn1.d0(qvuVar, "scheduler is null");
        return new qhn(this, qvuVar, (byte) 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qgn F(x3e x3eVar) throws Exception {
        int i = egd.b;
        cn1.u0(i, "bufferSize");
        if (!(this instanceof utu)) {
            return new qjn(this, x3eVar, i);
        }
        Object objCall = ((utu) this).call();
        return objCall == null ? whn.b : new be5(objCall, x3eVar, (byte) 2);
    }

    public final egd H(fz2 fz2Var) {
        byte b = 1;
        ngd ngdVar = new ngd(this, b);
        int i = ogn.a[fz2Var.ordinal()];
        if (i == 1) {
            return new nid(ngdVar);
        }
        if (i == 2) {
            return new zhd(ngdVar, b);
        }
        if (i != 3) {
            return i != 4 ? ngdVar.k(egd.b, true) : new oid(ngdVar);
        }
        return ngdVar;
    }

    public final uhn I() {
        cn1.u0(16, "capacityHint");
        return new uhn(this);
    }

    @Override // defpackage.njn
    public final void b(mzn mznVar) {
        cn1.d0(mznVar, "observer is null");
        try {
            D(mznVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            hvo.K(th);
            eo1.E(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final Object d() {
        cf3 cf3Var = new cf3(1, (byte) 0);
        b(cf3Var);
        Object objB = cf3Var.b();
        if (objB != null) {
            return objB;
        }
        ea20.f();
        return null;
    }

    public final Object e(Object obj) {
        cf3 cf3Var = new cf3(1, (byte) 0);
        b(cf3Var);
        Object objB = cf3Var.b();
        return objB != null ? objB : obj;
    }

    public final Object f() {
        cf3 cf3Var = new cf3(1, (byte) 1);
        b(cf3Var);
        Object objB = cf3Var.b();
        if (objB != null) {
            return objB;
        }
        ea20.f();
        return null;
    }

    public final ugn h(int i, int i2) {
        Callable callableAsCallable = b52.asCallable();
        cn1.u0(i, "count");
        cn1.u0(i2, "skip");
        cn1.d0(callableAsCallable, "bufferSupplier is null");
        return new ugn(this, i, i2, callableAsCallable);
    }

    public final khn m(long j) {
        qvu qvuVar = awu.b;
        cn1.d0(TimeUnit.MILLISECONDS, "unit is null");
        cn1.d0(qvuVar, "scheduler is null");
        return new khn(this, j, qvuVar);
    }

    public final phn n(wb wbVar) {
        h5e h5eVar = cn1.f;
        return new phn(this, h5eVar, h5eVar, wbVar);
    }

    public final phn o(r96 r96Var) {
        return new phn(this, cn1.f, r96Var, cn1.e);
    }

    public final qhn q(nyq nyqVar) {
        cn1.d0(nyqVar, "predicate is null");
        return new qhn(this, nyqVar, (byte) 1);
    }

    public final uhn r(Object obj) {
        cn1.d0(obj, "defaultItem is null");
        return new uhn(this, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qgn s(x3e x3eVar, int i) throws Exception {
        int i2 = egd.b;
        cn1.u0(i, "maxConcurrency");
        cn1.u0(i2, "bufferSize");
        if (!(this instanceof utu)) {
            return new ain(this, x3eVar, i, i2);
        }
        Object objCall = ((utu) this).call();
        return objCall == null ? whn.b : new be5(objCall, x3eVar, (byte) 2);
    }

    public final qgn v(qgn qgnVar) {
        return new vf3(new njn[]{this, qgnVar}, (byte) 3).s(cn1.c, 2);
    }

    public final ehn w(qvu qvuVar) {
        int i = egd.b;
        cn1.d0(qvuVar, "scheduler is null");
        cn1.u0(i, "bufferSize");
        return new ehn(this, qvuVar, i);
    }

    public final qin x(Class cls) {
        return new qin(q(new f5e(cls)), new f5e(cls), (byte) 0);
    }

    public final qin y(qgn qgnVar) {
        return new qin(this, new j5e(qgnVar), (byte) 1);
    }

    public final jjn z(Object obj, ga3 ga3Var) {
        return new jjn(this, new j5e(obj), ga3Var);
    }
}
