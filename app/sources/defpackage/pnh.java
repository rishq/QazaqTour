package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pnh {
    public final String a;
    public final String b;

    static {
        va20.L(0);
        va20.L(1);
    }

    public pnh(String str, String str2) {
        this.a = va20.R(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pnh.class == obj.getClass()) {
            pnh pnhVar = (pnh) obj;
            if (Objects.equals(this.a, pnhVar.a) && Objects.equals(this.b, pnhVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        String str = this.a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return u.p(sb, this.b, "' }");
    }
}
