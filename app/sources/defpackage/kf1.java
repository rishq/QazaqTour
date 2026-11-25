package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kf1 implements nf1 {
    public final String a;
    public final ef1 b;

    public kf1(String str) {
        str.getClass();
        this.a = str;
        this.b = new ef1(R.string.styled_stat_distance_km_label);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof kf1) && Intrinsics.f(this.a, ((kf1) obj).a);
    }

    @Override // defpackage.qf1
    public final gf1 getLabel() {
        return this.b;
    }

    @Override // defpackage.nf1
    public final String getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("Kilometer(value=", this.a, ")");
    }
}
