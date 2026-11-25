package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fih {
    public static final fih e = new fih(0, 0, 0, ModuleDescriptor.MODULE_VERSION);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;

    public fih(int i, int i2, int i3, int i4) {
        this((i4 & 1) != 0 ? -1 : i, (Boolean) null, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? -1 : i3);
    }

    public final yeg a(boolean z) {
        int i = this.a;
        eih eihVar = new eih(i);
        if (i == -1) {
            eihVar = null;
        }
        int i2 = eihVar != null ? eihVar.a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        gih gihVar = new gih(i3);
        if (i3 == 0) {
            gihVar = null;
        }
        int i4 = gihVar != null ? gihVar.a : 1;
        int i5 = this.d;
        xeg xegVar = i5 != -1 ? new xeg(i5) : null;
        return new yeg(z, i2, zBooleanValue, i4, xegVar != null ? xegVar.a : 1, w7j.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fih)) {
            return false;
        }
        fih fihVar = (fih) obj;
        return this.a == fihVar.a && Intrinsics.f(this.b, fihVar.b) && this.c == fihVar.c && this.d == fihVar.d;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        return d6e.a(this.d, d6e.a(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 29791);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) eih.a(this.a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) gih.a(this.c)) + ", imeAction=" + ((Object) xeg.a(this.d)) + ", platformImeOptions=nullshowKeyboardOnFocus=null, hintLocales=null)";
    }

    public fih(int i, Boolean bool, int i2, int i3) {
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
    }

    public fih(int i) {
        this(2, Boolean.FALSE, 0, i);
    }
}
