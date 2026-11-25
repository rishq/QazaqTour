package defpackage;

import android.graphics.Bitmap;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mhw {
    public static final Bitmap.Config[] d;
    public static final Bitmap.Config[] e;
    public static final Bitmap.Config[] f;
    public static final Bitmap.Config[] g;
    public static final Bitmap.Config[] h;
    public final lnj a = new lnj((byte) 1);
    public final p9b b = new p9b(HttpConstants.CR);
    public final HashMap c = new HashMap();

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strC = c(ta20.E(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(strC);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    public final Bitmap b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iF = ta20.F(config) * i * i2;
        lnj lnjVar = this.a;
        ArrayDeque arrayDeque = (ArrayDeque) lnjVar.c;
        gvq gvqVarV1 = (gvq) arrayDeque.poll();
        if (gvqVarV1 == null) {
            gvqVarV1 = lnjVar.V1();
        }
        lhw lhwVar = (lhw) gvqVarV1;
        lhwVar.b = iF;
        lhwVar.c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = e;
        } else {
            int i3 = khw.a[config.ordinal()];
            if (i3 == 1) {
                configArr = d;
            } else if (i3 == 2) {
                configArr = f;
            } else if (i3 != 3) {
                configArr = i3 != 4 ? new Bitmap.Config[]{config} : h;
            } else {
                configArr = g;
            }
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) d(config2).ceilingKey(Integer.valueOf(iF));
            if (num != null && num.intValue() <= iF * 8) {
                if (num.intValue() == iF && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                lnjVar.w1(lhwVar);
                int iIntValue = num.intValue();
                gvq gvqVarV2 = (gvq) arrayDeque.poll();
                if (gvqVarV2 == null) {
                    gvqVarV2 = lnjVar.V1();
                }
                lhwVar = (lhw) gvqVarV2;
                lhwVar.b = iIntValue;
                lhwVar.c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.b.c(lhwVar);
        if (bitmap != null) {
            a(Integer.valueOf(lhwVar.b), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    public final NavigableMap d(Bitmap.Config config) {
        HashMap map = this.c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iE = ta20.E(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        lnj lnjVar = this.a;
        gvq gvqVarV1 = (gvq) ((ArrayDeque) lnjVar.c).poll();
        if (gvqVarV1 == null) {
            gvqVarV1 = lnjVar.V1();
        }
        lhw lhwVar = (lhw) gvqVarV1;
        lhwVar.b = iE;
        lhwVar.c = config;
        this.b.s(lhwVar, bitmap);
        NavigableMap navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(lhwVar.b));
        navigableMapD.put(Integer.valueOf(lhwVar.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbN = coi.n("SizeConfigStrategy{groupedMap=");
        sbN.append(this.b);
        sbN.append(", sortedSizes=(");
        HashMap map = this.c;
        for (Map.Entry entry : map.entrySet()) {
            sbN.append(entry.getKey());
            sbN.append('[');
            sbN.append(entry.getValue());
            sbN.append("], ");
        }
        if (!map.isEmpty()) {
            sbN.replace(sbN.length() - 2, sbN.length(), "");
        }
        sbN.append(")}");
        return sbN.toString();
    }
}
