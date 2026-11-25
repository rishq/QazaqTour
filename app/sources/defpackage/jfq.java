package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jfq implements hfq {
    public static final jfq b = new jfq();

    @Override // defpackage.hfq
    public final boolean b() {
        return true;
    }

    @Override // defpackage.hfq
    public final c6j c(View view, boolean z, long j, float f, float f2, boolean z2, j39 j39Var, float f3) {
        if (z) {
            return new ifq(new Magnifier(view), (byte) 8);
        }
        long jL0 = j39Var.L0(j);
        float fX0 = j39Var.x0(f);
        float fX1 = j39Var.x0(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jL0 != 9205357640488583168L) {
            builder.setSize(gmk.b(Float.intBitsToFloat((int) (jL0 >> 32))), gmk.b(Float.intBitsToFloat((int) (jL0 & 4294967295L))));
        }
        if (!Float.isNaN(fX0)) {
            builder.setCornerRadius(fX0);
        }
        if (!Float.isNaN(fX1)) {
            builder.setElevation(fX1);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new ifq(builder.build(), (byte) 8);
    }
}
