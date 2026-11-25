package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ai7 implements di7 {
    public final jt7 a;

    public ai7(jt7 jt7Var) {
        jt7Var.getClass();
        this.a = jt7Var;
    }

    @Override // defpackage.di7
    public final jt7 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ai7) && this.a == ((ai7) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Loading(staticImageType=" + this.a + ")";
    }
}
