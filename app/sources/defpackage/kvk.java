package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kvk implements lvk {
    public final cpy a;
    public final cpy b;
    public final cpy c;

    public kvk(cpy cpyVar, cpy cpyVar2, cpy cpyVar3) {
        this.a = cpyVar;
        this.b = cpyVar2;
        this.c = cpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kvk)) {
            return false;
        }
        kvk kvkVar = (kvk) obj;
        return this.a.equals(kvkVar.a) && this.b.equals(kvkVar.b) && Intrinsics.f(this.c, kvkVar.c);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        return iB + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "Ready(title=" + this.a + ", ctaButtonCopy=" + this.b + ", subCopy=" + this.c + ")";
    }
}
