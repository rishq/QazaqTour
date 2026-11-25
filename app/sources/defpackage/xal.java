package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xal implements Interpolator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tx9 b;

    public /* synthetic */ xal(tx9 tx9Var, byte b) {
        this.a = b;
        this.b = tx9Var;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        double dC;
        switch (this.a) {
            case 0:
                dC = this.b.c(f);
                break;
            case 1:
                dC = this.b.c(f);
                break;
            default:
                dC = this.b.c(f);
                break;
        }
        return (float) dC;
    }
}
