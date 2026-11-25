package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lu {
    public final LinkedHashMap a = new LinkedHashMap();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(lv20 lv20Var, long j, vie vieVar, my0 my0Var, yk6 yk6Var) {
        ku kuVar;
        if (yk6Var instanceof ku) {
            kuVar = (ku) yk6Var;
            int i = kuVar.l;
            if ((i & Level.ALL_INT) != 0) {
                kuVar.l = i - Level.ALL_INT;
            } else {
                kuVar = new ku(this, yk6Var);
            }
        } else {
            kuVar = new ku(this, yk6Var);
        }
        Object objR0 = kuVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kuVar.l;
        if (i2 == 0) {
            hzg.W(objR0);
            Long l = new Long(j);
            kuVar.h = lv20Var;
            kuVar.i = my0Var;
            kuVar.l = 1;
            objR0 = lv20Var.R0(l, vieVar, kuVar);
            if (objR0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            my0Var = kuVar.i;
            lv20Var = kuVar.h;
            hzg.W(objR0);
        }
        h50 h50Var = (h50) objR0;
        this.a.put(new d50(h50Var.b), my0Var);
        or20 or20Var = or20.Adding;
        lv20Var.C4(h50Var, or20Var);
        lv20Var.b1(h50Var, or20Var, gy0.Navigator);
        return h50Var;
    }
}
