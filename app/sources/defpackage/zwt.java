package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zwt {
    public final String a;
    public final ywt b;

    public zwt(String str, ywt ywtVar) {
        str.getClass();
        ywtVar.getClass();
        this.a = str;
        this.b = ywtVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zwt)) {
            return false;
        }
        zwt zwtVar = (zwt) obj;
        return Intrinsics.f(this.a, zwtVar.a) && this.b == zwtVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RouteAlert(message=" + d6e.B("Message(value=", this.a, ")") + ", iconCode=" + this.b + ")";
    }
}
