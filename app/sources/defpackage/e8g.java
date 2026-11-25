package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e8g {
    public final String a;
    public final dp6 b;

    public e8g(String str) {
        dp6 dp6Var = dp6.Accent;
        str.getClass();
        dp6Var.getClass();
        this.a = str;
        this.b = dp6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8g)) {
            return false;
        }
        e8g e8gVar = (e8g) obj;
        return Intrinsics.f(this.a, e8gVar.a) && this.b == e8gVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BadgeParams(text=" + this.a + ", variant=" + this.b + ")";
    }
}
