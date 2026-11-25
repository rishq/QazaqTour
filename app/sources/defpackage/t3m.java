package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t3m implements h4m {
    public final et9 b;
    public final boolean c;
    public final List d;

    public t3m(et9 et9Var, boolean z, List list) {
        et9Var.getClass();
        this.b = et9Var;
        this.c = z;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3m)) {
            return false;
        }
        t3m t3mVar = (t3m) obj;
        return this.b == t3mVar.b && this.c == t3mVar.c && Intrinsics.f(this.d, t3mVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(this.b.hashCode() * 31, 31, this.c);
        List list = this.d;
        return iB + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawerLinkClicked(section=");
        sb.append(this.b);
        sb.append(", isOverflowMenu=");
        sb.append(this.c);
        sb.append(", wearableTypes=");
        return u.l(")", sb, this.d);
    }

    public /* synthetic */ t3m(et9 et9Var, List list, int i) {
        this(et9Var, false, (i & 4) != 0 ? null : list);
    }
}
