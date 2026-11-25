package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r0v {
    public static final r0v b;
    public final cgg a;

    static {
        kvf kvfVar = new kvf();
        kvfVar.b = cgg.s(2, 1, 5);
        b = new r0v(kvfVar);
    }

    public r0v(kvf kvfVar) {
        this.a = (cgg) kvfVar.b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof r0v) && this.a.equals(((r0v) obj).a);
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
