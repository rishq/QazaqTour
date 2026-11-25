package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class peu {
    public static final jn4 a = oie.L(new evd("java.lang.Void"));

    /* JADX WARN: Multi-variable type inference failed */
    public static ich a(q4e q4eVar) {
        String strP = mcj.P(q4eVar);
        if (strP == null) {
            if (q4eVar instanceof hkr) {
                String strB = y69.j(q4eVar).getName().b();
                strB.getClass();
                strP = abh.a(strB);
            } else if (q4eVar instanceof rkr) {
                String strB2 = y69.j(q4eVar).getName().b();
                strB2.getClass();
                strP = abh.b(strB2);
            } else {
                strP = ((fh8) q4eVar).getName().b();
                strP.getClass();
            }
        }
        return new ich(new kch(strP, rzi.F(q4eVar, 1)));
    }

    public static hvo b(ekr ekrVar) {
        ekrVar.getClass();
        ekr ekrVarQ0 = ((ekr) w69.r(ekrVar)).q0();
        ekrVarQ0.getClass();
        if (ekrVarQ0 instanceof z79) {
            z79 z79Var = (z79) ekrVarQ0;
            emr emrVarZ0 = z79Var.z0();
            uhe uheVar = ndh.d;
            uheVar.getClass();
            hdh hdhVar = (hdh) z7j.K(emrVarZ0, uheVar);
            if (hdhVar != null) {
                return new zch(z79Var, emrVarZ0, hdhVar, z79Var.y(), z79Var.v());
            }
        } else if (ekrVarQ0 instanceof q6h) {
            q6h q6hVar = (q6h) ekrVarQ0;
            ysw yswVarC = q6hVar.c();
            oeu oeuVar = yswVarC instanceof oeu ? (oeu) yswVarC : null;
            pns pnsVar = oeuVar != null ? oeuVar.b : null;
            if (pnsVar instanceof rns) {
                return new xch(((rns) pnsVar).j());
            }
            if (!(pnsVar instanceof uns)) {
                throw new zo6("Incorrect resolution sequence for Java field " + ekrVarQ0 + " (source = " + pnsVar + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            Method methodJ = ((uns) pnsVar).j();
            rkr rkrVar = q6hVar.z;
            ysw yswVarC2 = rkrVar != null ? rkrVar.c() : null;
            oeu oeuVar2 = yswVarC2 instanceof oeu ? (oeu) yswVarC2 : null;
            pns pnsVar2 = oeuVar2 != null ? oeuVar2.b : null;
            uns unsVar = pnsVar2 instanceof uns ? (uns) pnsVar2 : null;
            return new ych(methodJ, unsVar != null ? unsVar.j() : null);
        }
        hkr getter = ekrVarQ0.getGetter();
        getter.getClass();
        ich ichVarA = a(getter);
        rkr setter = ekrVarQ0.getSetter();
        return new adh(ichVarA, setter != null ? a(setter) : null);
    }

    public static o2o c(q4e q4eVar) {
        q4eVar.getClass();
        q4e q4eVarQ0 = ((q4e) w69.r(q4eVar)).q0();
        q4eVarQ0.getClass();
        if (q4eVarQ0 instanceof d79) {
            s79 s79Var = (s79) q4eVarQ0;
            s4 s4VarM = s79Var.M();
            if (s4VarM instanceof xlr) {
                z5c z5cVar = odh.a;
                kch kchVarC = odh.c((xlr) s4VarM, s79Var.y(), s79Var.v());
                if (kchVarC != null) {
                    return new ich(kchVarC);
                }
            }
            if (s4VarM instanceof jlr) {
                z5c z5cVar2 = odh.a;
                kch kchVarA = odh.a((jlr) s4VarM, s79Var.y(), s79Var.v());
                if (kchVarA != null) {
                    eh8 eh8VarH = q4eVar.h();
                    eh8VarH.getClass();
                    return lmg.a(eh8VarH) ? new ich(kchVarA) : new hch(kchVarA);
                }
            }
            return a(q4eVarQ0);
        }
        if (q4eVarQ0 instanceof n6h) {
            ysw yswVarC = ((n6h) q4eVarQ0).c();
            oeu oeuVar = yswVarC instanceof oeu ? (oeu) yswVarC : null;
            pns pnsVar = oeuVar != null ? oeuVar.b : null;
            uns unsVar = pnsVar instanceof uns ? (uns) pnsVar : null;
            if (unsVar != null) {
                return new gch(unsVar.j());
            }
            throw new zo6("Incorrect resolution sequence for Java method " + q4eVarQ0);
        }
        if (!(q4eVarQ0 instanceof g5h)) {
            return a(q4eVarQ0);
        }
        ysw yswVarC2 = ((g5h) q4eVarQ0).c();
        oeu oeuVar2 = yswVarC2 instanceof oeu ? (oeu) yswVarC2 : null;
        pns pnsVar2 = oeuVar2 != null ? oeuVar2.b : null;
        if (pnsVar2 instanceof ons) {
            return new fch(((ons) pnsVar2).j());
        }
        if (pnsVar2 instanceof kns) {
            kns knsVar = (kns) pnsVar2;
            if (knsVar.i()) {
                return new ech(knsVar.b());
            }
        }
        throw new zo6("Incorrect resolution sequence for Java constructor " + q4eVarQ0 + " (" + pnsVar2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
