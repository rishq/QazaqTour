package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rv60 {
    public final String a;
    public final String b;
    public final boolean c;

    public rv60(String str, String str2, boolean z) {
        cn1.u(str);
        this.a = str;
        cn1.u(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rv60)) {
            return false;
        }
        rv60 rv60Var = (rv60) obj;
        return al6.o0(this.a, rv60Var.a) && al6.o0(this.b, rv60Var.b) && al6.o0(null, null) && this.c == rv60Var.c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        cn1.x(null);
        throw null;
    }
}
