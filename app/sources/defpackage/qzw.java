package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qzw implements u2d {
    public final float a;
    public final float b;
    public final Object c;

    public /* synthetic */ qzw(int i, Object obj) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }

    @Override // defpackage.te1
    public final wd20 a(o210 o210Var) {
        Object obj = this.c;
        return new fe20(this.a, this.b, obj == null ? null : (af1) o210Var.a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qzw) {
            qzw qzwVar = (qzw) obj;
            if (qzwVar.a == this.a && qzwVar.b == this.b && Intrinsics.f(qzwVar.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.c;
        return Float.hashCode(this.b) + h18.b((obj != null ? obj.hashCode() : 0) * 31, this.a, 31);
    }

    public qzw(float f, float f2, Object obj) {
        this.a = f;
        this.b = f2;
        this.c = obj;
    }
}
