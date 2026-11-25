package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eg {
    public final r30 a;
    public final String b;
    public final cpy c;
    public final String d;
    public final List e;
    public final boolean f;
    public final c6x g;

    public eg(r30 r30Var, String str, cpy cpyVar, String str2, List list, boolean z, c6x c6xVar) {
        list.getClass();
        this.a = r30Var;
        this.b = str;
        this.c = cpyVar;
        this.d = str2;
        this.e = list;
        this.f = z;
        this.g = c6xVar;
    }

    public static eg a(eg egVar, String str) {
        r30 r30Var = egVar.a;
        String str2 = egVar.b;
        cpy cpyVar = egVar.c;
        List list = egVar.e;
        boolean z = egVar.f;
        c6x c6xVar = egVar.g;
        list.getClass();
        return new eg(r30Var, str2, cpyVar, str, list, z, c6xVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eg)) {
            return false;
        }
        eg egVar = (eg) obj;
        return Intrinsics.f(this.a, egVar.a) && this.b.equals(egVar.b) && Intrinsics.f(this.c, egVar.c) && Intrinsics.f(this.d, egVar.d) && Intrinsics.f(this.e, egVar.e) && this.f == egVar.f && this.g.equals(egVar.g);
    }

    public final int hashCode() {
        r30 r30Var = this.a;
        int iA = fbu.a((r30Var == null ? 0 : Long.hashCode(r30Var.a)) * 31, 31, this.b);
        cpy cpyVar = this.c;
        int iHashCode = (iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        String str = this.d;
        return Boolean.hashCode(true) + jg3.b((this.g.hashCode() + jg3.b(fbu.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.e), 31, this.f)) * 31, 31, false);
    }

    public final String toString() {
        return "ActivityCardListItemViewState(mapId=" + this.a + ", title=" + this.b + ", subtitle=" + this.c + ", imageUrl=" + this.d + ", stats=" + this.e + ", isSaved=" + this.f + ", downloadIndicatorViewState=" + this.g + ", showSaveIcon=false, showDownloadIcon=true)";
    }
}
