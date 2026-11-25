package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kr10 {
    public static final kr10 c = new kr10(ir10.e, y9a.b);
    public final ir10 a;
    public final List b;

    public kr10(ir10 ir10Var, List list) {
        ir10Var.getClass();
        list.getClass();
        this.a = ir10Var;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kr10)) {
            return false;
        }
        kr10 kr10Var = (kr10) obj;
        return Intrinsics.f(this.a, kr10Var.a) && Intrinsics.f(this.b, kr10Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SuggestionContext(primaryReason=" + this.a + ", extraReasons=" + this.b + ")";
    }
}
