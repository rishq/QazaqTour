package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b5w {
    public static final b5w c = new b5w(y9a.b, "");
    public final List a;
    public final String b;

    public b5w(List list, String str) {
        list.getClass();
        str.getClass();
        this.a = list;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5w)) {
            return false;
        }
        b5w b5wVar = (b5w) obj;
        return Intrinsics.f(this.a, b5wVar.a) && Intrinsics.f(this.b, b5wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SharedPrefsToolboxViewState(entries=" + this.a + ", searchQuery=" + this.b + ")";
    }
}
