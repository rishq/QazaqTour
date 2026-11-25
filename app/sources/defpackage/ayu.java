package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ayu extends x0 {
    public long d;
    public long[] e;
    public long[] f;

    public static Serializable V1(int i, lop lopVar) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(lopVar.t()));
        }
        if (i == 1) {
            return Boolean.valueOf(lopVar.z() == 1);
        }
        if (i == 2) {
            return X1(lopVar);
        }
        if (i != 3) {
            if (i == 8) {
                return W1(lopVar);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(lopVar.t()));
                lopVar.N(2);
                return date;
            }
            int iD = lopVar.D();
            ArrayList arrayList = new ArrayList(iD);
            for (int i2 = 0; i2 < iD; i2++) {
                Serializable serializableV1 = V1(lopVar.z(), lopVar);
                if (serializableV1 != null) {
                    arrayList.add(serializableV1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strX1 = X1(lopVar);
            int iZ = lopVar.z();
            if (iZ == 9) {
                return map;
            }
            Serializable serializableV2 = V1(iZ, lopVar);
            if (serializableV2 != null) {
                map.put(strX1, serializableV2);
            }
        }
    }

    public static HashMap W1(lop lopVar) {
        int iD = lopVar.D();
        HashMap map = new HashMap(iD);
        for (int i = 0; i < iD; i++) {
            String strX1 = X1(lopVar);
            Serializable serializableV1 = V1(lopVar.z(), lopVar);
            if (serializableV1 != null) {
                map.put(strX1, serializableV1);
            }
        }
        return map;
    }

    public static String X1(lop lopVar) {
        int iG = lopVar.G();
        int i = lopVar.b;
        lopVar.N(iG);
        return new String(lopVar.a, i, iG);
    }
}
