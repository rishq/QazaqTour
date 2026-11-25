package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v1o {
    public final bpy a;
    public final i1r b;
    public final Function0 c;
    public final Function0 d;
    public final boolean e;

    public v1o(bpy bpyVar, i1r i1rVar, Function0 function0, Function0 function1) {
        this.a = bpyVar;
        this.b = i1rVar;
        this.c = function0;
        this.d = function1;
        this.e = (function0 == null && function1 == null) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1o)) {
            return false;
        }
        v1o v1oVar = (v1o) obj;
        return this.a.equals(v1oVar.a) && this.b == v1oVar.b && Intrinsics.f(this.c, v1oVar.c) && Intrinsics.f(this.d, v1oVar.d);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a.a) * 31;
        i1r i1rVar = this.b;
        int iHashCode2 = (iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode())) * 31;
        Function0 function0 = this.c;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.d;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        return "OfflineToastDynamicContent(displayText=" + this.a + ", premiumBadge=" + this.b + ", onRetry=" + this.c + ", onToastClick=" + this.d + ")";
    }
}
