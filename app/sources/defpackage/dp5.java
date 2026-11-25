package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dp5 {
    public static final dp5 c = new dp5(ie8.a, nn5.a);
    public final le8 a;
    public final ao5 b;

    public dp5(le8 le8Var, ao5 ao5Var) {
        le8Var.getClass();
        ao5Var.getClass();
        this.a = le8Var;
        this.b = ao5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp5)) {
            return false;
        }
        dp5 dp5Var = (dp5) obj;
        return Intrinsics.f(this.a, dp5Var.a) && Intrinsics.f(this.b, dp5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ConditionsContainerViewState(dayPicker=" + this.a + ", conditionCard=" + this.b + ")";
    }
}
