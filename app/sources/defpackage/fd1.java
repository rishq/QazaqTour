package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fd1 extends unh implements Function2 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ o7l i;
    public final /* synthetic */ gh5 j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(uhl uhlVar, x76 x76Var, Function0 function0, o7l o7lVar, gh5 gh5Var, gh5 gh5Var2) {
        super(2);
        this.k = uhlVar;
        this.l = x76Var;
        this.m = function0;
        this.i = o7lVar;
        this.j = gh5Var;
        this.n = gh5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:15:0x006d  */
    /* JADX WARN: Code duplicated, block: B:18:0x009b  */
    /* JADX WARN: Code duplicated, block: B:19:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00eb  */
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
        wce wceVar;
        n030 n030Var;
        g76 g76VarB;
        Object objO0;
        pk5 pk5Var;
        byte b;
        vuh vuhVar;
        boolean zH;
        Object objO1;
        byte b2 = this.h;
        Object obj3 = this.n;
        Object obj4 = this.k;
        Object obj5 = this.l;
        switch (b2) {
            case 0:
                ((Number) obj2).intValue();
                zhl zhlVar = (zhl) obj4;
                ipa ipaVar = (ipa) obj5;
                w1b w1bVar = (w1b) this.m;
                String str = (String) obj3;
                int iI0 = p45.i0(1572871);
                j740.c(zhlVar, this.i, ipaVar, w1bVar, str, this.j, (rk5) obj, iI0);
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                x76 x76Var = (x76) obj5;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    wce wceVar2 = (wce) rk5Var;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        ((uhl) obj4).setValue(Unit.a);
                        x76Var.getClass();
                        x76Var.c();
                        wceVar = (wce) rk5Var;
                        wceVar.F0(-518348833);
                        n030Var = x76Var.b;
                        if (n030Var == null) {
                            n030Var = new n030(x76Var);
                            x76Var.b = n030Var;
                        }
                        x76 x76Var2 = (x76) n030Var.b;
                        g76 g76VarB2 = x76Var2.b();
                        g76VarB = x76Var2.b();
                        o7l o7lVarT = phw.t(l7l.b, 74.0f, 0.0f, 2);
                        objO0 = wceVar.o0();
                        pk5Var = qk5.a;
                        if (objO0 == pk5Var) {
                            objO0 = f6.E;
                            wceVar.R0(objO0);
                        }
                        o7l o7lVarA = x76.a(o7lVarT, g76VarB, (Function1) objO0);
                        b = 0;
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarA);
                        jk5.j0.getClass();
                        vuhVar = ik5.b;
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
                        this.j.invoke(fk3.a, wceVar, 6);
                        wceVar.w(true);
                        ofj ofjVar = al6.h;
                        j42 j42Var = new j42(y29.A, true, new b31((byte) 25));
                        zH = wceVar.h(g76VarB);
                        objO1 = wceVar.o0();
                        if (zH || objO1 == pk5Var) {
                            objO1 = new ek7(g76VarB, b);
                            wceVar.R0(objO1);
                        }
                        c5q.g(x76.a(this.i, g76VarB2, (Function1) objO1), ofjVar, j42Var, null, 0, 0, szr.K(-1022059564, wceVar, new fk7((gh5) obj3, b)), wceVar, 1572912, 56);
                        wceVar.w(false);
                    }
                } else {
                    ((uhl) obj4).setValue(Unit.a);
                    x76Var.getClass();
                    x76Var.c();
                    wceVar = (wce) rk5Var;
                    wceVar.F0(-518348833);
                    n030Var = x76Var.b;
                    if (n030Var == null) {
                        n030Var = new n030(x76Var);
                        x76Var.b = n030Var;
                    }
                    x76 x76Var3 = (x76) n030Var.b;
                    g76 g76VarB3 = x76Var3.b();
                    g76VarB = x76Var3.b();
                    o7l o7lVarT2 = phw.t(l7l.b, 74.0f, 0.0f, 2);
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = f6.E;
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarA2 = x76.a(o7lVarT2, g76VarB, (Function1) objO0);
                    b = 0;
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarA2);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, ik5.g);
                    h7z.f(wceVar, q2qVarP2, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF2, ik5.d);
                    this.j.invoke(fk3.a, wceVar, 6);
                    wceVar.w(true);
                    ofj ofjVar2 = al6.h;
                    j42 j42Var2 = new j42(y29.A, true, new b31((byte) 25));
                    zH = wceVar.h(g76VarB);
                    objO1 = wceVar.o0();
                    if (zH) {
                        objO1 = new ek7(g76VarB, b);
                        wceVar.R0(objO1);
                    } else {
                        objO1 = new ek7(g76VarB, b);
                        wceVar.R0(objO1);
                    }
                    c5q.g(x76.a(this.i, g76VarB3, (Function1) objO1), ofjVar2, j42Var2, null, 0, 0, szr.K(-1022059564, wceVar, new fk7((gh5) obj3, b)), wceVar, 1572912, 56);
                    wceVar.w(false);
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(zhl zhlVar, o7l o7lVar, ipa ipaVar, w1b w1bVar, String str, gh5 gh5Var, int i) {
        super(2);
        this.k = zhlVar;
        this.i = o7lVar;
        this.l = ipaVar;
        this.m = w1bVar;
        this.n = str;
        this.j = gh5Var;
    }
}
