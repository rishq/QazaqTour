package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m2m implements n2m {
    public final i1r a;
    public final cpy b;

    public m2m(i1r i1rVar, cpy cpyVar) {
        i1rVar.getClass();
        cpyVar.getClass();
        this.a = i1rVar;
        this.b = cpyVar;
    }

    @Override // defpackage.r2m
    public final i1r a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2m)) {
            return false;
        }
        m2m m2mVar = (m2m) obj;
        return this.a == m2mVar.a && Intrinsics.f(this.b, m2mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Locked(badge=" + this.a + ", ctaText=" + this.b + ")";
    }
}
