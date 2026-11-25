package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hm00 implements jm00 {
    public final i1r b;
    public final wl00 c;
    public final em00 d;
    public final le8 e;
    public final dm00 f;
    public final dm00 g;
    public final String h;

    public hm00(i1r i1rVar, wl00 wl00Var, em00 em00Var, le8 le8Var, dm00 dm00Var, dm00 dm00Var2, String str) {
        i1rVar.getClass();
        em00Var.getClass();
        str.getClass();
        this.b = i1rVar;
        this.c = wl00Var;
        this.d = em00Var;
        this.e = le8Var;
        this.f = dm00Var;
        this.g = dm00Var2;
        this.h = str;
    }

    public static hm00 c(hm00 hm00Var, em00 em00Var, le8 le8Var, dm00 dm00Var, dm00 dm00Var2, int i) {
        i1r i1rVar = hm00Var.b;
        wl00 wl00Var = hm00Var.c;
        if ((i & 4) != 0) {
            em00Var = hm00Var.d;
        }
        em00 em00Var2 = em00Var;
        if ((i & 8) != 0) {
            le8Var = hm00Var.e;
        }
        le8 le8Var2 = le8Var;
        if ((i & 16) != 0) {
            dm00Var = hm00Var.f;
        }
        dm00 dm00Var3 = dm00Var;
        if ((i & 32) != 0) {
            dm00Var2 = hm00Var.g;
        }
        dm00 dm00Var4 = dm00Var2;
        String str = hm00Var.h;
        i1rVar.getClass();
        em00Var2.getClass();
        dm00Var3.getClass();
        dm00Var4.getClass();
        str.getClass();
        return new hm00(i1rVar, wl00Var, em00Var2, le8Var2, dm00Var3, dm00Var4, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm00)) {
            return false;
        }
        hm00 hm00Var = (hm00) obj;
        return this.b == hm00Var.b && this.c.equals(hm00Var.c) && this.d == hm00Var.d && this.e.equals(hm00Var.e) && this.f.equals(hm00Var.f) && this.g.equals(hm00Var.g) && Intrinsics.f(this.h, hm00Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(premiumBadge=");
        sb.append(this.b);
        sb.append(", mapButtonViewState=");
        sb.append(this.c);
        sb.append(", selectedGranularity=");
        sb.append(this.d);
        sb.append(", dayPickerViewState=");
        sb.append(this.e);
        sb.append(", dayBucket=");
        sb.append(this.f);
        sb.append(", monthBucket=");
        sb.append(this.g);
        sb.append(", footerText=");
        return u.p(sb, this.h, ")");
    }
}
