package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dt20 implements et20 {
    public final boolean a;
    public final String b;

    public dt20(String str, boolean z) {
        str.getClass();
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt20)) {
            return false;
        }
        dt20 dt20Var = (dt20) obj;
        return this.a == dt20Var.a && Intrinsics.f(this.b, dt20Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TranslationToggled(translatingToOriginal=" + this.a + ", languageSelected=" + this.b + ")";
    }
}
