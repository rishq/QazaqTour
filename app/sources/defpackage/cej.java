package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cej implements zdj {
    public final k98 a;

    public cej(k98 k98Var) {
        k98Var.getClass();
        this.a = k98Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(yk6 yk6Var) {
        aej aejVar;
        d0r d0rVar;
        if (yk6Var instanceof aej) {
            aejVar = (aej) yk6Var;
            int i = aejVar.k;
            if ((i & Level.ALL_INT) != 0) {
                aejVar.k = i - Level.ALL_INT;
            } else {
                aejVar = new aej(this, yk6Var);
            }
        } else {
            aejVar = new aej(this, yk6Var);
        }
        Object obj = aejVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aejVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            d0r d0rVar2 = new d0r("network_log_level");
            ycd data = this.a.getData();
            aejVar.h = d0rVar2;
            aejVar.k = 1;
            Object objM = cn3.M(data, aejVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
            obj = objM;
            d0rVar = d0rVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d0rVar = aejVar.h;
            hzg.W(obj);
        }
        Integer num = (Integer) ((ghl) obj).c(d0rVar);
        int value = qxm.BASIC.getValue();
        if (num != null && num.intValue() == value) {
            y.a("LogLevelWorker", "Overridden network log level: BASIC");
            return r4g.BASIC;
        }
        int value2 = qxm.DETAILED.getValue();
        if (num != null && num.intValue() == value2) {
            y.a("LogLevelWorker", "Overridden network log level: BODY");
            return r4g.BODY;
        }
        y.a("LogLevelWorker", "Default network log level: BASIC");
        return r4g.BASIC;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(r4g r4gVar, yk6 yk6Var) {
        bej bejVar;
        if (yk6Var instanceof bej) {
            bejVar = (bej) yk6Var;
            int i = bejVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bejVar.j = i - Level.ALL_INT;
            } else {
                bejVar = new bej(this, yk6Var);
            }
        } else {
            bejVar = new bej(this, yk6Var);
        }
        Object obj = bejVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bejVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            y.a("LogLevelWorker", "Setting network log level to " + r4gVar);
            snc sncVar = new snc((Object) new d0r("network_log_level"), (Object) r4gVar, continuation, (byte) 21);
            bejVar.j = 1;
            if (jq6.x(this.a, sncVar, bejVar) == vo6Var) {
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
