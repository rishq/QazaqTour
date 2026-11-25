package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gdu {
    public float a = 0.0f;
    public boolean b = true;
    public e78 c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gdu)) {
            return false;
        }
        gdu gduVar = (gdu) obj;
        return Float.compare(this.a, gduVar.a) == 0 && this.b == gduVar.b && Intrinsics.f(this.c, gduVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(Float.hashCode(this.a) * 31, 31, this.b);
        e78 e78Var = this.c;
        return (iB + (e78Var == null ? 0 : e78Var.hashCode())) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.a + ", fill=" + this.b + ", crossAxisAlignment=" + this.c + ", flowLayoutData=null)";
    }
}
