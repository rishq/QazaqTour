package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class if2 extends nf2 implements ec0 {
    public final eg2 b;

    public if2(eg2 eg2Var) {
        this.b = eg2Var;
    }

    public final eg2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof if2) && this.b.equals(((if2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "UserTappedBack(destination=" + this.b + ")";
    }
}
