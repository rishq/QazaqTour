package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kt00 {
    public static final d0r c = new d0r("trip_assistant_beta_disclaimer_dismissed");
    public final k98 a;
    public final ofy b;

    public kt00(k98 k98Var, ofy ofyVar) {
        k98Var.getClass();
        ofyVar.getClass();
        this.a = k98Var;
        this.b = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object a(yk6 yk6Var) {
        ht00 ht00Var;
        if (yk6Var instanceof ht00) {
            ht00Var = (ht00) yk6Var;
            int i = ht00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                ht00Var.j = i - Level.ALL_INT;
            } else {
                ht00Var = new ht00(this, yk6Var);
            }
        } else {
            ht00Var = new ht00(this, yk6Var);
        }
        Object obj = ht00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ht00Var.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                lpn lpnVar = new lpn(2, continuation, (byte) 21);
                ht00Var.j = 1;
                Object objX = jq6.x(k98Var, lpnVar, ht00Var);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (Exception e) {
            tfj.k(this.b.a(), "TripAssistantBetaDisclaimer", "Failed to clear beta disclaimer dismissal from DataStore", e, null, null, 24);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        it00 it00Var;
        if (yk6Var instanceof it00) {
            it00Var = (it00) yk6Var;
            int i = it00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                it00Var.j = i - Level.ALL_INT;
            } else {
                it00Var = new it00(this, yk6Var);
            }
        } else {
            it00Var = new it00(this, yk6Var);
        }
        Object objM = it00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = it00Var.j;
        boolean zBooleanValue = false;
        try {
            if (i2 == 0) {
                hzg.W(objM);
                ycd data = this.a.getData();
                it00Var.j = 1;
                objM = cn3.M(data, it00Var);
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
            Boolean bool = (Boolean) ((ghl) objM).c(c);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } catch (Exception e) {
            tfj.k(this.b.a(), "TripAssistantBetaDisclaimer", "Failed to read beta disclaimer dismissal from DataStore", e, null, null, 24);
        }
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final Object c(yk6 yk6Var) {
        jt00 jt00Var;
        if (yk6Var instanceof jt00) {
            jt00Var = (jt00) yk6Var;
            int i = jt00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                jt00Var.j = i - Level.ALL_INT;
            } else {
                jt00Var = new jt00(this, yk6Var);
            }
        } else {
            jt00Var = new jt00(this, yk6Var);
        }
        Object obj = jt00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jt00Var.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                k98 k98Var = this.a;
                lpn lpnVar = new lpn(2, continuation, (byte) 22);
                jt00Var.j = 1;
                Object objX = jq6.x(k98Var, lpnVar, jt00Var);
                this = objX;
                if (objX == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                this = this;
            }
        } catch (Exception e) {
            tfj.k(this.b.a(), "TripAssistantBetaDisclaimer", "Failed to save beta disclaimer dismissal to DataStore", e, null, null, 24);
        }
        return Unit.a;
    }
}
