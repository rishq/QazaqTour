package defpackage;

import android.util.Pair;
import io.ktor.sse.ServerSentEventKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z0b {
    public static final Pattern b = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern c = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern d = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final ArrayList e;
    public final ArrayList a;

    static {
        x0b x0bVar = new x0b((byte) 0);
        x0bVar.b = 0;
        e = Collections.list(x0bVar);
    }

    public z0b() {
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        x0b x0bVar = new x0b((byte) 1);
        x0bVar.b = 0;
        this.a = Collections.list(x0bVar);
    }

    public static Pair a(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairA = a(strArrSplit[0]);
            if (((Integer) pairA.first).intValue() == 2) {
                return pairA;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairA2 = a(strArrSplit[i]);
                int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairA;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void b(String str, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        c(str, str2, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0314  */
    /* JADX WARN: Code duplicated, block: B:104:0x0325 A[LOOP:9: B:102:0x0322->B:104:0x0325, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x033e  */
    /* JADX WARN: Code duplicated, block: B:109:0x034f A[LOOP:10: B:107:0x034c->B:109:0x034f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x0371 A[LOOP:11: B:111:0x036f->B:112:0x0371, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x0389  */
    /* JADX WARN: Code duplicated, block: B:115:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:119:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:122:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x0176  */
    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    /* JADX WARN: Code duplicated, block: B:68:0x018a A[LOOP:1: B:66:0x0187->B:68:0x018a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ae A[LOOP:2: B:70:0x01ac->B:71:0x01ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01df A[LOOP:3: B:76:0x01dc->B:78:0x01df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:81:0x0229 A[LOOP:4: B:80:0x0227->B:81:0x0229, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:83:0x024b  */
    /* JADX WARN: Code duplicated, block: B:86:0x025b A[LOOP:5: B:84:0x0258->B:86:0x025b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:89:0x027f A[LOOP:6: B:88:0x027d->B:89:0x027f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0297  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a7 A[LOOP:7: B:92:0x02a4->B:94:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x02f1 A[LOOP:8: B:96:0x02ef->B:97:0x02f1, LOOP_END] */
    public final void c(String str, String str2, List list) {
        int i;
        ByteOrder byteOrder;
        int i2;
        v0b v0bVar;
        int i3;
        String[] strArrSplit;
        int length;
        int[] iArr;
        int i4;
        ByteBuffer byteBufferWrap;
        int i5;
        String[] strArrSplit2;
        long[] jArr;
        int i6;
        int i7;
        String[] strArrSplit3;
        int length2;
        vj3[] vj3VarArr;
        int i8;
        int i9;
        ByteBuffer byteBufferWrap2;
        int i10;
        String[] strArrSplit4;
        int length3;
        int[] iArr2;
        int i11;
        ByteBuffer byteBufferWrap3;
        int i12;
        String[] strArrSplit5;
        int length4;
        vj3[] vj3VarArr2;
        int i13;
        ByteBuffer byteBufferWrap4;
        int i14;
        String[] strArrSplit6;
        int length5;
        double[] dArr;
        int i15;
        ByteBuffer byteBufferWrap5;
        int i16;
        String str3 = str;
        String strReplaceAll = str2;
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = c.matcher(strReplaceAll).find();
            boolean zFind2 = d.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                chj.c0("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ServerSentEventKt.COLON);
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        String str4 = str3;
        int i17 = 3;
        byte b2 = 2;
        int i18 = 1;
        if (strReplaceAll != null && c1b.d.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = b.matcher(strReplaceAll);
                if (!matcher.find()) {
                    chj.c0("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                String strGroup = matcher.group(1);
                strGroup.getClass();
                sb.append(Integer.parseInt(strGroup));
                sb.append("/1,");
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                sb.append(Integer.parseInt(strGroup2));
                sb.append("/1,");
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                sb.append(Integer.parseInt(strGroup3));
                sb.append("/1");
                strReplaceAll = sb.toString();
            } else {
                try {
                    strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/10000";
                } catch (NumberFormatException e2) {
                    chj.d0("ExifData", u.j("Invalid value for ", str4, " : ", strReplaceAll), e2);
                    return;
                }
            }
        }
        int i19 = 0;
        int i20 = 0;
        while (true) {
            q1b[] q1bVarArr = c1b.b;
            if (i20 >= 4) {
                return;
            }
            q1b q1bVar = (q1b) ((HashMap) e.get(i20)).get(str4);
            if (q1bVar != null) {
                int i21 = q1bVar.d;
                byte b3 = q1bVar.c;
                if (strReplaceAll != null) {
                    Pair pairA = a(strReplaceAll);
                    int i22 = -1;
                    if (b3 != ((Integer) pairA.first).intValue() && b3 != ((Integer) pairA.second).intValue()) {
                        if (i21 != -1 && (i21 == ((Integer) pairA.first).intValue() || i21 == ((Integer) pairA.second).intValue())) {
                            switch (i21) {
                                case 1:
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    Map map = (Map) list.get(i20);
                                    Charset charset = v0b.d;
                                    i2 = i18;
                                    if (strReplaceAll.length() == i2) {
                                        i19 = 0;
                                        if (strReplaceAll.charAt(0) < '0') {
                                        }
                                        map.put(str4, v0bVar);
                                    } else {
                                        i19 = 0;
                                    }
                                    byte[] bytes = strReplaceAll.getBytes(v0b.d);
                                    v0bVar = new v0b(bytes, i2, bytes.length);
                                    map.put(str4, v0bVar);
                                    break;
                                case 2:
                                case 7:
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    i3 = i18;
                                    Map map2 = (Map) list.get(i20);
                                    Charset charset2 = v0b.d;
                                    byte[] bytes2 = strReplaceAll.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(v0b.d);
                                    b2 = 2;
                                    map2.put(str4, new v0b(bytes2, 2, bytes2.length));
                                    i19 = 0;
                                    i2 = i3;
                                    break;
                                case 3:
                                    int i23 = i17;
                                    i3 = i18;
                                    byteOrder = byteOrder2;
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    for (i4 = 0; i4 < strArrSplit.length; i4++) {
                                        iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                    }
                                    Map map3 = (Map) list.get(i20);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[v0b.f[i23] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    for (i5 = 0; i5 < length; i5++) {
                                        byteBufferWrap.putShort((short) iArr[i5]);
                                    }
                                    i = i23;
                                    map3.put(str4, new v0b(byteBufferWrap.array(), i, length));
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 4:
                                    i3 = i18;
                                    byteOrder = byteOrder2;
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    for (i6 = 0; i6 < strArrSplit2.length; i6++) {
                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                    }
                                    ((Map) list.get(i20)).put(str4, v0b.b(jArr, byteOrder));
                                    i = i17;
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 5:
                                    i3 = i18;
                                    i7 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    vj3VarArr = new vj3[length2];
                                    i8 = i19;
                                    while (i8 < strArrSplit3.length) {
                                        String[] strArrSplit7 = strArrSplit3[i8].split("/", i7);
                                        vj3VarArr[i8] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit7[i19]), (long) Double.parseDouble(strArrSplit7[i3]));
                                        i8++;
                                        byteOrder2 = byteOrder2;
                                        length2 = length2;
                                        i7 = -1;
                                        i19 = 0;
                                    }
                                    byteOrder = byteOrder2;
                                    i9 = length2;
                                    Map map4 = (Map) list.get(i20);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[v0b.f[5] * i9]);
                                    byteBufferWrap2.order(byteOrder);
                                    for (i10 = 0; i10 < i9; i10++) {
                                        vj3 vj3Var = vj3VarArr[i10];
                                        byteBufferWrap2.putInt((int) vj3Var.b);
                                        byteBufferWrap2.putInt((int) vj3Var.c);
                                    }
                                    map4.put(str4, new v0b(byteBufferWrap2.array(), 5, i9));
                                    i = i17;
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 9:
                                    int i24 = i17;
                                    i3 = i18;
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    for (i11 = i19; i11 < strArrSplit4.length; i11++) {
                                        iArr2[i11] = Integer.parseInt(strArrSplit4[i11]);
                                    }
                                    Map map5 = (Map) list.get(i20);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[v0b.f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder2);
                                    for (i12 = i19; i12 < length3; i12++) {
                                        byteBufferWrap3.putInt(iArr2[i12]);
                                    }
                                    map5.put(str4, new v0b(byteBufferWrap3.array(), 9, length3));
                                    i = i24;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                                case 10:
                                    i3 = i18;
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    vj3VarArr2 = new vj3[length4];
                                    i13 = i19;
                                    while (i13 < strArrSplit5.length) {
                                        String[] strArrSplit8 = strArrSplit5[i13].split("/", i22);
                                        vj3VarArr2[i13] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit8[i19]), (long) Double.parseDouble(strArrSplit8[i3]));
                                        i13++;
                                        i17 = i17;
                                        strReplaceAll = strReplaceAll;
                                        i22 = -1;
                                    }
                                    int i25 = i17;
                                    String str5 = strReplaceAll;
                                    Map map6 = (Map) list.get(i20);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[v0b.f[10] * length4]);
                                    byteBufferWrap4.order(byteOrder2);
                                    for (i14 = i19; i14 < length4; i14++) {
                                        vj3 vj3Var2 = vj3VarArr2[i14];
                                        byteBufferWrap4.putInt((int) vj3Var2.b);
                                        byteBufferWrap4.putInt((int) vj3Var2.c);
                                    }
                                    map6.put(str4, new v0b(byteBufferWrap4.array(), 10, length4));
                                    i = i25;
                                    strReplaceAll = str5;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    for (i15 = i19; i15 < strArrSplit6.length; i15++) {
                                        dArr[i15] = Double.parseDouble(strArrSplit6[i15]);
                                    }
                                    Map map7 = (Map) list.get(i20);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[v0b.f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder2);
                                    i16 = i19;
                                    while (i16 < length5) {
                                        double[] dArr2 = dArr;
                                        byteBufferWrap5.putDouble(dArr2[i16]);
                                        i16++;
                                        i18 = i18;
                                        dArr = dArr2;
                                    }
                                    i3 = i18;
                                    map7.put(str4, new v0b(byteBufferWrap5.array(), 12, length5));
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                            }
                        } else if (b3 == i18 || b3 == 7 || b3 == b2) {
                            i21 = b3;
                            switch (i21) {
                                case 1:
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    Map map8 = (Map) list.get(i20);
                                    Charset charset3 = v0b.d;
                                    i2 = i18;
                                    if (strReplaceAll.length() == i2) {
                                        i19 = 0;
                                        if (strReplaceAll.charAt(0) < '0') {
                                        }
                                        map8.put(str4, v0bVar);
                                    } else {
                                        i19 = 0;
                                    }
                                    byte[] bytes3 = strReplaceAll.getBytes(v0b.d);
                                    v0bVar = new v0b(bytes3, i2, bytes3.length);
                                    map8.put(str4, v0bVar);
                                    break;
                                case 2:
                                case 7:
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    i3 = i18;
                                    Map map9 = (Map) list.get(i20);
                                    Charset charset4 = v0b.d;
                                    byte[] bytes4 = strReplaceAll.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(v0b.d);
                                    b2 = 2;
                                    map9.put(str4, new v0b(bytes4, 2, bytes4.length));
                                    i19 = 0;
                                    i2 = i3;
                                    break;
                                case 3:
                                    int i26 = i17;
                                    i3 = i18;
                                    byteOrder = byteOrder2;
                                    strArrSplit = strReplaceAll.split(",", -1);
                                    length = strArrSplit.length;
                                    iArr = new int[length];
                                    while (i4 < strArrSplit.length) {
                                        iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                    }
                                    Map map10 = (Map) list.get(i20);
                                    byteBufferWrap = ByteBuffer.wrap(new byte[v0b.f[i26] * length]);
                                    byteBufferWrap.order(byteOrder);
                                    while (i5 < length) {
                                        byteBufferWrap.putShort((short) iArr[i5]);
                                    }
                                    i = i26;
                                    map10.put(str4, new v0b(byteBufferWrap.array(), i, length));
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 4:
                                    i3 = i18;
                                    byteOrder = byteOrder2;
                                    strArrSplit2 = strReplaceAll.split(",", -1);
                                    jArr = new long[strArrSplit2.length];
                                    while (i6 < strArrSplit2.length) {
                                        jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                    }
                                    ((Map) list.get(i20)).put(str4, v0b.b(jArr, byteOrder));
                                    i = i17;
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 5:
                                    i3 = i18;
                                    i7 = -1;
                                    strArrSplit3 = strReplaceAll.split(",", -1);
                                    length2 = strArrSplit3.length;
                                    vj3VarArr = new vj3[length2];
                                    i8 = i19;
                                    while (i8 < strArrSplit3.length) {
                                        String[] strArrSplit9 = strArrSplit3[i8].split("/", i7);
                                        vj3VarArr[i8] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit9[i19]), (long) Double.parseDouble(strArrSplit9[i3]));
                                        i8++;
                                        byteOrder2 = byteOrder2;
                                        length2 = length2;
                                        i7 = -1;
                                        i19 = 0;
                                    }
                                    byteOrder = byteOrder2;
                                    i9 = length2;
                                    Map map11 = (Map) list.get(i20);
                                    byteBufferWrap2 = ByteBuffer.wrap(new byte[v0b.f[5] * i9]);
                                    byteBufferWrap2.order(byteOrder);
                                    while (i10 < i9) {
                                        vj3 vj3Var3 = vj3VarArr[i10];
                                        byteBufferWrap2.putInt((int) vj3Var3.b);
                                        byteBufferWrap2.putInt((int) vj3Var3.c);
                                    }
                                    map11.put(str4, new v0b(byteBufferWrap2.array(), 5, i9));
                                    i = i17;
                                    i19 = 0;
                                    b2 = 2;
                                    i2 = i3;
                                    break;
                                case 9:
                                    int i27 = i17;
                                    i3 = i18;
                                    strArrSplit4 = strReplaceAll.split(",", -1);
                                    length3 = strArrSplit4.length;
                                    iArr2 = new int[length3];
                                    while (i11 < strArrSplit4.length) {
                                        iArr2[i11] = Integer.parseInt(strArrSplit4[i11]);
                                    }
                                    Map map12 = (Map) list.get(i20);
                                    byteBufferWrap3 = ByteBuffer.wrap(new byte[v0b.f[9] * length3]);
                                    byteBufferWrap3.order(byteOrder2);
                                    while (i12 < length3) {
                                        byteBufferWrap3.putInt(iArr2[i12]);
                                    }
                                    map12.put(str4, new v0b(byteBufferWrap3.array(), 9, length3));
                                    i = i27;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                                case 10:
                                    i3 = i18;
                                    strArrSplit5 = strReplaceAll.split(",", -1);
                                    length4 = strArrSplit5.length;
                                    vj3VarArr2 = new vj3[length4];
                                    i13 = i19;
                                    while (i13 < strArrSplit5.length) {
                                        String[] strArrSplit10 = strArrSplit5[i13].split("/", i22);
                                        vj3VarArr2[i13] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit10[i19]), (long) Double.parseDouble(strArrSplit10[i3]));
                                        i13++;
                                        i17 = i17;
                                        strReplaceAll = strReplaceAll;
                                        i22 = -1;
                                    }
                                    int i28 = i17;
                                    String str6 = strReplaceAll;
                                    Map map13 = (Map) list.get(i20);
                                    byteBufferWrap4 = ByteBuffer.wrap(new byte[v0b.f[10] * length4]);
                                    byteBufferWrap4.order(byteOrder2);
                                    while (i14 < length4) {
                                        vj3 vj3Var4 = vj3VarArr2[i14];
                                        byteBufferWrap4.putInt((int) vj3Var4.b);
                                        byteBufferWrap4.putInt((int) vj3Var4.c);
                                    }
                                    map13.put(str4, new v0b(byteBufferWrap4.array(), 10, length4));
                                    i = i28;
                                    strReplaceAll = str6;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                                case 12:
                                    strArrSplit6 = strReplaceAll.split(",", -1);
                                    length5 = strArrSplit6.length;
                                    dArr = new double[length5];
                                    while (i15 < strArrSplit6.length) {
                                        dArr[i15] = Double.parseDouble(strArrSplit6[i15]);
                                    }
                                    Map map14 = (Map) list.get(i20);
                                    byteBufferWrap5 = ByteBuffer.wrap(new byte[v0b.f[12] * length5]);
                                    byteBufferWrap5.order(byteOrder2);
                                    i16 = i19;
                                    while (i16 < length5) {
                                        double[] dArr3 = dArr;
                                        byteBufferWrap5.putDouble(dArr3[i16]);
                                        i16++;
                                        i18 = i18;
                                        dArr = dArr3;
                                    }
                                    i3 = i18;
                                    map14.put(str4, new v0b(byteBufferWrap5.array(), 12, length5));
                                    i = i17;
                                    byteOrder = byteOrder2;
                                    i2 = i3;
                                    break;
                            }
                        }
                    } else {
                        i21 = b3;
                        switch (i21) {
                            case 1:
                                i = i17;
                                byteOrder = byteOrder2;
                                Map map15 = (Map) list.get(i20);
                                Charset charset5 = v0b.d;
                                i2 = i18;
                                if (strReplaceAll.length() == i2) {
                                    i19 = 0;
                                    if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                        byte[] bArr = new byte[i2];
                                        bArr[0] = (byte) (strReplaceAll.charAt(0) - '0');
                                        v0bVar = new v0b(bArr, i2, i2);
                                    }
                                    map15.put(str4, v0bVar);
                                } else {
                                    i19 = 0;
                                }
                                byte[] bytes5 = strReplaceAll.getBytes(v0b.d);
                                v0bVar = new v0b(bytes5, i2, bytes5.length);
                                map15.put(str4, v0bVar);
                                break;
                            case 2:
                            case 7:
                                i = i17;
                                byteOrder = byteOrder2;
                                i3 = i18;
                                Map map16 = (Map) list.get(i20);
                                Charset charset6 = v0b.d;
                                byte[] bytes6 = strReplaceAll.concat(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR).getBytes(v0b.d);
                                b2 = 2;
                                map16.put(str4, new v0b(bytes6, 2, bytes6.length));
                                i19 = 0;
                                i2 = i3;
                                break;
                            case 3:
                                int i29 = i17;
                                i3 = i18;
                                byteOrder = byteOrder2;
                                strArrSplit = strReplaceAll.split(",", -1);
                                length = strArrSplit.length;
                                iArr = new int[length];
                                while (i4 < strArrSplit.length) {
                                    iArr[i4] = Integer.parseInt(strArrSplit[i4]);
                                }
                                Map map17 = (Map) list.get(i20);
                                byteBufferWrap = ByteBuffer.wrap(new byte[v0b.f[i29] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i5 < length) {
                                    byteBufferWrap.putShort((short) iArr[i5]);
                                }
                                i = i29;
                                map17.put(str4, new v0b(byteBufferWrap.array(), i, length));
                                i19 = 0;
                                b2 = 2;
                                i2 = i3;
                                break;
                            case 4:
                                i3 = i18;
                                byteOrder = byteOrder2;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i6 < strArrSplit2.length) {
                                    jArr[i6] = Long.parseLong(strArrSplit2[i6]);
                                }
                                ((Map) list.get(i20)).put(str4, v0b.b(jArr, byteOrder));
                                i = i17;
                                i19 = 0;
                                b2 = 2;
                                i2 = i3;
                                break;
                            case 5:
                                i3 = i18;
                                i7 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit3.length;
                                vj3VarArr = new vj3[length2];
                                i8 = i19;
                                while (i8 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i8].split("/", i7);
                                    vj3VarArr[i8] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit11[i19]), (long) Double.parseDouble(strArrSplit11[i3]));
                                    i8++;
                                    byteOrder2 = byteOrder2;
                                    length2 = length2;
                                    i7 = -1;
                                    i19 = 0;
                                }
                                byteOrder = byteOrder2;
                                i9 = length2;
                                Map map18 = (Map) list.get(i20);
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[v0b.f[5] * i9]);
                                byteBufferWrap2.order(byteOrder);
                                while (i10 < i9) {
                                    vj3 vj3Var5 = vj3VarArr[i10];
                                    byteBufferWrap2.putInt((int) vj3Var5.b);
                                    byteBufferWrap2.putInt((int) vj3Var5.c);
                                }
                                map18.put(str4, new v0b(byteBufferWrap2.array(), 5, i9));
                                i = i17;
                                i19 = 0;
                                b2 = 2;
                                i2 = i3;
                                break;
                            case 9:
                                int i210 = i17;
                                i3 = i18;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit4.length;
                                iArr2 = new int[length3];
                                while (i11 < strArrSplit4.length) {
                                    iArr2[i11] = Integer.parseInt(strArrSplit4[i11]);
                                }
                                Map map19 = (Map) list.get(i20);
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[v0b.f[9] * length3]);
                                byteBufferWrap3.order(byteOrder2);
                                while (i12 < length3) {
                                    byteBufferWrap3.putInt(iArr2[i12]);
                                }
                                map19.put(str4, new v0b(byteBufferWrap3.array(), 9, length3));
                                i = i210;
                                byteOrder = byteOrder2;
                                i2 = i3;
                                break;
                            case 10:
                                i3 = i18;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length4 = strArrSplit5.length;
                                vj3VarArr2 = new vj3[length4];
                                i13 = i19;
                                while (i13 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i13].split("/", i22);
                                    vj3VarArr2[i13] = new vj3((byte) 2, (long) Double.parseDouble(strArrSplit12[i19]), (long) Double.parseDouble(strArrSplit12[i3]));
                                    i13++;
                                    i17 = i17;
                                    strReplaceAll = strReplaceAll;
                                    i22 = -1;
                                }
                                int i211 = i17;
                                String str7 = strReplaceAll;
                                Map map110 = (Map) list.get(i20);
                                byteBufferWrap4 = ByteBuffer.wrap(new byte[v0b.f[10] * length4]);
                                byteBufferWrap4.order(byteOrder2);
                                while (i14 < length4) {
                                    vj3 vj3Var6 = vj3VarArr2[i14];
                                    byteBufferWrap4.putInt((int) vj3Var6.b);
                                    byteBufferWrap4.putInt((int) vj3Var6.c);
                                }
                                map110.put(str4, new v0b(byteBufferWrap4.array(), 10, length4));
                                i = i211;
                                strReplaceAll = str7;
                                byteOrder = byteOrder2;
                                i2 = i3;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length5 = strArrSplit6.length;
                                dArr = new double[length5];
                                while (i15 < strArrSplit6.length) {
                                    dArr[i15] = Double.parseDouble(strArrSplit6[i15]);
                                }
                                Map map111 = (Map) list.get(i20);
                                byteBufferWrap5 = ByteBuffer.wrap(new byte[v0b.f[12] * length5]);
                                byteBufferWrap5.order(byteOrder2);
                                i16 = i19;
                                while (i16 < length5) {
                                    double[] dArr4 = dArr;
                                    byteBufferWrap5.putDouble(dArr4[i16]);
                                    i16++;
                                    i18 = i18;
                                    dArr = dArr4;
                                }
                                i3 = i18;
                                map111.put(str4, new v0b(byteBufferWrap5.array(), 12, length5));
                                i = i17;
                                byteOrder = byteOrder2;
                                i2 = i3;
                                break;
                        }
                    }
                } else {
                    ((Map) list.get(i20)).remove(str4);
                }
                i = i17;
                byteOrder = byteOrder2;
                i2 = i18;
            } else {
                i = i17;
                byteOrder = byteOrder2;
                i2 = i18;
            }
            i20++;
            i18 = i2;
            i17 = i;
            byteOrder2 = byteOrder;
        }
    }

    public final void d(int i) {
        int i2;
        if (i == 0) {
            i2 = 1;
        } else if (i == 90) {
            i2 = 6;
        } else if (i == 180) {
            i2 = 3;
        } else if (i != 270) {
            chj.c0("ExifData", "Unexpected orientation value: " + i + ". Must be one of 0, 90, 180, 270.");
            i2 = 0;
        } else {
            i2 = 8;
        }
        c("Orientation", String.valueOf(i2), this.a);
    }
}
