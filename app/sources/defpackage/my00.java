package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class my00 {
    public static final ly00 Companion = new ly00();
    public final jy00 a;

    public /* synthetic */ my00(int i, jy00 jy00Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = jy00Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof my00) && Intrinsics.f(this.a, ((my00) obj).a);
    }

    public final int hashCode() {
        jy00 jy00Var = this.a;
        if (jy00Var == null) {
            return 0;
        }
        return jy00Var.hashCode();
    }

    public final String toString() {
        return "Result(error=" + this.a + ")";
    }
}
