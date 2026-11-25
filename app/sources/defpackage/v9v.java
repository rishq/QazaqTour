package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v9v extends w9v {
    public final String a;
    public final String b;
    public final c9e c;

    public v9v(String str, String str2, c9e c9eVar) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = c9eVar;
    }

    @Override // defpackage.w9v
    public final String a() {
        return this.b;
    }

    @Override // defpackage.w9v
    public final c9e b() {
        return this.c;
    }

    @Override // defpackage.w9v
    public final String c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v9v)) {
            return false;
        }
        v9v v9vVar = (v9v) obj;
        return this.a.equals(v9vVar.a) && Intrinsics.f(this.b, v9vVar.b) && this.c.equals(v9vVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Trail(uniqueId=", this.a, ", groupName=", this.b, ", photo=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
