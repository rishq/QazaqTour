package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class drf {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public drf(String str, String str2, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof drf)) {
            return false;
        }
        drf drfVar = (drf) obj;
        return Intrinsics.f(this.a, drfVar.a) && Intrinsics.f(this.b, drfVar.b) && this.c == drfVar.c && this.d == drfVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.m(", canRemove=", ")", rr4.w("HikeTogetherAttendeeViewState(displayName=", this.a, ", avatarUrl=", this.b, ", isOrganizer="), this.c, this.d);
    }
}
