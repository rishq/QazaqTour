package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ft2 {
    public final String a;
    public final ArrayList b;

    public ft2(String str, ArrayList arrayList) {
        if (str == null) {
            k530.j("Null userAgent");
            throw null;
        }
        this.a = str;
        this.b = arrayList;
    }

    public static ft2 a(String str, ArrayList arrayList) {
        return new ft2(str, arrayList);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ft2)) {
            return false;
        }
        ft2 ft2Var = (ft2) obj;
        return this.a.equals(ft2Var.a) && this.b.equals(ft2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeartBeatResult{userAgent=");
        sb.append(this.a);
        sb.append(", usedDates=");
        return jwo.k("}", sb, this.b);
    }
}
