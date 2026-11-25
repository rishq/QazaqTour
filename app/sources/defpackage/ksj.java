package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ksj {
    public final yrj a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final jsj i;
    public final jsj j;
    public final byte k;
    public final byte l;
    public final boolean m;
    public final byte n;
    public final int o;
    public final boolean p;
    public final lvp q;
    public final boolean r;
    public final int s;
    public final cpy t;
    public isj u;

    /* JADX WARN: Multi-variable type inference failed */
    public ksj(yrj yrjVar, String str, String str2, String str3, String str4, String str5, String str6, List list, jsj jsjVar, jsj jsjVar2, int i, int i2, boolean z, int i3, int i4, boolean z2, lvp lvpVar, boolean z3, int i5, cpy cpyVar) {
        list.getClass();
        this.a = yrjVar;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = list;
        this.i = jsjVar;
        this.j = jsjVar2;
        this.k = i;
        this.l = i2;
        this.m = z;
        this.n = i3;
        this.o = i4;
        this.p = z2;
        this.q = lvpVar;
        this.r = z3;
        this.s = i5;
        this.t = cpyVar;
        this.u = isj.Pending;
    }

    public static ksj a(ksj ksjVar, int i, int i2, int i3) {
        yrj yrjVar = ksjVar.a;
        String str = ksjVar.b;
        String str2 = ksjVar.c;
        String str3 = ksjVar.d;
        String str4 = ksjVar.e;
        String str5 = ksjVar.f;
        String str6 = ksjVar.g;
        List list = ksjVar.h;
        jsj jsjVar = ksjVar.i;
        jsj jsjVar2 = ksjVar.j;
        ksjVar.getClass();
        boolean z = ksjVar.m;
        int i4 = (i3 & 32768) != 0 ? ksjVar.o : 8;
        boolean z2 = ksjVar.p;
        lvp lvpVar = ksjVar.q;
        boolean z3 = ksjVar.r;
        int i5 = ksjVar.s;
        cpy cpyVar = ksjVar.t;
        ksjVar.getClass();
        list.getClass();
        return new ksj(yrjVar, str, str2, str3, str4, str5, str6, list, jsjVar, jsjVar2, i, 8, z, i2, i4, z2, lvpVar, z3, i5, cpyVar);
    }

    public final zz9 b() {
        zz9 zz9Var = zz9.MAP_TYPE_ACTIVITY;
        String typeId = zz9Var.getTypeId();
        String str = this.c;
        if (str.equals(typeId)) {
            return zz9Var;
        }
        zz9 zz9Var2 = zz9.MAP_TYPE_TRAIL;
        if (str.equals(zz9Var2.getTypeId())) {
            return zz9Var2;
        }
        zz9 zz9Var3 = zz9.MAP_TYPE_MAP;
        return str.equals(zz9Var3.getTypeId()) ? zz9Var3 : zz9.MAP_TYPE_UNKNOWN;
    }

    public final yrj c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ksj)) {
            return false;
        }
        ksj ksjVar = (ksj) obj;
        return this.a.equals(ksjVar.a) && Intrinsics.f(this.b, ksjVar.b) && this.c.equals(ksjVar.c) && this.d.equals(ksjVar.d) && this.e.equals(ksjVar.e) && Intrinsics.f(this.f, ksjVar.f) && Intrinsics.f(this.g, ksjVar.g) && Intrinsics.f(this.h, ksjVar.h) && this.i.equals(ksjVar.i) && this.j.equals(ksjVar.j) && this.k == ksjVar.k && this.l == ksjVar.l && this.m == ksjVar.m && this.n == ksjVar.n && this.o == ksjVar.o && this.p == ksjVar.p && this.q.equals(ksjVar.q) && this.r == ksjVar.r && this.s == ksjVar.s && Intrinsics.f(this.t, ksjVar.t);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = fbu.a(fbu.a(fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e);
        String str2 = this.f;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iA2 = d6e.a(this.s, jg3.b((this.q.hashCode() + jg3.b(d6e.a(this.o, d6e.a(this.n, jg3.b(d6e.a(this.l, jg3.b(d6e.a(this.k, (this.j.hashCode() + ((this.i.hashCode() + fbu.b((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.h)) * 31)) * 31, 31), 31, false), 31), 31, this.m), 31), 31), 31, this.p)) * 31, 31, this.r), 31);
        cpy cpyVar = this.t;
        return iA2 + (cpyVar != null ? cpyVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapCardUiModel(mapCardIdentifier=");
        sb.append(this.a);
        sb.append(", updatedDate=");
        sb.append(this.b);
        sb.append(", mapType=");
        rr4.B(sb, this.c, ", mapNameText=", this.d, ", locationText=");
        rr4.B(sb, this.e, ", distanceText=", this.f, ", thirdPartyOwnerText=");
        yjx.w(sb, this.g, ", mapPhotos=", this.h, ", staticMapPhoto=");
        sb.append(this.i);
        sb.append(", staticMapMiniPhoto=");
        sb.append(this.j);
        sb.append(", downloadButtonVisibility=");
        h18.o(this.k, this.l, ", isDownloaded=false, saveButtonVisibility=", ", isBookmarked=", sb);
        sb.append(this.m);
        sb.append(", deleteButtonVisibility=");
        sb.append((int) this.n);
        sb.append(", navigateIconVisibility=");
        sb.append(this.o);
        sb.append(", isRecording=");
        sb.append(this.p);
        sb.append(", inListsCount=");
        sb.append(this.q);
        sb.append(", isOwnedByUser=");
        sb.append(this.r);
        sb.append(", userAttributionVisibility=");
        sb.append(this.s);
        sb.append(", userAbbreviatedName=");
        sb.append(this.t);
        sb.append(")");
        return sb.toString();
    }
}
