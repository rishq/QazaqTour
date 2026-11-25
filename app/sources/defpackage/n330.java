package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n330 extends unh implements Function2 {
    public final /* synthetic */ uhl h;
    public final /* synthetic */ x76 i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ s330 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ ea1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n330(uhl uhlVar, x76 x76Var, Function0 function0, Function0 function1, s330 s330Var, boolean z, ea1 ea1Var) {
        super(2);
        this.h = uhlVar;
        this.i = x76Var;
        this.j = function0;
        this.k = function1;
        this.l = s330Var;
        this.m = z;
        this.n = ea1Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x007e  */
    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0126  */
    /* JADX WARN: Code duplicated, block: B:32:0x014f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0176  */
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
        g76 g76VarB3;
        g76 g76VarB4;
        Object objO0;
        pk5 pk5Var;
        l7l l7lVar;
        Object objO1;
        vlf vlfVar;
        boolean zH;
        Object objO2;
        s330 s330Var;
        boolean z;
        boolean z2;
        l7l l7lVar2;
        boolean z3;
        boolean zI;
        Object objO3;
        boolean zH2;
        Object objO4;
        ea1 ea1Var;
        boolean zJ;
        Object objO5;
        rk5 rk5Var = (rk5) obj;
        byte b = 3;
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
                wceVar.F0(-723434577);
                n030Var = x76Var.b;
                if (n030Var == null) {
                    n030Var = new n030(x76Var);
                    x76Var.b = n030Var;
                }
                x76 x76Var2 = (x76) n030Var.b;
                g76VarB = x76Var2.b();
                g76VarB2 = x76Var2.b();
                g76VarB3 = x76Var2.b();
                g76VarB4 = x76Var2.b();
                g76 g76VarB5 = x76Var2.b();
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = hbw.z;
                    wceVar.R0(objO0);
                }
                l7lVar = l7l.b;
                f6j.z(0, 0, wceVar, x76.a(l7lVar, g76VarB2, (Function1) objO0), this.k);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = hbw.A;
                    wceVar.R0(objO1);
                }
                f6j.A(0, 0, wceVar, x76.a(l7lVar, g76VarB, (Function1) objO1));
                vlfVar = vlf.u;
                zH = wceVar.h(g76VarB) | wceVar.h(g76VarB2);
                objO2 = wceVar.o0();
                if (zH || objO2 == pk5Var) {
                    objO2 = new pet(g76VarB, g76VarB2, b);
                    wceVar.R0(objO2);
                }
                o7l o7lVarA = x76.a(l7lVar, g76VarB3, (Function1) objO2);
                s330Var = this.l;
                vlfVar.y(new apy(s330Var.a), o7lVarA, null, null, riy.Size300, null, null, 2, 2, null, wceVar, 113270784, 0, 620);
                z = this.m;
                if (z) {
                    wceVar.F0(-722328405);
                    zH2 = wceVar.h(g76VarB3);
                    objO4 = wceVar.o0();
                    if (zH2 || objO4 == pk5Var) {
                        objO4 = new ek7(g76VarB3, (byte) 3);
                        wceVar.R0(objO4);
                    }
                    o7l o7lVarA2 = x76.a(l7lVar, g76VarB4, (Function1) objO4);
                    woy woyVarH = dpy.h(s330Var.c);
                    uiy uiyVar = uiy.Size200;
                    ea1Var = this.n;
                    zJ = wceVar.j(ea1Var);
                    objO5 = wceVar.o0();
                    if (zJ || objO5 == pk5Var) {
                        objO5 = new bz5(ea1Var, (byte) 3);
                        wceVar.R0(objO5);
                    }
                    l7lVar2 = l7lVar;
                    z2 = z;
                    vlfVar.z(woyVarH, uiyVar, o7lVarA2, null, null, 0, 0, (Function2) objO5, null, null, wceVar, 48, 1912);
                    z3 = false;
                    wceVar.w(false);
                } else {
                    z2 = z;
                    l7lVar2 = l7lVar;
                    z3 = false;
                    wceVar.F0(-721824531);
                    wceVar.w(false);
                }
                zI = wceVar.i(z2) | wceVar.h(r24) | wceVar.h(g76VarB3);
                objO3 = wceVar.o0();
                if (zI || objO3 == pk5Var) {
                    objO3 = new o330(z2, g76VarB4, g76VarB3);
                    wceVar.R0(objO3);
                }
                o7l o7lVarA3 = x76.a(l7lVar2, g76VarB5, (Function1) objO3);
                boolean z4 = z3;
                bpy bpyVar = new bpy(R.string.wildfire_alert_update_frequency);
                mx8 mx8Var = zfx.a;
                vlfVar.I(bpyVar, o7lVarA3, null, r29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 996);
                wceVar.w(z4);
            }
        } else {
            this.h.setValue(Unit.a);
            x76Var = this.i;
            x76Var.getClass();
            x76Var.c();
            wceVar = (wce) rk5Var;
            wceVar.F0(-723434577);
            n030Var = x76Var.b;
            if (n030Var == null) {
                n030Var = new n030(x76Var);
                x76Var.b = n030Var;
            }
            x76 x76Var3 = (x76) n030Var.b;
            g76VarB = x76Var3.b();
            g76VarB2 = x76Var3.b();
            g76VarB3 = x76Var3.b();
            g76VarB4 = x76Var3.b();
            g76 g76VarB6 = x76Var3.b();
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = hbw.z;
                wceVar.R0(objO0);
            }
            l7lVar = l7l.b;
            f6j.z(0, 0, wceVar, x76.a(l7lVar, g76VarB2, (Function1) objO0), this.k);
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = hbw.A;
                wceVar.R0(objO1);
            }
            f6j.A(0, 0, wceVar, x76.a(l7lVar, g76VarB, (Function1) objO1));
            vlfVar = vlf.u;
            zH = wceVar.h(g76VarB) | wceVar.h(g76VarB2);
            objO2 = wceVar.o0();
            if (zH) {
                objO2 = new pet(g76VarB, g76VarB2, b);
                wceVar.R0(objO2);
            } else {
                objO2 = new pet(g76VarB, g76VarB2, b);
                wceVar.R0(objO2);
            }
            o7l o7lVarA4 = x76.a(l7lVar, g76VarB3, (Function1) objO2);
            s330Var = this.l;
            vlfVar.y(new apy(s330Var.a), o7lVarA4, null, null, riy.Size300, null, null, 2, 2, null, wceVar, 113270784, 0, 620);
            z = this.m;
            if (z) {
                wceVar.F0(-722328405);
                zH2 = wceVar.h(g76VarB3);
                objO4 = wceVar.o0();
                if (zH2) {
                    objO4 = new ek7(g76VarB3, (byte) 3);
                    wceVar.R0(objO4);
                } else {
                    objO4 = new ek7(g76VarB3, (byte) 3);
                    wceVar.R0(objO4);
                }
                o7l o7lVarA5 = x76.a(l7lVar, g76VarB4, (Function1) objO4);
                woy woyVarH2 = dpy.h(s330Var.c);
                uiy uiyVar2 = uiy.Size200;
                ea1Var = this.n;
                zJ = wceVar.j(ea1Var);
                objO5 = wceVar.o0();
                if (zJ) {
                    objO5 = new bz5(ea1Var, (byte) 3);
                    wceVar.R0(objO5);
                } else {
                    objO5 = new bz5(ea1Var, (byte) 3);
                    wceVar.R0(objO5);
                }
                l7lVar2 = l7lVar;
                z2 = z;
                vlfVar.z(woyVarH2, uiyVar2, o7lVarA5, null, null, 0, 0, (Function2) objO5, null, null, wceVar, 48, 1912);
                z3 = false;
                wceVar.w(false);
            } else {
                z2 = z;
                l7lVar2 = l7lVar;
                z3 = false;
                wceVar.F0(-721824531);
                wceVar.w(false);
            }
            zI = wceVar.i(z2) | wceVar.h(r24) | wceVar.h(g76VarB3);
            objO3 = wceVar.o0();
            if (zI) {
                objO3 = new o330(z2, g76VarB4, g76VarB3);
                wceVar.R0(objO3);
            } else {
                objO3 = new o330(z2, g76VarB4, g76VarB3);
                wceVar.R0(objO3);
            }
            o7l o7lVarA6 = x76.a(l7lVar2, g76VarB6, (Function1) objO3);
            boolean z5 = z3;
            bpy bpyVar2 = new bpy(R.string.wildfire_alert_update_frequency);
            mx8 mx8Var2 = zfx.a;
            vlfVar.I(bpyVar2, o7lVarA6, null, r29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            wceVar.w(z5);
        }
        return Unit.a;
    }
}
