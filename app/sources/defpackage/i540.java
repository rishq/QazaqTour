package defpackage;

import android.os.Bundle;
import io.ktor.sse.ServerSentEventKt;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i540 {
    public static final i540 f = new i540((Boolean) null, 100, (Boolean) null, (String) null);
    public final int a;
    public final String b;
    public final Boolean c;
    public final String d;
    public final EnumMap e;

    public i540(Boolean bool, int i, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(xp60.class);
        this.e = enumMap;
        enumMap.put(xp60.AD_USER_DATA, bool == null ? gq60.UNINITIALIZED : bool.booleanValue() ? gq60.GRANTED : gq60.DENIED);
        this.a = i;
        this.b = e();
        this.c = bool2;
        this.d = str;
    }

    public static Boolean a(Bundle bundle) {
        gq60 gq60VarG;
        if (bundle == null || (gq60VarG = zp60.g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i = c840.a[gq60VarG.ordinal()];
        if (i == 3) {
            return Boolean.FALSE;
        }
        if (i != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static i540 b(int i, Bundle bundle) {
        if (bundle == null) {
            return new i540((Boolean) null, i, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(xp60.class);
        for (xp60 xp60Var : eq60.DMA.zza()) {
            enumMap.put(xp60Var, zp60.g(bundle.getString(xp60Var.zze)));
        }
        return new i540(enumMap, i, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static i540 c(String str) {
        if (str == null || str.length() <= 0) {
            return f;
        }
        String[] strArrSplit = str.split(ServerSentEventKt.COLON);
        int i = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(xp60.class);
        xp60[] xp60VarArrZza = eq60.DMA.zza();
        int length = xp60VarArrZza.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            enumMap.put(xp60VarArrZza[i3], zp60.f(strArrSplit[i2].charAt(0)));
            i3++;
            i2++;
        }
        return new i540(enumMap, i, (Boolean) null, (String) null);
    }

    public final gq60 d() {
        gq60 gq60Var = (gq60) this.e.get(xp60.AD_USER_DATA);
        return gq60Var == null ? gq60.UNINITIALIZED : gq60Var;
    }

    public final String e() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        for (xp60 xp60Var : eq60.DMA.zza()) {
            sb.append(ServerSentEventKt.COLON);
            sb.append(zp60.a((gq60) this.e.get(xp60Var)));
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i540)) {
            return false;
        }
        i540 i540Var = (i540) obj;
        if (this.b.equalsIgnoreCase(i540Var.b) && Objects.equals(this.c, i540Var.c)) {
            return Objects.equals(this.d, i540Var.d);
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Boolean bool = this.c;
        if (bool == null) {
            i = 3;
        } else {
            i = bool == Boolean.TRUE ? 7 : 13;
        }
        String str = this.d;
        return ((str == null ? 17 : str.hashCode()) * 137) + (i * 29) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(zp60.b(this.a));
        for (xp60 xp60Var : eq60.DMA.zza()) {
            sb.append(",");
            sb.append(xp60Var.zze);
            sb.append("=");
            gq60 gq60Var = (gq60) this.e.get(xp60Var);
            if (gq60Var == null) {
                sb.append("uninitialized");
            } else {
                int i = c840.a[gq60Var.ordinal()];
                if (i == 1) {
                    sb.append("uninitialized");
                } else if (i == 2) {
                    sb.append("eu_consent_policy");
                } else if (i == 3) {
                    sb.append("denied");
                } else if (i == 4) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    public i540(EnumMap enumMap, int i, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(xp60.class);
        this.e = enumMap2;
        enumMap2.putAll(enumMap);
        this.a = i;
        this.b = e();
        this.c = bool;
        this.d = str;
    }
}
