package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sg4 implements tg4 {
    public final apy a;
    public final cpy b;
    public final tfg c;
    public final bhv d;

    public sg4(apy apyVar, apy apyVar2, tfg tfgVar, bhv bhvVar) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = tfgVar;
        this.d = bhvVar;
    }

    @Override // defpackage.tg4
    public final tfg a() {
        return this.c;
    }

    @Override // defpackage.tg4
    public final Integer b() {
        return null;
    }

    @Override // defpackage.tg4
    public final String c() {
        return this.d.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg4)) {
            return false;
        }
        sg4 sg4Var = (sg4) obj;
        return this.a.equals(sg4Var.a) && Intrinsics.f(this.b, sg4Var.b) && this.c.equals(sg4Var.c) && this.d.equals(sg4Var.d);
    }

    @Override // defpackage.tg4
    public final cpy getDescription() {
        return this.b;
    }

    @Override // defpackage.tg4
    public final cpy getName() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return this.d.hashCode() + fbu.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.c.b);
    }

    public final String toString() {
        return "TrailMap(name=" + this.a + ", description=" + this.b + ", thumbnailUrls=" + this.c + ", identifier=" + this.d + ")";
    }
}
