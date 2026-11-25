package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fun {
    public final Long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final eun e;
    public final boolean f;

    public fun(Long l, String str, String str2, boolean z, eun eunVar, boolean z2) {
        str.getClass();
        str2.getClass();
        this.a = l;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = eunVar;
        this.f = z2;
    }

    public static fun a(fun funVar, eun eunVar, boolean z, int i) {
        Long l = funVar.a;
        String str = funVar.b;
        String str2 = funVar.c;
        boolean z2 = funVar.d;
        if ((i & 16) != 0) {
            eunVar = funVar.e;
        }
        eun eunVar2 = eunVar;
        if ((i & 32) != 0) {
            z = funVar.f;
        }
        funVar.getClass();
        str.getClass();
        str2.getClass();
        eunVar2.getClass();
        return new fun(l, str, str2, z2, eunVar2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fun)) {
            return false;
        }
        fun funVar = (fun) obj;
        return Intrinsics.f(this.a, funVar.a) && Intrinsics.f(this.b, funVar.b) && Intrinsics.f(this.c, funVar.c) && this.d == funVar.d && Intrinsics.f(this.e, funVar.e) && this.f == funVar.f;
    }

    public final int hashCode() {
        Long l = this.a;
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + jg3.b(fbu.a(fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.b), 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ObservationSafety(remoteId=", this.a, ", title=", this.b, ", description=");
        hza.j(this.c, ", descriptionInRequestedLanguage=", ", contentViewState=", sbG, this.d);
        sbG.append(this.e);
        sbG.append(", showCompleteDescription=");
        sbG.append(this.f);
        sbG.append(")");
        return sbG.toString();
    }
}
