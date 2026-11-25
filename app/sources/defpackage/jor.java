package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jor implements kor {
    public final String a;
    public final fsp b;

    public jor(String str, fsp fspVar) {
        str.getClass();
        fspVar.getClass();
        this.a = str;
        this.b = fspVar;
    }

    public final fsp a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jor)) {
            return false;
        }
        jor jorVar = (jor) obj;
        return Intrinsics.f(this.a, jorVar.a) && Intrinsics.f(this.b, jorVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(variantKey=" + this.a + ", payload=" + this.b + ")";
    }
}
