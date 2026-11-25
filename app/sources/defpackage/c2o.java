package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c2o extends wci {
    public final /* synthetic */ byte q = 1;
    public final int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2o(Context context, int i) {
        super(context);
        context.getClass();
        this.r = i;
    }

    @Override // defpackage.wci
    public int a(int i, int i2, int i3, int i4, int i5) {
        switch (this.q) {
            case 0:
                int iA = super.a(i, i2, i3, i4, i5);
                int i6 = this.r;
                if (i5 != -1) {
                    if (i5 != 1) {
                        if (iA <= 0) {
                            if (iA >= 0) {
                                return 0;
                            }
                        }
                    }
                    return iA - i6;
                }
                return iA + i6;
            default:
                return super.a(i, i2, i3, i4, i5);
        }
    }

    @Override // defpackage.wci
    public final float b(DisplayMetrics displayMetrics) {
        float f;
        float f2;
        switch (this.q) {
            case 0:
                f = displayMetrics != null ? displayMetrics.densityDpi : 1;
                f2 = 120.0f;
                break;
            default:
                displayMetrics.getClass();
                f = displayMetrics.densityDpi;
                f2 = 25.0f;
                break;
        }
        return f2 / f;
    }

    @Override // defpackage.wci
    public int e() {
        switch (this.q) {
            case 1:
                return this.r;
            default:
                return super.e();
        }
    }

    @Override // defpackage.wci
    public int g() {
        switch (this.q) {
            case 1:
                return this.r;
            default:
                return super.g();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2o(int i, Context context) {
        super(context);
        this.r = i;
    }
}
