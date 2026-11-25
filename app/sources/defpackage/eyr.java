package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eyr {
    public final uiy a;
    public final uiy b;
    public final ufx c;
    public final m8g d;
    public final ufx e;
    public final boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    public eyr(uiy uiyVar, uiy uiyVar2, int i) {
        l29 l29Var = l29.d;
        uiy uiyVar3 = (i & 1) != 0 ? uiy.Size100 : uiyVar;
        uiy uiyVar4 = (i & 2) != 0 ? uiy.Size100 : uiyVar2;
        mx8 mx8Var = zfx.a;
        this(uiyVar3, uiyVar4, m8g.ExtraSmall, (i & 16) != 0 ? o29.d : l29Var, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyr)) {
            return false;
        }
        eyr eyrVar = (eyr) obj;
        return this.a == eyrVar.a && this.b == eyrVar.b && Intrinsics.f(this.c, eyrVar.c) && this.d == eyrVar.d && Intrinsics.f(this.e, eyrVar.e) && this.f == eyrVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + h18.c(this.e, (this.d.hashCode() + h18.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31)) * 31, 31);
    }

    public final String toString() {
        return "RatingDisplayParams(ratingTextStyle=" + this.a + ", textStyle=" + this.b + ", textColor=" + this.c + ", iconSize=" + this.d + ", iconColor=" + this.e + ", includeSeparatorAfterReview=" + this.f + ")";
    }

    public eyr(uiy uiyVar, uiy uiyVar2, m8g m8gVar, ufx ufxVar, boolean z) {
        o29 o29Var = o29.d;
        uiyVar.getClass();
        uiyVar2.getClass();
        m8gVar.getClass();
        ufxVar.getClass();
        this.a = uiyVar;
        this.b = uiyVar2;
        this.c = o29Var;
        this.d = m8gVar;
        this.e = ufxVar;
        this.f = z;
    }
}
