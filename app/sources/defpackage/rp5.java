package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rp5 {
    public final fn3 a;
    public final n030 b;
    public final yfy c;
    public final Resources d;

    public rp5(fn3 fn3Var, n030 n030Var, yfy yfyVar, Resources resources) {
        yfyVar.getClass();
        resources.getClass();
        this.a = fn3Var;
        this.b = n030Var;
        this.c = yfyVar;
        this.d = resources;
    }

    public final String a(float f) {
        String string = (f <= 0.0f || f >= 1.0f) ? String.format(Locale.getDefault(), "%.0f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1)) : this.d.getString(R.string.trail_advanced_conditions_overlay_snow_depth_less_than_one);
        string.getClass();
        return string;
    }
}
