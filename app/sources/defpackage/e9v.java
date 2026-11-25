package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e9v implements f9v {
    public final String a;
    public final yiy b;

    public e9v(String str, uiy uiyVar) {
        str.getClass();
        uiyVar.getClass();
        this.a = str;
        this.b = uiyVar;
    }

    @Override // defpackage.f9v
    public final boolean a(String str) {
        return StringsKt.L(this.a, str, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9v)) {
            return false;
        }
        e9v e9vVar = (e9v) obj;
        return Intrinsics.f(this.a, e9vVar.a) && Intrinsics.f(this.b, e9vVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Text(text=" + this.a + ", style=" + this.b + ")";
    }
}
