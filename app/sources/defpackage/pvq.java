package defpackage;

import android.database.SQLException;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pvq implements un00, xyr {
    public final ir5 a;
    public final i36 b;
    public final boolean c;
    public final x42 d;
    public volatile boolean e;

    public pvq(ir5 ir5Var, i36 i36Var, boolean z) {
        ir5Var.getClass();
        this.a = ir5Var;
        this.b = i36Var;
        this.c = z;
        this.d = new x42();
    }

    @Override // defpackage.un00
    public final Object a(tn00 tn00Var, Function2 function2, lwx lwxVar) {
        if (this.e) {
            szi.a0(21, "Connection is recycled");
            throw null;
        }
        u06 u06Var = (u06) lwxVar.getContext().get(this.a);
        if (u06Var != null && u06Var.c == this) {
            return g(tn00Var, function2, lwxVar);
        }
        szi.a0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.hvq
    public final Object b(String str, Function1 function1, yk6 yk6Var) {
        ovq ovqVar;
        i36 i36Var;
        if (yk6Var instanceof ovq) {
            ovqVar = (ovq) yk6Var;
            int i = ovqVar.m;
            if ((i & Level.ALL_INT) != 0) {
                ovqVar.m = i - Level.ALL_INT;
            } else {
                ovqVar = new ovq(this, yk6Var);
            }
        } else {
            ovqVar = new ovq(this, yk6Var);
        }
        Object obj = ovqVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ovqVar.m;
        if (i2 == 0) {
            hzg.W(obj);
            if (this.e) {
                szi.a0(21, "Connection is recycled");
                throw null;
            }
            u06 u06Var = (u06) ovqVar.getContext().get(this.a);
            if (u06Var == null || u06Var.c != this) {
                szi.a0(21, "Attempted to use connection on a different coroutine");
                throw null;
            }
            i36Var = this.b;
            ovqVar.h = str;
            ovqVar.i = function1;
            ovqVar.j = i36Var;
            ovqVar.m = 1;
            if (i36Var.c.a(ovqVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i36 i36Var2 = ovqVar.j;
            function1 = ovqVar.i;
            String str2 = ovqVar.h;
            hzg.W(obj);
            i36Var = i36Var2;
            str = str2;
        }
        try {
            ivq ivqVar = new ivq(this, this.b.i1(str));
            try {
                Object objInvoke = function1.invoke(ivqVar);
                sm30.p(ivqVar, null);
                i36Var.c(null);
                return objInvoke;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    sm30.p(ivqVar, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            i36Var.c(null);
            throw th3;
        }
    }

    @Override // defpackage.un00
    public final Boolean c(Continuation continuation) {
        if (this.e) {
            szi.a0(21, "Connection is recycled");
            throw null;
        }
        u06 u06Var = (u06) continuation.getContext().get(this.a);
        if (u06Var != null && u06Var.c == this) {
            return Boolean.valueOf(!this.d.isEmpty() || this.b.b.X0());
        }
        szi.a0(21, "Attempted to use connection on a different coroutine");
        throw null;
    }

    @Override // defpackage.xyr
    public final ofu d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(tn00 tn00Var, yk6 yk6Var) {
        lvq lvqVar;
        i36 i36Var;
        x42 x42Var = this.d;
        if (yk6Var instanceof lvq) {
            lvqVar = (lvq) yk6Var;
            int i = lvqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                lvqVar.l = i - Level.ALL_INT;
            } else {
                lvqVar = new lvq(this, yk6Var);
            }
        } else {
            lvqVar = new lvq(this, yk6Var);
        }
        Object obj = lvqVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lvqVar.l;
        i36 i36Var2 = this.b;
        if (i2 == 0) {
            hzg.W(obj);
            lvqVar.h = tn00Var;
            lvqVar.i = i36Var2;
            lvqVar.l = 1;
            if (i36Var2.c.a(lvqVar) == vo6Var) {
                return vo6Var;
            }
            i36Var = i36Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i36 i36Var3 = lvqVar.i;
            tn00 tn00Var2 = lvqVar.h;
            hzg.W(obj);
            i36Var = i36Var3;
            tn00Var = tn00Var2;
        }
        try {
            int i3 = x42Var.d;
            if (x42Var.isEmpty()) {
                int i4 = kvq.a[tn00Var.ordinal()];
                if (i4 == 1) {
                    p2j.K(i36Var2, "BEGIN DEFERRED TRANSACTION");
                } else if (i4 == 2) {
                    p2j.K(i36Var2, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    p2j.K(i36Var2, "BEGIN EXCLUSIVE TRANSACTION");
                }
            } else {
                p2j.K(i36Var2, "SAVEPOINT '" + i3 + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            x42Var.addLast(new jvq(i3));
            Unit unit = Unit.a;
            i36Var.c(null);
            return unit;
        } catch (Throwable th) {
            i36Var.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object f(boolean z, yk6 yk6Var) {
        mvq mvqVar;
        i36 i36Var;
        x42 x42Var = this.d;
        if (yk6Var instanceof mvq) {
            mvqVar = (mvq) yk6Var;
            int i = mvqVar.l;
            if ((i & Level.ALL_INT) != 0) {
                mvqVar.l = i - Level.ALL_INT;
            } else {
                mvqVar = new mvq(this, yk6Var);
            }
        } else {
            mvqVar = new mvq(this, yk6Var);
        }
        Object obj = mvqVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mvqVar.l;
        i36 i36Var2 = this.b;
        if (i2 == 0) {
            hzg.W(obj);
            mvqVar.i = i36Var2;
            mvqVar.h = z;
            mvqVar.l = 1;
            if (i36Var2.c.a(mvqVar) == vo6Var) {
                return vo6Var;
            }
            i36Var = i36Var2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = mvqVar.h;
            i36Var = mvqVar.i;
            hzg.W(obj);
        }
        try {
            if (x42Var.isEmpty()) {
                throw new IllegalStateException("Not in a transaction");
            }
            jvq jvqVar = (jvq) oz4.C(x42Var);
            if (z) {
                jvqVar.getClass();
                if (x42Var.isEmpty()) {
                    p2j.K(i36Var2, "END TRANSACTION");
                } else {
                    p2j.K(i36Var2, "RELEASE SAVEPOINT '" + jvqVar.a + CoreConstants.SINGLE_QUOTE_CHAR);
                }
            } else if (x42Var.isEmpty()) {
                p2j.K(i36Var2, "ROLLBACK TRANSACTION");
            } else {
                p2j.K(i36Var2, "ROLLBACK TRANSACTION TO SAVEPOINT '" + jvqVar.a + CoreConstants.SINGLE_QUOTE_CHAR);
            }
            Unit unit = Unit.a;
            i36Var.c(null);
            return unit;
        } catch (Throwable th) {
            i36Var.c(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    public final Object g(tn00 tn00Var, Function2 function2, yk6 yk6Var) throws Throwable {
        nvq nvqVar;
        SQLException e;
        Throwable th;
        if (yk6Var instanceof nvq) {
            nvqVar = (nvq) yk6Var;
            int i = nvqVar.m;
            if ((i & Level.ALL_INT) != 0) {
                nvqVar.m = i - Level.ALL_INT;
            } else {
                nvqVar = new nvq(this, yk6Var);
            }
        } else {
            nvqVar = new nvq(this, yk6Var);
        }
        Object objInvoke = nvqVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nvqVar.m;
        boolean z = true;
        try {
            if (i2 == 0) {
                hzg.W(objInvoke);
                if (tn00Var == null) {
                    tn00Var = tn00.DEFERRED;
                }
                nvqVar.h = function2;
                nvqVar.m = 1;
                if (e(tn00Var, nvqVar) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 == 1) {
                function2 = (Function2) nvqVar.h;
                hzg.W(objInvoke);
            } else {
                if (i2 != 2) {
                    if (i2 == 3 || i2 == 4) {
                        Object obj = nvqVar.h;
                        hzg.W(objInvoke);
                        return obj;
                    }
                    if (i2 != 5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = nvqVar.i;
                    th = (Throwable) nvqVar.h;
                    try {
                        hzg.W(objInvoke);
                        throw th;
                    } catch (SQLException e2) {
                        e = e2;
                        if (th != null) {
                            throw e;
                        }
                        lza.a(th, e);
                        throw th;
                    }
                }
                z = nvqVar.j;
                hzg.W(objInvoke);
            }
            nvqVar.h = objInvoke;
            nvqVar.m = 3;
            this = f(z, nvqVar);
            if (this != vo6Var) {
                return vo6Var;
            }
            return objInvoke;
            cqp cqpVar = new cqp(this, (byte) 1);
            nvqVar.h = null;
            nvqVar.j = true;
            nvqVar.m = 2;
            objInvoke = function2.invoke(cqpVar, nvqVar);
            if (objInvoke != vo6Var) {
                nvqVar.h = objInvoke;
                nvqVar.m = 3;
                this = f(z, nvqVar);
                if (this != vo6Var) {
                    return objInvoke;
                }
            }
            return vo6Var;
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                try {
                    nvqVar.h = th;
                    nvqVar.i = th3;
                    nvqVar.m = 5;
                    if (this.f(false, nvqVar) != vo6Var) {
                        throw th3;
                    }
                } catch (SQLException e3) {
                    e = e3;
                    th = th3;
                    if (th != null) {
                        throw e;
                    }
                    lza.a(th, e);
                    throw th;
                }
            }
        }
    }
}
