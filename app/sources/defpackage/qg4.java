package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qg4 implements tg4 {
    public final apy a;
    public final cpy b;
    public final tfg c;
    public final Integer d;
    public final ngv e;
    public final long f;

    public qg4(apy apyVar, apy apyVar2, tfg tfgVar, Integer num, ngv ngvVar, long j) {
        this.a = apyVar;
        this.b = apyVar2;
        this.c = tfgVar;
        this.d = num;
        this.e = ngvVar;
        this.f = j;
    }

    @Override // defpackage.tg4
    public final tfg a() {
        return this.c;
    }

    @Override // defpackage.tg4
    public final Integer b() {
        return this.d;
    }

    @Override // defpackage.tg4
    public final String c() {
        return this.e.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg4)) {
            return false;
        }
        qg4 qg4Var = (qg4) obj;
        return this.a.equals(qg4Var.a) && Intrinsics.f(this.b, qg4Var.b) && this.c.equals(qg4Var.c) && this.d.equals(qg4Var.d) && this.e.equals(qg4Var.e) && this.f == qg4Var.f;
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
        return Long.hashCode(this.f) + ((this.e.hashCode() + ((this.d.hashCode() + fbu.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.c.b)) * 31)) * 31);
    }

    public final String toString() {
        return "MyList(name=" + this.a + ", description=" + this.b + ", thumbnailUrls=" + this.c + ", fallbackIconResId=" + this.d + ", identifier=" + this.e + ", userRemoteId=" + this.f + ")";
    }
}
