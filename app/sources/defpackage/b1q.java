package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b1q implements c1q {
    public final String a;
    public final ayp b;
    public final boolean c;

    public b1q(String str, ayp aypVar, boolean z) {
        this.a = str;
        this.b = aypVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1q)) {
            return false;
        }
        b1q b1qVar = (b1q) obj;
        return Intrinsics.f(this.a, b1qVar.a) && Intrinsics.f(this.b, b1qVar.b) && this.c == b1qVar.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ayp aypVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (aypVar != null ? aypVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(permitName=");
        sb.append(this.a);
        sb.append(", booking=");
        sb.append(this.b);
        sb.append(", isReminderSet=");
        return u.m(")", sb, this.c);
    }
}
