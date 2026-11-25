package defpackage;

import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class eg10 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UpgradeRequiredActivity c;

    public /* synthetic */ eg10(UpgradeRequiredActivity upgradeRequiredActivity, byte b) {
        this.b = b;
        this.c = upgradeRequiredActivity;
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
        UpgradeRequiredActivity upgradeRequiredActivity = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                int i = UpgradeRequiredActivity.d;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    upgradeRequiredActivity.s(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                int i2 = UpgradeRequiredActivity.d;
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    upgradeRequiredActivity.r(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                num.getClass();
                int i3 = UpgradeRequiredActivity.d;
                upgradeRequiredActivity.s(rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                int i4 = UpgradeRequiredActivity.d;
                upgradeRequiredActivity.r(rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ eg10(UpgradeRequiredActivity upgradeRequiredActivity, int i, byte b) {
        this.b = b;
        this.c = upgradeRequiredActivity;
    }
}
