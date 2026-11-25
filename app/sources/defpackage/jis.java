package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jis {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public jis(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jis)) {
            return false;
        }
        jis jisVar = (jis) obj;
        return Intrinsics.f(this.a, jisVar.a) && Intrinsics.f(this.b, jisVar.b) && this.c == jisVar.c && this.d.equals(jisVar.d);
    }

    public final int hashCode() {
        return fbu.a(d6e.a(this.c, fbu.a(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RecordingTelemetryItem(title=", this.a, ", value=", this.b, ", icon=");
        sbW.append(this.c);
        sbW.append(", editCaption=");
        sbW.append(this.d);
        sbW.append(", clickAction=null)");
        return sbW.toString();
    }
}
