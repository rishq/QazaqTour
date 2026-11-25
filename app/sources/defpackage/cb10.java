package defpackage;

import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cb10 implements fb10 {
    public final int a;
    public final cpy b;
    public final qlo c;
    public final int d;

    public cb10(int i) {
        bpy bpyVar = new bpy(R.string.trail_advanced_conditions_unentitled_precipitation_card_title);
        qlo qloVar = qlo.PrecipitationOverlay;
        qloVar.getClass();
        this.a = 2131232854;
        this.b = bpyVar;
        this.c = qloVar;
        this.d = i;
    }

    @Override // defpackage.fb10
    public final int a() {
        return this.d;
    }

    @Override // defpackage.fb10
    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cb10)) {
            return false;
        }
        cb10 cb10Var = (cb10) obj;
        return this.a == cb10Var.a && Intrinsics.f(this.b, cb10Var.b) && this.c == cb10Var.c && this.d == cb10Var.d;
    }

    @Override // defpackage.fb10
    public final qlo getOverlayType() {
        return this.c;
    }

    @Override // defpackage.fb10
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + rr4.b(this.b, Integer.hashCode(this.a) * 31, 31)) * 31);
    }

    public final String toString() {
        return "Precipitation(backgroundResId=" + this.a + ", title=" + this.b + ", overlayType=" + this.c + ", lottieRes=" + this.d + ")";
    }
}
