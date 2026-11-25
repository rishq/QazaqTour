package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nf9 {
    public static final d0r c = new d0r("DifficultyChips");
    public final k98 a;
    public final ofy b;

    public nf9(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        kf9 kf9Var;
        Object fctVar;
        if (yk6Var instanceof kf9) {
            kf9Var = (kf9) yk6Var;
            int i = kf9Var.j;
            if ((i & Level.ALL_INT) != 0) {
                kf9Var.j = i - Level.ALL_INT;
            } else {
                kf9Var = new kf9(this, yk6Var);
            }
        } else {
            kf9Var = new kf9(this, yk6Var);
        }
        Object objM = kf9Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kf9Var.j;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ect ectVar = gct.c;
                ycd data = this.a.getData();
                kf9Var.j = 1;
                objM = cn3.M(data, kf9Var);
                if (objM == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objM);
            }
            String str = (String) ((ghl) objM).c(c);
            if (str != null) {
                t8h t8hVar = u8h.d;
                fctVar = (if9) t8hVar.b(jq6.i0(t8hVar.b, tos.b(if9.class)), str);
            } else {
                fctVar = null;
            }
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            return null;
        }
        return fctVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(if9 if9Var, yk6 yk6Var) {
        lf9 lf9Var;
        Object fctVar;
        if (yk6Var instanceof lf9) {
            lf9Var = (lf9) yk6Var;
            int i = lf9Var.j;
            if ((i & Level.ALL_INT) != 0) {
                lf9Var.j = i - Level.ALL_INT;
            } else {
                lf9Var = new lf9(this, yk6Var);
            }
        } else {
            lf9Var = new lf9(this, yk6Var);
        }
        Object objX = lf9Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lf9Var.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objX);
                ect ectVar = gct.c;
                k98 k98Var = this.a;
                mf9 mf9Var = new mf9((Object) if9Var, continuation, (byte) 0);
                lf9Var.j = 1;
                objX = jq6.x(k98Var, mf9Var, lf9Var);
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objX);
            }
            fctVar = (ghl) objX;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.k(this.b.a(), "DifficultyChipsDataStoreRepositoryImpl", "Failed to save DifficultyChips to DataStore", thB, null, null, 24);
        }
        return Unit.a;
    }
}
