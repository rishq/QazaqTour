package defpackage;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gzk {
    public final mb4 a;
    public final int b;
    public final Set c;
    public final boolean d;

    public gzk(mb4 mb4Var, int i, Set set, boolean z, int i2) {
        set = (i2 & 4) != 0 ? null : set;
        z = (i2 & 8) != 0 ? false : z;
        this.a = mb4Var;
        this.b = i;
        this.c = set;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gzk)) {
            return false;
        }
        gzk gzkVar = (gzk) obj;
        return this.a.equals(gzkVar.a) && this.b == gzkVar.b && Intrinsics.f(this.c, gzkVar.c) && this.d == gzkVar.d;
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.hashCode() * 31, 31);
        Set set = this.c;
        return Boolean.hashCode(this.d) + ((iA + (set == null ? 0 : set.hashCode())) * 31);
    }

    public final String toString() {
        return "MenuEntryRef(entryId=" + this.a + ", sortIndex=" + this.b + ", visibleInContexts=" + this.c + ", isProminent=" + this.d + ")";
    }
}
