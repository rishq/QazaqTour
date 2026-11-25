package defpackage;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ay30 implements kx30 {
    public static final Pattern e = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    public static final Pattern f = Pattern.compile("\\{\\\\.*?\\}");
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public final rd50 d = new rd50();

    public static long a(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = strGroup != null ? Long.parseLong(strGroup) * CoreConstants.MILLIS_IN_ONE_HOUR : 0L;
        String strGroup2 = matcher.group(i + 2);
        strGroup2.getClass();
        long j2 = (Long.parseLong(strGroup2) * 60000) + j;
        String strGroup3 = matcher.group(i + 3);
        strGroup3.getClass();
        long j3 = (Long.parseLong(strGroup3) * 1000) + j2;
        String strGroup4 = matcher.group(i + 4);
        if (strGroup4 != null) {
            j3 += Long.parseLong(strGroup4);
        }
        return j3 * 1000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:58:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:71:0x015b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    @Override // defpackage.kx30
    public final void g(int i, int i2, v42 v42Var, byte[] bArr) {
        String str;
        int i3;
        int i4;
        float f2;
        yx40 yx40Var;
        ay30 ay30Var = this;
        rd50 rd50Var = ay30Var.d;
        rd50Var.h(i + i2, bArr);
        rd50Var.j(i);
        Charset charsetC = rd50Var.c();
        if (charsetC == null) {
            charsetC = StandardCharsets.UTF_8;
        }
        while (true) {
            String strF = rd50Var.F(charsetC);
            if (strF == null) {
                return;
            }
            if (strF.length() != 0) {
                try {
                    Integer.parseInt(strF);
                    String strF2 = rd50Var.F(charsetC);
                    if (strF2 == null) {
                        uwm.T("SubripParser", "Unexpected end");
                        return;
                    }
                    Matcher matcher = e.matcher(strF2);
                    if (matcher.matches()) {
                        long jA = a(matcher, 1);
                        long jA2 = a(matcher, 6);
                        StringBuilder sb = ay30Var.b;
                        int i5 = 0;
                        sb.setLength(0);
                        ArrayList arrayList = ay30Var.c;
                        arrayList.clear();
                        String strF3 = rd50Var.F(charsetC);
                        while (!TextUtils.isEmpty(strF3)) {
                            if (sb.length() > 0) {
                                sb.append("<br>");
                            }
                            String strTrim = strF3.trim();
                            StringBuilder sb2 = new StringBuilder(strTrim);
                            Matcher matcher2 = f.matcher(strTrim);
                            int i6 = i5;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList.add(strGroup);
                                int iStart = matcher2.start() - i6;
                                int length = strGroup.length();
                                sb2.replace(iStart, iStart + length, "");
                                i6 += length;
                            }
                            sb.append(sb2.toString());
                            strF3 = rd50Var.F(charsetC);
                            i5 = 0;
                        }
                        Spanned spannedFromHtml = Html.fromHtml(sb.toString());
                        int i7 = 0;
                        while (true) {
                            if (i7 < arrayList.size()) {
                                str = (String) arrayList.get(i7);
                                if (!str.matches("\\{\\\\an[1-9]\\}")) {
                                    i7++;
                                }
                            } else {
                                str = null;
                            }
                        }
                        if (str == null) {
                            yx40Var = new yx40(spannedFromHtml, null, null, null, -3.4028235E38f, Level.ALL_INT, Level.ALL_INT, -3.4028235E38f, Level.ALL_INT, Level.ALL_INT, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, 0.0f);
                        } else {
                            switch (str.hashCode()) {
                                case -685620710:
                                    if (!str.equals("{\\an1}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    break;
                                case -685620648:
                                    if (!str.equals("{\\an3}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 2;
                                    }
                                    break;
                                case -685620617:
                                    if (!str.equals("{\\an4}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    break;
                                case -685620555:
                                    if (!str.equals("{\\an6}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 2;
                                    }
                                    break;
                                case -685620524:
                                    if (!str.equals("{\\an7}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                    break;
                                case -685620462:
                                    if (!str.equals("{\\an9}")) {
                                        i3 = 1;
                                    } else {
                                        i3 = 2;
                                    }
                                    break;
                                default:
                                    i3 = 1;
                                    break;
                            }
                            switch (str) {
                                case "{\an1}":
                                case "{\an2}":
                                case "{\an3}":
                                    i4 = 2;
                                    break;
                                case "{\an7}":
                                case "{\an8}":
                                case "{\an9}":
                                    i4 = 0;
                                    break;
                                default:
                                    i4 = 1;
                                    break;
                            }
                            float f3 = 0.08f;
                            if (i3 == 0) {
                                f2 = 0.08f;
                            } else if (i3 == 1) {
                                f2 = 0.5f;
                            } else {
                                if (i3 != 2) {
                                    qfu.e();
                                    return;
                                }
                                f2 = 0.92f;
                            }
                            if (i4 != 0) {
                                if (i4 == 1) {
                                    f3 = 0.5f;
                                } else {
                                    if (i4 != 2) {
                                        qfu.e();
                                        return;
                                    }
                                    f3 = 0.92f;
                                }
                            }
                            yx40Var = new yx40(spannedFromHtml, null, null, null, f3, 0, i4, f2, i3, Level.ALL_INT, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, 0.0f);
                        }
                        v42Var.mo566a(new cx30(jA, jA2 - jA, o160.v(yx40Var)));
                    } else {
                        uwm.T("SubripParser", "Skipping invalid timing: ".concat(strF2));
                    }
                } catch (NumberFormatException unused) {
                    uwm.T("SubripParser", "Skipping invalid index: ".concat(strF));
                }
            }
            ay30Var = this;
        }
    }
}
