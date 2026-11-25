package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class z430 extends y430 {
    public z430(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var, windowInsets);
    }

    @Override // defpackage.f530
    public i530 a() {
        return i530.h(this.c.consumeDisplayCutout(), null);
    }

    @Override // defpackage.x430, defpackage.f530
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z430)) {
            return false;
        }
        z430 z430Var = (z430) obj;
        return Objects.equals(this.c, z430Var.c) && Objects.equals(this.g, z430Var.g) && x430.M(this.h, z430Var.h);
    }

    @Override // defpackage.f530
    public ui9 h() {
        DisplayCutout displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new ui9(displayCutout);
    }

    @Override // defpackage.f530
    public int hashCode() {
        return this.c.hashCode();
    }

    public z430(i530 i530Var, z430 z430Var) {
        super(i530Var, z430Var);
    }
}
