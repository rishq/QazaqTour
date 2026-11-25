package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rp30 implements oh1 {
    public static final rp30 d;
    public final boolean b;
    public final String c;

    static {
        m330 m330Var = new m330((byte) 3, false);
        m330Var.c = Boolean.FALSE;
        d = new rp30(m330Var);
    }

    public rp30(m330 m330Var) {
        this.b = ((Boolean) m330Var.c).booleanValue();
        this.c = (String) m330Var.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rp30)) {
            return false;
        }
        rp30 rp30Var = (rp30) obj;
        return al6.o0(null, null) && this.b == rp30Var.b && al6.o0(this.c, rp30Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.b), this.c});
    }
}
