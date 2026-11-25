package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e4m implements g4m {
    public final wu0 b;

    public e4m(wu0 wu0Var) {
        wu0Var.getClass();
        this.b = wu0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e4m) && this.b == ((e4m) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DistanceThresholdExceededActionTaken(actionTaken=" + this.b + ")";
    }
}
