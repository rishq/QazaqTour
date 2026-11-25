package defpackage;

import com.alltrails.invalid.localmunity.service.privacy.a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d40 {
    public final c40 a;
    public final h40 b;
    public final k40 c;
    public final n40 d;
    public final ArrayList e;
    public final a f;
    public final ArrayList g;
    public final a50 h;
    public final c50 i;
    public final ArrayList j;

    public d40(c40 c40Var, h40 h40Var, k40 k40Var, n40 n40Var, ArrayList arrayList, a aVar, ArrayList arrayList2, a50 a50Var, c50 c50Var, ArrayList arrayList3) {
        this.a = c40Var;
        this.b = h40Var;
        this.c = k40Var;
        this.d = n40Var;
        this.e = arrayList;
        this.f = aVar;
        this.g = arrayList2;
        this.h = a50Var;
        this.i = c50Var;
        this.j = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d40)) {
            return false;
        }
        d40 d40Var = (d40) obj;
        return this.a.equals(d40Var.a) && this.b.equals(d40Var.b) && Intrinsics.f(this.c, d40Var.c) && this.d.equals(d40Var.d) && this.e.equals(d40Var.e) && Intrinsics.f(this.f, d40Var.f) && this.g.equals(d40Var.g) && this.h.equals(d40Var.h) && Intrinsics.f(this.i, d40Var.i) && this.j.equals(d40Var.j);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        k40 k40Var = this.c;
        int iC = jwo.c(this.e, (this.d.hashCode() + ((iHashCode + (k40Var == null ? 0 : k40Var.hashCode())) * 31)) * 31, 31);
        a aVar = this.f;
        int iHashCode2 = (this.h.hashCode() + jwo.c(this.g, (iC + (aVar == null ? 0 : aVar.hashCode())) * 31, 31)) * 31;
        c50 c50Var = this.i;
        return this.j.hashCode() + ((iHashCode2 + (c50Var != null ? c50Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Core(basicInfo=" + this.a + ", identity=" + this.b + ", location=" + this.c + ", metadata=" + this.d + ", photos=" + this.e + ", privacyLevel=" + this.f + ", routes=" + this.g + ", summaryStats=" + this.h + ", user=" + this.i + ", waypoints=" + this.j + ")";
    }
}
