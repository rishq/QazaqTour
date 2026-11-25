package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class za {
    public final ya a;
    public final String b;
    public final apy c;
    public final o05 d;
    public final cpy e;
    public final boolean f;
    public final tfg g;
    public final String h;

    public za(ya yaVar, String str, apy apyVar, o05 o05Var, cpy cpyVar, boolean z, tfg tfgVar, String str2) {
        yaVar.getClass();
        str.getClass();
        str2.getClass();
        this.a = yaVar;
        this.b = str;
        this.c = apyVar;
        this.d = o05Var;
        this.e = cpyVar;
        this.f = z;
        this.g = tfgVar;
        this.h = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za)) {
            return false;
        }
        za zaVar = (za) obj;
        return this.a == zaVar.a && odg.m582equalsimpl0(this.b, zaVar.b) && this.c.equals(zaVar.c) && this.d.equals(zaVar.d) && this.e.equals(zaVar.e) && this.f == zaVar.f && this.g.equals(zaVar.g) && Intrinsics.f(this.h, zaVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + fbu.b(jg3.b(rr4.b(this.e, fbu.a(cy3.b((odg.m583hashCodeimpl(this.b) + (this.a.hashCode() * 31)) * 31, 31, this.c.a), 31, this.d.b), 31), 31, this.f), 31, this.g.b);
    }

    public final String toString() {
        return "AchievementViewState(type=" + this.a + ", imageUrl=" + odg.m585toStringimpl(this.b) + ", title=" + this.c + ", backgroundColor=" + this.d + ", value=" + this.e + ", useInverseText=" + this.f + ", userStatsMaps=" + this.g + ", achievementKey=" + this.h + ")";
    }
}
