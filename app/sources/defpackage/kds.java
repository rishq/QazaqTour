package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kds {
    public final boolean a;
    public final boolean b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final String j;

    public kds(boolean z, boolean z2, List list, List list2, List list3, List list4, boolean z3, boolean z4, boolean z5, String str) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        this.a = z;
        this.b = z2;
        this.c = list;
        this.d = list2;
        this.e = list3;
        this.f = list4;
        this.g = z3;
        this.h = z4;
        this.i = z5;
        this.j = str;
    }

    public static kds a(kds kdsVar, boolean z, boolean z2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z3, boolean z4, boolean z5, String str, int i) {
        if ((i & 1) != 0) {
            z = kdsVar.a;
        }
        boolean z6 = z;
        if ((i & 2) != 0) {
            z2 = kdsVar.b;
        }
        boolean z7 = z2;
        List list = arrayList;
        if ((i & 4) != 0) {
            list = kdsVar.c;
        }
        List list2 = list;
        List list3 = arrayList2;
        if ((i & 8) != 0) {
            list3 = kdsVar.d;
        }
        List list4 = list3;
        List list5 = (i & 16) != 0 ? kdsVar.e : arrayList3;
        List list6 = (i & 32) != 0 ? kdsVar.f : arrayList4;
        boolean z8 = (i & 64) != 0 ? kdsVar.g : z3;
        boolean z9 = (i & 128) != 0 ? kdsVar.h : z4;
        boolean z10 = (i & 256) != 0 ? kdsVar.i : z5;
        String str2 = (i & 512) != 0 ? kdsVar.j : str;
        kdsVar.getClass();
        list2.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        return new kds(z6, z7, list2, list4, list5, list6, z8, z9, z10, str2);
    }

    public final rn b() {
        Object obj = null;
        String str = this.j;
        if (str == null) {
            return null;
        }
        for (Object obj2 : this.f) {
            if (Intrinsics.f(((rn) obj2).getKey(), str)) {
                obj = obj2;
                break;
            }
        }
        return (rn) obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kds)) {
            return false;
        }
        kds kdsVar = (kds) obj;
        return this.a == kdsVar.a && this.b == kdsVar.b && Intrinsics.f(this.c, kdsVar.c) && Intrinsics.f(this.d, kdsVar.d) && Intrinsics.f(this.e, kdsVar.e) && Intrinsics.f(this.f, kdsVar.f) && this.g == kdsVar.g && this.h == kdsVar.h && this.i == kdsVar.i && Intrinsics.f(this.j, kdsVar.j);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(jg3.b(fbu.b(fbu.b(fbu.b(fbu.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        String str = this.j;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbE = phd.e("RecordingDetailVideoState(isSectionEnabled=", this.a, ", isOwnedByCurrentUser=", this.b, ", copyingPicks=");
        rr4.C(sbE, this.c, ", preparedUploads=", this.d, ", failedPicks=");
        rr4.C(sbE, this.e, ", carouselItems=", this.f, ", canAddVideo=");
        cy3.r(", hasAttemptedMapVideosLoad=", ", showVideoTooLongToast=", sbE, this.g, this.h);
        sbE.append(this.i);
        sbE.append(", pendingRemovalKey=");
        sbE.append(this.j);
        sbE.append(")");
        return sbE.toString();
    }
}
