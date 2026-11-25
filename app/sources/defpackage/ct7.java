package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ct7 implements ft7 {
    public final jg7 a;
    public final br7 b;

    public ct7(jg7 jg7Var, br7 br7Var) {
        br7Var.getClass();
        this.a = jg7Var;
        this.b = br7Var;
    }

    @Override // defpackage.ht7
    public final jg7 a() {
        return this.a;
    }

    @Override // defpackage.ht7
    public final br7 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct7)) {
            return false;
        }
        ct7 ct7Var = (ct7) obj;
        return this.a == ct7Var.a && Intrinsics.f(this.b, ct7Var.b);
    }

    @Override // defpackage.ft7
    public final bpy getMessage() {
        return new bpy(R.string.custom_routes_default_error_handling_message);
    }

    public final int hashCode() {
        jg7 jg7Var = this.a;
        return this.b.hashCode() + ((jg7Var == null ? 0 : jg7Var.hashCode()) * 31);
    }

    public final String toString() {
        return "General(trace=" + this.a + ", cachedState=" + this.b + ")";
    }
}
