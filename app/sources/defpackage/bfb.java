package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bfb {
    public final spv a;
    public final mpv b;
    public final io6 c;

    public bfb(spv spvVar, ecf ecfVar, mpv mpvVar, io6 io6Var) {
        spvVar.getClass();
        mpvVar.getClass();
        io6Var.getClass();
        this.a = spvVar;
        this.b = mpvVar;
        this.c = io6Var;
    }

    public static Object a(String str, String str2, Object obj) throws Throwable {
        Throwable thB = gct.b(obj);
        if (thB != null) {
            if (thB instanceof CancellationException) {
                throw thB;
            }
            y.b("ExploreLocationDeeplinkResolver", str + " error for " + str2, thB);
        }
        if (obj instanceof fct) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        yeb yebVar;
        yob yobVarA;
        if (yk6Var instanceof yeb) {
            yebVar = (yeb) yk6Var;
            int i = yebVar.l;
            if ((i & Level.ALL_INT) != 0) {
                yebVar.l = i - Level.ALL_INT;
            } else {
                yebVar = new yeb(this, yk6Var);
            }
        } else {
            yebVar = new yeb(this, yk6Var);
        }
        Object objD = yebVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yebVar.l;
        Object fctVar = null;
        try {
            if (i2 == 0) {
                hzg.W(objD);
                ect ectVar = gct.c;
                mpv mpvVar = this.b;
                yebVar.i = this;
                yebVar.h = j;
                yebVar.l = 1;
                objD = mpvVar.d(j, yebVar);
                if (objD == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = yebVar.h;
                this = yebVar.i;
                hzg.W(objD);
            }
            nfa.a aVar = (nfa.a) ((lbt) objD).b;
            if (aVar != null && (yobVarA = kfp.a(aVar)) != null) {
                fctVar = yobVarA.e;
            }
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        String strValueOf = String.valueOf(j);
        this.getClass();
        return a("parkLocationById", strValueOf, fctVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, yk6 yk6Var) {
        zeb zebVar;
        yob yobVarA;
        if (yk6Var instanceof zeb) {
            zebVar = (zeb) yk6Var;
            int i = zebVar.l;
            if ((i & Level.ALL_INT) != 0) {
                zebVar.l = i - Level.ALL_INT;
            } else {
                zebVar = new zeb(this, yk6Var);
            }
        } else {
            zebVar = new zeb(this, yk6Var);
        }
        Object objE = zebVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zebVar.l;
        Object fctVar = null;
        try {
            if (i2 == 0) {
                hzg.W(objE);
                ect ectVar = gct.c;
                mpv mpvVar = this.b;
                zebVar.h = str;
                zebVar.i = this;
                zebVar.l = 1;
                objE = mpvVar.e(str, zebVar);
                if (objE == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = zebVar.i;
                str = zebVar.h;
                hzg.W(objE);
            }
            nfa.a aVar = (nfa.a) ((lbt) objE).b;
            if (aVar != null && (yobVarA = kfp.a(aVar)) != null) {
                fctVar = yobVarA.e;
            }
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        this.getClass();
        return a("parkLocationBySlug", str, fctVar);
    }
}
