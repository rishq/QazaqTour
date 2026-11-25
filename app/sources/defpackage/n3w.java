package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n3w implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ fyv d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ gh5 f;
    public final /* synthetic */ gh5 g;

    public /* synthetic */ n3w(o7l o7lVar, gh5 gh5Var, fyv fyvVar, Function1 function1, gh5 gh5Var2) {
        this.c = o7lVar;
        this.f = gh5Var;
        this.d = fyvVar;
        this.e = function1;
        this.g = gh5Var2;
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, this.c);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    this.f.invoke(wceVar, 0);
                    fyv fyvVar = this.d;
                    if (fyvVar != null) {
                        wceVar.F0(-1302343070);
                        wceVar.A0(-1288936512, fyvVar);
                        fc3 fc3VarU = sao.U(false, false, wceVar, 54, 0);
                        boolean zH = wceVar.h(fc3VarU);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == qk5.a) {
                            objO0 = new o3w(fc3VarU, null, (byte) 0);
                            wceVar.R0(objO0);
                        }
                        isg.k(wceVar, fc3VarU, (Function2) objO0);
                        o2o.b(null, fc3VarU, false, false, this.e, szr.K(-1868707834, wceVar, new l9(this.g, (byte) 10)), wceVar, 196992, 9);
                        wceVar.w(false);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-1301700161);
                        wceVar.w(false);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e9j.v(this.c, this.d, this.e, this.f, this.g, (rk5) obj, p45.i0(27655));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ n3w(o7l o7lVar, fyv fyvVar, Function1 function1, gh5 gh5Var, gh5 gh5Var2, int i) {
        this.c = o7lVar;
        this.d = fyvVar;
        this.e = function1;
        this.f = gh5Var;
        this.g = gh5Var2;
    }
}
