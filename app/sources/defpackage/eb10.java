package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class eb10 implements fb10 {
    public final int a;
    public final cpy b;
    public final qlo c;
    public final int d;

    public eb10(int i) {
        bpy bpyVar = new bpy(R.string.trail_advanced_conditions_unentitled_temperature_card_title);
        qlo qloVar = qlo.TemperatureOverlay;
        qloVar.getClass();
        this.a = 2131232856;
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
        if (!(obj instanceof eb10)) {
            return false;
        }
        eb10 eb10Var = (eb10) obj;
        return this.a == eb10Var.a && Intrinsics.f(this.b, eb10Var.b) && this.c == eb10Var.c && this.d == eb10Var.d;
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
        return "Temperature(backgroundResId=" + this.a + ", title=" + this.b + ", overlayType=" + this.c + ", lottieRes=" + this.d + ")";
    }
}
