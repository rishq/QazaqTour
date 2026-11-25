package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j9t {
    public final ote a;

    public j9t(ote oteVar) {
        oteVar.getClass();
        this.a = oteVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(UpsellTrigger.GenericWithParams.ReiDiscountClaim reiDiscountClaim, yk6 yk6Var) {
        i9t i9tVar;
        Object obj;
        List list;
        if (yk6Var instanceof i9t) {
            i9tVar = (i9t) yk6Var;
            int i = i9tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                i9tVar.k = i - Level.ALL_INT;
            } else {
                i9tVar = new i9t(this, yk6Var);
            }
        } else {
            i9tVar = new i9t(this, yk6Var);
        }
        Object obj2 = i9tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = i9tVar.k;
        if (i2 == 0) {
            hzg.W(obj2);
            List list2 = reiDiscountClaim.b;
            i9tVar.h = list2;
            i9tVar.k = 1;
            Object objA = this.a.a(i9tVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            list = list2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = i9tVar.h;
            hzg.W(obj2);
            obj = ((gct) obj2).b;
        }
        ect ectVar = gct.c;
        if (obj instanceof fct) {
            obj = null;
        }
        cus cusVar = obj instanceof cus ? (cus) obj : null;
        return new ym10(list, cusVar != null ? cusVar.a() : null);
    }
}
