package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iaf {
    public final long a;
    public final kcf b;
    public final String c;
    public final String d;
    public final ArrayList e;
    public final String f;
    public final boolean g;

    public iaf(long j, kcf kcfVar, String str, String str2, ArrayList arrayList, String str3, boolean z) {
        this.a = j;
        this.b = kcfVar;
        this.c = str;
        this.d = str2;
        this.e = arrayList;
        this.f = str3;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iaf)) {
            return false;
        }
        iaf iafVar = (iaf) obj;
        return this.a == iafVar.a && this.b.equals(iafVar.b) && Intrinsics.f(this.c, iafVar.c) && this.d.equals(iafVar.d) && this.e.equals(iafVar.e) && this.f.equals(iafVar.f) && this.g == iafVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return Boolean.hashCode(this.g) + fbu.a(jwo.c(this.e, fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuideModel(id=");
        sb.append(this.a);
        sb.append(", themeInfo=");
        sb.append(this.b);
        rr4.B(sb, ", url=", this.c, ", coverPhotoUrl=", this.d);
        sb.append(", sections=");
        sb.append(this.e);
        sb.append(", shareUrl=");
        sb.append(this.f);
        return coi.m(sb, ", isContentInRequestedLanguage=", this.g, ")");
    }
}
