package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m010 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("miles", Double.valueOf(3960.0d));
        map.put("nauticalmiles", Double.valueOf(3441.145d));
        map.put("degrees", Double.valueOf(57.2957795d));
        map.put("radians", Double.valueOf(1.0d));
        map.put("inches", Double.valueOf(2.509056E8d));
        map.put("yards", Double.valueOf(6969600.0d));
        Double dValueOf = Double.valueOf(6373000.0d);
        map.put("meters", dValueOf);
        Double dValueOf2 = Double.valueOf(6.373E8d);
        map.put("centimeters", dValueOf2);
        Double dValueOf3 = Double.valueOf(6373.0d);
        map.put("kilometers", dValueOf3);
        map.put("feet", Double.valueOf(2.090879265E7d));
        map.put("centimetres", dValueOf2);
        map.put("metres", dValueOf);
        map.put("kilometres", dValueOf3);
    }

    public static double a(double d) {
        return ((d % 360.0d) * 3.141592653589793d) / 180.0d;
    }
}
