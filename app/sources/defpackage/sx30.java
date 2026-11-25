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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sx30 implements kx30 {
    public static final Pattern h = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    public final boolean b;
    public final rx30 c;
    public LinkedHashMap e;
    public float f = -3.4028235E38f;
    public float g = -3.4028235E38f;
    public final rd50 d = new rd50();

    public sx30(List list) {
        if (list == null || list.isEmpty()) {
            this.b = false;
            this.c = null;
            return;
        }
        this.b = true;
        byte[] bArr = (byte[]) list.get(0);
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        i150.d(str.startsWith("Format:"));
        rx30 rx30VarA = rx30.a(str);
        rx30VarA.getClass();
        this.c = rx30VarA;
        c(new rd50((byte[]) list.get(1)), charset);
    }

    public static int a(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i;
        int size = arrayList.size();
        while (true) {
            size--;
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
        }
        arrayList.add(i, Long.valueOf(j));
        arrayList2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i - 1)));
        return i;
    }

    public static long b(String str) {
        Matcher matcher = h.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        int i = vi50.a;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j2 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02df  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void c(rd50 rd50Var, Charset charset) {
        int i;
        float f;
        int i2;
        ux30 ux30Var;
        int i3;
        while (true) {
            String strF = rd50Var.F(charset);
            if (strF == null) {
                return;
            }
            char c = '[';
            int i4 = 0;
            if ("[Script Info]".equalsIgnoreCase(strF)) {
                while (true) {
                    String strF2 = rd50Var.F(charset);
                    if (strF2 == null) {
                        break;
                    }
                    if (rd50Var.n() != 0) {
                        i150.e("Unsupported charset: ".concat(String.valueOf(charset)), rd50.f.contains(charset));
                        if (((char) (rd50Var.m(charset) >> 16)) == '[') {
                            break;
                        }
                    }
                    String[] strArrSplit = strF2.split(ServerSentEventKt.COLON);
                    if (strArrSplit.length == 2) {
                        String strB = gz50.b(strArrSplit[0].trim());
                        switch (strB.hashCode()) {
                            case 1879649548:
                                if (strB.equals("playresx")) {
                                    this.f = Float.parseFloat(strArrSplit[1].trim());
                                }
                                break;
                            case 1879649549:
                                if (strB.equals("playresy")) {
                                    try {
                                        this.g = Float.parseFloat(strArrSplit[1].trim());
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                break;
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strF)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    vzw vzwVar = null;
                    while (true) {
                        String strF3 = rd50Var.F(charset);
                        if (strF3 != null) {
                            if (rd50Var.n() != 0) {
                                i150.e("Unsupported charset: ".concat(String.valueOf(charset)), rd50.f.contains(charset));
                                if (((char) (rd50Var.m(charset) >> 16)) == c) {
                                }
                            }
                            if (strF3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strF3.substring(7), ",");
                                int i5 = i4;
                                int i6 = -1;
                                int i7 = -1;
                                int i8 = -1;
                                int i9 = -1;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                int i13 = -1;
                                int i14 = -1;
                                int i15 = -1;
                                while (true) {
                                    int length = strArrSplit2.length;
                                    if (i5 < length) {
                                        String strB2 = gz50.b(strArrSplit2[i5].trim());
                                        switch (strB2.hashCode()) {
                                            case -1178781136:
                                                if (strB2.equals("italic")) {
                                                    i12 = i5;
                                                }
                                                break;
                                            case -1026963764:
                                                if (strB2.equals("underline")) {
                                                    i13 = i5;
                                                }
                                                break;
                                            case -192095652:
                                                if (strB2.equals("strikeout")) {
                                                    i14 = i5;
                                                }
                                                break;
                                            case -70925746:
                                                if (strB2.equals("primarycolour")) {
                                                    i8 = i5;
                                                }
                                                break;
                                            case 3029637:
                                                if (strB2.equals("bold")) {
                                                    i11 = i5;
                                                }
                                                break;
                                            case 3373707:
                                                if (strB2.equals("name")) {
                                                    i6 = i5;
                                                }
                                                break;
                                            case 366554320:
                                                if (strB2.equals("fontsize")) {
                                                    i10 = i5;
                                                }
                                                break;
                                            case 767321349:
                                                if (strB2.equals("borderstyle")) {
                                                    i15 = i5;
                                                }
                                                break;
                                            case 1767875043:
                                                if (strB2.equals("alignment")) {
                                                    i7 = i5;
                                                }
                                                break;
                                            case 1988365454:
                                                if (strB2.equals("outlinecolour")) {
                                                    i9 = i5;
                                                }
                                                break;
                                        }
                                        i5++;
                                    } else if (i6 != -1) {
                                        vzwVar = new vzw(i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, length);
                                    }
                                }
                            } else {
                                if (strF3.startsWith("Style:")) {
                                    if (vzwVar == null) {
                                        uwm.T("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strF3));
                                    } else {
                                        i150.d(strF3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strF3.substring(6), ",");
                                        int length2 = strArrSplit3.length;
                                        int i16 = vzwVar.k;
                                        if (length2 != i16) {
                                            int i17 = vi50.a;
                                            Locale locale = Locale.US;
                                            StringBuilder sbS = d6e.s(i16, length2, "Skipping malformed 'Style:' line (expected ", " values, found ", "): '");
                                            sbS.append(strF3);
                                            sbS.append("'");
                                            uwm.T("SsaStyle", sbS.toString());
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[vzwVar.a].trim();
                                                int i18 = vzwVar.b;
                                                if (i18 != -1) {
                                                    String strTrim2 = strArrSplit3[i18].trim();
                                                    try {
                                                        i3 = Integer.parseInt(strTrim2.trim());
                                                        switch (i3) {
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                            case 8:
                                                            case 9:
                                                                break;
                                                            default:
                                                                uwm.T("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(strTrim2)));
                                                                i3 = -1;
                                                                break;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i = i3;
                                                } else {
                                                    i = -1;
                                                }
                                                int i19 = vzwVar.c;
                                                Integer numA = i19 != -1 ? ux30.a(strArrSplit3[i19].trim()) : null;
                                                int i20 = vzwVar.d;
                                                Integer numA2 = i20 != -1 ? ux30.a(strArrSplit3[i20].trim()) : null;
                                                int i21 = vzwVar.e;
                                                if (i21 != -1) {
                                                    String strTrim3 = strArrSplit3[i21].trim();
                                                    try {
                                                        f = Float.parseFloat(strTrim3);
                                                    } catch (NumberFormatException e) {
                                                        uwm.U("SsaStyle", "Failed to parse font size: '" + strTrim3 + "'", e);
                                                        f = -3.4028235E38f;
                                                    }
                                                } else {
                                                    f = -3.4028235E38f;
                                                }
                                                int i22 = vzwVar.f;
                                                boolean z = i22 != -1 && ux30.b(strArrSplit3[i22].trim());
                                                int i23 = vzwVar.g;
                                                boolean z2 = i23 != -1 && ux30.b(strArrSplit3[i23].trim());
                                                int i24 = vzwVar.h;
                                                boolean z3 = i24 != -1 && ux30.b(strArrSplit3[i24].trim());
                                                int i25 = vzwVar.i;
                                                boolean z4 = i25 != -1 && ux30.b(strArrSplit3[i25].trim());
                                                int i26 = vzwVar.j;
                                                if (i26 != -1) {
                                                    String strTrim4 = strArrSplit3[i26].trim();
                                                    try {
                                                        int i27 = Integer.parseInt(strTrim4.trim());
                                                        if (i27 == 1 || i27 == 3) {
                                                            i2 = i27;
                                                        } else {
                                                            uwm.T("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim4)));
                                                            i2 = -1;
                                                        }
                                                    } catch (NumberFormatException unused3) {
                                                    }
                                                } else {
                                                    i2 = -1;
                                                }
                                                ux30Var = new ux30(strTrim, i, numA, numA2, f, z, z2, z3, z4, i2);
                                            } catch (RuntimeException e2) {
                                                uwm.U("SsaStyle", "Skipping malformed 'Style:' line: '" + strF3 + "'", e2);
                                                ux30Var = null;
                                            }
                                            if (ux30Var != null) {
                                                linkedHashMap.put(ux30Var.a, ux30Var);
                                            }
                                        }
                                        ux30Var = null;
                                        if (ux30Var != null) {
                                            linkedHashMap.put(ux30Var.a, ux30Var);
                                        }
                                    }
                                }
                                c = '[';
                                i4 = 0;
                            }
                        }
                    }
                }
                this.e = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strF)) {
                uwm.S("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strF)) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:189:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x03b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d A[Catch: RuntimeException -> 0x01ab, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x01ab, blocks: (B:69:0x0171, B:71:0x017d, B:73:0x0184, B:77:0x019d, B:75:0x018f), top: B:195:0x0171 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x018f A[Catch: RuntimeException -> 0x01ab, TRY_ENTER, TryCatch #4 {RuntimeException -> 0x01ab, blocks: (B:69:0x0171, B:71:0x017d, B:73:0x0184, B:77:0x019d, B:75:0x018f), top: B:195:0x0171 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x019d A[Catch: RuntimeException -> 0x01ab, TRY_LEAVE, TryCatch #4 {RuntimeException -> 0x01ab, blocks: (B:69:0x0171, B:71:0x017d, B:73:0x0184, B:77:0x019d, B:75:0x018f), top: B:195:0x0171 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab  */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x018c. Please report as an issue. */
    @Override // defpackage.kx30
    public final void g(int i, int i2, v42 v42Var, byte[] bArr) {
        Charset charset;
        rx30 rx30Var;
        int i3;
        float f;
        float f2;
        int i4;
        Layout.Alignment alignment;
        int i5;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i6;
        Integer num;
        Matcher matcher;
        int i7;
        String strGroup;
        PointF pointF;
        String strGroup2;
        String strGroup3;
        int i8;
        sx30 sx30Var = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rd50 rd50Var = sx30Var.d;
        rd50Var.h(i + i2, bArr);
        rd50Var.j(i);
        Charset charsetC = rd50Var.c();
        if (charsetC == null) {
            charsetC = StandardCharsets.UTF_8;
        }
        boolean z = sx30Var.b;
        if (!z) {
            sx30Var.c(rd50Var, charsetC);
        }
        rx30 rx30VarA = z ? sx30Var.c : null;
        while (true) {
            String strF = rd50Var.F(charsetC);
            int i9 = 1;
            if (strF == null) {
                int i10 = 0;
                while (i10 < arrayList.size()) {
                    List list = (List) arrayList.get(i10);
                    if (!list.isEmpty()) {
                        if (i10 != arrayList.size() - 1) {
                            ea20.q();
                            return;
                        }
                        v42Var.mo566a(new cx30(((Long) arrayList2.get(i10)).longValue(), ((Long) arrayList2.get(i10 + 1)).longValue() - ((Long) arrayList2.get(i10)).longValue(), list));
                    } else if (i10 == 0) {
                        i10 = 0;
                        if (i10 != arrayList.size() - 1) {
                            ea20.q();
                            return;
                        }
                        v42Var.mo566a(new cx30(((Long) arrayList2.get(i10)).longValue(), ((Long) arrayList2.get(i10 + 1)).longValue() - ((Long) arrayList2.get(i10)).longValue(), list));
                    }
                    i10++;
                }
                return;
            }
            if (strF.startsWith("Format:")) {
                rx30VarA = rx30.a(strF);
            } else {
                if (strF.startsWith("Dialogue:")) {
                    if (rx30VarA == null) {
                        uwm.T("SsaParser", "Skipping dialogue line before complete format: ".concat(strF));
                    } else {
                        int i11 = rx30VarA.e;
                        i150.d(strF.startsWith("Dialogue:"));
                        String[] strArrSplit = strF.substring(9).split(",", i11);
                        if (strArrSplit.length != i11) {
                            uwm.T("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strF));
                        } else {
                            long jB = b(strArrSplit[rx30VarA.a]);
                            if (jB == -9223372036854775807L) {
                                uwm.T("SsaParser", "Skipping invalid timing: ".concat(strF));
                                charset = charsetC;
                                rx30Var = rx30VarA;
                            } else {
                                long jB2 = b(strArrSplit[rx30VarA.b]);
                                if (jB2 == -9223372036854775807L || jB2 <= jB) {
                                    charset = charsetC;
                                    rx30Var = rx30VarA;
                                    uwm.T("SsaParser", "Skipping invalid timing: ".concat(strF));
                                } else {
                                    LinkedHashMap linkedHashMap = sx30Var.e;
                                    ux30 ux30Var = (linkedHashMap == null || (i8 = rx30VarA.c) == -1) ? null : (ux30) linkedHashMap.get(strArrSplit[i8].trim());
                                    String str = strArrSplit[rx30VarA.d];
                                    Matcher matcher2 = tx30.a.matcher(str);
                                    PointF pointF2 = null;
                                    int i12 = -1;
                                    while (matcher2.find()) {
                                        String strGroup4 = matcher2.group(i9);
                                        strGroup4.getClass();
                                        try {
                                            Matcher matcher3 = tx30.b.matcher(strGroup4);
                                            Matcher matcher4 = tx30.c.matcher(strGroup4);
                                            boolean zFind = matcher3.find();
                                            boolean zFind2 = matcher4.find();
                                            if (zFind) {
                                                if (zFind2) {
                                                    charsetC = charsetC;
                                                    try {
                                                        StringBuilder sb = new StringBuilder();
                                                        rx30VarA = rx30VarA;
                                                        try {
                                                            sb.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                                                            sb.append(strGroup4);
                                                            sb.append("'");
                                                            uwm.S("SsaStyle.Overrides", sb.toString());
                                                        } catch (RuntimeException unused) {
                                                        }
                                                    } catch (RuntimeException unused2) {
                                                        rx30VarA = rx30VarA;
                                                    }
                                                } else {
                                                    charsetC = charsetC;
                                                    rx30VarA = rx30VarA;
                                                }
                                                strGroup3 = matcher3.group(1);
                                                strGroup2 = matcher3.group(2);
                                            } else {
                                                charsetC = charsetC;
                                                rx30VarA = rx30VarA;
                                                if (zFind2) {
                                                    String strGroup5 = matcher4.group(1);
                                                    strGroup2 = matcher4.group(2);
                                                    strGroup3 = strGroup5;
                                                } else {
                                                    pointF = null;
                                                }
                                                if (pointF != null) {
                                                    pointF2 = pointF;
                                                }
                                                try {
                                                    matcher = tx30.d.matcher(strGroup4);
                                                    if (!matcher.find()) {
                                                        strGroup = matcher.group(1);
                                                        if (strGroup != null) {
                                                            throw null;
                                                        }
                                                        try {
                                                            i7 = Integer.parseInt(strGroup.trim());
                                                            switch (i7) {
                                                                case 1:
                                                                case 2:
                                                                case 3:
                                                                case 4:
                                                                case 5:
                                                                case 6:
                                                                case 7:
                                                                case 8:
                                                                case 9:
                                                                    break;
                                                                default:
                                                                    uwm.T("SsaStyle", "Ignoring unknown alignment: ".concat(strGroup));
                                                                    i7 = -1;
                                                                    break;
                                                            }
                                                        } catch (NumberFormatException unused3) {
                                                        }
                                                    } else {
                                                        i7 = -1;
                                                    }
                                                    if (i7 != -1) {
                                                        i12 = i7;
                                                    }
                                                } catch (RuntimeException unused4) {
                                                }
                                                i9 = 1;
                                            }
                                            if (strGroup3 == null) {
                                                throw null;
                                            }
                                            float f8 = Float.parseFloat(strGroup3.trim());
                                            if (strGroup2 == null) {
                                                throw null;
                                            }
                                            pointF = new PointF(f8, Float.parseFloat(strGroup2.trim()));
                                            if (pointF != null) {
                                                pointF2 = pointF;
                                            }
                                            matcher = tx30.d.matcher(strGroup4);
                                            if (!matcher.find()) {
                                                strGroup = matcher.group(1);
                                                if (strGroup != null) {
                                                    throw null;
                                                }
                                                i7 = Integer.parseInt(strGroup.trim());
                                                switch (i7) {
                                                    case 1:
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case 8:
                                                    case 9:
                                                        break;
                                                    default:
                                                        uwm.T("SsaStyle", "Ignoring unknown alignment: ".concat(strGroup));
                                                        i7 = -1;
                                                        break;
                                                }
                                            } else {
                                                i7 = -1;
                                            }
                                            if (i7 != -1) {
                                                i12 = i7;
                                            }
                                            i9 = 1;
                                        } catch (RuntimeException unused5) {
                                            charsetC = charsetC;
                                        }
                                    }
                                    charset = charsetC;
                                    rx30Var = rx30VarA;
                                    String strReplace = tx30.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f9 = sx30Var.f;
                                    float f10 = sx30Var.g;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (ux30Var != null) {
                                        Integer num2 = ux30Var.c;
                                        if (num2 != null) {
                                            f = -3.4028235E38f;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            f = -3.4028235E38f;
                                        }
                                        if (ux30Var.j == 3 && (num = ux30Var.d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f11 = ux30Var.e;
                                        if (f11 == f || f10 == f) {
                                            f6 = -3.4028235E38f;
                                            i4 = Integer.MIN_VALUE;
                                        } else {
                                            f6 = f11 / f10;
                                            i4 = 1;
                                        }
                                        boolean z2 = ux30Var.f;
                                        boolean z3 = ux30Var.g;
                                        if (!z2) {
                                            f7 = f6;
                                            i3 = 0;
                                            i6 = 33;
                                            if (z3) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        } else if (z3) {
                                            f7 = f6;
                                            i3 = 0;
                                            i6 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            f7 = f6;
                                            i3 = 0;
                                            i6 = 33;
                                            spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                        }
                                        if (ux30Var.h) {
                                            spannableString.setSpan(new UnderlineSpan(), i3, spannableString.length(), i6);
                                        }
                                        if (ux30Var.i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i3, spannableString.length(), i6);
                                        }
                                        f2 = f7;
                                    } else {
                                        i3 = 0;
                                        f = -3.4028235E38f;
                                        f2 = -3.4028235E38f;
                                        i4 = Integer.MIN_VALUE;
                                    }
                                    if (i12 == -1) {
                                        i12 = ux30Var != null ? ux30Var.b : -1;
                                    }
                                    switch (i12) {
                                        case 0:
                                        default:
                                            n830.i(i12, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    int i13 = Level.ALL_INT;
                                    switch (i12) {
                                        case 0:
                                        default:
                                            n830.i(i12, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            i5 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i5 = i3;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i5 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i5 = 2;
                                            break;
                                    }
                                    switch (i12) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            n830.i(i12, "Unknown alignment: ", "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i13 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i13 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i13 = i3;
                                            break;
                                    }
                                    if (pointF2 == 0 || f10 == f || f9 == f) {
                                        f3 = 0.05f;
                                        if (i5 == 0) {
                                            f4 = 0.05f;
                                        } else if (i5 != 1) {
                                            f4 = i5 != 2 ? f : 0.95f;
                                        } else {
                                            f4 = 0.5f;
                                        }
                                        if (i13 != 0) {
                                            f3 = i13 != 1 ? i13 != 2 ? f : 0.95f : 0.5f;
                                        }
                                        f5 = f4;
                                    } else {
                                        float f12 = pointF2.x / f9;
                                        f3 = pointF2.y / f10;
                                        f5 = f12;
                                    }
                                    yx40 yx40Var = new yx40(spannableString, alignment, null, null, f3, i3, i13, f5, i5, i4, f2, -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, 0.0f);
                                    int iA = a(jB2, arrayList2, arrayList);
                                    for (int iA2 = a(jB, arrayList2, arrayList); iA2 < iA; iA2++) {
                                        ((List) arrayList.get(iA2)).add(yx40Var);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetC;
                    rx30Var = rx30VarA;
                } else {
                    charset = charsetC;
                    rx30Var = rx30VarA;
                }
                sx30Var = this;
                charsetC = charset;
                rx30VarA = rx30Var;
            }
        }
    }
}
