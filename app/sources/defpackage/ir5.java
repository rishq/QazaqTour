package defpackage;

import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.media3.common.a;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.R;
import com.google.zxing.WriterException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class ir5 implements icw, g, p61, iox, ufc, vfy, ga3, dzq, gb30 {
    public static ir5 b;

    public static cc3 d(byte[][] bArr, int i) {
        int i2 = i * 2;
        int length = bArr[0].length + i2;
        int length2 = bArr.length + i2;
        cc3 cc3Var = new cc3(length, length2);
        int[] iArr = cc3Var.e;
        int length3 = iArr.length;
        for (int i3 = 0; i3 < length3; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (length2 - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    cc3Var.b(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return cc3Var;
    }

    public static String e(List list) {
        double[][] dArrM0 = x2j.m0(list);
        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
        Double dValueOf = Double.valueOf(100000.0d);
        return vzd.m(new cuq(dArrM0, new guq(listJ, iz4.j(dValueOf, dValueOf))));
    }

    public static boolean m(ncf ncfVar, d4y d4yVar) {
        lvp lvpVarB = d4yVar.b(new y60(-1L, ncfVar.j, new x60(null, null), -1L));
        kvp kvpVar = lvpVarB instanceof kvp ? (kvp) lvpVarB : null;
        return kvpVar != null && ((Number) kvpVar.a).intValue() > 0;
    }

    public static byte[][] p(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public static xxw r(wxw wxwVar) {
        wxwVar.getClass();
        List list = wxwVar.a;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((vxw) it.next()).a;
            List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
            Double dValueOf = Double.valueOf(100000.0d);
            arrayList.add(x2j.k0(l3j.D(str, new guq(listJ, iz4.j(dValueOf, dValueOf))).a));
        }
        return new xxw(wxwVar.b, arrayList);
    }

    public static j3n s(a3n a3nVar, Function1 function1) {
        g3n g3nVar;
        String str = a3nVar.a;
        int i = u1n.a[a3nVar.b.ordinal()];
        b3n b3nVar = null;
        if (i == 1) {
            g3nVar = g3n.Pending;
        } else if (i == 2) {
            g3nVar = g3n.Running;
        } else if (i == 3) {
            g3nVar = g3n.Completed;
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            g3nVar = g3n.Failed;
        }
        g3n g3nVar2 = g3nVar;
        Object obj = a3nVar.c;
        Object objInvoke = obj != null ? function1.invoke(obj) : null;
        g2n g2nVar = a3nVar.d;
        d2n d2nVar = g2nVar != null ? new d2n(g2nVar.a, g2nVar.b) : null;
        f3n f3nVar = a3nVar.e;
        if (f3nVar != null) {
            Integer num = f3nVar.a;
            Integer num2 = f3nVar.b;
            List list = f3nVar.c;
            if (list == null) {
                list = y9a.b;
            }
            b3nVar = new b3n(num, num2, list);
        }
        return new j3n(str, g3nVar2, objInvoke, d2nVar, b3nVar);
    }

    @Override // defpackage.dzq
    public CharSequence a(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        CharSequence[] charSequenceArr = listPreference.U;
        int iZ = listPreference.z(listPreference.W);
        if (TextUtils.isEmpty((iZ < 0 || charSequenceArr == null) ? null : charSequenceArr[iZ])) {
            return listPreference.b.getString(R.string.not_set);
        }
        int iZ2 = listPreference.z(listPreference.W);
        if (iZ2 < 0 || charSequenceArr == null) {
            return null;
        }
        return charSequenceArr[iZ2];
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        g36 g36Var = (g36) obj2;
        ((Number) obj).longValue();
        return g36Var;
    }

    @Override // defpackage.ufc
    public boolean b(gqv gqvVar) {
        return false;
    }

    @Override // defpackage.iox
    public int c(a aVar) {
        String str = aVar.p;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        k530.l(rr4.l("Unsupported MIME type: ", str));
        return 0;
    }

    public void f(Rect rect, View view) {
        DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
        rect.set(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @Override // defpackage.iox
    public kox h(a aVar) {
        String str = aVar.p;
        List list = aVar.s;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new ov9(list, (byte) 0);
                case "application/pgs":
                    return new zdk((byte) 15);
                case "application/x-mp4-vtt":
                    return new swf((byte) 8);
                case "text/vtt":
                    return new f000((byte) 3);
                case "application/x-quicktime-tx3g":
                    return new eg9(list, (byte) 1);
                case "text/x-ssa":
                    return new uzw(list);
                case "application/vobsub":
                    return new aq20(list);
                case "application/x-subrip":
                    return new shx();
                case "application/ttml+xml":
                    return new d010();
            }
        }
        k530.l(rr4.l("Unsupported MIME type: ", str));
        return null;
    }

    @Override // defpackage.iox
    public boolean i(a aVar) {
        String str = aVar.p;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.icw
    public os5 j(String str, lp3 lp3Var) {
        return yop.e(str, lp3Var);
    }

    /* JADX WARN: Code duplicated, block: B:160:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:203:0x041a A[LOOP:14: B:202:0x0418->B:203:0x041a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:206:0x0433  */
    /* JADX WARN: Code duplicated, block: B:207:0x043c  */
    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) throws WriterException {
        wi4 characterSetECIByName;
        boolean z;
        String str2;
        char c;
        char c2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        String str3;
        int i8;
        int i9;
        int i10;
        if (l13Var != l13.PDF_417) {
            k530.l("Can only encode PDF_417, but got ".concat(String.valueOf(l13Var)));
            return null;
        }
        rc5 rc5VarValueOf = rc5.AUTO;
        naa naaVar = naa.PDF417_COMPACT;
        boolean zBooleanValue = enumMap.containsKey(naaVar) ? Boolean.valueOf(enumMap.get(naaVar).toString()).booleanValue() : false;
        naa naaVar2 = naa.PDF417_COMPACTION;
        if (enumMap.containsKey(naaVar2)) {
            rc5VarValueOf = rc5.valueOf(enumMap.get(naaVar2).toString());
        }
        naa naaVar3 = naa.PDF417_DIMENSIONS;
        if (enumMap.containsKey(naaVar3)) {
            enumMap.get(naaVar3).getClass();
            rbc.f();
            return null;
        }
        naa naaVar4 = naa.MARGIN;
        int i11 = enumMap.containsKey(naaVar4) ? Integer.parseInt(enumMap.get(naaVar4).toString()) : 30;
        naa naaVar5 = naa.ERROR_CORRECTION;
        int i12 = enumMap.containsKey(naaVar5) ? Integer.parseInt(enumMap.get(naaVar5).toString()) : 2;
        naa naaVar6 = naa.CHARACTER_SET;
        Charset charsetForName = enumMap.containsKey(naaVar6) ? Charset.forName(enumMap.get(naaVar6).toString()) : null;
        String str4 = "Error correction level must be between 0 and 8!";
        if (i12 < 0 || i12 > 8) {
            k530.l("Error correction level must be between 0 and 8!");
            return null;
        }
        int i13 = 1 << (i12 + 1);
        Charset charset = gro.e;
        StringBuilder sb = new StringBuilder(str.length());
        if (charsetForName == null) {
            charsetForName = charset;
        } else if (!charset.equals(charsetForName) && (characterSetECIByName = wi4.getCharacterSetECIByName(charsetForName.name())) != null) {
            int value = characterSetECIByName.getValue();
            if (value >= 0 && value < 900) {
                sb.append((char) 927);
                sb.append((char) value);
            } else if (value < 810900) {
                sb.append((char) 926);
                sb.append((char) ((value / 900) - 1));
                sb.append((char) (value % 900));
            } else {
                if (value >= 811800) {
                    throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(value)));
                }
                sb.append((char) 925);
                sb.append((char) (810900 - value));
            }
        }
        int length = str.length();
        int i14 = fro.a[rc5VarValueOf.ordinal()];
        if (i14 == 1) {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            gro.c(str, 0, length, sb, 0);
        } else if (i14 == 2) {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            byte[] bytes = str.getBytes(charsetForName);
            gro.a(bytes.length, 1, sb, bytes);
        } else if (i14 != 3) {
            int i15 = 0;
            int i16 = 0;
            loop0: while (true) {
                int iC = 0;
                while (true) {
                    if (i16 >= length) {
                        z = zBooleanValue;
                        str2 = str4;
                        break loop0;
                    }
                    int length2 = str.length();
                    char c3 = '0';
                    if (i16 < length2) {
                        int i17 = i16;
                        char cCharAt = str.charAt(i16);
                        int i18 = 0;
                        while (cCharAt >= '0' && cCharAt <= '9' && i17 < length2) {
                            i18++;
                            i17++;
                            if (i17 < length2) {
                                cCharAt = str.charAt(i17);
                            }
                        }
                        i7 = i18;
                    } else {
                        i7 = 0;
                    }
                    if (i7 >= 13) {
                        break;
                    }
                    int length3 = str.length();
                    int i19 = i16;
                    while (true) {
                        if (i19 < length3) {
                            str3 = str4;
                            char cCharAt2 = str.charAt(i19);
                            z3 = zBooleanValue;
                            int i20 = 0;
                            while (i20 < 13 && cCharAt2 >= c3 && cCharAt2 <= '9' && i19 < length3) {
                                i20++;
                                i19++;
                                if (i19 < length3) {
                                    cCharAt2 = str.charAt(i19);
                                }
                                c3 = '0';
                            }
                            if (i20 >= 13) {
                                i8 = (i19 - i16) - i20;
                                break;
                            }
                            if (i20 <= 0) {
                                char cCharAt3 = str.charAt(i19);
                                if (cCharAt3 == '\t' || cCharAt3 == '\n' || cCharAt3 == '\r' || (cCharAt3 >= ' ' && cCharAt3 <= '~')) {
                                    i19++;
                                }
                            }
                            zBooleanValue = z3;
                            str4 = str3;
                            c3 = '0';
                        } else {
                            z3 = zBooleanValue;
                            str3 = str4;
                        }
                        i8 = i19 - i16;
                        break;
                    }
                    if (i8 >= 5 || i7 == length) {
                        if (i15 != 0) {
                            sb.append((char) 900);
                            i15 = 0;
                            i9 = 0;
                        } else {
                            i9 = iC;
                        }
                        iC = gro.c(str, i16, i8, sb, i9);
                        i16 += i8;
                    } else {
                        CharsetEncoder charsetEncoderNewEncoder = charsetForName.newEncoder();
                        int length4 = str.length();
                        int i21 = i16;
                        while (i21 < length4) {
                            char cCharAt4 = str.charAt(i21);
                            int i22 = 0;
                            while (true) {
                                if (i22 >= 13 || cCharAt4 < '0') {
                                    break;
                                }
                                if (cCharAt4 > '9' || (i10 = i21 + (i22 = i22 + 1)) >= length4) {
                                    break;
                                }
                                cCharAt4 = str.charAt(i10);
                            }
                            if (i22 >= 13) {
                                break;
                            }
                            char cCharAt5 = str.charAt(i21);
                            if (!charsetEncoderNewEncoder.canEncode(cCharAt5)) {
                                throw new WriterException("Non-encodable character detected: " + cCharAt5 + " (Unicode: " + ((int) cCharAt5) + CoreConstants.RIGHT_PARENTHESIS_CHAR);
                            }
                            i21++;
                        }
                        int i23 = i21 - i16;
                        if (i23 == 0) {
                            i23 = 1;
                        }
                        int i24 = i16 + i23;
                        byte[] bytes2 = str.substring(i16, i24).getBytes(charsetForName);
                        if (bytes2.length == 1 && i15 == 0) {
                            gro.a(1, 0, sb, bytes2);
                        } else {
                            gro.a(bytes2.length, i15, sb, bytes2);
                            i15 = 1;
                            iC = 0;
                        }
                        i16 = i24;
                    }
                    zBooleanValue = z3;
                    str4 = str3;
                }
                sb.append((char) 902);
                gro.b(i16, i7, str, sb);
                i16 += i7;
                i15 = 2;
            }
        } else {
            z = zBooleanValue;
            str2 = "Error correction level must be between 0 and 8!";
            sb.append((char) 902);
            gro.b(0, length, str, sb);
        }
        String string = sb.toString();
        int length5 = string.length();
        float f = 0.0f;
        int[] iArr = null;
        for (int i25 = 2; i25 <= 30; i25++) {
            int i26 = length5 + 1 + i13;
            int i27 = i26 / i25;
            int i28 = i27 + 1;
            if (i25 * i28 < i26 + i25) {
                i27 = i28;
            }
            if (i27 < 2) {
                break;
            }
            if (i27 <= 30) {
                float f2 = (((i25 * 17) + 69) * 0.357f) / (i27 * 2.0f);
                if (iArr == null || Math.abs(f2 - 3.0f) <= Math.abs(f - 3.0f)) {
                    iArr = new int[]{i25, i27};
                    f = f2;
                }
            }
        }
        if (iArr == null) {
            int i29 = length5 + 1 + i13;
            int i30 = i29 / 2;
            int i31 = i30 + 1;
            if (2 * i31 < i29 + 2) {
                i30 = i31;
            }
            if (i30 < 2) {
                c = 0;
                c2 = 1;
                iArr = new int[]{2, 2};
            } else {
                c = 0;
                c2 = 1;
            }
        } else {
            c = 0;
            c2 = 1;
        }
        if (iArr == null) {
            throw new WriterException("Unable to fit message in columns");
        }
        int i32 = iArr[c];
        int i33 = iArr[c2];
        int i34 = (i32 * i33) - i13;
        int i35 = i34 > length5 + 1 ? (i34 - length5) - 1 : 0;
        if (length5 + i13 + 1 > 929) {
            throw new WriterException("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
        }
        int i36 = length5 + i35 + 1;
        StringBuilder sb2 = new StringBuilder(i36);
        sb2.append((char) i36);
        sb2.append(string);
        for (int i37 = 0; i37 < i35; i37++) {
            sb2.append((char) 900);
        }
        String string2 = sb2.toString();
        int[][] iArr2 = wq60.j;
        if (i12 < 0 || i12 > 8) {
            k530.l(str2);
            return null;
        }
        char[] cArr = new char[i13];
        int length6 = string2.length();
        for (int i38 = 0; i38 < length6; i38++) {
            int i39 = i13 - 1;
            int iCharAt = (string2.charAt(i38) + cArr[i39]) % 929;
            while (i39 > 0) {
                cArr[i39] = (char) ((cArr[i39 - 1] + (929 - ((iArr2[i12][i39] * iCharAt) % 929))) % 929);
                i39--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * iArr2[i12][0]) % 929)) % 929);
        }
        StringBuilder sb3 = new StringBuilder(i13);
        for (int i40 = i13 - 1; i40 >= 0; i40--) {
            char c4 = cArr[i40];
            if (c4 != 0) {
                cArr[i40] = (char) (929 - c4);
            }
            sb3.append(cArr[i40]);
        }
        String string3 = sb3.toString();
        m13 m13Var = new m13();
        m13Var.d = new n13[i33];
        for (int i41 = 0; i41 < i33; i41++) {
            ((n13[]) m13Var.d)[i41] = new n13(((i32 + 4) * 17) + 1);
        }
        m13Var.c = i32 * 17;
        m13Var.b = i33;
        m13Var.a = -1;
        String strConcat = string2.concat(string3);
        int[][] iArr3 = cm60.i;
        int i42 = 0;
        int i43 = 0;
        while (i42 < i33) {
            int i44 = i42 % 3;
            m13Var.a++;
            cm60.y(130728, 17, m13Var.b());
            if (i44 == 0) {
                i3 = (i42 / 3) * 30;
                i = ((i33 - 1) / 3) + i3;
                i4 = i32 - 1;
            } else {
                if (i44 == 1) {
                    i3 = (i42 / 3) * 30;
                    int i45 = i33 - 1;
                    i = (i12 * 3) + i3 + (i45 % 3);
                    i4 = i45 / 3;
                } else {
                    int i46 = (i42 / 3) * 30;
                    i = (i32 - 1) + i46;
                    i2 = (i12 * 3) + i46 + ((i33 - 1) % 3);
                }
                cm60.y(iArr3[i44][i], 17, m13Var.b());
                i5 = i43;
                for (i6 = 0; i6 < i32; i6++) {
                    cm60.y(iArr3[i44][strConcat.charAt(i5)], 17, m13Var.b());
                    i5++;
                }
                if (z) {
                    cm60.y(260649, 1, m13Var.b());
                } else {
                    cm60.y(iArr3[i44][i2], 17, m13Var.b());
                    cm60.y(260649, 18, m13Var.b());
                }
                i42++;
                i43 = i5;
            }
            i2 = i4 + i3;
            cm60.y(iArr3[i44][i], 17, m13Var.b());
            i5 = i43;
            while (i6 < i32) {
                cm60.y(iArr3[i44][strConcat.charAt(i5)], 17, m13Var.b());
                i5++;
            }
            if (z) {
                cm60.y(260649, 1, m13Var.b());
            } else {
                cm60.y(iArr3[i44][i2], 17, m13Var.b());
                cm60.y(260649, 18, m13Var.b());
            }
            i42++;
            i43 = i5;
        }
        byte[][] bArrE = m13Var.e(1, 4);
        if (bArrE[0].length < bArrE.length) {
            bArrE = p(bArrE);
            z2 = true;
        } else {
            z2 = false;
        }
        int length7 = 200 / bArrE[0].length;
        int length8 = 200 / bArrE.length;
        if (length7 >= length8) {
            length7 = length8;
        }
        if (length7 <= 1) {
            return d(bArrE, i11);
        }
        byte[][] bArrE2 = m13Var.e(length7, length7 << 2);
        if (z2) {
            bArrE2 = p(bArrE2);
        }
        return d(bArrE2, i11);
    }

    public cgu l(Function1 function1) {
        return new cgu(new gmq((Object) this, false, (Object) function1, (Continuation) null, (byte) 16));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00dd, code lost:
    
        if (defpackage.cn1.J(r6, r1) == r2) goto L30;
     */
    /* JADX WARN: Type inference failed for: r0v6, types: [int, short] */
    /* JADX WARN: Type inference failed for: r13v3, types: [int, short] */
    /* JADX WARN: Type inference failed for: r15v0, types: [int, short] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00dd -> B:14:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.vo6 o(defpackage.add r19, long r20, double r22, kotlin.jvm.functions.Function1 r24, defpackage.yk6 r25) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir5.o(add, long, double, kotlin.jvm.functions.Function1, yk6):vo6");
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    public void q(bwq bwqVar, int i, int i2) {
    }
}
