package defpackage;

import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oju implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ SavedActivity c;

    public /* synthetic */ oju(SavedActivity savedActivity) {
        this.b = (byte) 2;
        this.c = savedActivity;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        SavedActivity savedActivity = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                int i = SavedActivity.y1;
                savedActivity.V(rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                int i2 = SavedActivity.y1;
                savedActivity.V(rk5Var, p45.i0(1));
                break;
            default:
                int iIntValue = num.intValue();
                int i3 = SavedActivity.y1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    savedActivity.V(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ oju(SavedActivity savedActivity, int i, byte b) {
        this.b = b;
        this.c = savedActivity;
    }
}
