package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vt30 extends x0 {
    public long d;
    public long[] e;
    public long[] f;

    public static Serializable V1(int i, rd50 rd50Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(rd50Var.A()));
        }
        if (i == 1) {
            return Boolean.valueOf(rd50Var.t() == 1);
        }
        if (i == 2) {
            return W1(rd50Var);
        }
        if (i != 3) {
            if (i == 8) {
                return X1(rd50Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(rd50Var.A()));
                rd50Var.k(2);
                return date;
            }
            int iW = rd50Var.w();
            ArrayList arrayList = new ArrayList(iW);
            for (int i2 = 0; i2 < iW; i2++) {
                Serializable serializableV1 = V1(rd50Var.t(), rd50Var);
                if (serializableV1 != null) {
                    arrayList.add(serializableV1);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strW1 = W1(rd50Var);
            int iT = rd50Var.t();
            if (iT == 9) {
                return map;
            }
            Serializable serializableV2 = V1(iT, rd50Var);
            if (serializableV2 != null) {
                map.put(strW1, serializableV2);
            }
        }
    }

    public static String W1(rd50 rd50Var) {
        int iX = rd50Var.x();
        int i = rd50Var.b;
        rd50Var.k(iX);
        return new String(rd50Var.a, i, iX);
    }

    public static HashMap X1(rd50 rd50Var) {
        int iW = rd50Var.w();
        HashMap map = new HashMap(iW);
        for (int i = 0; i < iW; i++) {
            String strW1 = W1(rd50Var);
            Serializable serializableV1 = V1(rd50Var.t(), rd50Var);
            if (serializableV1 != null) {
                map.put(strW1, serializableV1);
            }
        }
        return map;
    }
}
