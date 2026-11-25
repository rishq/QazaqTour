package defpackage;

import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y69 {
    public static final /* synthetic */ int a = 0;

    static {
        ckl.e("value");
    }

    public static final boolean a(lc20 lc20Var) {
        Boolean boolD0 = keh.d0(a.c(lc20Var), e3o.e, x69.b);
        boolD0.getClass();
        return boolD0.booleanValue();
    }

    public static fw3 b(fw3 fw3Var, Function1 function1) {
        fw3Var.getClass();
        return (fw3) keh.C(a.c(fw3Var), new pv5(false), new dx7(new els(), function1));
    }

    public static final evd c(gh8 gh8Var) {
        fvd fvdVarF = w69.f(gh8Var);
        fvdVarF.getClass();
        if (!fvdVarF.d()) {
            fvdVarF = null;
        }
        if (fvdVarF != null) {
            return fvdVarF.i();
        }
        return null;
    }

    public static final x9l d(hg1 hg1Var) {
        hg1Var.getClass();
        do4 do4VarC = hg1Var.getType().c0().C();
        if (do4VarC instanceof x9l) {
            return (x9l) do4VarC;
        }
        return null;
    }

    public static final zkh e(eh8 eh8Var) {
        eh8Var.getClass();
        return i(eh8Var).d();
    }

    public static final jn4 f(do4 do4Var) {
        eh8 eh8VarH;
        jn4 jn4VarF;
        if (do4Var == null || (eh8VarH = do4Var.h()) == null) {
            return null;
        }
        if (eh8VarH instanceof nro) {
            evd evdVar = ((oro) ((nro) eh8VarH)).g;
            ckl name = do4Var.getName();
            name.getClass();
            return new jn4(evdVar, name);
        }
        if (!(eh8VarH instanceof eo4) || (jn4VarF = f((do4) eh8VarH)) == null) {
            return null;
        }
        ckl name2 = do4Var.getName();
        name2.getClass();
        return jn4VarF.d(name2);
    }

    public static final evd g(eh8 eh8Var) {
        eh8Var.getClass();
        if (eh8Var != null) {
            evd evdVarG = w69.g(eh8Var);
            return evdVarG != null ? evdVarG : w69.h(eh8Var).i();
        }
        w69.a(3);
        throw null;
    }

    public static final void h(z9l z9lVar) {
        z9lVar.getClass();
        if (z9lVar.q(isg.e) == null) {
            return;
        }
        rbc.f();
    }

    public static final z9l i(eh8 eh8Var) {
        eh8Var.getClass();
        z9l z9lVarC = w69.c(eh8Var);
        z9lVarC.getClass();
        return z9lVarC;
    }

    public static final fw3 j(fw3 fw3Var) {
        fw3Var.getClass();
        if (!(fw3Var instanceof akr)) {
            return fw3Var;
        }
        ekr ekrVarR0 = ((akr) fw3Var).r0();
        ekrVarR0.getClass();
        return ekrVarR0;
    }
}
