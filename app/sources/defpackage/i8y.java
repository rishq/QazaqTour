package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i8y implements p73 {
    public final List b;
    public final boolean c;
    public final boolean d;

    public i8y(List list, boolean z, boolean z2) {
        list.getClass();
        this.b = list;
        this.c = z;
        this.d = z2;
    }

    public static i8y c(i8y i8yVar, ArrayList arrayList, boolean z, boolean z2, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = i8yVar.b;
        }
        if ((i & 2) != 0) {
            z = i8yVar.c;
        }
        if ((i & 4) != 0) {
            z2 = i8yVar.d;
        }
        i8yVar.getClass();
        list.getClass();
        return new i8y(list, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i8y)) {
            return false;
        }
        i8y i8yVar = (i8y) obj;
        return Intrinsics.f(this.b, i8yVar.b) && this.c == i8yVar.c && this.d == i8yVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TagalongStackViewState(users=");
        sb.append(this.b);
        sb.append(", canViewerTagUsers=");
        sb.append(this.c);
        sb.append(", showTooltip=");
        return u.m(")", sb, this.d);
    }
}
