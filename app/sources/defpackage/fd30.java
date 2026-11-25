package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.util.network.NetworkDisconnectedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fd30 {
    public final xpv a;
    public final ic30 b;
    public final fe30 c;
    public final yza d;
    public final ofy e;

    public fd30(xpv xpvVar, ic30 ic30Var, fe30 fe30Var, yza yzaVar, ofy ofyVar) {
        xpvVar.getClass();
        ic30Var.getClass();
        fe30Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = xpvVar;
        this.b = ic30Var;
        this.c = fe30Var;
        this.d = yzaVar;
        this.e = ofyVar;
    }

    public static void c(laz lazVar, String str, Throwable th) {
        if (th instanceof NetworkDisconnectedException) {
            return;
        }
        tfj.k(lazVar.d, "YearInReviewRepository", "Failed to load Year in Review ".concat(str), th, null, null, 24);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(yk6 yk6Var) throws Exception {
        bd30 bd30Var;
        ofy ofyVar;
        aaz aazVar;
        els elsVar;
        laz lazVar;
        laz lazVar2;
        Object obj;
        els elsVar2;
        if (yk6Var instanceof bd30) {
            bd30Var = (bd30) yk6Var;
            int i = bd30Var.p;
            if ((i & Level.ALL_INT) != 0) {
                bd30Var.p = i - Level.ALL_INT;
            } else {
                bd30Var = new bd30(this, yk6Var);
            }
        } else {
            bd30Var = new bd30(this, yk6Var);
        }
        Object obj2 = bd30Var.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bd30Var.p;
        Object obj3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj2);
            daz dazVar = eaz.V0;
            pu10 pu10Var = new pu10((byte) 27);
            dazVar.getClass();
            aaz aazVar2 = new aaz("YearInReviewEntryCardFetch", null, pu10Var);
            ofyVar = this.e;
            ofyVar.f(aazVar2);
            try {
                laz lazVar3 = new laz(ofyVar, aazVar2);
                yza yzaVar = this.d;
                byte b = 0;
                cd30 cd30Var = new cd30(this, objArr2 == true ? 1 : 0, b);
                dd30 dd30Var = new dd30(this, objArr == true ? 1 : 0, b);
                bd30Var.h = elsVarC;
                bd30Var.i = ofyVar;
                bd30Var.j = aazVar2;
                bd30Var.k = lazVar3;
                bd30Var.l = lazVar3;
                bd30Var.m = elsVarC;
                bd30Var.p = 1;
                Object objA = yzaVar.a(cd30Var, dd30Var, bd30Var);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                elsVar = elsVarC;
                aazVar = aazVar2;
                lazVar = lazVar3;
                lazVar2 = lazVar;
                obj = objA;
                elsVar2 = elsVar;
            } catch (Exception e) {
                e = e;
                aazVar = aazVar2;
                ofyVar.e(aazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar2 = bd30Var.m;
            lazVar = bd30Var.l;
            lazVar2 = bd30Var.k;
            aazVar = bd30Var.j;
            ofyVar = bd30Var.i;
            elsVar = bd30Var.h;
            try {
                hzg.W(obj2);
                obj = ((gct) obj2).b;
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(aazVar);
                throw e;
            }
        }
        Throwable thB = gct.b(obj);
        if (thB != null) {
            c(lazVar, "getEntryCard", thB);
        }
        if (!(obj instanceof fct)) {
            obj3 = obj;
        }
        elsVar2.b = obj3;
        lazVar2.getClass();
        ofyVar.c(aazVar);
        return elsVar.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object b(yk6 yk6Var) throws Exception {
        ed30 ed30Var;
        ofy ofyVar;
        aaz aazVar;
        els elsVar;
        laz lazVar;
        laz lazVar2;
        Object obj;
        els elsVar2;
        if (yk6Var instanceof ed30) {
            ed30Var = (ed30) yk6Var;
            int i = ed30Var.p;
            if ((i & Level.ALL_INT) != 0) {
                ed30Var.p = i - Level.ALL_INT;
            } else {
                ed30Var = new ed30(this, yk6Var);
            }
        } else {
            ed30Var = new ed30(this, yk6Var);
        }
        Object obj2 = ed30Var.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ed30Var.p;
        byte b = 1;
        Object obj3 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i2 == 0) {
            els elsVarC = d6e.c(obj2);
            daz dazVar = eaz.V0;
            pu10 pu10Var = new pu10((byte) 26);
            dazVar.getClass();
            aaz aazVar2 = new aaz("YearInReviewSlidesFetch", null, pu10Var);
            ofyVar = this.e;
            ofyVar.f(aazVar2);
            try {
                laz lazVar3 = new laz(ofyVar, aazVar2);
                yza yzaVar = this.d;
                cd30 cd30Var = new cd30(this, objArr2 == true ? 1 : 0, b);
                dd30 dd30Var = new dd30(this, objArr == true ? 1 : 0, b);
                ed30Var.h = elsVarC;
                ed30Var.i = ofyVar;
                ed30Var.j = aazVar2;
                ed30Var.k = lazVar3;
                ed30Var.l = lazVar3;
                ed30Var.m = elsVarC;
                ed30Var.p = 1;
                Object objA = yzaVar.a(cd30Var, dd30Var, ed30Var);
                if (objA == vo6Var) {
                    return vo6Var;
                }
                elsVar = elsVarC;
                aazVar = aazVar2;
                lazVar = lazVar3;
                lazVar2 = lazVar;
                obj = objA;
                elsVar2 = elsVar;
            } catch (Exception e) {
                e = e;
                aazVar = aazVar2;
                ofyVar.e(aazVar);
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            elsVar2 = ed30Var.m;
            lazVar = ed30Var.l;
            lazVar2 = ed30Var.k;
            aazVar = ed30Var.j;
            ofyVar = ed30Var.i;
            elsVar = ed30Var.h;
            try {
                hzg.W(obj2);
                obj = ((gct) obj2).b;
            } catch (Exception e2) {
                e = e2;
                ofyVar.e(aazVar);
                throw e;
            }
        }
        ect ectVar = gct.c;
        if (!(obj instanceof fct)) {
            ee30 ee30Var = (ee30) obj;
            tfj.b(lazVar.d, "YearInReviewRepository", "Loaded " + ee30Var.d.size() + " slides for reel " + ee30Var.a, null, 12);
        }
        Throwable thB = gct.b(obj);
        if (thB != null) {
            c(lazVar, "getSlides", thB);
        }
        if (!(obj instanceof fct)) {
            obj3 = obj;
        }
        elsVar2.b = obj3;
        lazVar2.getClass();
        ofyVar.c(aazVar);
        return elsVar.b;
    }
}
