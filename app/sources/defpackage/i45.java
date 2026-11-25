package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i45 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rgv c;
    public final /* synthetic */ gh5 d;

    public /* synthetic */ i45(gh5 gh5Var, rgv rgvVar) {
        this.b = (byte) 2;
        this.d = gh5Var;
        this.c = rgvVar;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0165  */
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
        kfv kfvVar;
        sfl sflVarC;
        kfv kfvVar2;
        sfl sflVarC2;
        byte b = this.b;
        rgv rgvVar = this.c;
        gh5 gh5Var = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cm60.d(rgvVar, gh5Var, (rk5) obj, p45.i0(49));
                break;
            case 1:
                ((Integer) obj2).getClass();
                eg4.c(rgvVar, gh5Var, (rk5) obj, p45.i0(49));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b2 = 1;
                byte b3 = 0;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gh5Var.invoke(wceVar, 0);
                    if (rgvVar.i() && ((Boolean) ((nqw) rgvVar.i).getValue()).booleanValue()) {
                        lfv lfvVarH = rgvVar.h();
                        if (lfvVarH == null ? true : Intrinsics.f(lfvVarH.a, lfvVarH.b)) {
                            wceVar.F0(2013602667);
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-1736224054);
                            lfv lfvVarH2 = rgvVar.h();
                            if (lfvVarH2 == null) {
                                wceVar.F0(2011629175);
                                wceVar.w(false);
                            } else {
                                wceVar.F0(2011629176);
                                wceVar.F0(-1736222526);
                                List listJ = iz4.j(Boolean.TRUE, Boolean.FALSE);
                                int size = listJ.size();
                                int i = 0;
                                while (i < size) {
                                    boolean zBooleanValue = ((Boolean) listJ.get(i)).booleanValue();
                                    boolean zI = wceVar.i(zBooleanValue);
                                    Object objO0 = wceVar.o0();
                                    pk5 pk5Var = qk5.a;
                                    if (zI || objO0 == pk5Var) {
                                        objO0 = new qgv(zBooleanValue, rgvVar);
                                        wceVar.R0(objO0);
                                    }
                                    aky akyVar = (aky) objO0;
                                    boolean zI2 = wceVar.i(zBooleanValue);
                                    Object objO1 = wceVar.o0();
                                    if (zI2 || objO1 == pk5Var) {
                                        objO1 = zBooleanValue ? new ofv(rgvVar, b2) : new ofv(rgvVar, b3);
                                        wceVar.R0(objO1);
                                    }
                                    Function0 function0 = (Function0) objO1;
                                    fat fatVar = zBooleanValue ? lfvVarH2.a.a : lfvVarH2.b.a;
                                    float fA = 0.0f;
                                    if (zBooleanValue) {
                                        lfv lfvVarH3 = rgvVar.h();
                                        if (lfvVarH3 != null && (sflVarC2 = rgvVar.c((kfvVar2 = lfvVarH3.a))) != null) {
                                            int i2 = kfvVar2.b;
                                            eny enyVar = (eny) sflVarC2.c.invoke();
                                            if (enyVar != null) {
                                                fA = cny.a(enyVar, i2);
                                            }
                                        }
                                    } else {
                                        lfv lfvVarH4 = rgvVar.h();
                                        if (lfvVarH4 != null && (sflVarC = rgvVar.c((kfvVar = lfvVarH4.b))) != null) {
                                            int i3 = kfvVar.b;
                                            eny enyVar2 = (eny) sflVarC.c.invoke();
                                            if (enyVar2 != null) {
                                                fA = cny.a(enyVar2, i3);
                                            }
                                        }
                                    }
                                    float f = fA;
                                    fat fatVar2 = fatVar;
                                    sfv sfvVar = new sfv(function0);
                                    boolean z = lfvVarH2.c;
                                    boolean zJ = wceVar.j(akyVar);
                                    Object objO2 = wceVar.o0();
                                    if (zJ || objO2 == pk5Var) {
                                        objO2 = new rfv(akyVar, b3);
                                        wceVar.R0(objO2);
                                    }
                                    coj.p(sfvVar, zBooleanValue, fatVar2, z, 0L, f, owx.a(l7l.b, akyVar, (PointerInputEventHandler) objO2), wceVar, 0);
                                    i++;
                                    b2 = 1;
                                }
                                wceVar.w(false);
                                wceVar.w(false);
                            }
                            wceVar.w(false);
                        }
                    } else {
                        wceVar.F0(2013602667);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ i45(rgv rgvVar, gh5 gh5Var, int i, byte b) {
        this.b = b;
        this.c = rgvVar;
        this.d = gh5Var;
    }
}
