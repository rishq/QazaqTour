package defpackage;

import android.os.Build;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ui9 {
    public final DisplayCutout a;

    public ui9(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final zng a() {
        return Build.VERSION.SDK_INT >= 30 ? zng.d(p0n.d(this.a)) : zng.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ui9.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ui9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
