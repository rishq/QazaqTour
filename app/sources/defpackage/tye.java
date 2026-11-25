package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Set;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tye {
    public final rt60 a;

    public tye(rt60 rt60Var) {
        this.a = rt60Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(lqb lqbVar, Set set, yk6 yk6Var) {
        sye syeVar;
        if (yk6Var instanceof sye) {
            syeVar = (sye) yk6Var;
            int i = syeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                syeVar.j = i - Level.ALL_INT;
            } else {
                syeVar = new sye(this, yk6Var);
            }
        } else {
            syeVar = new sye(this, yk6Var);
        }
        Object objE = syeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = syeVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            if (set.isEmpty()) {
                return new qye(y9a.b);
            }
            psb psbVar = psb.MostPopular;
            uob uobVar = new uob(luv.b(new xnb(a.c(new wnb(set, vnb.Include)))));
            Set setA0 = w52.a0(new uqb[]{uqb.Id, uqb.Name, uqb.AvgRating, uqb.DifficultyRating, uqb.Length, uqb.PhotoUrl, uqb.VerifiedMapId});
            arb arbVar = new arb(psbVar, lqbVar, uobVar, new Integer(set.size()), luv.b(vqb.Trail), setA0, w52.a0(new zqb[]{zqb.SearchResults, zqb.Summary}), null, false, null, null, 16256);
            syeVar.j = 1;
            objE = this.a.E(arbVar, null, syeVar);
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
                return new qye(((eqb) fqbVar).a.a());
            }
            if (fqbVar instanceof dqb) {
                return pye.a;
            }
            if (fqbVar instanceof cqb) {
                return new oye(((cqb) fqbVar).a);
            }
        }
        k530.a();
        return null;
    }
}
