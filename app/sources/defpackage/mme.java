package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mme {
    public final rt60 a;

    public mme(rt60 rt60Var) {
        this.a = rt60Var;
    }

    public static /* synthetic */ Object b(mme mmeVar, kqb kqbVar, Long l, Integer num, yk6 yk6Var, int i) {
        if ((i & 2) != 0) {
            l = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        return mmeVar.a(kqbVar, l, num, yk6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(kqb kqbVar, Long l, Integer num, yk6 yk6Var) {
        lme lmeVar;
        if (yk6Var instanceof lme) {
            lmeVar = (lme) yk6Var;
            int i = lmeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lmeVar.j = i - Level.ALL_INT;
            } else {
                lmeVar = new lme(this, yk6Var);
            }
        } else {
            lmeVar = new lme(this, yk6Var);
        }
        Object objE = lmeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = lmeVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            arb arbVar = new arb(psb.MostPopular, kqbVar, new uob(l == null ? jaa.b : luv.b(new qnb(luv.b(new fsb(l.longValue())), pnb.Exclude))), num, luv.b(vqb.Poi), null, luv.b(zqb.SearchResults), null, false, null, null, 15776);
            lmeVar.j = 1;
            objE = this.a.E(arbVar, null, lmeVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        fqb fqbVar = (fqb) objE;
        if (fqbVar != null) {
            if (fqbVar instanceof eqb) {
                List list = ((eqb) fqbVar).a.i;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof wrb) {
                        arrayList.add(obj);
                    }
                }
                return new jme(arrayList);
            }
            if (fqbVar instanceof dqb) {
                return ime.a;
            }
            if (fqbVar instanceof cqb) {
                return new hme(((cqb) fqbVar).a);
            }
        }
        k530.a();
        return null;
    }
}
