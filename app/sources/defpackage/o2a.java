package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o2a {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public o2a(Context context) {
        boolean zW0 = bb20.w0(context, R.attr.elevationOverlayEnabled, false);
        TypedValue typedValueV0 = bb20.v0(R.attr.elevationOverlayColor, context);
        int i = typedValueV0 != null ? typedValueV0.data : 0;
        TypedValue typedValueV1 = bb20.v0(R.attr.elevationOverlayAccentColor, context);
        int i2 = typedValueV1 != null ? typedValueV1.data : 0;
        TypedValue typedValueV2 = bb20.v0(R.attr.colorSurface, context);
        int i3 = typedValueV2 != null ? typedValueV2.data : 0;
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zW0;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || r05.d(i, 255) != this.d) {
            return i;
        }
        float f3 = this.e;
        float fMin = (f3 <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iL = a930.L(r05.d(i, 255), fMin, this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iL = r05.b(r05.d(i2, f), iL);
        }
        return r05.d(iL, iAlpha);
    }
}
