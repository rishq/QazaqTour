package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ti1 {
    public final int a;
    public final fi1 b;
    public final oh1 c;
    public final String d;

    public ti1(fi1 fi1Var, oh1 oh1Var, String str) {
        this.b = fi1Var;
        this.c = oh1Var;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{fi1Var, oh1Var, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ti1)) {
            return false;
        }
        ti1 ti1Var = (ti1) obj;
        return al6.o0(this.b, ti1Var.b) && al6.o0(this.c, ti1Var.c) && al6.o0(this.d, ti1Var.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
