package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class xxh implements Function0 {
    public final /* synthetic */ byte b;
    public final byh c;

    public /* synthetic */ xxh(byh byhVar, byte b) {
        this.b = b;
        this.c = byhVar;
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
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        byh byhVar = this.c;
        switch (b) {
            case 0:
                g69 g69Var = g69.m;
                kuk.a.getClass();
                Function1 function1 = x4h.y;
                g69Var.getClass();
                List list = g69Var.a;
                y3n y3nVar = y3n.WHEN_GET_ALL_DESCRIPTORS;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                nv5 nv5Var = g69.c;
                if (g69Var.a(g69.l)) {
                    for (ckl cklVar : byhVar.h(g69Var, function1)) {
                        function1.invoke(cklVar);
                        do4 do4VarC = byhVar.c(cklVar, y3nVar);
                        if (do4VarC != null) {
                            linkedHashSet.add(do4VarC);
                        }
                    }
                }
                nv5 nv5Var2 = g69.c;
                if (g69Var.a(g69.i) && !list.contains(c69.a)) {
                    for (ckl cklVar2 : byhVar.i(g69Var, function1)) {
                        function1.invoke(cklVar2);
                        linkedHashSet.addAll(byhVar.b(cklVar2, y3nVar));
                    }
                }
                nv5 nv5Var3 = g69.c;
                if (g69Var.a(g69.j) && !list.contains(c69.a)) {
                    for (ckl cklVar3 : byhVar.o(g69Var)) {
                        function1.invoke(cklVar3);
                        linkedHashSet.addAll(byhVar.d(cklVar3, y3nVar));
                    }
                }
                return CollectionsKt.M0(linkedHashSet);
            case 1:
                return byhVar.k();
            case 2:
                return byhVar.i(g69.p, null);
            case 3:
                return byhVar.o(g69.q);
            default:
                return byhVar.h(g69.o, null);
        }
    }
}
