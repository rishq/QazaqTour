package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class mja {
    public static final lja Companion = new lja();
    public final String a;
    public final String b;
    public final String c;
    public final pja d;
    public final pja e;
    public final String f;
    public final pja g;

    public /* synthetic */ mja(int i, String str, String str2, String str3, pja pjaVar, pja pjaVar2, String str4, pja pjaVar3) {
        if (31 != (i & 31)) {
            waj.j0(i, 31, kja.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = pjaVar;
        this.e = pjaVar2;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = pjaVar3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mja)) {
            return false;
        }
        mja mjaVar = (mja) obj;
        return Intrinsics.f(this.a, mjaVar.a) && Intrinsics.f(this.b, mjaVar.b) && Intrinsics.f(this.c, mjaVar.c) && Intrinsics.f(this.d, mjaVar.d) && Intrinsics.f(this.e, mjaVar.e) && Intrinsics.f(this.f, mjaVar.f) && Intrinsics.f(this.g, mjaVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31)) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        pja pjaVar = this.g;
        return iHashCode2 + (pjaVar != null ? pjaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("EntryCard(title=", this.a, ", subtitle=", this.b, ", ctaLabel=");
        sbW.append(this.c);
        sbW.append(", badgeImageLight=");
        sbW.append(this.d);
        sbW.append(", badgeImageDark=");
        sbW.append(this.e);
        sbW.append(", backgroundColor=");
        sbW.append(this.f);
        sbW.append(", backgroundImage=");
        sbW.append(this.g);
        sbW.append(")");
        return sbW.toString();
    }
}
