package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ny20 {
    public final String a;
    public final qlo b;
    public final Integer c;

    public ny20(String str, qlo qloVar) {
        qloVar.getClass();
        this.a = str;
        this.b = qloVar;
        int i = my20.a[qloVar.ordinal()];
        this.c = i != 1 ? i != 2 ? i != 3 ? i != 4 ? null : 2131232544 : Integer.valueOf(R.drawable.overlay_snow_depth_background) : Integer.valueOf(R.drawable.overlay_temperature_background) : 2131232535;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ny20)) {
            return false;
        }
        ny20 ny20Var = (ny20) obj;
        return Intrinsics.f(this.a, ny20Var.a) && this.b == ny20Var.b;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "WeatherMapButtonViewState(staticMapUrl=" + this.a + ", overlayType=" + this.b + ")";
    }
}
