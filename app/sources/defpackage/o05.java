package defpackage;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o05 extends p05 {
    public final String b;

    public o05(String str) {
        str.getClass();
        this.b = str;
    }

    public final int d() {
        try {
            return Color.parseColor(this.b);
        } catch (IllegalArgumentException | StringIndexOutOfBoundsException unused) {
            return -65281;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o05) && Intrinsics.f(this.b, ((o05) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return d6e.B("ColorString(colorString=", this.b, ")");
    }
}
