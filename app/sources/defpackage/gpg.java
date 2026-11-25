package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gpg implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pog c;
    public final /* synthetic */ lrg d;

    public /* synthetic */ gpg(pog pogVar, lrg lrgVar, byte b) {
        this.b = b;
        this.c = pogVar;
        this.d = lrgVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = qk5.a;
        lrg lrgVar = this.d;
        Object[] objArr = 0;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = new bpy(R.string.challenges_leave_dialog_primary_cta);
                    o7l o7lVarE = phw.e(l7l.b, 1.0f);
                    pog pogVar = this.c;
                    boolean zJ = wceVar.j(pogVar) | wceVar.j(lrgVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == obj3) {
                        objO0 = new y2e((Object) pogVar, (Object) lrgVar, (byte) 18);
                        wceVar.R0(objO0);
                    }
                    jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarE, null, false, false, null, null, 0, 0, wceVar, 3120, 4080);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ss4 ss4Var = ss4.i;
                    cpy bpyVar2 = new bpy(R.string.challenges_leave_dialog_title);
                    cpy bpyVar3 = new bpy(R.string.challenges_leave_dialog_description);
                    pog pogVar2 = this.c;
                    Function2 function2K = szr.K(-2072861904, wceVar2, new gpg(pogVar2, lrgVar, objArr == true ? 1 : 0));
                    Function2 function2K2 = szr.K(2108494897, wceVar2, new wog(pogVar2, b2));
                    boolean zJ2 = wceVar2.j(pogVar2);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == obj3) {
                        Object sogVar = new sog(0, pogVar2, pog.class, "onLeaveChallengeCancel", "onLeaveChallengeCancel()V", 0, (byte) 8);
                        wceVar2.R0(sogVar);
                        objO1 = sogVar;
                    }
                    ss4Var.e(bpyVar2, null, bpyVar3, null, function2K, function2K2, null, (Function0) ((dfh) objO1), null, null, wceVar2, 221184, 0, 842);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
