package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dc1 extends unh implements y3e {
    public final /* synthetic */ SnapshotStateList h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ qc1 j;
    public final /* synthetic */ gh5 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(SnapshotStateList snapshotStateList, Object obj, qc1 qc1Var, gh5 gh5Var) {
        super(3);
        this.h = snapshotStateList;
        this.i = obj;
        this.j = qc1Var;
        this.k = gh5Var;
    }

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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        od1 od1Var = (od1) obj;
        rk5 rk5Var = (rk5) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(od1Var) : ((wce) rk5Var).j(od1Var) ? 4 : 2;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.h;
            boolean zH = wceVar.h(snapshotStateList);
            Object obj4 = this.i;
            boolean zJ = zH | wceVar.j(obj4);
            qc1 qc1Var = this.j;
            boolean zJ2 = zJ | wceVar.j(qc1Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ2 || objO0 == pk5Var) {
                objO0 = new cc1(snapshotStateList, obj4, qc1Var, (byte) 0);
                wceVar.R0(objO0);
            }
            isg.f(od1Var, (Function1) objO0, wceVar);
            nhl nhlVar = qc1Var.e;
            od1Var.getClass();
            nhlVar.l(obj4, ((pd1) od1Var).b);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ic1(od1Var);
                wceVar.R0(objO1);
            }
            this.k.invoke((ic1) objO1, obj4, wceVar, 0);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
