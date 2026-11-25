package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fo4 {
    public static final fo4 b = new fo4(0);
    public static final fo4 c = new fo4(1);
    public static final fo4 d = new fo4(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ fo4(byte b2) {
        this.a = b2;
    }

    public static String a(do4 do4Var) {
        String strF0;
        ckl name = do4Var.getName();
        name.getClass();
        String strG0 = mcj.g0(name);
        if (!(do4Var instanceof t310)) {
            eh8 eh8VarH = do4Var.h();
            eh8VarH.getClass();
            if (eh8VarH instanceof x9l) {
                strF0 = a((do4) eh8VarH);
            } else {
                strF0 = eh8VarH instanceof nro ? mcj.f0(((oro) ((nro) eh8VarH)).g.a) : null;
            }
            if (strF0 != null && !strF0.equals("")) {
                return d6e.e(CoreConstants.DOT, strF0, strG0);
            }
        }
        return strG0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [do4, eh8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [eh8] */
    /* JADX WARN: Type inference failed for: r2v3, types: [eh8] */
    public final String b(do4 do4Var, p69 p69Var) {
        byte b2 = this.a;
        do4Var.getClass();
        switch (b2) {
            case 0:
                if (do4Var instanceof t310) {
                    ckl name = ((t310) do4Var).getName();
                    name.getClass();
                    return p69Var.G(name, false);
                }
                fvd fvdVarF = w69.f(do4Var);
                fvdVarF.getClass();
                return p69Var.m(jq6.Y(fvd.f(fvdVarF)));
            case 1:
                if (do4Var instanceof t310) {
                    ckl name2 = ((t310) do4Var).getName();
                    name2.getClass();
                    return p69Var.G(name2, false);
                }
                ArrayList arrayList = new ArrayList();
                do {
                    arrayList.add(do4Var.getName());
                    do4Var = do4Var.h();
                } while (do4Var instanceof x9l);
                return jq6.Y(new det(arrayList));
            default:
                return a(do4Var);
        }
    }
}
