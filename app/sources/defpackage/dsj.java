package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dsj {
    public final r30 a;
    public final String b;
    public final cpy c;
    public final cpy d;
    public final String e;
    public final List f;
    public final boolean g;
    public final c6x h;
    public final boolean i;

    public dsj(r30 r30Var, String str, cpy cpyVar, cpy cpyVar2, String str2, List list, boolean z, c6x c6xVar, boolean z2) {
        list.getClass();
        this.a = r30Var;
        this.b = str;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = str2;
        this.f = list;
        this.g = z;
        this.h = c6xVar;
        this.i = z2;
    }

    public static dsj a(dsj dsjVar, String str) {
        r30 r30Var = dsjVar.a;
        String str2 = dsjVar.b;
        cpy cpyVar = dsjVar.c;
        cpy cpyVar2 = dsjVar.d;
        List list = dsjVar.f;
        boolean z = dsjVar.g;
        c6x c6xVar = dsjVar.h;
        boolean z2 = dsjVar.i;
        list.getClass();
        return new dsj(r30Var, str2, cpyVar, cpyVar2, str, list, z, c6xVar, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dsj)) {
            return false;
        }
        dsj dsjVar = (dsj) obj;
        return Intrinsics.f(this.a, dsjVar.a) && this.b.equals(dsjVar.b) && Intrinsics.f(this.c, dsjVar.c) && Intrinsics.f(this.d, dsjVar.d) && Intrinsics.f(this.e, dsjVar.e) && Intrinsics.f(this.f, dsjVar.f) && this.g == dsjVar.g && this.h.equals(dsjVar.h) && this.i == dsjVar.i;
    }

    public final int hashCode() {
        r30 r30Var = this.a;
        int iA = fbu.a((r30Var == null ? 0 : Long.hashCode(r30Var.a)) * 31, 31, this.b);
        cpy cpyVar = this.c;
        int iHashCode = (iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        int iHashCode2 = (iHashCode + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        String str = this.e;
        return Boolean.hashCode(this.i) + jg3.b((this.h.hashCode() + jg3.b(fbu.b((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f), 31, this.g)) * 31, 31, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapCardListItemViewState(mapId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", location=");
        sh5.w(sb, this.c, ", createdBy=", this.d, ", imageUrl=");
        yjx.w(sb, this.e, ", stats=", this.f, ", isSaved=");
        sb.append(this.g);
        sb.append(", downloadIndicatorViewState=");
        sb.append(this.h);
        sb.append(", showSaveIcon=false, showDownloadIcon=");
        return u.m(")", sb, this.i);
    }
}
