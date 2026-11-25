package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import ch.qos.logback.classic.Level;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uzw implements kox {
    public static final Pattern h = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean b;
    public final hv9 c;
    public LinkedHashMap e;
    public float f = -3.4028235E38f;
    public float g = -3.4028235E38f;
    public final lop d = new lop();

    public uzw(List list) {
        if (list == null || list.isEmpty()) {
            this.b = false;
            this.c = null;
            return;
        }
        this.b = true;
        byte[] bArr = (byte[]) list.get(0);
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        ln1.w(str.startsWith("Format:"));
        hv9 hv9VarA = hv9.a(str);
        hv9VarA.getClass();
        this.c = hv9VarA;
        b(new lop((byte[]) list.get(1)), charset);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long c(String str) {
        Matcher matcher = h.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = va20.a;
        return (Long.parseLong(matcher.group(4)) * 10000) + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(2)) * 60000000) + (Long.parseLong(strGroup) * 3600000000L);
    }

    /* JADX WARN: Code duplicated, block: B:170:0x02e8  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(lop lopVar, Charset charset) {
        int i;
        xzw xzwVar;
        while (true) {
            String strN = lopVar.n(charset);
            if (strN == null) {
                return;
            }
            int i2 = 0;
            int i3 = 91;
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = lopVar.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (lopVar.a() != 0) {
                        int iH = lopVar.h(charset);
                        if ((iH != 0 ? j62.E(iH >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(ServerSentEventKt.COLON);
                    if (strArrSplit.length == 2) {
                        String strG = yqk.G(strArrSplit[0].trim());
                        strG.getClass();
                        if (strG.equals("playresx")) {
                            this.f = Float.parseFloat(strArrSplit[1].trim());
                        } else if (strG.equals("playresy")) {
                            try {
                                this.g = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                vzw vzwVar = null;
                while (true) {
                    String strN3 = lopVar.n(charset);
                    if (strN3 != null) {
                        if (lopVar.a() != 0) {
                            int iH2 = lopVar.h(charset);
                            if ((iH2 != 0 ? j62.E(iH2 >>> 8) : 1114112) == i3) {
                            }
                        }
                        int i4 = -1;
                        if (strN3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strN3.substring(7), ",");
                            int i5 = -1;
                            int i6 = -1;
                            int i7 = -1;
                            int i8 = -1;
                            int i9 = -1;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = -1;
                            int i13 = -1;
                            int i14 = -1;
                            for (int i15 = i2; i15 < strArrSplit2.length; i15++) {
                                String strG2 = yqk.G(strArrSplit2[i15].trim());
                                strG2.getClass();
                                switch (strG2.hashCode()) {
                                    case -1178781136:
                                        i = strG2.equals("italic") ? i2 : -1;
                                        break;
                                    case -1026963764:
                                        i = strG2.equals("underline") ? 1 : -1;
                                        break;
                                    case -192095652:
                                        i = strG2.equals("strikeout") ? 2 : -1;
                                        break;
                                    case -70925746:
                                        i = strG2.equals("primarycolour") ? 3 : -1;
                                        break;
                                    case 3029637:
                                        i = strG2.equals("bold") ? 4 : -1;
                                        break;
                                    case 3373707:
                                        i = strG2.equals("name") ? 5 : -1;
                                        break;
                                    case 366554320:
                                        i = strG2.equals("fontsize") ? 6 : -1;
                                        break;
                                    case 767321349:
                                        i = strG2.equals("borderstyle") ? 7 : -1;
                                        break;
                                    case 1767875043:
                                        i = strG2.equals("alignment") ? 8 : -1;
                                        break;
                                    case 1988365454:
                                        i = strG2.equals("outlinecolour") ? 9 : -1;
                                        break;
                                    default:
                                        i = -1;
                                        break;
                                }
                                switch (i) {
                                    case 0:
                                        i11 = i15;
                                        break;
                                    case 1:
                                        i12 = i15;
                                        break;
                                    case 2:
                                        i13 = i15;
                                        break;
                                    case 3:
                                        i7 = i15;
                                        break;
                                    case 4:
                                        i10 = i15;
                                        break;
                                    case 5:
                                        i5 = i15;
                                        break;
                                    case 6:
                                        i9 = i15;
                                        break;
                                    case 7:
                                        i14 = i15;
                                        break;
                                    case 8:
                                        i6 = i15;
                                        break;
                                    case 9:
                                        i8 = i15;
                                        break;
                                }
                            }
                            vzwVar = i5 != -1 ? new vzw(i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, strArrSplit2.length) : null;
                        } else {
                            if (strN3.startsWith("Style:")) {
                                if (vzwVar == null) {
                                    sm30.I("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                } else {
                                    ln1.w(strN3.startsWith("Style:"));
                                    String[] strArrSplit3 = TextUtils.split(strN3.substring(6), ",");
                                    int length = strArrSplit3.length;
                                    int i16 = vzwVar.k;
                                    if (length != i16) {
                                        int length2 = strArrSplit3.length;
                                        String str = va20.a;
                                        Locale locale = Locale.US;
                                        StringBuilder sbS = d6e.s(i16, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                        sbS.append(strN3);
                                        sbS.append("'");
                                        sm30.I("SsaStyle", sbS.toString());
                                    } else {
                                        try {
                                            String strTrim = strArrSplit3[vzwVar.a].trim();
                                            int i17 = vzwVar.b;
                                            int iA = i17 != -1 ? xzw.a(strArrSplit3[i17].trim()) : -1;
                                            int i18 = vzwVar.c;
                                            Integer numC = i18 != -1 ? xzw.c(strArrSplit3[i18].trim()) : null;
                                            int i19 = vzwVar.d;
                                            Integer numC2 = i19 != -1 ? xzw.c(strArrSplit3[i19].trim()) : null;
                                            int i20 = vzwVar.e;
                                            float f = -3.4028235E38f;
                                            if (i20 != -1) {
                                                String strTrim2 = strArrSplit3[i20].trim();
                                                try {
                                                    f = Float.parseFloat(strTrim2);
                                                } catch (NumberFormatException e) {
                                                    sm30.J("SsaStyle", "Failed to parse font size: '" + strTrim2 + "'", e);
                                                }
                                            }
                                            float f2 = f;
                                            int i21 = vzwVar.f;
                                            boolean z = i21 != -1 && xzw.b(strArrSplit3[i21].trim());
                                            int i22 = vzwVar.g;
                                            boolean z2 = i22 != -1 && xzw.b(strArrSplit3[i22].trim());
                                            int i23 = vzwVar.h;
                                            boolean z3 = i23 != -1 && xzw.b(strArrSplit3[i23].trim());
                                            int i24 = vzwVar.i;
                                            boolean z4 = i24 != -1 && xzw.b(strArrSplit3[i24].trim());
                                            int i25 = vzwVar.j;
                                            if (i25 != -1) {
                                                String strTrim3 = strArrSplit3[i25].trim();
                                                try {
                                                    int i26 = Integer.parseInt(strTrim3.trim());
                                                    if (i26 == 1 || i26 == 3) {
                                                        i4 = i26;
                                                    } else {
                                                        sm30.I("SsaStyle", "Ignoring unknown BorderStyle: " + strTrim3);
                                                    }
                                                } catch (NumberFormatException unused2) {
                                                }
                                            }
                                            xzwVar = new xzw(strTrim, iA, numC, numC2, f2, z, z2, z3, z4, i4);
                                        } catch (RuntimeException e2) {
                                            sm30.J("SsaStyle", "Skipping malformed 'Style:' line: '" + strN3 + "'", e2);
                                            xzwVar = null;
                                        }
                                        if (xzwVar != null) {
                                            linkedHashMap.put(xzwVar.a, xzwVar);
                                        }
                                    }
                                    xzwVar = null;
                                    if (xzwVar != null) {
                                        linkedHashMap.put(xzwVar.a, xzwVar);
                                    }
                                }
                            }
                            i2 = 0;
                            i3 = 91;
                        }
                    }
                }
                this.e = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                sm30.y("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strN)) {
                return;
            }
        }
    }

    @Override // defpackage.kox
    public final void o(byte[] bArr, int i, int i2, jox joxVar, q96 q96Var) {
        Charset charset;
        lop lopVar;
        long j;
        int i3;
        int i4;
        float f;
        int i5;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        int i6;
        int i7;
        int i8;
        float f2;
        float f3;
        float f4;
        int i9;
        int i10;
        float f5;
        int i11;
        int i12;
        float f6;
        int i13;
        int iA;
        int i14;
        uzw uzwVar = this;
        long j2 = joxVar.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        lop lopVar2 = uzwVar.d;
        lopVar2.K(i + i2, bArr);
        lopVar2.M(i);
        Charset charsetI = lopVar2.I();
        if (charsetI == null) {
            charsetI = StandardCharsets.UTF_8;
        }
        boolean z = uzwVar.b;
        if (!z) {
            uzwVar.b(lopVar2, charsetI);
        }
        hv9 hv9VarA = z ? uzwVar.c : null;
        while (true) {
            String strN = lopVar2.n(charsetI);
            if (strN == null) {
                long j3 = j2;
                ArrayList arrayList3 = (j3 == -9223372036854775807L || !joxVar.a) ? null : new ArrayList();
                for (int i15 = 0; i15 < arrayList.size(); i15++) {
                    List list = (List) arrayList.get(i15);
                    if (!list.isEmpty() || i15 == 0) {
                        if (i15 == arrayList.size() - 1) {
                            ea20.q();
                            return;
                        }
                        long jLongValue = ((Long) arrayList2.get(i15)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i15 + 1)).longValue();
                        u17 u17Var = new u17(jLongValue, jLongValue2 - jLongValue, list);
                        if (j3 == -9223372036854775807L || jLongValue2 >= j3) {
                            q96Var.accept(u17Var);
                        } else if (arrayList3 != null) {
                            arrayList3.add(u17Var);
                        }
                    }
                }
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        q96Var.accept((u17) it.next());
                    }
                    return;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                hv9VarA = hv9.a(strN);
            } else {
                if (strN.startsWith("Dialogue:")) {
                    if (hv9VarA == null) {
                        sm30.I("SsaParser", "Skipping dialogue line before complete format: ".concat(strN));
                    } else {
                        int i16 = hv9VarA.f;
                        ln1.w(strN.startsWith("Dialogue:"));
                        String strSubstring = strN.substring(9);
                        int i17 = hv9VarA.a;
                        String[] strArrSplit = strSubstring.split(",", i16);
                        if (strArrSplit.length != i16) {
                            sm30.I("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strN));
                        } else {
                            if (i17 != -1) {
                                try {
                                    i3 = Integer.parseInt(strArrSplit[i17].trim());
                                } catch (RuntimeException unused) {
                                    sm30.I("SsaParser", "Fail to parse layer: " + strArrSplit[i17]);
                                    i3 = 0;
                                }
                            } else {
                                i3 = 0;
                            }
                            long jC = c(strArrSplit[hv9VarA.b]);
                            charset = charsetI;
                            if (jC == -9223372036854775807L) {
                                sm30.I("SsaParser", "Skipping invalid timing: ".concat(strN));
                                j = j2;
                                lopVar = lopVar2;
                            } else {
                                j = j2;
                                long jC2 = c(strArrSplit[hv9VarA.c]);
                                if (jC2 == -9223372036854775807L || jC2 <= jC) {
                                    lopVar = lopVar2;
                                    sm30.I("SsaParser", "Skipping invalid timing: ".concat(strN));
                                } else {
                                    LinkedHashMap linkedHashMap = uzwVar.e;
                                    xzw xzwVar = (linkedHashMap == null || (i14 = hv9VarA.d) == -1) ? null : (xzw) linkedHashMap.get(strArrSplit[i14].trim());
                                    String str = strArrSplit[hv9VarA.e];
                                    Matcher matcher = wzw.a.matcher(str);
                                    PointF pointF = null;
                                    int i18 = -1;
                                    while (matcher.find()) {
                                        lop lopVar3 = lopVar2;
                                        String strGroup = matcher.group(1);
                                        strGroup.getClass();
                                        try {
                                            PointF pointFA = wzw.a(strGroup);
                                            if (pointFA != null) {
                                                pointF = pointFA;
                                            }
                                        } catch (RuntimeException unused2) {
                                        }
                                        try {
                                            Matcher matcher2 = wzw.d.matcher(strGroup);
                                            if (matcher2.find()) {
                                                String strGroup2 = matcher2.group(1);
                                                strGroup2.getClass();
                                                iA = xzw.a(strGroup2);
                                            } else {
                                                iA = -1;
                                            }
                                            if (iA != -1) {
                                                i18 = iA;
                                            }
                                        } catch (RuntimeException unused3) {
                                        }
                                        lopVar2 = lopVar3;
                                    }
                                    lopVar = lopVar2;
                                    String strReplace = wzw.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f7 = uzwVar.f;
                                    float f8 = uzwVar.g;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (xzwVar != null) {
                                        boolean z2 = xzwVar.g;
                                        Integer num = xzwVar.d;
                                        Integer num2 = xzwVar.c;
                                        if (num2 != null) {
                                            i9 = 33;
                                            i10 = 0;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            i9 = 33;
                                            i10 = 0;
                                        }
                                        if (xzwVar.j == 3 && num != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), i10, spannableString.length(), i9);
                                        }
                                        float f9 = xzwVar.e;
                                        if (f9 == -3.4028235E38f || f8 == -3.4028235E38f) {
                                            f5 = -3.4028235E38f;
                                            i11 = Integer.MIN_VALUE;
                                        } else {
                                            f5 = f9 / f8;
                                            i11 = 1;
                                        }
                                        boolean z3 = xzwVar.f;
                                        if (z3 && z2) {
                                            i12 = i11;
                                            f6 = f5;
                                            i13 = 33;
                                            i4 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i12 = i11;
                                            f6 = f5;
                                            i13 = 33;
                                            i4 = 0;
                                            if (z3) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z2 != 0) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (xzwVar.h) {
                                            spannableString.setSpan(new UnderlineSpan(), i4, spannableString.length(), i13);
                                        }
                                        if (xzwVar.i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i4, spannableString.length(), i13);
                                        }
                                        i5 = i12;
                                        f = f6;
                                    } else {
                                        f7 = f7;
                                        f8 = f8;
                                        i4 = 0;
                                        f = -3.4028235E38f;
                                        i5 = Integer.MIN_VALUE;
                                    }
                                    if (i18 == -1) {
                                        i18 = xzwVar != null ? xzwVar.b : -1;
                                    }
                                    switch (i18) {
                                        case 0:
                                        default:
                                            cy3.q(i18, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            alignment2 = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            alignment2 = alignment;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            alignment2 = alignment;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            alignment2 = alignment;
                                            break;
                                    }
                                    int i19 = Level.ALL_INT;
                                    switch (i18) {
                                        case 0:
                                        default:
                                            cy3.q(i18, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            i6 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i6 = i4;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i6 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i6 = 2;
                                            break;
                                    }
                                    switch (i18) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            cy3.q(i18, "Unknown alignment: ", "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i19 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i19 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i19 = i4;
                                            break;
                                    }
                                    if (pointF == null || f8 == -3.4028235E38f || f7 == -3.4028235E38f) {
                                        float f10 = 0.95f;
                                        if (i6 != 0) {
                                            i7 = 1;
                                            if (i6 != 1) {
                                                i8 = 2;
                                                f2 = i6 != 2 ? -3.4028235E38f : 0.95f;
                                            } else {
                                                i8 = 2;
                                                f2 = 0.5f;
                                            }
                                        } else {
                                            i7 = 1;
                                            i8 = 2;
                                            f2 = 0.05f;
                                        }
                                        if (i19 == 0) {
                                            f10 = 0.05f;
                                        } else if (i19 == i7) {
                                            f10 = 0.5f;
                                        } else if (i19 != i8) {
                                            f10 = -3.4028235E38f;
                                        }
                                        f3 = f10;
                                        f4 = f2;
                                    } else {
                                        f4 = pointF.x / f7;
                                        f3 = pointF.y / f8;
                                    }
                                    yz6 yz6Var = new yz6(spannableString, alignment2, null, null, f3, i4, i19, f4, i6, i5, f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Level.ALL_INT, 0.0f, i3);
                                    int iA2 = a(jC2, arrayList2, arrayList);
                                    for (int iA3 = a(jC, arrayList2, arrayList); iA3 < iA2; iA3++) {
                                        ((List) arrayList.get(iA3)).add(yz6Var);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetI;
                    j = j2;
                    lopVar = lopVar2;
                } else {
                    charset = charsetI;
                    j = j2;
                    lopVar = lopVar2;
                }
                uzwVar = this;
                charsetI = charset;
                j2 = j;
                hv9VarA = hv9VarA;
                lopVar2 = lopVar;
            }
        }
    }
}
