package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qet extends unh implements Function2 {
    public final /* synthetic */ uhl h;
    public final /* synthetic */ x76 i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qet(uhl uhlVar, x76 x76Var, Function0 function0, String str, String str2) {
        super(2);
        this.h = uhlVar;
        this.i = x76Var;
        this.j = function0;
        this.k = str;
        this.l = str2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0071  */
    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    /* JADX WARN: Code duplicated, block: B:20:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:21:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:28:0x0144  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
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
        Object objO0;
        pk5 pk5Var;
        Object obj3;
        boolean zH;
        byte b;
        Object obj4;
        vuh vuhVar;
        boolean zH2;
        boolean z;
        Object obj5;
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
                wceVar.F0(174157551);
                n030Var = x76Var.b;
                if (n030Var == null) {
                    n030Var = new n030(x76Var);
                    x76Var.b = n030Var;
                }
                x76 x76Var2 = (x76) n030Var.b;
                g76VarB = x76Var2.b();
                g76 g76VarB3 = x76Var2.b();
                g76VarB2 = x76Var2.b();
                long jD = vy8.d.d(wceVar);
                ejs ejsVar = bb20.k;
                l7l l7lVar = l7l.b;
                o7l o7lVarR = phw.r(yg8.n(l7lVar, jD, ejsVar), 4.0f);
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                obj3 = objO0;
                if (objO0 == pk5Var) {
                    mxn mxnVar = mxn.z;
                    wceVar.R0(mxnVar);
                    obj3 = mxnVar;
                }
                e78.d(wceVar, x76.a(o7lVarR, g76VarB2, (Function1) obj3));
                zH = wceVar.h(g76VarB2);
                Object objO1 = wceVar.o0();
                b = 1;
                obj4 = objO1;
                if (zH || objO1 == pk5Var) {
                    ek7 ek7Var = new ek7(g76VarB2, b);
                    wceVar.R0(ek7Var);
                    obj4 = ek7Var;
                }
                o7l o7lVarA = x76.a(l7lVar, g76VarB, (Function1) obj4);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                vlf vlfVar = vlf.u;
                vlfVar.I(new bpy(R.string.review_reply_user), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
                apy apyVarF = dpy.f(this.l);
                mx8 mx8Var = zfx.a;
                vlfVar.I(apyVarF, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
                wceVar.w(true);
                zH2 = wceVar.h(g76VarB2) | wceVar.h(g76VarB);
                Object objO2 = wceVar.o0();
                if (!zH2 || objO2 == pk5Var) {
                    z = false;
                    pet petVar = new pet(g76VarB2, g76VarB, false ? 1 : 0);
                    wceVar.R0(petVar);
                    obj5 = petVar;
                } else {
                    z = false;
                    obj5 = objO2;
                }
                vlfVar.C(dpy.f(this.k), tiy.Size200, x76.a(l7lVar, g76VarB3, (Function1) obj5), null, null, null, 0, 0, null, wceVar, 48, 0, 1016);
                wceVar.w(z);
            }
        } else {
            this.h.setValue(Unit.a);
            x76Var = this.i;
            x76Var.getClass();
            x76Var.c();
            wceVar = (wce) rk5Var;
            wceVar.F0(174157551);
            n030Var = x76Var.b;
            if (n030Var == null) {
                n030Var = new n030(x76Var);
                x76Var.b = n030Var;
            }
            x76 x76Var3 = (x76) n030Var.b;
            g76VarB = x76Var3.b();
            g76 g76VarB4 = x76Var3.b();
            g76VarB2 = x76Var3.b();
            long jD2 = vy8.d.d(wceVar);
            ejs ejsVar2 = bb20.k;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarR2 = phw.r(yg8.n(l7lVar2, jD2, ejsVar2), 4.0f);
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            obj3 = objO0;
            if (objO0 == pk5Var) {
                mxn mxnVar2 = mxn.z;
                wceVar.R0(mxnVar2);
                obj3 = mxnVar2;
            }
            e78.d(wceVar, x76.a(o7lVarR2, g76VarB2, (Function1) obj3));
            zH = wceVar.h(g76VarB2);
            Object objO3 = wceVar.o0();
            b = 1;
            obj4 = objO3;
            if (zH) {
                ek7 ek7Var2 = new ek7(g76VarB2, b);
                wceVar.R0(ek7Var2);
                obj4 = ek7Var2;
            } else {
                ek7 ek7Var3 = new ek7(g76VarB2, b);
                wceVar.R0(ek7Var3);
                obj4 = ek7Var3;
            }
            o7l o7lVarA2 = x76.a(l7lVar2, g76VarB, (Function1) obj4);
            idu iduVarA2 = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            h7z.f(wceVar, iduVarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            vlf vlfVar2 = vlf.u;
            vlfVar2.I(new bpy(R.string.review_reply_user), null, null, null, null, 0, 0, null, null, null, wceVar, 0, 0, 1022);
            apy apyVarF2 = dpy.f(this.l);
            mx8 mx8Var2 = zfx.a;
            vlfVar2.I(apyVarF2, null, null, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1014);
            wceVar.w(true);
            zH2 = wceVar.h(g76VarB2) | wceVar.h(g76VarB);
            Object objO4 = wceVar.o0();
            if (zH2) {
                z = false;
                pet petVar2 = new pet(g76VarB2, g76VarB, false ? 1 : 0);
                wceVar.R0(petVar2);
                obj5 = petVar2;
            } else {
                z = false;
                pet petVar3 = new pet(g76VarB2, g76VarB, false ? 1 : 0);
                wceVar.R0(petVar3);
                obj5 = petVar3;
            }
            vlfVar2.C(dpy.f(this.k), tiy.Size200, x76.a(l7lVar2, g76VarB4, (Function1) obj5), null, null, null, 0, 0, null, wceVar, 48, 0, 1016);
            wceVar.w(z);
        }
        return Unit.a;
    }
}
