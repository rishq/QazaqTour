package defpackage;

import android.text.TextUtils;
import com.google.android.gms.wearable.Asset;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w78 {
    public final HashMap a = new HashMap();

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (!(obj instanceof w78)) {
            return false;
        }
        HashMap map = ((w78) obj).a;
        HashMap map2 = this.a;
        if (map2.size() != map.size()) {
            return false;
        }
        for (String str : map2.keySet()) {
            Object obj2 = map2.get(str);
            Object obj3 = map.get(str);
            if (obj2 instanceof Asset) {
                if (!(obj3 instanceof Asset)) {
                    return false;
                }
                Asset asset = (Asset) obj2;
                String str2 = asset.c;
                Asset asset2 = (Asset) obj3;
                if (TextUtils.isEmpty(str2)) {
                    zEquals = Arrays.equals(asset.b, asset2.b);
                } else {
                    cn1.x(str2);
                    zEquals = str2.equals(asset2.c);
                }
                if (!zEquals) {
                    return false;
                }
            } else if (obj2 instanceof String[]) {
                if (!(obj3 instanceof String[]) || !Arrays.equals((String[]) obj2, (String[]) obj3)) {
                    return false;
                }
            } else if (obj2 instanceof long[]) {
                if (!(obj3 instanceof long[]) || !Arrays.equals((long[]) obj2, (long[]) obj3)) {
                    return false;
                }
            } else if (obj2 instanceof float[]) {
                if (!(obj3 instanceof float[]) || !Arrays.equals((float[]) obj2, (float[]) obj3)) {
                    return false;
                }
            } else if (obj2 instanceof byte[]) {
                if (!(obj3 instanceof byte[]) || !Arrays.equals((byte[]) obj2, (byte[]) obj3)) {
                    return false;
                }
            } else if (!al6.o0(obj2, obj3)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 29;
    }

    public final String toString() {
        return this.a.toString();
    }
}
