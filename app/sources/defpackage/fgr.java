package defpackage;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fgr {
    public final n030 a;

    public fgr(n030 n030Var) {
        this.a = n030Var;
    }

    public final cpy a(lb10 lb10Var, boolean z, egr egrVar) {
        egrVar.getClass();
        boolean z2 = this.a.k() == vok.Metric;
        lb10 xihVar = z2 ? new xih(lb10Var.e()) : new w3l(lb10Var.b());
        if (!(xihVar instanceof xih) && !(xihVar instanceof n3l) ? !((!(xihVar instanceof w3l) && !(xihVar instanceof lqc)) || xihVar.c() > 500.0d) : xihVar.f() <= 150.0d) {
            xihVar = z2 ? new n3l(((double) (((int) ((lb10Var.f() + 15.0d) - 1.0d)) / 15)) * 15.0d) : new lqc(((double) (((int) ((lb10Var.c() + 50.0d) - 1.0d)) / 50)) * 50.0d);
        }
        if (!z) {
            if ((xihVar instanceof xih) || (xihVar instanceof n3l)) {
                if (xihVar.f() <= 15.0d) {
                    return null;
                }
            } else if (((xihVar instanceof w3l) || (xihVar instanceof lqc)) && xihVar.c() <= 50.0d) {
                return null;
            }
        }
        Integer numA = egrVar.a(xihVar);
        double value = xihVar.getValue();
        String str = "#0";
        if (!(xihVar instanceof lqc) && !(xihVar instanceof n3l) && value < 10.0d) {
            str = "#0.0";
        }
        String str2 = new DecimalFormat(str, new DecimalFormatSymbols(Locale.getDefault())).format(value);
        apy apyVarG = yjx.g(str2, str2);
        return numA != null ? dpy.e(numA.intValue(), apyVarG) : apyVarG;
    }
}
