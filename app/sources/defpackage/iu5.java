package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iu5 extends sm3 {
    public final im3 u;

    public iu5(int i, im3 im3Var, Function1 function1) {
        super(i, function1);
        this.u = im3Var;
        if (im3Var == im3.SUSPEND) {
            bwm.t("This implementation does not support suspension for senders, use ", tos.a.b(sm3.class).A(), " instead");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        wg3.l(d6e.h(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    public final Object M(Object obj, boolean z) {
        th4 th4Var;
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionC;
        if (this.u == im3.DROP_LATEST) {
            Object objMo44trySendJP2dKIU = super.mo44trySendJP2dKIU(obj);
            if (!(objMo44trySendJP2dKIU instanceof rh4) || (objMo44trySendJP2dKIU instanceof qh4)) {
                return objMo44trySendJP2dKIU;
            }
            if (!z || (function1 = this.c) == null || (undeliveredElementExceptionC = rzi.C(function1, obj, null)) == null) {
                return Unit.a;
            }
            throw undeliveredElementExceptionC;
        }
        Object obj2 = um3.d;
        th4 th4Var2 = (th4) sm3.i.get(this);
        while (true) {
            long andIncrement = sm3.e.getAndIncrement(this);
            long j = andIncrement & 1152921504606846975L;
            boolean zV = this.v(andIncrement, false);
            int i = um3.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (th4Var2.e != j3) {
                th4 th4VarI = this.i(j3, th4Var2);
                if (th4VarI != null) {
                    th4Var = th4VarI;
                } else if (zV) {
                    return new qh4(this.q());
                }
            } else {
                th4Var = th4Var2;
            }
            int iJ = this.J(th4Var, i2, obj, j, obj2, zV);
            th4Var2 = th4Var;
            if (iJ == 0) {
                th4Var2.b();
                return Unit.a;
            }
            if (iJ == 1) {
                return Unit.a;
            }
            if (iJ == 2) {
                if (zV) {
                    th4Var2.i();
                    return new qh4(this.q());
                }
                hq20 hq20Var = obj2 instanceof hq20 ? (hq20) obj2 : null;
                if (hq20Var != null) {
                    hq20Var.b(th4Var2, i2 + i);
                }
                this.f((th4Var2.e * j2) + ((long) i2));
                return Unit.a;
            }
            if (iJ == 3) {
                k530.f("unexpected");
                return null;
            }
            if (iJ == 4) {
                if (j < this.p()) {
                    th4Var2.b();
                }
                return new qh4(this.q());
            }
            if (iJ == 5) {
                th4Var2.b();
            }
            this = this;
            obj = obj;
        }
    }

    @Override // defpackage.sm3, defpackage.yiv
    public final Object send(Object obj, Continuation continuation) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        if (!(M(obj, true) instanceof qh4)) {
            return Unit.a;
        }
        Function1 function1 = this.c;
        if (function1 == null || (undeliveredElementExceptionC = rzi.C(function1, obj, null)) == null) {
            throw q();
        }
        lza.a(undeliveredElementExceptionC, q());
        throw undeliveredElementExceptionC;
    }

    @Override // defpackage.sm3, defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo44trySendJP2dKIU(Object obj) {
        return M(obj, false);
    }

    @Override // defpackage.sm3
    public final boolean x() {
        return this.u == im3.DROP_OLDEST;
    }
}
