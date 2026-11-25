package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nc20 {
    public final String a;

    public nc20(String str) {
        this.a = str;
    }

    public static nc20 c(String str) {
        Objects.requireNonNull(str, "value must not be null");
        return new nc20(str);
    }

    public final oc20 a() {
        return oc20.STRING;
    }

    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof nc20) {
            return Objects.equals(this.a, ((nc20) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return u.p(new StringBuilder("ValueString{"), this.a, "}");
    }
}
