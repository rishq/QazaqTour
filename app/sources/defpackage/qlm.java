package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qlm {
    public final ykm a;
    public final Set b;
    public final boolean c;
    public final Integer d;
    public final vie e;
    public final float f;
    public final vie g;
    public final float h;
    public final i43 i;
    public final Set j;

    public qlm(ykm ykmVar, Set set, boolean z, Integer num, vie vieVar, float f, vie vieVar2, float f2, i43 i43Var, Set set2) {
        ykmVar.getClass();
        set.getClass();
        vieVar.getClass();
        vieVar2.getClass();
        i43Var.getClass();
        set2.getClass();
        this.a = ykmVar;
        this.b = set;
        this.c = z;
        this.d = num;
        this.e = vieVar;
        this.f = f;
        this.g = vieVar2;
        this.h = f2;
        this.i = i43Var;
        this.j = set2;
    }

    public static qlm a(qlm qlmVar, LinkedHashSet linkedHashSet, boolean z, Integer num, vie vieVar, float f, vie vieVar2, float f2, i43 i43Var, Set set, int i) {
        Set set2 = linkedHashSet;
        ykm ykmVar = qlmVar.a;
        if ((i & 2) != 0) {
            set2 = qlmVar.b;
        }
        if ((i & 4) != 0) {
            z = qlmVar.c;
        }
        if ((i & 8) != 0) {
            num = qlmVar.d;
        }
        if ((i & 16) != 0) {
            vieVar = qlmVar.e;
        }
        if ((i & 32) != 0) {
            f = qlmVar.f;
        }
        if ((i & 64) != 0) {
            vieVar2 = qlmVar.g;
        }
        if ((i & 128) != 0) {
            f2 = qlmVar.h;
        }
        if ((i & 256) != 0) {
            i43Var = qlmVar.i;
        }
        if ((i & 512) != 0) {
            set = qlmVar.j;
        }
        Set set3 = set;
        qlmVar.getClass();
        ykmVar.getClass();
        set2.getClass();
        vieVar.getClass();
        vieVar2.getClass();
        i43Var.getClass();
        set3.getClass();
        i43 i43Var2 = i43Var;
        float f3 = f2;
        vie vieVar3 = vieVar2;
        float f4 = f;
        vie vieVar4 = vieVar;
        Integer num2 = num;
        return new qlm(ykmVar, set2, z, num2, vieVar4, f4, vieVar3, f3, i43Var2, set3);
    }

    public final boolean b(xkm xkmVar) {
        xkmVar.getClass();
        return this.b.contains(xkmVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlm)) {
            return false;
        }
        qlm qlmVar = (qlm) obj;
        return Intrinsics.f(this.a, qlmVar.a) && Intrinsics.f(this.b, qlmVar.b) && this.c == qlmVar.c && Intrinsics.f(this.d, qlmVar.d) && Intrinsics.f(this.e, qlmVar.e) && Float.compare(this.f, qlmVar.f) == 0 && Intrinsics.f(this.g, qlmVar.g) && Float.compare(this.h, qlmVar.h) == 0 && this.i == qlmVar.i && Intrinsics.f(this.j, qlmVar.j);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.c(this.b, this.a.hashCode() * 31, 31), 31, this.c);
        Integer num = this.d;
        return this.j.hashCode() + ((this.i.hashCode() + h18.b(jwo.a(this.g, h18.b(jwo.a(this.e, (iB + (num == null ? 0 : num.hashCode())) * 31, 31), this.f, 31), 31), this.h, 31)) * 31);
    }

    public final String toString() {
        return "NavigatorSandboxViewState(fixtures=" + this.a + ", visibleFixtures=" + this.b + ", isRecording=" + this.c + ", selectedPhotoIndex=" + this.d + ", userPoint=" + this.e + ", scrubFraction=" + this.f + ", scrubCoordinate=" + this.g + ", forecastOffsetHours=" + this.h + ", baseLayer=" + this.i + ", appliedOverlays=" + this.j + ")";
    }
}
