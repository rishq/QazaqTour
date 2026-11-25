package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u9t {
    public final ofy a;
    public final ykg b;

    public u9t(ofy ofyVar, ykg ykgVar) {
        ofyVar.getClass();
        this.a = ofyVar;
        this.b = ykgVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(f9t f9tVar, yk6 yk6Var) {
        t9t t9tVar;
        onx onxVar;
        if (yk6Var instanceof t9t) {
            t9tVar = (t9t) yk6Var;
            int i = t9tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                t9tVar.k = i - Level.ALL_INT;
            } else {
                t9tVar = new t9t(this, yk6Var);
            }
        } else {
            t9tVar = new t9t(this, yk6Var);
        }
        Object objF = t9tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t9tVar.k;
        if (i2 == 0) {
            hzg.W(objF);
            t9tVar.h = f9tVar;
            t9tVar.k = 1;
            objF = ((mgq) this.b.c).f(t9tVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f9tVar = t9tVar.h;
            hzg.W(objF);
        }
        List list = (List) objF;
        boolean zIsEmpty = list.isEmpty();
        ofy ofyVar = this.a;
        if (zIsEmpty) {
            onxVar = jnx.INSTANCE;
        } else {
            if (list.size() > 1) {
                tfj.h(ofyVar.a(), "RunPrePurchaseChecks", "User has multiple active subscriptions: " + list, null, null, null, 28);
                return deu.a;
            }
            onxVar = ((yd) CollectionsKt.U(list)).c;
        }
        boolean z = f9tVar.f;
        smx smxVar = f9tVar.c;
        boolean z2 = f9tVar.e;
        onx onxVar2 = f9tVar.b;
        nnx nnxVar = f9tVar.a;
        nnxVar.getClass();
        onxVar.getClass();
        if (!z && nnxVar.Z(onxVar) <= 0) {
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User already owns " + nnxVar, null, 12);
            return geu.a;
        }
        if (z && onxVar2.equals(nnxVar)) {
            onx.Companion.getClass();
            if (!(onxVar instanceof jnx)) {
                return vdu.a;
            }
            tfj.h(ofyVar.a(), "RunPrePurchaseChecks", "Server allows resume but no active store sub found", null, null, null, 28);
            return eeu.a;
        }
        onx.Companion.getClass();
        boolean zD = inx.d(onxVar2);
        xdu xduVar = xdu.a;
        if (zD || inx.d(onxVar)) {
            boolean z3 = f9tVar.d;
            boolean z4 = onxVar2 instanceof jnx;
            wdu wduVar = wdu.a;
            if (z4 && z2 && inx.d(onxVar) && nnxVar.Z(onxVar) > 0) {
                tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "Store sub is not registered on server, but can be upgraded to " + nnxVar, null, 12);
                return wduVar;
            }
            if (!z3) {
                tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User cannot upgrade to " + nnxVar, null, 12);
                return xduVar;
            }
            if (inx.d(onxVar2) && smxVar != smx.Android) {
                tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User can upgrade to " + nnxVar + " on another platform: " + smxVar, null, 12);
                return new ydu(smxVar);
            }
            if (!onxVar.equals(onxVar2) || smxVar != smx.Android || nnxVar.Z(onxVar) <= 0) {
                tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User cannot upgrade to " + nnxVar, null, 12);
                return xduVar;
            }
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User can upgrade to " + nnxVar + " on Android", null, 12);
            return wduVar;
        }
        if ((!z || nnxVar.Z(onxVar2) >= 0 || !inx.c(onxVar2)) && (!z || !inx.c(onxVar))) {
            if (z2) {
                tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User can purchase " + nnxVar, null, 12);
                return udu.a;
            }
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User cannot purchase " + nnxVar, null, 12);
            return xduVar;
        }
        tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User requested downgrade to " + nnxVar, null, 12);
        boolean z5 = onxVar2 instanceof jnx;
        tdu tduVar = tdu.a;
        if (z5 && z2 && inx.c(onxVar) && nnxVar.Z(onxVar) < 0) {
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "Store sub is not registered on server, but can be downgraded to " + nnxVar, null, 12);
            return tduVar;
        }
        if (inx.c(onxVar2) && smxVar != smx.Android) {
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User can downgrade to " + nnxVar + " on another platform: " + smxVar, null, 12);
            return new ydu(smxVar);
        }
        if (!onxVar.equals(onxVar2) || smxVar != smx.Android || nnxVar.Z(onxVar) >= 0) {
            tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User cannot downgrade to " + nnxVar, null, 12);
            return xduVar;
        }
        tfj.b(ofyVar.a(), "RunPrePurchaseChecks", "User can downgrade to " + nnxVar + " on Android", null, 12);
        return tduVar;
    }
}
