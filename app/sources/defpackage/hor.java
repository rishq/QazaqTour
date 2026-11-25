package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hor implements kor {
    public final String a;
    public final Exception b;

    public hor(String str, Exception exc) {
        str.getClass();
        this.a = str;
        this.b = exc;
    }

    public final Throwable a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hor)) {
            return false;
        }
        hor horVar = (hor) obj;
        return Intrinsics.f(this.a, horVar.a) && this.b.equals(horVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PayloadDeserializationError(variantKey=" + this.a + ", error=" + this.b + ")";
    }
}
