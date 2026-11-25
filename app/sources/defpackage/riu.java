package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class riu implements uiu {
    public final long a;
    public final f120 b;

    public riu(long j, f120 f120Var) {
        f120Var.getClass();
        this.a = j;
        this.b = f120Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof riu)) {
            return false;
        }
        riu riuVar = (riu) obj;
        return l220.b(this.a, riuVar.a) && Intrinsics.f(this.b, riuVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ListItemPrivacyLevelIncompatibleWithList(listId=" + l220.d(this.a) + ", userListItem=" + this.b + ")";
    }
}
