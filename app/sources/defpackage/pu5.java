package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pu5 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;

    public /* synthetic */ pu5(cpy cpyVar, byte b) {
        this.b = b;
        this.c = cpyVar;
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
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    vlf.u.I(this.c, null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    vlf vlfVar = vlf.u;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    vlfVar.J(this.c, ut3.J0(o7lVarE, 0.0f, y29.E, 0.0f, 0.0f, 13), null, null, null, 2, 1, null, null, null, wceVar2, 1769472, 924);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    cpy cpyVar = this.c;
                    String strC = cpyVar.c(wceVar3, 0);
                    vlf vlfVar2 = vlf.u;
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 2.0f, 0.0f, 0.0f, 13);
                    boolean zH = wceVar3.h(strC);
                    Object objO0 = wceVar3.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new zac(strC, (byte) 18);
                        wceVar3.R0(objO0);
                    }
                    o7l o7lVarC = yhv.c(o7lVarJ0, false, (Function1) objO0);
                    mx8 mx8Var = zfx.a;
                    vlfVar2.I(cpyVar, o7lVarC, null, d29.d, uiy.Size100, 0, 0, null, null, null, wceVar3, 24576, 0, 996);
                } else {
                    wceVar3.w0();
                }
                break;
            default:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    e78.d(wceVar4, phw.g(l7lVar, y29.C));
                    vlf vlfVar3 = vlf.u;
                    tiy tiyVar = tiy.Size100;
                    mx8 mx8Var2 = zfx.a;
                    vlfVar3.C(this.c, tiyVar, null, null, null, o29.d, 0, 0, null, wceVar4, 48, 0, 988);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
        }
        return Unit.a;
    }
}
