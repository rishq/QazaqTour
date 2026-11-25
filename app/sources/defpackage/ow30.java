package defpackage;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ow30 implements b140 {
    public final Double b;

    public ow30(Double d) {
        if (d == null) {
            this.b = Double.valueOf(Double.NaN);
        } else {
            this.b = d;
        }
    }

    @Override // defpackage.b140
    public final Double c() {
        return this.b;
    }

    @Override // defpackage.b140
    public final String d() {
        Double d = this.b;
        if (Double.isNaN(d.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d.doubleValue())) {
            return d.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(d.doubleValue());
        BigDecimal bigDecimal = (bigDecimalValueOf.signum() == 0 || bigDecimalValueOf.signum() == 0) ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i >= 0 || i <= -7) && (i < 0 || i >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ow30) {
            return this.b.equals(((ow30) obj).b);
        }
        return false;
    }

    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new j240(d());
        }
        k530.l(fbu.j(d(), ".", str, " is not a function."));
        return null;
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.b140
    public final b140 i() {
        return new ow30(this.b);
    }

    @Override // defpackage.b140
    public final Boolean k() {
        Double d = this.b;
        return Boolean.valueOf((Double.isNaN(d.doubleValue()) || d.doubleValue() == 0.0d) ? false : true);
    }

    public final String toString() {
        return d();
    }
}
