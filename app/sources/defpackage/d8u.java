package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d8u {
    public final uz a;
    public final String b;
    public final pau c;
    public final fi d;

    public d8u(uz uzVar, String str, pau pauVar, fi fiVar) {
        uzVar.getClass();
        str.getClass();
        pauVar.getClass();
        fiVar.getClass();
        this.a = uzVar;
        this.b = str;
        this.c = pauVar;
        this.d = fiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8u)) {
            return false;
        }
        d8u d8uVar = (d8u) obj;
        return this.a == d8uVar.a && Intrinsics.f(this.b, d8uVar.b) && this.c == d8uVar.c && this.d == d8uVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ActivityType(uid=" + this.a + ", name=" + d6e.B("Name(value=", this.b, ")") + ", routingMode=" + this.c + ", icon=" + this.d + ")";
    }
}
