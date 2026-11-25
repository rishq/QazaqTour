package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class lns {
    public final ClassLoader a;

    public lns(ClassLoader classLoader, byte b) {
        switch (b) {
            case 1:
                classLoader.getClass();
                this.a = classLoader;
                break;
            default:
                this.a = classLoader;
                break;
        }
    }

    public un8 a(jn4 jn4Var, b3l b3lVar) {
        jos josVarF;
        jn4Var.getClass();
        b3lVar.getClass();
        String strR = c.r(jn4Var.b.a.a, CoreConstants.DOT, CoreConstants.DOLLAR);
        evd evdVar = jn4Var.a;
        if (!evdVar.a.c()) {
            strR = evdVar + CoreConstants.DOT + strR;
        }
        Class clsN = eo1.N(this.a, strR);
        if (clsN == null || (josVarF = cn3.F(clsN)) == null) {
            return null;
        }
        return new un8((Object) josVarF, (byte) 27);
    }
}
