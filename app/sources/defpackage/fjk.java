package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fjk {
    public static final byte k;
    public final sud a;
    public final s05 b;
    public final cdx c;
    public final rl9 d;
    public final ml9 e;
    public final lg3 f;
    public final lg3 g;
    public final yhy h;
    public final s05 i;
    public final rl9 j;

    static {
        ml9 ml9Var = ml9.b;
        k = (byte) 8;
    }

    public fjk(sud sudVar, s05 s05Var, cdx cdxVar, rl9 rl9Var, ml9 ml9Var, lg3 lg3Var, lg3 lg3Var2, yhy yhyVar, s05 s05Var2, rl9 rl9Var2) {
        yhyVar.getClass();
        this.a = sudVar;
        this.b = s05Var;
        this.c = cdxVar;
        this.d = rl9Var;
        this.e = ml9Var;
        this.f = lg3Var;
        this.g = lg3Var2;
        this.h = yhyVar;
        this.i = s05Var2;
        this.j = rl9Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fjk)) {
            return false;
        }
        fjk fjkVar = (fjk) obj;
        return this.a.equals(fjkVar.a) && this.b.equals(fjkVar.b) && this.c.equals(fjkVar.c) && this.d.equals(fjkVar.d) && this.e.equals(fjkVar.e) && this.f.equals(fjkVar.f) && this.g.equals(fjkVar.g) && Intrinsics.f(this.h, fjkVar.h) && Intrinsics.f(this.i, fjkVar.i) && Intrinsics.f(this.j, fjkVar.j);
    }

    public final int hashCode() {
        int iHashCode = (this.h.a.hashCode() + ((this.g.a.hashCode() + ((this.f.a.hashCode() + ((this.e.a.hashCode() + ((this.d.a.hashCode() + ((this.c.a.hashCode() + ((this.b.a.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        s05 s05Var = this.i;
        int iHashCode2 = (iHashCode + (s05Var == null ? 0 : s05Var.a.hashCode())) * 31;
        rl9 rl9Var = this.j;
        return iHashCode2 + (rl9Var != null ? rl9Var.a.hashCode() : 0);
    }

    public final String toString() {
        return "MapboxTextProperties(text=" + this.a + ", textColor=" + this.b + ", textFont=" + this.c + ", textSize=" + this.d + ", textOffset=" + this.e + ", textAllowOverlap=" + this.f + ", textIgnorePlacement=" + this.g + ", textAnchorValue=" + this.h + ", textHaloColor=" + this.i + ", textHaloWidth=" + this.j + ")";
    }
}
