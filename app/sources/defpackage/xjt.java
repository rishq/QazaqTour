package defpackage;

import androidx.compose.foundation.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xjt extends unh implements Function2 {
    public final /* synthetic */ uhl h;
    public final /* synthetic */ x76 i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Integer k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ cpy m;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ Function0 p;
    public final /* synthetic */ Function0 q;
    public final /* synthetic */ int r;
    public final /* synthetic */ String s;
    public final /* synthetic */ Function0 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ String v;
    public final /* synthetic */ String w;
    public final /* synthetic */ y3e x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjt(uhl uhlVar, x76 x76Var, Function0 function0, Integer num, boolean z, cpy cpyVar, boolean z2, boolean z3, Function0 function1, Function0 function2, int i, String str, Function0 function3, String str2, String str3, String str4, y3e y3eVar) {
        super(2);
        this.h = uhlVar;
        this.i = x76Var;
        this.j = function0;
        this.k = num;
        this.l = z;
        this.m = cpyVar;
        this.n = z2;
        this.o = z3;
        this.p = function1;
        this.q = function2;
        this.r = i;
        this.s = str;
        this.t = function3;
        this.u = str2;
        this.v = str3;
        this.w = str4;
        this.x = y3eVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:20:0x00db  */
    /* JADX WARN: Code duplicated, block: B:21:0x00df  */
    /* JADX WARN: Code duplicated, block: B:24:0x0115  */
    /* JADX WARN: Code duplicated, block: B:27:0x0124  */
    /* JADX WARN: Code duplicated, block: B:28:0x0137  */
    /* JADX WARN: Code duplicated, block: B:32:0x0156  */
    /* JADX WARN: Code duplicated, block: B:35:0x0178  */
    /* JADX WARN: Code duplicated, block: B:36:0x018b  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0124, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0178, please report this as an issue */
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
        x76 x76Var;
        wce wceVar;
        n030 n030Var;
        g76 g76VarB;
        g76 g76VarB2;
        g76 g76VarB3;
        Object objO0;
        pk5 pk5Var;
        l7l l7lVar;
        boolean zH;
        Object objO1;
        vuh vuhVar;
        byte b;
        Object objO2;
        int i;
        o7l o7lVarT;
        boolean zH2;
        Object objO3;
        o7l o7lVarT2;
        boolean zH3;
        Object objO4;
        rk5 rk5Var = (rk5) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            wce wceVar2 = (wce) rk5Var;
            if (wceVar2.W()) {
                wceVar2.w0();
            } else {
                this.h.setValue(Unit.a);
                x76Var = this.i;
                x76Var.getClass();
                x76Var.c();
                wceVar = (wce) rk5Var;
                wceVar.F0(1007873149);
                n030Var = x76Var.b;
                if (n030Var == null) {
                    n030Var = new n030(x76Var);
                    x76Var.b = n030Var;
                }
                x76 x76Var2 = (x76) n030Var.b;
                g76VarB = x76Var2.b();
                g76VarB2 = x76Var2.b();
                g76 g76VarB4 = x76Var2.b();
                g76VarB3 = x76Var2.b();
                g76 g76VarB5 = x76Var2.b();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = mxn.A;
                    wceVar.R0(objO0);
                }
                l7lVar = l7l.b;
                egj.p(this.k, this.l, this.m, this.n, this.o, x76.a(l7lVar, g76VarB3, (Function1) objO0), this.p, this.q, this.r, wceVar, 0);
                zH = wceVar.h(g76VarB3);
                objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    objO1 = new ek7(g76VarB3, (byte) 2);
                    wceVar.R0(objO1);
                }
                o7l o7lVarA = x76.a(l7lVar, g76VarB5, (Function1) objO1);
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
                this.x.invoke(fk3.a, wceVar, 6);
                b = 1;
                wceVar.w(true);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = mxn.B;
                    wceVar.R0(objO2);
                }
                o7l o7lVarA2 = x76.a(l7lVar, g76VarB, (Function1) objO2);
                i = this.r;
                if (i >= 0) {
                    o7lVarT = e78.T(l7lVar, "trail_details_review_profile_photo_" + i);
                } else {
                    o7lVarT = l7lVar;
                }
                e9j.p(0, wceVar, o7lVarA2.d(o7lVarT), this.s, this.t);
                vlf vlfVar = vlf.u;
                zH2 = wceVar.h(g76VarB) | wceVar.h(g76VarB3);
                objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    objO3 = new pet(g76VarB, g76VarB3, b);
                    wceVar.R0(objO3);
                }
                o7l o7lVarC = b.c(x76.a(l7lVar, g76VarB2, (Function1) objO3), false, null, null, this.t, 15);
                if (i >= 0) {
                    o7lVarT2 = e78.T(l7lVar, "trail_details_review_name_" + i);
                } else {
                    o7lVarT2 = l7lVar;
                }
                vlfVar.I(dpy.f(this.u), o7lVarC.d(o7lVarT2), null, null, null, 2, 1, null, null, null, wceVar, 1769472, 0, 924);
                zH3 = wceVar.h(g76VarB2) | wceVar.h(g76VarB);
                objO4 = wceVar.o0();
                if (zH3 || objO4 == pk5Var) {
                    objO4 = new pet(g76VarB2, g76VarB, (byte) 2);
                    wceVar.R0(objO4);
                }
                egj.M(0, wceVar, x76.a(l7lVar, g76VarB4, (Function1) objO4), this.v, this.w);
                wceVar.w(false);
            }
        } else {
            this.h.setValue(Unit.a);
            x76Var = this.i;
            x76Var.getClass();
            x76Var.c();
            wceVar = (wce) rk5Var;
            wceVar.F0(1007873149);
            n030Var = x76Var.b;
            if (n030Var == null) {
                n030Var = new n030(x76Var);
                x76Var.b = n030Var;
            }
            x76 x76Var3 = (x76) n030Var.b;
            g76VarB = x76Var3.b();
            g76VarB2 = x76Var3.b();
            g76 g76VarB6 = x76Var3.b();
            g76VarB3 = x76Var3.b();
            g76 g76VarB7 = x76Var3.b();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = mxn.A;
                wceVar.R0(objO0);
            }
            l7lVar = l7l.b;
            egj.p(this.k, this.l, this.m, this.n, this.o, x76.a(l7lVar, g76VarB3, (Function1) objO0), this.p, this.q, this.r, wceVar, 0);
            zH = wceVar.h(g76VarB3);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new ek7(g76VarB3, (byte) 2);
                wceVar.R0(objO1);
            } else {
                objO1 = new ek7(g76VarB3, (byte) 2);
                wceVar.R0(objO1);
            }
            o7l o7lVarA3 = x76.a(l7lVar, g76VarB7, (Function1) objO1);
            mok mokVarC2 = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA3);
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
            this.x.invoke(fk3.a, wceVar, 6);
            b = 1;
            wceVar.w(true);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = mxn.B;
                wceVar.R0(objO2);
            }
            o7l o7lVarA4 = x76.a(l7lVar, g76VarB, (Function1) objO2);
            i = this.r;
            if (i >= 0) {
                o7lVarT = e78.T(l7lVar, "trail_details_review_profile_photo_" + i);
            } else {
                o7lVarT = l7lVar;
            }
            e9j.p(0, wceVar, o7lVarA4.d(o7lVarT), this.s, this.t);
            vlf vlfVar2 = vlf.u;
            zH2 = wceVar.h(g76VarB) | wceVar.h(g76VarB3);
            objO3 = wceVar.o0();
            if (zH2) {
                objO3 = new pet(g76VarB, g76VarB3, b);
                wceVar.R0(objO3);
            } else {
                objO3 = new pet(g76VarB, g76VarB3, b);
                wceVar.R0(objO3);
            }
            o7l o7lVarC2 = b.c(x76.a(l7lVar, g76VarB2, (Function1) objO3), false, null, null, this.t, 15);
            if (i >= 0) {
                o7lVarT2 = e78.T(l7lVar, "trail_details_review_name_" + i);
            } else {
                o7lVarT2 = l7lVar;
            }
            vlfVar2.I(dpy.f(this.u), o7lVarC2.d(o7lVarT2), null, null, null, 2, 1, null, null, null, wceVar, 1769472, 0, 924);
            zH3 = wceVar.h(g76VarB2) | wceVar.h(g76VarB);
            objO4 = wceVar.o0();
            if (zH3) {
                objO4 = new pet(g76VarB2, g76VarB, (byte) 2);
                wceVar.R0(objO4);
            } else {
                objO4 = new pet(g76VarB2, g76VarB, (byte) 2);
                wceVar.R0(objO4);
            }
            egj.M(0, wceVar, x76.a(l7lVar, g76VarB6, (Function1) objO4), this.v, this.w);
            wceVar.w(false);
        }
        return Unit.a;
    }
}
