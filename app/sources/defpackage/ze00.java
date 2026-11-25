package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ze00 implements g8e, kae, dce {
    public final g9e a;
    public final re00 b;
    public final yza c;
    public final n900 d;

    public ze00(g9e g9eVar, re00 re00Var, d9e d9eVar, yza yzaVar, n900 n900Var) {
        this.a = g9eVar;
        this.b = re00Var;
        this.c = yzaVar;
        this.d = n900Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.g8e
    public final Object a(doj dojVar, String str, int i, zae zaeVar, yk6 yk6Var) {
        ve00 ve00Var;
        Object objA;
        if (yk6Var instanceof ve00) {
            ve00Var = (ve00) yk6Var;
            int i2 = ve00Var.j;
            if ((i2 & Level.ALL_INT) != 0) {
                ve00Var.j = i2 - Level.ALL_INT;
            } else {
                ve00Var = new ve00(this, yk6Var);
            }
        } else {
            ve00Var = new ve00(this, yk6Var);
        }
        ve00 ve00Var2 = ve00Var;
        Object obj = ve00Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ve00Var2.j;
        byte b = 1;
        Continuation continuation = null;
        if (i3 == 0) {
            hzg.W(obj);
            wip wipVar = new wip(this, dojVar, str, i, zaeVar, null, (byte) 1);
            ue00 ue00Var = new ue00(this, continuation, b);
            ve00Var2.j = 1;
            objA = this.c.a(wipVar, ue00Var, ve00Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((h9e) objA) : new lyi(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.dce
    public final Object b(long j, Continuation continuation) {
        xe00 xe00Var;
        Object objA;
        if (continuation instanceof xe00) {
            xe00Var = (xe00) continuation;
            int i = xe00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                xe00Var.j = i - Level.ALL_INT;
            } else {
                xe00Var = new xe00(this, (yk6) continuation);
            }
        } else {
            xe00Var = new xe00(this, (yk6) continuation);
        }
        Object obj = xe00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xe00Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            Continuation continuation2 = null;
            t720 t720Var = new t720(this, j, continuation2, (byte) 1);
            ue00 ue00Var = new ue00(this, continuation2, (byte) 3);
            xe00Var.j = 1;
            objA = this.c.a(t720Var, ue00Var, xe00Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((le00) objA) : new lyi(thB);
    }

    @Override // defpackage.dce
    public final Object c(List list, Continuation continuation) {
        return new lyi(new UnsupportedOperationException("Get route tour not available for trail photos repository!"));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // defpackage.kae
    public final Object d(doj dojVar, String str, String str2, String str3, Integer num, zae zaeVar, yk6 yk6Var) {
        we00 we00Var;
        Object objA;
        if (yk6Var instanceof we00) {
            we00Var = (we00) yk6Var;
            int i = we00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                we00Var.j = i - Level.ALL_INT;
            } else {
                we00Var = new we00(this, yk6Var);
            }
        } else {
            we00Var = new we00(this, yk6Var);
        }
        we00 we00Var2 = we00Var;
        Object obj = we00Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = we00Var2.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            zip zipVar = new zip(this, dojVar, str, str2, str3, num, zaeVar, (Continuation) null);
            ue00 ue00Var = new ue00(this, continuation, (byte) 2);
            we00Var2.j = 1;
            objA = this.c.a(zipVar, ue00Var, we00Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((h9e) objA) : new lyi(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, yk6 yk6Var) {
        se00 se00Var;
        if (yk6Var instanceof se00) {
            se00Var = (se00) yk6Var;
            int i = se00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                se00Var.j = i - Level.ALL_INT;
            } else {
                se00Var = new se00(this, yk6Var);
            }
        } else {
            se00Var = new se00(this, yk6Var);
        }
        Object objZ0 = se00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = se00Var.j;
        if (i2 == 0) {
            hzg.W(objZ0);
            se00Var.j = 1;
            objZ0 = khg.z0(this.d.a, true, false, new f9s(j, (byte) 18), se00Var);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        o900 o900Var = (o900) objZ0;
        if (o900Var != null) {
            return new m900(o900Var.b);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object f(long j, Integer num, yk6 yk6Var) {
        te00 te00Var;
        Object objA;
        if (yk6Var instanceof te00) {
            te00Var = (te00) yk6Var;
            int i = te00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                te00Var.j = i - Level.ALL_INT;
            } else {
                te00Var = new te00(this, yk6Var);
            }
        } else {
            te00Var = new te00(this, yk6Var);
        }
        te00 te00Var2 = te00Var;
        Object obj = te00Var2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = te00Var2.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            yye yyeVar = new yye(this, j, num, null, (byte) 7);
            ue00 ue00Var = new ue00(this, continuation, (byte) 0);
            te00Var2.j = 1;
            objA = this.c.a(yyeVar, ue00Var, te00Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        return thB == null ? new oyi((qd00) objA) : new lyi(thB);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, long j2, yk6 yk6Var) {
        ye00 ye00Var;
        if (yk6Var instanceof ye00) {
            ye00Var = (ye00) yk6Var;
            int i = ye00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ye00Var.j = i - Level.ALL_INT;
            } else {
                ye00Var = new ye00(this, yk6Var);
            }
        } else {
            ye00Var = new ye00(this, yk6Var);
        }
        Object obj = ye00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ye00Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            o900 o900Var = new o900(j, j2);
            ye00Var.j = 1;
            n900 n900Var = this.d;
            if (khg.z0(n900Var.a, false, true, new mdw((Object) n900Var, (Object) o900Var, (byte) 29), ye00Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
