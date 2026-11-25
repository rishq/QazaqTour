package defpackage;

import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l2l {
    public static final l2l d = new l2l();
    public final String a;
    public final e88 b;
    public final Instant c;

    public l2l() {
        e88 e88Var = new e88();
        Instant instant = Instant.EPOCH;
        instant.getClass();
        this.a = "";
        this.b = e88Var;
        this.c = instant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2l)) {
            return false;
        }
        l2l l2lVar = (l2l) obj;
        return this.a.equals(l2lVar.a) && this.b.equals(l2lVar.b) && this.c.equals(l2lVar.c);
    }

    public final int hashCode() {
        return Integer.hashCode(0) + u.b((this.c.hashCode() + (this.a.hashCode() * 961)) * 961, 961, 0L);
    }
}
