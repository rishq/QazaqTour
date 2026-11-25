package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class m4d implements l4d {
    public final String a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public m4d(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean a() {
        if (this.b != 0) {
            String strTrim = d().trim();
            if (fr5.e.matcher(strTrim).matches()) {
                return true;
            }
            if (!fr5.f.matcher(strTrim).matches()) {
                k530.l(d6e.B("[Value: ", strTrim, "] cannot be converted to a boolean."));
                return false;
            }
        }
        return false;
    }

    public final double b() {
        if (this.b == 0) {
            return 0.0d;
        }
        String strTrim = d().trim();
        try {
            return Double.valueOf(strTrim).doubleValue();
        } catch (NumberFormatException e) {
            bwm.q(d6e.B("[Value: ", strTrim, "] cannot be converted to a double."), e);
            return 0.0d;
        }
    }

    public final long c() {
        if (this.b == 0) {
            return 0L;
        }
        String strTrim = d().trim();
        try {
            return Long.valueOf(strTrim).longValue();
        } catch (NumberFormatException e) {
            bwm.q(d6e.B("[Value: ", strTrim, "] cannot be converted to a long."), e);
            return 0L;
        }
    }

    public final String d() {
        return this.b == 0 ? "" : this.a;
    }

    public final int e() {
        return this.b;
    }
}
