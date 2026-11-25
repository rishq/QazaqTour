package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x3h implements Serializable {
    public final String b;
    public final Object c;

    public x3h(String str, Object obj) {
        str.getClass();
        this.b = str;
        this.c = obj;
    }

    public final Object a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3h)) {
            return false;
        }
        x3h x3hVar = (x3h) obj;
        return Intrinsics.f(this.b, x3hVar.b) && Intrinsics.f(this.c, x3hVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Object obj = this.c;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return "SelectableItem(description=" + this.b + ", tag=" + this.c + ")";
    }
}
