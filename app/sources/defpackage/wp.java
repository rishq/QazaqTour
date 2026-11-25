package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.logger.LogPriority;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wp {
    public static final wp c = new wp(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});
    public final /* synthetic */ byte a = 1;
    public float[] b;

    public wp(float[] fArr) {
        this.b = fArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList a(wp wpVar, String str) {
        int i;
        char cCharAt;
        char c2;
        float fIntBitsToFloat;
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        char c3 = 0;
        int i2 = 0;
        while (i2 < length && Intrinsics.g(str.charAt(i2), 32) <= 0) {
            i2++;
        }
        while (length > i2 && Intrinsics.g(str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i3 = 0;
        while (i2 < length) {
            while (true) {
                i = i2 + 1;
                cCharAt = str.charAt(i2);
                int i4 = cCharAt | ' ';
                if ((i4 - 122) * (i4 - 97) > 0 || i4 == 101) {
                    if (i >= length) {
                        cCharAt = c3;
                    } else {
                        i2 = i;
                    }
                }
            }
            if (cCharAt != 0) {
                int i5 = cCharAt | ' ';
                if (i5 != 122) {
                    while (i < length && Intrinsics.g(str.charAt(i), 32) <= 0) {
                        i++;
                    }
                    char c4 = i5 == 97 ? (char) 1 : c3;
                    int i6 = c3;
                    do {
                        long jM = (c4 == 0 || 3 > i6 || i6 >= 5) ? a930.M(i, length, str) : a930.M(i, Math.min(i + 1, length), str);
                        i = (int) (jM >>> 32);
                        fIntBitsToFloat = Float.intBitsToFloat((int) (jM & 4294967295L));
                        if (!Float.isNaN(fIntBitsToFloat)) {
                            float[] fArr = wpVar.b;
                            int i7 = i6 + 1;
                            fArr[i6] = fIntBitsToFloat;
                            if (i7 >= fArr.length) {
                                float[] fArr2 = new float[i7 * 2];
                                wpVar.b = fArr2;
                                System.arraycopy(fArr, c3, fArr2, c3, fArr.length);
                            }
                            i6 = i7;
                        }
                        while (i < length && (Intrinsics.g(str.charAt(i), 32) <= 0 || str.charAt(i) == ',')) {
                            i++;
                        }
                        if (i < length) {
                        }
                        i3 = i6;
                    } while (!Float.isNaN(fIntBitsToFloat));
                    i3 = i6;
                }
                float[] fArr3 = wpVar.b;
                int i8 = 2;
                switch (cCharAt) {
                    case 'A':
                        c2 = c3;
                        int i9 = i3 - 7;
                        for (int i10 = c2; i10 <= i9; i10 += 7) {
                            arrayList.add(new yqp(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], Float.compare(fArr3[i10 + 3], 0.0f) != 0 ? 1 : c2, Float.compare(fArr3[i10 + 4], 0.0f) != 0 ? 1 : c2, fArr3[i10 + 5], fArr3[i10 + 6]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'C':
                        c2 = c3;
                        int i11 = i3 - 6;
                        for (int i12 = c2; i12 <= i11; i12 += 6) {
                            arrayList.add(new arp(fArr3[i12], fArr3[i12 + 1], fArr3[i12 + 2], fArr3[i12 + 3], fArr3[i12 + 4], fArr3[i12 + 5]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case SyslogConstants.LOG_CRON /* 72 */:
                        c2 = c3;
                        int i13 = i3 - 1;
                        for (int i14 = c2; i14 <= i13; i14++) {
                            arrayList.add(new brp(fArr3[i14]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'L':
                        c2 = c3;
                        int i15 = i3 - 2;
                        for (int i16 = c2; i16 <= i15; i16 += 2) {
                            arrayList.add(new crp(fArr3[i16], fArr3[i16 + 1]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'M':
                        c2 = c3;
                        int i17 = i3 - 2;
                        if (i17 >= 0) {
                            arrayList.add(new drp(fArr3[c2], fArr3[1]));
                            while (i8 <= i17) {
                                arrayList.add(new crp(fArr3[i8], fArr3[i8 + 1]));
                                i8 += 2;
                            }
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'Q':
                        c2 = c3;
                        int i18 = i3 - 4;
                        for (int i19 = c2; i19 <= i18; i19 += 4) {
                            arrayList.add(new erp(fArr3[i19], fArr3[i19 + 1], fArr3[i19 + 2], fArr3[i19 + 3]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'S':
                        c2 = c3;
                        int i20 = i3 - 4;
                        for (int i21 = c2; i21 <= i20; i21 += 4) {
                            arrayList.add(new frp(fArr3[i21], fArr3[i21 + 1], fArr3[i21 + 2], fArr3[i21 + 3]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'T':
                        c2 = c3;
                        int i22 = i3 - 2;
                        for (int i23 = c2; i23 <= i22; i23 += 2) {
                            arrayList.add(new grp(fArr3[i23], fArr3[i23 + 1]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'V':
                        c2 = c3;
                        int i24 = i3 - 1;
                        for (int i25 = c2; i25 <= i24; i25++) {
                            arrayList.add(new qrp(fArr3[i25]));
                        }
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'Z':
                    case 'z':
                        c2 = c3;
                        arrayList.add(zqp.c);
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'a':
                        int i26 = i3 - 7;
                        int i27 = c3;
                        while (i27 <= i26) {
                            char c5 = c3;
                            arrayList.add(new hrp(fArr3[i27], fArr3[i27 + 1], fArr3[i27 + 2], Float.compare(fArr3[i27 + 3], 0.0f) != 0 ? 1 : c5, Float.compare(fArr3[i27 + 4], 0.0f) != 0 ? 1 : c5, fArr3[i27 + 5], fArr3[i27 + 6]));
                            i27 += 7;
                            c3 = c5;
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case LogPriority.NONE /* 99 */:
                        int i28 = i3 - 6;
                        for (int i29 = c3; i29 <= i28; i29 += 6) {
                            arrayList.add(new irp(fArr3[i29], fArr3[i29 + 1], fArr3[i29 + 2], fArr3[i29 + 3], fArr3[i29 + 4], fArr3[i29 + 5]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case SyslogConstants.LOG_AUDIT /* 104 */:
                        int i30 = i3 - 1;
                        for (int i31 = c3; i31 <= i30; i31++) {
                            arrayList.add(new jrp(fArr3[i31]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'l':
                        int i32 = i3 - 2;
                        for (int i33 = c3; i33 <= i32; i33 += 2) {
                            arrayList.add(new krp(fArr3[i33], fArr3[i33 + 1]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'm':
                        int i34 = i3 - 2;
                        if (i34 >= 0) {
                            arrayList.add(new lrp(fArr3[c3], fArr3[1]));
                            while (i8 <= i34) {
                                arrayList.add(new krp(fArr3[i8], fArr3[i8 + 1]));
                                i8 += 2;
                            }
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'q':
                        int i35 = i3 - 4;
                        for (int i36 = c3; i36 <= i35; i36 += 4) {
                            arrayList.add(new mrp(fArr3[i36], fArr3[i36 + 1], fArr3[i36 + 2], fArr3[i36 + 3]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 's':
                        int i37 = i3 - 4;
                        for (int i38 = c3; i38 <= i37; i38 += 4) {
                            arrayList.add(new nrp(fArr3[i38], fArr3[i38 + 1], fArr3[i38 + 2], fArr3[i38 + 3]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 't':
                        int i39 = i3 - 2;
                        for (int i40 = c3; i40 <= i39; i40 += 2) {
                            arrayList.add(new orp(fArr3[i40], fArr3[i40 + 1]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    case 'v':
                        int i41 = i3 - 1;
                        for (int i42 = c3; i42 <= i41; i42++) {
                            arrayList.add(new prp(fArr3[i42]));
                        }
                        c2 = c3;
                        i2 = i;
                        c3 = c2;
                        break;
                    default:
                        nxa.b(cCharAt, "Unknown command for: ");
                        return null;
                }
            } else {
                i2 = i;
            }
        }
        return arrayList;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ wp() {
    }
}
