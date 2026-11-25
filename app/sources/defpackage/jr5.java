package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jr5 {
    public static final boolean a;
    public static final boolean b;

    static {
        HashMap map = new HashMap();
        Boolean bool = Boolean.FALSE;
        map.put("loads", bool);
        map.put("substitutions", bool);
        String property = System.getProperty("config.trace");
        if (property != null) {
            for (String str : property.split(",")) {
                if (str.equals("loads")) {
                    map.put("loads", Boolean.TRUE);
                } else if (str.equals("substitutions")) {
                    map.put("substitutions", Boolean.TRUE);
                } else {
                    System.err.println("config.trace property contains unknown trace topic '" + str + "'");
                }
            }
        }
        a = ((Boolean) map.get("loads")).booleanValue();
        b = ((Boolean) map.get("substitutions")).booleanValue();
    }
}
