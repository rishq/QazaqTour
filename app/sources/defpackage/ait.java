package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ait implements bit {
    public final String a;
    public final pr4 b;

    public ait(String str, pr4 pr4Var) {
        str.getClass();
        this.a = str;
        this.b = pr4Var;
    }

    public static ait b(ait aitVar, pr4 pr4Var) {
        String str = aitVar.a;
        aitVar.getClass();
        str.getClass();
        return new ait(str, pr4Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ait)) {
            return false;
        }
        ait aitVar = (ait) obj;
        return Intrinsics.f(this.a, aitVar.a) && this.b.equals(aitVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Slider(title=" + this.a + ", valueRange=" + this.b + ")";
    }
}
