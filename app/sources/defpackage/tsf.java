package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tsf {
    public final List a;
    public final String b;
    public final boolean c;

    public tsf(List list, String str, boolean z) {
        list.getClass();
        this.a = list;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tsf)) {
            return false;
        }
        tsf tsfVar = (tsf) obj;
        return Intrinsics.f(this.a, tsfVar.a) && Intrinsics.f(this.b, tsfVar.b) && this.c == tsfVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HikeTogetherEventsPage(events=");
        sb.append(this.a);
        sb.append(", nextCursor=");
        sb.append(this.b);
        sb.append(", hasNextPage=");
        return u.m(")", sb, this.c);
    }
}
