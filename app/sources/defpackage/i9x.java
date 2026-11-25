package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i9x {
    public final String a;
    public final String b;
    public final j9x c;

    public i9x(String str, String str2, j9x j9xVar) {
        this.a = str;
        this.b = str2;
        this.c = j9xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9x)) {
            return false;
        }
        i9x i9xVar = (i9x) obj;
        return this.a.equals(i9xVar.a) && this.b.equals(i9xVar.b) && this.c.equals(i9xVar.c);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
