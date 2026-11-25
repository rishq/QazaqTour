package defpackage;

import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k7m implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public /* synthetic */ k7m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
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
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        switch (b) {
            case 0:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                navigatorComposeFragment.s0().i(str, zBooleanValue);
                break;
            case 1:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.a0((rk5) obj, p45.i0(1));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    navigatorComposeFragment.a0(wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    navigatorComposeFragment.c0(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.c0((rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.e0((rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.W((rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.W((rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.W((rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.f0((rk5) obj, p45.i0(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.X((rk5) obj, p45.i0(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.T((rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.g0((rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.h0((rk5) obj, p45.i0(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.h0((rk5) obj, p45.i0(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.d0((rk5) obj, p45.i0(1));
                break;
            case 16:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    navigatorComposeFragment.a0(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            case 17:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    navigatorComposeFragment.c0(wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                break;
            case 18:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    navigatorComposeFragment.Z(navigatorComposeFragment.r0(), wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
            case 19:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    navigatorComposeFragment.Y(wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                break;
            case 20:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.Content((rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.Y((rk5) obj, p45.i0(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.V((rk5) obj, p45.i0(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                navigatorComposeFragment.b0((rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    navigatorComposeFragment.b0(wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ k7m(NavigatorComposeFragment navigatorComposeFragment, int i, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
    }
}
