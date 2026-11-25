package defpackage;

import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import java.util.EnumMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zp60 {
    public static final zp60 c = new zp60(100);
    public final EnumMap a;
    public final int b;

    public zp60(int i) {
        EnumMap enumMap = new EnumMap(xp60.class);
        this.a = enumMap;
        xp60 xp60Var = xp60.AD_STORAGE;
        gq60 gq60Var = gq60.UNINITIALIZED;
        enumMap.put(xp60Var, gq60Var);
        enumMap.put(xp60.ANALYTICS_STORAGE, gq60Var);
        this.b = i;
    }

    public static char a(gq60 gq60Var) {
        if (gq60Var == null) {
            return CoreConstants.DASH_CHAR;
        }
        int iOrdinal = gq60Var.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal == 2) {
            return '0';
        }
        if (iOrdinal != 3) {
            return CoreConstants.DASH_CHAR;
        }
        return '1';
    }

    public static String b(int i) {
        if (i == -30) {
            return "TCF";
        }
        if (i == -20) {
            return "API";
        }
        if (i == -10) {
            return "MANIFEST";
        }
        if (i == 0) {
            return "1P_API";
        }
        if (i == 30) {
            return "1P_INIT";
        }
        if (i != 90) {
            return i != 100 ? "OTHER" : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public static zp60 c(int i, Bundle bundle) {
        if (bundle == null) {
            return new zp60(i);
        }
        EnumMap enumMap = new EnumMap(xp60.class);
        for (xp60 xp60Var : eq60.STORAGE.b) {
            enumMap.put(xp60Var, g(bundle.getString(xp60Var.zze)));
        }
        return new zp60(enumMap, i);
    }

    public static zp60 d(int i, String str) {
        EnumMap enumMap = new EnumMap(xp60.class);
        if (str == null) {
            str = "";
        }
        xp60[] xp60VarArrZza = eq60.STORAGE.zza();
        for (int i2 = 0; i2 < xp60VarArrZza.length; i2++) {
            xp60 xp60Var = xp60VarArrZza[i2];
            int i3 = i2 + 2;
            if (i3 < str.length()) {
                enumMap.put(xp60Var, f(str.charAt(i3)));
            } else {
                enumMap.put(xp60Var, gq60.UNINITIALIZED);
            }
        }
        return new zp60(enumMap, i);
    }

    public static gq60 f(char c2) {
        if (c2 == '+') {
            return gq60.POLICY;
        }
        if (c2 != '0') {
            return c2 != '1' ? gq60.UNINITIALIZED : gq60.GRANTED;
        }
        return gq60.DENIED;
    }

    public static gq60 g(String str) {
        if (str == null) {
            return gq60.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return gq60.GRANTED;
        }
        return str.equals("denied") ? gq60.DENIED : gq60.UNINITIALIZED;
    }

    public static boolean h(int i, int i2) {
        if (i == -20 && i2 == -30) {
            return true;
        }
        return (i == -30 && i2 == -20) || i == i2 || i < i2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    public final zp60 e(zp60 zp60Var) {
        EnumMap enumMap = new EnumMap(xp60.class);
        for (xp60 xp60Var : eq60.STORAGE.b) {
            gq60 gq60Var = (gq60) this.a.get(xp60Var);
            gq60 gq60Var2 = (gq60) zp60Var.a.get(xp60Var);
            if (gq60Var == null) {
                gq60Var = gq60Var2;
            } else if (gq60Var2 != null) {
                gq60 gq60Var3 = gq60.UNINITIALIZED;
                if (gq60Var == gq60Var3) {
                    gq60Var = gq60Var2;
                } else if (gq60Var2 != gq60Var3) {
                    gq60 gq60Var4 = gq60.POLICY;
                    if (gq60Var == gq60Var4) {
                        gq60Var = gq60Var2;
                    } else if (gq60Var2 != gq60Var4) {
                        gq60 gq60Var5 = gq60.DENIED;
                        gq60Var = (gq60Var == gq60Var5 || gq60Var2 == gq60Var5) ? gq60Var5 : gq60.GRANTED;
                    }
                }
            }
            if (gq60Var != null) {
                enumMap.put(xp60Var, gq60Var);
            }
        }
        return new zp60(enumMap, 100);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zp60) {
            zp60 zp60Var = (zp60) obj;
            for (xp60 xp60Var : eq60.STORAGE.b) {
                if (this.a.get(xp60Var) == zp60Var.a.get(xp60Var)) {
                }
            }
            if (this.b == zp60Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.b * 17;
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((gq60) it.next()).hashCode();
        }
        return iHashCode;
    }

    public final boolean i(xp60 xp60Var) {
        return ((gq60) this.a.get(xp60Var)) != gq60.DENIED;
    }

    public final zp60 j(zp60 zp60Var) {
        EnumMap enumMap = new EnumMap(xp60.class);
        for (xp60 xp60Var : eq60.STORAGE.b) {
            gq60 gq60Var = (gq60) this.a.get(xp60Var);
            if (gq60Var == gq60.UNINITIALIZED) {
                gq60Var = (gq60) zp60Var.a.get(xp60Var);
            }
            if (gq60Var != null) {
                enumMap.put(xp60Var, gq60Var);
            }
        }
        return new zp60(enumMap, this.b);
    }

    public final boolean k(zp60 zp60Var, xp60... xp60VarArr) {
        for (xp60 xp60Var : xp60VarArr) {
            gq60 gq60Var = (gq60) this.a.get(xp60Var);
            gq60 gq60Var2 = (gq60) zp60Var.a.get(xp60Var);
            gq60 gq60Var3 = gq60.DENIED;
            if (gq60Var == gq60Var3 && gq60Var2 != gq60Var3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String l() {
        int iOrdinal;
        StringBuilder sb = new StringBuilder("G1");
        for (xp60 xp60Var : eq60.STORAGE.zza()) {
            gq60 gq60Var = (gq60) this.a.get(xp60Var);
            char c2 = CoreConstants.DASH_CHAR;
            if (gq60Var != null && (iOrdinal = gq60Var.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c2 = '1';
                } else if (iOrdinal == 2) {
                    c2 = '0';
                } else if (iOrdinal == 3) {
                    c2 = '1';
                }
            }
            sb.append(c2);
        }
        return sb.toString();
    }

    public final String m() {
        StringBuilder sb = new StringBuilder("G1");
        for (xp60 xp60Var : eq60.STORAGE.zza()) {
            sb.append(a((gq60) this.a.get(xp60Var)));
        }
        return sb.toString();
    }

    public final boolean n() {
        return i(xp60.AD_STORAGE);
    }

    public final boolean o() {
        return i(xp60.ANALYTICS_STORAGE);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(b(this.b));
        for (xp60 xp60Var : eq60.STORAGE.b) {
            sb.append(",");
            sb.append(xp60Var.zze);
            sb.append("=");
            gq60 gq60Var = (gq60) this.a.get(xp60Var);
            if (gq60Var == null) {
                gq60Var = gq60.UNINITIALIZED;
            }
            sb.append(gq60Var);
        }
        return sb.toString();
    }

    public zp60(EnumMap enumMap, int i) {
        EnumMap enumMap2 = new EnumMap(xp60.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
        this.b = i;
    }
}
