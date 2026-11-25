package defpackage;

import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.alltrails.alltrails.R;
import java.util.WeakHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ghb {
    public final iek a;
    public final hvb b;
    public final xbb c;
    public final acb d;
    public final acb e;

    public ghb(iek iekVar, hvb hvbVar, xbb xbbVar, acb acbVar, acb acbVar2) {
        iekVar.getClass();
        hvbVar.getClass();
        this.a = iekVar;
        this.b = hvbVar;
        this.c = xbbVar;
        this.d = acbVar;
        this.e = acbVar2;
    }

    public final int a() {
        zng zngVarI;
        View view = (View) this.d.invoke();
        WeakHashMap weakHashMap = tj20.a;
        i530 i530VarA = mj20.a(view);
        if (i530VarA == null || (zngVarI = i530VarA.a.i(2)) == null) {
            return 0;
        }
        return zngVarI.d;
    }

    public final void b(yhb yhbVar) {
        Pair pair;
        zng zngVarI;
        yhbVar.getClass();
        Resources resources = (Resources) this.c.invoke();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.homepage_map_insets_padding);
        int i = fhb.a[yhbVar.ordinal()];
        if (i == 1) {
            pair = new Pair(Integer.valueOf(resources.getDimensionPixelSize(R.dimen.homepage_header_map_full_bleed_height)), Integer.valueOf((int) TypedValue.applyDimension(1, 175.0f, resources.getDisplayMetrics())));
        } else {
            if (i != 2) {
                k530.a();
                return;
            }
            View view = (View) this.d.invoke();
            WeakHashMap weakHashMap = tj20.a;
            i530 i530VarA = mj20.a(view);
            pair = new Pair(Integer.valueOf((i530VarA == null || (zngVarI = i530VarA.a.i(1)) == null) ? 0 : zngVarI.b), Integer.valueOf(a()));
        }
        int iIntValue = ((Number) pair.b).intValue();
        int iIntValue2 = ((Number) pair.c).intValue();
        iek iekVar = this.a;
        iekVar.getClass();
        iekVar.a.m(null, new fek(dimensionPixelSize, new eek(iIntValue, iIntValue2, 0, 0)));
    }
}
