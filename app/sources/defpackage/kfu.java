package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kfu implements mfu {
    public final String a;
    public final String b;

    public kfu(String str) {
        str.getClass();
        this.a = str;
        this.b = d6e.B("DEFAULT(", str, ")");
    }

    @Override // defpackage.mfu
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kfu) && Intrinsics.f(this.a, ((kfu) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Default(value=", this.a, ")");
    }

    public kfu() {
        this(String.valueOf(0));
    }
}
