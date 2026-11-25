package defpackage;

import android.content.res.Resources;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zmf {
    public static final Map a;
    public static final Map b;

    static {
        Double dValueOf = Double.valueOf(0.0d);
        Double dValueOf2 = Double.valueOf(231.0d);
        Double dValueOf3 = Double.valueOf(83.0d);
        Double dValueOf4 = Double.valueOf(253.0d);
        Double dValueOf5 = Double.valueOf(0.2d);
        Pair pair = new Pair(dValueOf, new Double[]{dValueOf2, dValueOf3, dValueOf4, dValueOf5});
        Double dValueOf6 = Double.valueOf(0.25d);
        Double dValueOf7 = Double.valueOf(0.3d);
        Pair pair2 = new Pair(dValueOf6, new Double[]{dValueOf2, dValueOf3, dValueOf4, dValueOf7});
        Double dValueOf8 = Double.valueOf(0.5d);
        Double dValueOf9 = Double.valueOf(0.65d);
        Pair pair3 = new Pair(dValueOf8, new Double[]{dValueOf2, dValueOf3, dValueOf4, dValueOf9});
        Double dValueOf10 = Double.valueOf(162.0d);
        Double dValueOf11 = Double.valueOf(54.0d);
        Double dValueOf12 = Double.valueOf(247.0d);
        Double dValueOf13 = Double.valueOf(0.7d);
        Pair pair4 = new Pair(dValueOf9, new Double[]{dValueOf10, dValueOf11, dValueOf12, dValueOf13});
        Double dValueOf14 = Double.valueOf(0.95d);
        Double dValueOf15 = Double.valueOf(93.0d);
        Double dValueOf16 = Double.valueOf(25.0d);
        Double dValueOf17 = Double.valueOf(240.0d);
        Double dValueOf18 = Double.valueOf(0.8d);
        a = sjk.e(pair, pair2, pair3, pair4, new Pair(dValueOf14, new Double[]{dValueOf15, dValueOf16, dValueOf17, dValueOf18}));
        Double dValueOf19 = Double.valueOf(88.0d);
        Double dValueOf20 = Double.valueOf(1.0d);
        Double dValueOf21 = Double.valueOf(101.0d);
        Pair pair5 = new Pair(dValueOf, new Double[]{dValueOf19, dValueOf20, dValueOf21, dValueOf5});
        Pair pair6 = new Pair(dValueOf6, new Double[]{dValueOf19, dValueOf20, dValueOf21, dValueOf7});
        Pair pair7 = new Pair(dValueOf8, new Double[]{Double.valueOf(136.0d), Double.valueOf(2.0d), Double.valueOf(176.0d), Double.valueOf(0.6d)});
        Pair pair8 = new Pair(dValueOf9, new Double[]{Double.valueOf(183.0d), Double.valueOf(120.0d), Double.valueOf(252.0d), dValueOf13});
        Double dValueOf22 = Double.valueOf(255.0d);
        b = sjk.e(pair5, pair6, pair7, pair8, new Pair(dValueOf14, new Double[]{dValueOf22, dValueOf22, dValueOf22, dValueOf18}));
    }

    public static pho a(List list, boolean z, Resources resources) {
        list.getClass();
        resources.getClass();
        Pair pair = z ? new Pair(b, Integer.valueOf(resources.getColor(R.color.legend_gradient_background_brush_color_satellite, null))) : new Pair(a, Integer.valueOf(resources.getColor(R.color.legend_gradient_background_brush_color_base_map, null)));
        Map map = (Map) pair.b;
        int iIntValue = ((Number) pair.c).intValue();
        qlo qloVar = qlo.HeatmapOverlay;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            double dDoubleValue = ((Number) entry.getKey()).doubleValue();
            Double[] dArr = (Double[]) entry.getValue();
            double dDoubleValue2 = dArr[0].doubleValue();
            double dDoubleValue3 = dArr[1].doubleValue();
            double dDoubleValue4 = dArr[2].doubleValue();
            arrayList.add(new d05(String.format(Locale.ROOT, "#%02X%02X%02X%02X", Arrays.copyOf(new Object[]{Integer.valueOf((int) (255.0d * dArr[3].doubleValue())), Integer.valueOf(ixr.d((int) dDoubleValue2, 0, 255)), Integer.valueOf(ixr.d((int) dDoubleValue3, 0, 255)), Integer.valueOf(ixr.d((int) dDoubleValue4, 0, 255))}, 4)), (float) dDoubleValue));
        }
        return new pho(qloVar, arrayList, new m3f(list), iIntValue);
    }
}
