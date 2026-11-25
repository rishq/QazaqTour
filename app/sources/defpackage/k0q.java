package defpackage;

import java.time.LocalDate;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k0q implements m0q {
    public final LocalDate a;
    public final Set b;
    public final Map c;
    public final Set d;
    public final LocalDate e;
    public final u0q f;

    public k0q(LocalDate localDate, Set set, Map map, Set set2, LocalDate localDate2, u0q u0qVar) {
        set.getClass();
        map.getClass();
        set2.getClass();
        this.a = localDate;
        this.b = set;
        this.c = map;
        this.d = set2;
        this.e = localDate2;
        this.f = u0qVar;
    }

    @Override // defpackage.m0q
    public final LocalDate a() {
        return this.e;
    }

    @Override // defpackage.m0q
    public final Set b() {
        return this.d;
    }

    @Override // defpackage.m0q
    public final LocalDate c() {
        return this.a;
    }

    @Override // defpackage.m0q
    public final u0q d() {
        return this.f;
    }

    @Override // defpackage.m0q
    public final Set e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0q)) {
            return false;
        }
        k0q k0qVar = (k0q) obj;
        return Intrinsics.f(this.a, k0qVar.a) && Intrinsics.f(this.b, k0qVar.b) && Intrinsics.f(this.c, k0qVar.c) && Intrinsics.f(this.d, k0qVar.d) && Intrinsics.f(this.e, k0qVar.e) && Intrinsics.f(this.f, k0qVar.f);
    }

    public final int hashCode() {
        LocalDate localDate = this.a;
        int iC = fbu.c(this.d, yjx.a(fbu.c(this.b, (localDate == null ? 0 : localDate.hashCode()) * 31, 31), 31, this.c), 31);
        LocalDate localDate2 = this.e;
        int iHashCode = (iC + (localDate2 == null ? 0 : localDate2.hashCode())) * 31;
        u0q u0qVar = this.f;
        return iHashCode + (u0qVar != null ? u0qVar.hashCode() : 0);
    }

    @Override // defpackage.m0q
    public final Map i() {
        return this.c;
    }

    public final String toString() {
        return "Active(draftDate=" + this.a + ", creating=" + this.b + ", cancelling=" + this.c + ", failed=" + this.d + ", confirmingDate=" + this.e + ", appliedOutcome=" + this.f + ")";
    }
}
