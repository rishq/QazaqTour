package defpackage;

import android.os.Handler;
import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s12 implements ju50 {
    public static s12 d;
    public float a;
    public Object b;
    public Object c;

    public static s12 d() {
        s12 s12Var = d;
        if (s12Var != null) {
            return s12Var;
        }
        s12 s12Var2 = new s12();
        s12Var2.a = 0.0f;
        d = s12Var2;
        return s12Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(yk6 yk6Var) throws Throwable {
        q12 q12Var;
        mil milVar;
        Throwable th;
        mil milVar2;
        if (yk6Var instanceof q12) {
            q12Var = (q12) yk6Var;
            int i = q12Var.k;
            if ((i & Level.ALL_INT) != 0) {
                q12Var.k = i - Level.ALL_INT;
            } else {
                q12Var = new q12(this, yk6Var);
            }
        } else {
            q12Var = new q12(this, yk6Var);
        }
        Object obj = q12Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q12Var.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                milVar = (oil) this.c;
                q12Var.h = milVar;
                q12Var.k = 1;
                if (milVar.a(q12Var) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                milVar2 = q12Var.h;
                try {
                    hzg.W(obj);
                    Unit unit = Unit.a;
                    milVar2.c(null);
                    return unit;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2.c(null);
                    throw th;
                }
            }
            mil milVar3 = q12Var.h;
            hzg.W(obj);
            milVar = milVar3;
            this.a = 100.0f;
            q12Var.h = milVar;
            q12Var.k = 2;
            if (((xs4) this.b).y(q12Var) != vo6Var) {
                milVar2 = milVar;
                Unit unit2 = Unit.a;
                milVar2.c(null);
                return unit2;
            }
            return vo6Var;
        } catch (Throwable th3) {
            mil milVar4 = milVar;
            th = th3;
            milVar2 = milVar4;
            milVar2.c(null);
            throw th;
        }
    }

    @Override // defpackage.ju50
    public void b(boolean z) {
        if (z) {
            ev50.f.getClass();
            ev50.b();
            return;
        }
        ev50.f.getClass();
        Handler handler = ev50.h;
        if (handler != null) {
            handler.removeCallbacks(ev50.j);
            ev50.h = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(float f, yk6 yk6Var) throws Throwable {
        r12 r12Var;
        mil milVar;
        mil milVar2;
        if (yk6Var instanceof r12) {
            r12Var = (r12) yk6Var;
            int i = r12Var.l;
            if ((i & Level.ALL_INT) != 0) {
                r12Var.l = i - Level.ALL_INT;
            } else {
                r12Var = new r12(this, yk6Var);
            }
        } else {
            r12Var = new r12(this, yk6Var);
        }
        Object obj = r12Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r12Var.l;
        try {
            try {
                if (i2 == 0) {
                    hzg.W(obj);
                    milVar = (oil) this.c;
                    r12Var.i = milVar;
                    r12Var.h = f;
                    r12Var.l = 1;
                    if (milVar.a(r12Var) != vo6Var) {
                    }
                    return vo6Var;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    milVar2 = r12Var.i;
                    try {
                        hzg.W(obj);
                        Unit unit = Unit.a;
                        milVar2.c(null);
                        return unit;
                    } catch (Throwable th) {
                        th = th;
                        milVar2.c(null);
                        throw th;
                    }
                }
                f = r12Var.h;
                mil milVar3 = r12Var.i;
                hzg.W(obj);
                milVar = milVar3;
                if (((xs4) this.b).y(r12Var) != vo6Var) {
                    milVar2 = milVar;
                    Unit unit2 = Unit.a;
                    milVar2.c(null);
                    return unit2;
                }
                return vo6Var;
            } catch (Throwable th2) {
                th = th2;
                milVar2 = milVar;
                milVar2.c(null);
                throw th;
            }
            this.a = f;
            r12Var.i = milVar;
            r12Var.h = f;
            r12Var.l = 2;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
