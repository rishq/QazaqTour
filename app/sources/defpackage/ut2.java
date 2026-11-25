package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ut2 {
    public static final /* synthetic */ int e = 0;
    public final String a;
    public final String b;
    public final String c;
    public final pb2 d;

    static {
        a("", null, null, o42.e);
    }

    public ut2(String str, String str2, String str3, pb2 pb2Var) {
        if (str == null) {
            k530.j("Null name");
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        if (pb2Var != null) {
            this.d = pb2Var;
        } else {
            k530.j("Null attributes");
            throw null;
        }
    }

    public static ut2 a(String str, String str2, String str3, pb2 pb2Var) {
        Objects.requireNonNull(str, "name");
        Objects.requireNonNull(pb2Var, "attributes");
        return new ut2(str, str2, str3, pb2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ut2) {
            ut2 ut2Var = (ut2) obj;
            if (this.a.equals(ut2Var.a)) {
                String str = ut2Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = ut2Var.c;
                    String str4 = this.c;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        if (this.d.equals(ut2Var.d)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        return this.d.hashCode() ^ ((iHashCode2 ^ (str2 != null ? str2.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        return "InstrumentationScopeInfo{name=" + this.a + ", version=" + this.b + ", schemaUrl=" + this.c + ", attributes=" + this.d + "}";
    }
}
