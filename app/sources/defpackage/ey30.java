package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import ch.qos.logback.classic.Level;
import com.google.android.gms.internal.ads.zzajc;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ey30 implements kx30 {
    public static final Pattern c = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern d = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern e = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern g = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern h = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern i = Pattern.compile("^(\\d+) (\\d+)$");
    public static final dyu j = new dyu(1, 30.0f, 1);
    public final XmlPullParserFactory b;

    public ey30() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.b = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            rbc.i("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long b(String str, dyu dyuVar) throws zzajc {
        double d2;
        double d3;
        Matcher matcher = c.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j2 = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j3 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d4 = j2 + j3;
            double d5 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d6 = 0.0d;
            double d7 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d8 = d4 + d5;
            String strGroup5 = matcher.group(5);
            double d9 = strGroup5 != null ? Long.parseLong(strGroup5) / dyuVar.a : 0.0d;
            double d10 = d8 + d7;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d6 = (Long.parseLong(strGroup6) / ((double) dyuVar.b)) / ((double) dyuVar.a);
            }
            return (long) ((d10 + d9 + d6) * 1000000.0d);
        }
        Matcher matcher2 = d.matcher(str);
        if (!matcher2.matches()) {
            throw new zzajc("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d11 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode == 115) {
                            strGroup8.equals("s");
                        } else if (iHashCode == 116 && strGroup8.equals("t")) {
                            d2 = dyuVar.c;
                            d11 /= d2;
                        }
                    } else if (strGroup8.equals("ms")) {
                        d2 = 1000.0d;
                        d11 /= d2;
                    }
                } else if (strGroup8.equals("m")) {
                    d3 = 60.0d;
                    d11 *= d3;
                }
            } else if (strGroup8.equals("h")) {
                d3 = 3600.0d;
                d11 *= d3;
            }
        } else if (strGroup8.equals("f")) {
            d2 = dyuVar.a;
            d11 /= d2;
        }
        return (long) (d11 * 1000000.0d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Layout.Alignment c(String str) {
        String strB = gz50.b(str);
        switch (strB.hashCode()) {
            case -1364013995:
                if (strB.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!strB.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!strB.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!strB.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!strB.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    public static gy30 d(gy30 gy30Var) {
        return gy30Var == null ? new gy30() : gy30Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x0211 A[Catch: zzajc -> 0x026a, TryCatch #1 {zzajc -> 0x026a, blocks: (B:91:0x01a8, B:94:0x01b9, B:97:0x01cb, B:101:0x01d4, B:103:0x01da, B:112:0x01f2, B:122:0x020b, B:124:0x0211, B:125:0x0218, B:126:0x0219, B:127:0x0232, B:116:0x01fd, B:121:0x0209, B:128:0x0233, B:129:0x0234, B:130:0x024d, B:96:0x01c0, B:131:0x024e, B:132:0x0269), top: B:232:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0343  */
    /* JADX WARN: Code duplicated, block: B:187:0x0375  */
    /* JADX WARN: Code duplicated, block: B:245:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0101  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0192  */
    /* JADX WARN: Code duplicated, block: B:86:0x0199  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static gy30 e(XmlPullParser xmlPullParser, gy30 gy30Var) {
        Matcher matcher;
        String strGroup;
        cy30 cy30Var;
        int i2;
        int i3;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z = false;
        gy30 gy30VarD = gy30Var;
        for (int i4 = 0; i4 < attributeCount; i4++) {
            String attributeValue = xmlPullParser.getAttributeValue(i4);
            String attributeName = xmlPullParser.getAttributeName(i4);
            int i5 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                        continue;
                    }
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.u = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.a = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.o = c(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.t = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        String strB = gz50.b(attributeValue);
                        switch (strB.hashCode()) {
                            case -1461280213:
                                if (strB.equals("nounderline")) {
                                    gy30VarD = d(gy30VarD);
                                    z = false;
                                    gy30VarD.g = 0;
                                }
                                break;
                            case -1026963764:
                                if (strB.equals("underline")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.g = 1;
                                }
                                break;
                            case 913457136:
                                if (strB.equals("nolinethrough")) {
                                    gy30VarD = d(gy30VarD);
                                    z = false;
                                    gy30VarD.f = 0;
                                }
                                break;
                            case 1679736913:
                                if (strB.equals("linethrough")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.f = 1;
                                }
                                break;
                        }
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id") && "style".equals(xmlPullParser.getName())) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.l = attributeValue;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        String strB2 = gz50.b(attributeValue);
                        switch (strB2.hashCode()) {
                            case -618561360:
                                if (strB2.equals("baseContainer")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 2;
                                }
                                break;
                            case -410956671:
                                if (strB2.equals("container")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 1;
                                }
                                break;
                            case -250518009:
                                if (strB2.equals("delimiter")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 4;
                                }
                                break;
                            case -136074796:
                                if (strB2.equals("textContainer")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 3;
                                }
                                break;
                            case 3016401:
                                if (strB2.equals("base")) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 2;
                                }
                                break;
                            case 3556653:
                                if (strB2.equals(ContentType.Text.TYPE)) {
                                    gy30VarD = d(gy30VarD);
                                    gy30VarD.m = 3;
                                }
                                break;
                        }
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        gy30VarD = d(gy30VarD);
                        try {
                            gy30VarD.b = l250.a(attributeValue, false);
                            gy30VarD.c = true;
                        } catch (IllegalArgumentException unused) {
                            n830.j(attributeValue, "Failed parsing color value: ", "TtmlParser");
                        }
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        gy30 gy30VarD2 = d(gy30VarD);
                        Matcher matcher2 = f.matcher(attributeValue);
                        float fMin = Float.MAX_VALUE;
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(1);
                                if (strGroup2 == null) {
                                    throw null;
                                }
                                fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup2)));
                            } catch (NumberFormatException e2) {
                                uwm.U("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e2);
                            }
                        } else {
                            n830.j(attributeValue, "Invalid value for shear: ", "TtmlParser");
                        }
                        gy30VarD2.s = fMin;
                        gy30VarD = gy30VarD2;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        String strB3 = gz50.b(attributeValue);
                        int iHashCode = strB3.hashCode();
                        if (iHashCode == 96673) {
                            if (strB3.equals("all")) {
                                gy30VarD = d(gy30VarD);
                                gy30VarD.q = 1;
                            }
                        } else if (iHashCode == 3387192 && strB3.equals("none")) {
                            gy30VarD = d(gy30VarD);
                            z = false;
                            gy30VarD.q = 0;
                        }
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        try {
                            gy30VarD = d(gy30VarD);
                            int i6 = vi50.a;
                            String[] strArrSplit = attributeValue.split("\\s+", -1);
                            int length = strArrSplit.length;
                            Pattern pattern = e;
                            if (length == 1) {
                                matcher = pattern.matcher(attributeValue);
                            } else {
                                if (length != 2) {
                                    throw new zzajc("Invalid number of entries for fontSize: " + length + ".");
                                }
                                matcher = pattern.matcher(strArrSplit[1]);
                                uwm.T("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                            }
                            if (!matcher.matches()) {
                                throw new zzajc("Invalid expression for fontSize: '" + attributeValue + "'.");
                            }
                            String strGroup3 = matcher.group(3);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            int iHashCode2 = strGroup3.hashCode();
                            if (iHashCode2 == 37) {
                                if (!strGroup3.equals("%")) {
                                    throw new zzajc("Invalid unit for fontSize: '" + strGroup3 + "'.");
                                }
                                gy30VarD.j = 3;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                gy30VarD.k = Float.parseFloat(strGroup);
                            } else if (iHashCode2 == 3240) {
                                if (!strGroup3.equals("em")) {
                                    throw new zzajc("Invalid unit for fontSize: '" + strGroup3 + "'.");
                                }
                                gy30VarD.j = 2;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                gy30VarD.k = Float.parseFloat(strGroup);
                            } else {
                                if (iHashCode2 != 3592 || !strGroup3.equals("px")) {
                                    throw new zzajc("Invalid unit for fontSize: '" + strGroup3 + "'.");
                                }
                                gy30VarD.j = 1;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                gy30VarD.k = Float.parseFloat(strGroup);
                            }
                        } catch (zzajc unused2) {
                            n830.j(attributeValue, "Failed parsing fontSize value: ", "TtmlParser");
                        }
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        gy30VarD = d(gy30VarD);
                        Pattern pattern2 = cy30.d;
                        if (attributeValue == null) {
                            cy30Var = null;
                        } else {
                            String strB4 = gz50.b(attributeValue.trim());
                            if (strB4.isEmpty()) {
                                cy30Var = null;
                            } else {
                                String[] strArrSplit2 = TextUtils.split(strB4, cy30.d);
                                int length2 = strArrSplit2.length;
                                t160 t160VarU = length2 != 0 ? length2 != 1 ? t160.u(length2, (Object[]) strArrSplit2.clone()) : new r260(strArrSplit2[z ? 1 : 0]) : m260.k;
                                String str = (String) al40.b(rp40.c(cy30.h, t160VarU), "outside");
                                int iHashCode3 = str.hashCode();
                                if (iHashCode3 != -1106037339) {
                                    if (iHashCode3 == 92734940 && str.equals("after")) {
                                        i2 = 2;
                                    } else {
                                        i2 = 1;
                                    }
                                } else if (str.equals("outside")) {
                                    i2 = -2;
                                } else {
                                    i2 = 1;
                                }
                                huv huvVarC = rp40.c(cy30.e, t160VarU);
                                if (huvVarC.isEmpty()) {
                                    huv huvVarC2 = rp40.c(cy30.g, t160VarU);
                                    huv huvVarC3 = rp40.c(cy30.f, t160VarU);
                                    if (huvVarC2.isEmpty() && huvVarC3.isEmpty()) {
                                        i3 = 0;
                                    } else {
                                        String str2 = (String) al40.b(huvVarC2, "filled");
                                        i3 = (str2.hashCode() == 3417674 && str2.equals("open")) ? 2 : 1;
                                        String str3 = (String) al40.b(huvVarC3, "circle");
                                        int iHashCode4 = str3.hashCode();
                                        if (iHashCode4 != -905816648) {
                                            if (iHashCode4 == 99657 && str3.equals("dot")) {
                                                i5 = 2;
                                            } else {
                                                i5 = 1;
                                            }
                                        } else if (str3.equals("sesame")) {
                                            i5 = 3;
                                        } else {
                                            i5 = 1;
                                        }
                                    }
                                } else {
                                    String str4 = (String) new o260(huvVarC.c, huvVarC.d).next();
                                    if (str4.hashCode() == 3387192 && str4.equals("none")) {
                                        i3 = 0;
                                        i5 = 0;
                                    } else {
                                        i3 = 0;
                                    }
                                }
                                cy30Var = new cy30(i5, i3, i2);
                            }
                        }
                        gy30VarD.r = cy30Var;
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        String strB5 = gz50.b(attributeValue);
                        int iHashCode5 = strB5.hashCode();
                        if (iHashCode5 != -1392885889) {
                            if (iHashCode5 == 92734940 && strB5.equals("after")) {
                                gy30VarD = d(gy30VarD);
                                gy30VarD.n = 2;
                            }
                        } else if (strB5.equals("before")) {
                            gy30VarD = d(gy30VarD);
                            gy30VarD.n = 1;
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        gy30VarD = d(gy30VarD);
                        try {
                            gy30VarD.d = l250.a(attributeValue, z);
                            gy30VarD.e = true;
                        } catch (IllegalArgumentException unused3) {
                            n830.j(attributeValue, "Failed parsing background value: ", "TtmlParser");
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        gy30VarD = d(gy30VarD);
                        gy30VarD.p = c(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            z = false;
        }
        return gy30VarD;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02ea A[PHI: r16 r28 r29 r41 r42 r43
  0x02ea: PHI (r16v23 dyu) = (r16v21 dyu), (r16v24 dyu) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]
  0x02ea: PHI (r28v2 java.lang.String) = (r28v0 java.lang.String), (r28v3 java.lang.String) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]
  0x02ea: PHI (r29v7 java.lang.String) = (r29v5 java.lang.String), (r29v8 java.lang.String) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]
  0x02ea: PHI (r41v7 java.lang.String) = (r41v3 java.lang.String), (r41v8 java.lang.String) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]
  0x02ea: PHI (r42v7 java.lang.String) = (r42v3 java.lang.String), (r42v8 java.lang.String) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]
  0x02ea: PHI (r43v11 java.util.HashMap) = (r43v7 java.util.HashMap), (r43v12 java.util.HashMap) binds: [B:278:0x0529, B:147:0x02e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:255:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:275:0x0519  */
    /* JADX WARN: Code duplicated, block: B:276:0x051c  */
    /* JADX WARN: Code duplicated, block: B:279:0x052b A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #4 {IOException -> 0x0092, blocks: (B:3:0x0007, B:4:0x0009, B:8:0x0058, B:10:0x0067, B:13:0x0073, B:16:0x0085, B:18:0x008d, B:24:0x009a, B:27:0x00a4, B:31:0x00b8, B:33:0x00d1, B:35:0x00dd, B:36:0x00e1, B:38:0x00ed, B:41:0x00f7, B:75:0x0198, B:94:0x01ec, B:97:0x01fc, B:99:0x0202, B:101:0x020a, B:103:0x0212, B:105:0x021a, B:107:0x0222, B:109:0x022a, B:111:0x0230, B:113:0x0238, B:115:0x0240, B:117:0x0246, B:119:0x024c, B:121:0x0252, B:123:0x025a, B:126:0x0263, B:406:0x073e, B:129:0x0287, B:132:0x028f, B:134:0x0298, B:136:0x02a9, B:138:0x02b5, B:140:0x02c1, B:142:0x02c7, B:144:0x02dd, B:146:0x02e1, B:280:0x0534, B:139:0x02ba, B:150:0x02f0, B:153:0x02fe, B:155:0x0304, B:157:0x030d, B:159:0x0313, B:160:0x031a, B:163:0x0321, B:279:0x052b, B:167:0x0331, B:169:0x0339, B:171:0x033f, B:173:0x0347, B:177:0x0351, B:181:0x0368, B:183:0x036e, B:185:0x037b, B:205:0x03e6, B:207:0x03ec, B:209:0x03f2, B:211:0x03fa, B:213:0x03fe, B:217:0x040f, B:219:0x0415, B:221:0x0422, B:241:0x0499, B:243:0x04a1, B:257:0x04dc, B:259:0x04e6, B:277:0x051e, B:222:0x042d, B:223:0x042e, B:224:0x042f, B:225:0x043c, B:228:0x0444, B:231:0x0452, B:233:0x0458, B:235:0x0463, B:236:0x0477, B:237:0x0478, B:238:0x0479, B:239:0x0486, B:186:0x0384, B:187:0x0385, B:188:0x0386, B:189:0x038e, B:192:0x0398, B:195:0x03a1, B:197:0x03a7, B:199:0x03b2, B:200:0x03c4, B:201:0x03c5, B:202:0x03c6, B:203:0x03cf, B:285:0x0559, B:287:0x057b, B:338:0x0647, B:292:0x05a0, B:295:0x05a9, B:375:0x06bd, B:307:0x05ce, B:310:0x05d9, B:312:0x05e8, B:311:0x05de, B:321:0x0603, B:327:0x0619, B:331:0x062d, B:335:0x063f, B:341:0x0656, B:345:0x0662, B:349:0x066b, B:357:0x067d, B:365:0x0690, B:367:0x069e, B:369:0x06a3, B:371:0x06a7, B:372:0x06ae, B:360:0x0684, B:78:0x01a1, B:80:0x01ab, B:83:0x01b6, B:85:0x01bc, B:87:0x01c7, B:88:0x01d1, B:89:0x01d2, B:90:0x01d3, B:46:0x0113, B:49:0x0123, B:52:0x012d, B:54:0x0133, B:56:0x013a, B:58:0x0140, B:64:0x0158, B:66:0x015f, B:74:0x018f, B:70:0x0180, B:73:0x018e, B:379:0x06db, B:381:0x06e7, B:382:0x06ee, B:385:0x06f6, B:388:0x06fa, B:390:0x0704, B:392:0x070e, B:396:0x071b, B:394:0x0716, B:400:0x0730, B:404:0x0738, B:411:0x0757), top: B:426:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x0540 A[LOOP:1: B:132:0x028f->B:283:0x0540, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:449:0x01d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:450:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x053a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x019e  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TryCatch #4 {IOException -> 0x0092, blocks: (B:3:0x0007, B:4:0x0009, B:8:0x0058, B:10:0x0067, B:13:0x0073, B:16:0x0085, B:18:0x008d, B:24:0x009a, B:27:0x00a4, B:31:0x00b8, B:33:0x00d1, B:35:0x00dd, B:36:0x00e1, B:38:0x00ed, B:41:0x00f7, B:75:0x0198, B:94:0x01ec, B:97:0x01fc, B:99:0x0202, B:101:0x020a, B:103:0x0212, B:105:0x021a, B:107:0x0222, B:109:0x022a, B:111:0x0230, B:113:0x0238, B:115:0x0240, B:117:0x0246, B:119:0x024c, B:121:0x0252, B:123:0x025a, B:126:0x0263, B:406:0x073e, B:129:0x0287, B:132:0x028f, B:134:0x0298, B:136:0x02a9, B:138:0x02b5, B:140:0x02c1, B:142:0x02c7, B:144:0x02dd, B:146:0x02e1, B:280:0x0534, B:139:0x02ba, B:150:0x02f0, B:153:0x02fe, B:155:0x0304, B:157:0x030d, B:159:0x0313, B:160:0x031a, B:163:0x0321, B:279:0x052b, B:167:0x0331, B:169:0x0339, B:171:0x033f, B:173:0x0347, B:177:0x0351, B:181:0x0368, B:183:0x036e, B:185:0x037b, B:205:0x03e6, B:207:0x03ec, B:209:0x03f2, B:211:0x03fa, B:213:0x03fe, B:217:0x040f, B:219:0x0415, B:221:0x0422, B:241:0x0499, B:243:0x04a1, B:257:0x04dc, B:259:0x04e6, B:277:0x051e, B:222:0x042d, B:223:0x042e, B:224:0x042f, B:225:0x043c, B:228:0x0444, B:231:0x0452, B:233:0x0458, B:235:0x0463, B:236:0x0477, B:237:0x0478, B:238:0x0479, B:239:0x0486, B:186:0x0384, B:187:0x0385, B:188:0x0386, B:189:0x038e, B:192:0x0398, B:195:0x03a1, B:197:0x03a7, B:199:0x03b2, B:200:0x03c4, B:201:0x03c5, B:202:0x03c6, B:203:0x03cf, B:285:0x0559, B:287:0x057b, B:338:0x0647, B:292:0x05a0, B:295:0x05a9, B:375:0x06bd, B:307:0x05ce, B:310:0x05d9, B:312:0x05e8, B:311:0x05de, B:321:0x0603, B:327:0x0619, B:331:0x062d, B:335:0x063f, B:341:0x0656, B:345:0x0662, B:349:0x066b, B:357:0x067d, B:365:0x0690, B:367:0x069e, B:369:0x06a3, B:371:0x06a7, B:372:0x06ae, B:360:0x0684, B:78:0x01a1, B:80:0x01ab, B:83:0x01b6, B:85:0x01bc, B:87:0x01c7, B:88:0x01d1, B:89:0x01d2, B:90:0x01d3, B:46:0x0113, B:49:0x0123, B:52:0x012d, B:54:0x0133, B:56:0x013a, B:58:0x0140, B:64:0x0158, B:66:0x015f, B:74:0x018f, B:70:0x0180, B:73:0x018e, B:379:0x06db, B:381:0x06e7, B:382:0x06ee, B:385:0x06f6, B:388:0x06fa, B:390:0x0704, B:392:0x070e, B:396:0x071b, B:394:0x0716, B:400:0x0730, B:404:0x0738, B:411:0x0757), top: B:426:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, TRY_LEAVE, TryCatch #4 {IOException -> 0x0092, blocks: (B:3:0x0007, B:4:0x0009, B:8:0x0058, B:10:0x0067, B:13:0x0073, B:16:0x0085, B:18:0x008d, B:24:0x009a, B:27:0x00a4, B:31:0x00b8, B:33:0x00d1, B:35:0x00dd, B:36:0x00e1, B:38:0x00ed, B:41:0x00f7, B:75:0x0198, B:94:0x01ec, B:97:0x01fc, B:99:0x0202, B:101:0x020a, B:103:0x0212, B:105:0x021a, B:107:0x0222, B:109:0x022a, B:111:0x0230, B:113:0x0238, B:115:0x0240, B:117:0x0246, B:119:0x024c, B:121:0x0252, B:123:0x025a, B:126:0x0263, B:406:0x073e, B:129:0x0287, B:132:0x028f, B:134:0x0298, B:136:0x02a9, B:138:0x02b5, B:140:0x02c1, B:142:0x02c7, B:144:0x02dd, B:146:0x02e1, B:280:0x0534, B:139:0x02ba, B:150:0x02f0, B:153:0x02fe, B:155:0x0304, B:157:0x030d, B:159:0x0313, B:160:0x031a, B:163:0x0321, B:279:0x052b, B:167:0x0331, B:169:0x0339, B:171:0x033f, B:173:0x0347, B:177:0x0351, B:181:0x0368, B:183:0x036e, B:185:0x037b, B:205:0x03e6, B:207:0x03ec, B:209:0x03f2, B:211:0x03fa, B:213:0x03fe, B:217:0x040f, B:219:0x0415, B:221:0x0422, B:241:0x0499, B:243:0x04a1, B:257:0x04dc, B:259:0x04e6, B:277:0x051e, B:222:0x042d, B:223:0x042e, B:224:0x042f, B:225:0x043c, B:228:0x0444, B:231:0x0452, B:233:0x0458, B:235:0x0463, B:236:0x0477, B:237:0x0478, B:238:0x0479, B:239:0x0486, B:186:0x0384, B:187:0x0385, B:188:0x0386, B:189:0x038e, B:192:0x0398, B:195:0x03a1, B:197:0x03a7, B:199:0x03b2, B:200:0x03c4, B:201:0x03c5, B:202:0x03c6, B:203:0x03cf, B:285:0x0559, B:287:0x057b, B:338:0x0647, B:292:0x05a0, B:295:0x05a9, B:375:0x06bd, B:307:0x05ce, B:310:0x05d9, B:312:0x05e8, B:311:0x05de, B:321:0x0603, B:327:0x0619, B:331:0x062d, B:335:0x063f, B:341:0x0656, B:345:0x0662, B:349:0x066b, B:357:0x067d, B:365:0x0690, B:367:0x069e, B:369:0x06a3, B:371:0x06a7, B:372:0x06ae, B:360:0x0684, B:78:0x01a1, B:80:0x01ab, B:83:0x01b6, B:85:0x01bc, B:87:0x01c7, B:88:0x01d1, B:89:0x01d2, B:90:0x01d3, B:46:0x0113, B:49:0x0123, B:52:0x012d, B:54:0x0133, B:56:0x013a, B:58:0x0140, B:64:0x0158, B:66:0x015f, B:74:0x018f, B:70:0x0180, B:73:0x018e, B:379:0x06db, B:381:0x06e7, B:382:0x06ee, B:385:0x06f6, B:388:0x06fa, B:390:0x0704, B:392:0x070e, B:396:0x071b, B:394:0x0716, B:400:0x0730, B:404:0x0738, B:411:0x0757), top: B:426:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bc A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x01d3, TryCatch #4 {IOException -> 0x0092, blocks: (B:3:0x0007, B:4:0x0009, B:8:0x0058, B:10:0x0067, B:13:0x0073, B:16:0x0085, B:18:0x008d, B:24:0x009a, B:27:0x00a4, B:31:0x00b8, B:33:0x00d1, B:35:0x00dd, B:36:0x00e1, B:38:0x00ed, B:41:0x00f7, B:75:0x0198, B:94:0x01ec, B:97:0x01fc, B:99:0x0202, B:101:0x020a, B:103:0x0212, B:105:0x021a, B:107:0x0222, B:109:0x022a, B:111:0x0230, B:113:0x0238, B:115:0x0240, B:117:0x0246, B:119:0x024c, B:121:0x0252, B:123:0x025a, B:126:0x0263, B:406:0x073e, B:129:0x0287, B:132:0x028f, B:134:0x0298, B:136:0x02a9, B:138:0x02b5, B:140:0x02c1, B:142:0x02c7, B:144:0x02dd, B:146:0x02e1, B:280:0x0534, B:139:0x02ba, B:150:0x02f0, B:153:0x02fe, B:155:0x0304, B:157:0x030d, B:159:0x0313, B:160:0x031a, B:163:0x0321, B:279:0x052b, B:167:0x0331, B:169:0x0339, B:171:0x033f, B:173:0x0347, B:177:0x0351, B:181:0x0368, B:183:0x036e, B:185:0x037b, B:205:0x03e6, B:207:0x03ec, B:209:0x03f2, B:211:0x03fa, B:213:0x03fe, B:217:0x040f, B:219:0x0415, B:221:0x0422, B:241:0x0499, B:243:0x04a1, B:257:0x04dc, B:259:0x04e6, B:277:0x051e, B:222:0x042d, B:223:0x042e, B:224:0x042f, B:225:0x043c, B:228:0x0444, B:231:0x0452, B:233:0x0458, B:235:0x0463, B:236:0x0477, B:237:0x0478, B:238:0x0479, B:239:0x0486, B:186:0x0384, B:187:0x0385, B:188:0x0386, B:189:0x038e, B:192:0x0398, B:195:0x03a1, B:197:0x03a7, B:199:0x03b2, B:200:0x03c4, B:201:0x03c5, B:202:0x03c6, B:203:0x03cf, B:285:0x0559, B:287:0x057b, B:338:0x0647, B:292:0x05a0, B:295:0x05a9, B:375:0x06bd, B:307:0x05ce, B:310:0x05d9, B:312:0x05e8, B:311:0x05de, B:321:0x0603, B:327:0x0619, B:331:0x062d, B:335:0x063f, B:341:0x0656, B:345:0x0662, B:349:0x066b, B:357:0x067d, B:365:0x0690, B:367:0x069e, B:369:0x06a3, B:371:0x06a7, B:372:0x06ae, B:360:0x0684, B:78:0x01a1, B:80:0x01ab, B:83:0x01b6, B:85:0x01bc, B:87:0x01c7, B:88:0x01d1, B:89:0x01d2, B:90:0x01d3, B:46:0x0113, B:49:0x0123, B:52:0x012d, B:54:0x0133, B:56:0x013a, B:58:0x0140, B:64:0x0158, B:66:0x015f, B:74:0x018f, B:70:0x0180, B:73:0x018e, B:379:0x06db, B:381:0x06e7, B:382:0x06ee, B:385:0x06f6, B:388:0x06fa, B:390:0x0704, B:392:0x070e, B:396:0x071b, B:394:0x0716, B:400:0x0730, B:404:0x0738, B:411:0x0757), top: B:426:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7 A[Catch: IOException -> 0x0092, XmlPullParserException -> 0x0095, NumberFormatException -> 0x01d3, TryCatch #4 {IOException -> 0x0092, blocks: (B:3:0x0007, B:4:0x0009, B:8:0x0058, B:10:0x0067, B:13:0x0073, B:16:0x0085, B:18:0x008d, B:24:0x009a, B:27:0x00a4, B:31:0x00b8, B:33:0x00d1, B:35:0x00dd, B:36:0x00e1, B:38:0x00ed, B:41:0x00f7, B:75:0x0198, B:94:0x01ec, B:97:0x01fc, B:99:0x0202, B:101:0x020a, B:103:0x0212, B:105:0x021a, B:107:0x0222, B:109:0x022a, B:111:0x0230, B:113:0x0238, B:115:0x0240, B:117:0x0246, B:119:0x024c, B:121:0x0252, B:123:0x025a, B:126:0x0263, B:406:0x073e, B:129:0x0287, B:132:0x028f, B:134:0x0298, B:136:0x02a9, B:138:0x02b5, B:140:0x02c1, B:142:0x02c7, B:144:0x02dd, B:146:0x02e1, B:280:0x0534, B:139:0x02ba, B:150:0x02f0, B:153:0x02fe, B:155:0x0304, B:157:0x030d, B:159:0x0313, B:160:0x031a, B:163:0x0321, B:279:0x052b, B:167:0x0331, B:169:0x0339, B:171:0x033f, B:173:0x0347, B:177:0x0351, B:181:0x0368, B:183:0x036e, B:185:0x037b, B:205:0x03e6, B:207:0x03ec, B:209:0x03f2, B:211:0x03fa, B:213:0x03fe, B:217:0x040f, B:219:0x0415, B:221:0x0422, B:241:0x0499, B:243:0x04a1, B:257:0x04dc, B:259:0x04e6, B:277:0x051e, B:222:0x042d, B:223:0x042e, B:224:0x042f, B:225:0x043c, B:228:0x0444, B:231:0x0452, B:233:0x0458, B:235:0x0463, B:236:0x0477, B:237:0x0478, B:238:0x0479, B:239:0x0486, B:186:0x0384, B:187:0x0385, B:188:0x0386, B:189:0x038e, B:192:0x0398, B:195:0x03a1, B:197:0x03a7, B:199:0x03b2, B:200:0x03c4, B:201:0x03c5, B:202:0x03c6, B:203:0x03cf, B:285:0x0559, B:287:0x057b, B:338:0x0647, B:292:0x05a0, B:295:0x05a9, B:375:0x06bd, B:307:0x05ce, B:310:0x05d9, B:312:0x05e8, B:311:0x05de, B:321:0x0603, B:327:0x0619, B:331:0x062d, B:335:0x063f, B:341:0x0656, B:345:0x0662, B:349:0x066b, B:357:0x067d, B:365:0x0690, B:367:0x069e, B:369:0x06a3, B:371:0x06a7, B:372:0x06ae, B:360:0x0684, B:78:0x01a1, B:80:0x01ab, B:83:0x01b6, B:85:0x01bc, B:87:0x01c7, B:88:0x01d1, B:89:0x01d2, B:90:0x01d3, B:46:0x0113, B:49:0x0123, B:52:0x012d, B:54:0x0133, B:56:0x013a, B:58:0x0140, B:64:0x0158, B:66:0x015f, B:74:0x018f, B:70:0x0180, B:73:0x018e, B:379:0x06db, B:381:0x06e7, B:382:0x06ee, B:385:0x06f6, B:388:0x06fa, B:390:0x0704, B:392:0x070e, B:396:0x071b, B:394:0x0716, B:400:0x0730, B:404:0x0738, B:411:0x0757), top: B:426:0x0007 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:288:0x0587. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v87, types: [fy30, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v26 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v2, types: [f2w] */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v6, types: [gy30, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [xm] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final f2w a(byte[] bArr, int i2, int i3) {
        ?? r18;
        String str;
        String str2;
        HashMap map;
        HashMap map2;
        f2w f2wVar;
        int i4;
        float f2;
        HashMap map3;
        dyu dyuVar;
        int i5;
        boolean z;
        String strA;
        Matcher matcher;
        String strGroup;
        int i6;
        String strGroup2;
        ?? xmVar;
        HashMap map4;
        dyu dyuVar2;
        dy30 dy30Var;
        dy30 dy30Var2;
        long j2;
        long j3;
        String str3;
        String[] strArrSplit;
        dyu dyuVar3;
        String str4;
        String str5;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int i7;
        int i8;
        ?? fy30Var;
        String strA2;
        gy30 gy30Var;
        String strA3;
        gy30 gy30Var2;
        String strA4;
        String str6;
        String[] strArrSplit2;
        String str7 = "";
        String str8 = "http://www.w3.org/ns/ttml#parameter";
        Object obj = null;
        try {
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = this.b.newPullParser();
                    HashMap map5 = new HashMap();
                    HashMap map6 = new HashMap();
                    HashMap map7 = new HashMap();
                    map6.put("", new fy30("", -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, Level.ALL_INT, -3.4028235E38f, -3.4028235E38f, Level.ALL_INT, -3.4028235E38f, Level.ALL_INT));
                    xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i2, i3), null);
                    ArrayDeque arrayDeque = new ArrayDeque();
                    int eventType = xmlPullParserNewPullParser.getEventType();
                    dyu dyuVar4 = j;
                    f2w f2wVar2 = null;
                    ?? r16 = 0;
                    dyu dyuVar5 = dyuVar4;
                    int i9 = 0;
                    int i10 = 15;
                    while (eventType != 1) {
                        ?? r19 = obj;
                        dy30 dy30Var3 = (dy30) arrayDeque.peek();
                        int i11 = 0;
                        if (i9 == 0) {
                            String name = xmlPullParserNewPullParser.getName();
                            str = str7;
                            if (eventType == 2) {
                                boolean zEquals = "tt".equals(name);
                                f2wVar2 = f2wVar2;
                                Pattern pattern = h;
                                int i12 = i9;
                                if (zEquals) {
                                    try {
                                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str8, "frameRate");
                                        int i13 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                                        String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str8, "frameRateMultiplier");
                                        if (attributeValue2 != null) {
                                            int i14 = vi50.a;
                                            String[] strArrSplit3 = attributeValue2.split(ServerSentEventKt.SPACE, -1);
                                            i150.e("frameRateMultiplier doesn't have 2 parts", strArrSplit3.length == 2);
                                            f2 = Integer.parseInt(strArrSplit3[0]) / Integer.parseInt(strArrSplit3[1]);
                                        } else {
                                            f2 = 1.0f;
                                        }
                                        int i15 = dyuVar4.b;
                                        float f9 = f2;
                                        String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str8, "subFrameRate");
                                        if (attributeValue3 != null) {
                                            i15 = Integer.parseInt(attributeValue3);
                                        }
                                        int i16 = dyuVar4.c;
                                        String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str8, "tickRate");
                                        dyu dyuVar6 = new dyu(i15, i13 * f9, attributeValue4 != null ? Integer.parseInt(attributeValue4) : i16);
                                        String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str8, "cellResolution");
                                        if (attributeValue5 == null) {
                                            str2 = str8;
                                        } else {
                                            Matcher matcher2 = i.matcher(attributeValue5);
                                            str2 = str8;
                                            if (matcher2.matches()) {
                                                try {
                                                    String strGroup3 = matcher2.group(1);
                                                    if (strGroup3 == null) {
                                                        throw r19;
                                                    }
                                                    int i17 = Integer.parseInt(strGroup3);
                                                    dyuVar = dyuVar6;
                                                    try {
                                                        String strGroup4 = matcher2.group(2);
                                                        if (strGroup4 == null) {
                                                            throw r19;
                                                        }
                                                        int i18 = Integer.parseInt(strGroup4);
                                                        if (i17 == 0) {
                                                            i5 = i18;
                                                            z = false;
                                                        } else if (i18 != 0) {
                                                            i5 = i18;
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                            i5 = 0;
                                                        }
                                                        try {
                                                            StringBuilder sb = new StringBuilder();
                                                            map3 = map6;
                                                            try {
                                                                sb.append("Invalid cell resolution ");
                                                                sb.append(i17);
                                                                sb.append(ServerSentEventKt.SPACE);
                                                                sb.append(i5);
                                                                i150.e(sb.toString(), z);
                                                                i10 = i5;
                                                            } catch (NumberFormatException unused) {
                                                                uwm.T("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                                i10 = 15;
                                                            }
                                                        } catch (NumberFormatException unused2) {
                                                            map3 = map6;
                                                        }
                                                    } catch (NumberFormatException unused3) {
                                                        dy30Var3 = dy30Var3;
                                                    }
                                                    map3 = map6;
                                                } catch (NumberFormatException unused4) {
                                                    dy30Var3 = dy30Var3;
                                                    map3 = map6;
                                                    dyuVar = dyuVar6;
                                                }
                                                uwm.T("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                                i10 = 15;
                                            } else {
                                                uwm.T("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                            }
                                            strA = kj50.a(xmlPullParserNewPullParser, "extent");
                                            if (strA == null) {
                                                xmVar = r19;
                                            } else {
                                                matcher = pattern.matcher(strA);
                                                if (matcher.matches()) {
                                                    try {
                                                        strGroup = matcher.group(1);
                                                        if (strGroup != null) {
                                                            throw r19;
                                                        }
                                                        i6 = Integer.parseInt(strGroup);
                                                        strGroup2 = matcher.group(2);
                                                        if (strGroup2 != null) {
                                                            throw r19;
                                                        }
                                                        xmVar = new xm(i6, Integer.parseInt(strGroup2));
                                                    } catch (NumberFormatException unused5) {
                                                        uwm.T("TtmlParser", "Ignoring malformed tts extent: ".concat(strA));
                                                        xmVar = r19;
                                                    }
                                                } else {
                                                    uwm.T("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strA));
                                                }
                                                xmVar = r19;
                                            }
                                            dyuVar5 = dyuVar;
                                            r16 = xmVar;
                                        }
                                        dy30Var3 = dy30Var3;
                                        map3 = map6;
                                        dyuVar = dyuVar6;
                                        i10 = 15;
                                        strA = kj50.a(xmlPullParserNewPullParser, "extent");
                                        if (strA == null) {
                                            xmVar = r19;
                                        } else {
                                            matcher = pattern.matcher(strA);
                                            if (matcher.matches()) {
                                                uwm.T("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strA));
                                            } else {
                                                strGroup = matcher.group(1);
                                                if (strGroup != null) {
                                                    throw r19;
                                                }
                                                i6 = Integer.parseInt(strGroup);
                                                strGroup2 = matcher.group(2);
                                                if (strGroup2 != null) {
                                                    throw r19;
                                                }
                                                xmVar = new xm(i6, Integer.parseInt(strGroup2));
                                            }
                                            xmVar = r19;
                                        }
                                        dyuVar5 = dyuVar;
                                        r16 = xmVar;
                                    } catch (XmlPullParserException e2) {
                                        e = e2;
                                        r18 = r19;
                                        i1f.n("Unable to decode source", e);
                                        return r18;
                                    }
                                } else {
                                    str2 = str8;
                                    dy30Var3 = dy30Var3;
                                    map3 = map6;
                                    arrayDeque = arrayDeque;
                                    r16 = r16;
                                }
                                boolean zEquals2 = name.equals("tt");
                                String str9 = ContentType.Image.TYPE;
                                String str10 = "metadata";
                                String str11 = "head";
                                if (zEquals2 || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals(ContentType.Image.TYPE) || name.equals("data") || name.equals("information")) {
                                    boolean zEquals3 = "head".equals(name);
                                    String str12 = "\\s+";
                                    if (zEquals3) {
                                        while (true) {
                                            xmlPullParserNewPullParser.next();
                                            if (kj50.e(xmlPullParserNewPullParser, "style")) {
                                                String strA5 = kj50.a(xmlPullParserNewPullParser, "style");
                                                dyuVar3 = dyuVar5;
                                                gy30 gy30VarE = e(xmlPullParserNewPullParser, new gy30());
                                                if (strA5 != null) {
                                                    String strTrim = strA5.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit2 = new String[i11];
                                                    } else {
                                                        int i19 = vi50.a;
                                                        strArrSplit2 = strTrim.split(str12, -1);
                                                    }
                                                    int i20 = 0;
                                                    for (int length = strArrSplit2.length; i20 < length; length = length) {
                                                        gy30VarE.a((gy30) map5.get(strArrSplit2[i20]));
                                                        i20++;
                                                    }
                                                }
                                                String str13 = gy30VarE.l;
                                                if (str13 != null) {
                                                    map5.put(str13, gy30VarE);
                                                }
                                            } else {
                                                str11 = str11;
                                                str12 = str12;
                                                dyuVar3 = dyuVar5;
                                                if (kj50.e(xmlPullParserNewPullParser, "region")) {
                                                    String strA6 = kj50.a(xmlPullParserNewPullParser, "id");
                                                    if (strA6 == null) {
                                                        str4 = str9;
                                                        str5 = str10;
                                                        map4 = map7;
                                                    } else {
                                                        String strA7 = kj50.a(xmlPullParserNewPullParser, "origin");
                                                        if (strA7 == null && (strA3 = kj50.a(xmlPullParserNewPullParser, "style")) != null && (gy30Var2 = (gy30) map5.get(strA3)) != null) {
                                                            strA7 = gy30Var2.t;
                                                        }
                                                        Pattern pattern2 = g;
                                                        if (strA7 != null) {
                                                            f3 = 100.0f;
                                                            Matcher matcher3 = pattern2.matcher(strA7);
                                                            str4 = str9;
                                                            Matcher matcher4 = pattern.matcher(strA7);
                                                            str5 = str10;
                                                            if (matcher3.matches()) {
                                                                map4 = map7;
                                                                try {
                                                                    String strGroup5 = matcher3.group(1);
                                                                    if (strGroup5 == null) {
                                                                        throw r19;
                                                                    }
                                                                    float f10 = Float.parseFloat(strGroup5) / 100.0f;
                                                                    String strGroup6 = matcher3.group(2);
                                                                    if (strGroup6 == null) {
                                                                        throw r19;
                                                                    }
                                                                    f4 = Float.parseFloat(strGroup6) / 100.0f;
                                                                    f5 = f10;
                                                                } catch (NumberFormatException unused6) {
                                                                    uwm.T("TtmlParser", "Ignoring region with malformed origin: ".concat(strA7));
                                                                }
                                                            } else {
                                                                map4 = map7;
                                                                if (!matcher4.matches()) {
                                                                    uwm.T("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA7));
                                                                } else if (r16 == 0) {
                                                                    uwm.T("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA7));
                                                                } else {
                                                                    try {
                                                                        String strGroup7 = matcher4.group(1);
                                                                        if (strGroup7 == null) {
                                                                            throw r19;
                                                                        }
                                                                        int i21 = Integer.parseInt(strGroup7);
                                                                        String strGroup8 = matcher4.group(2);
                                                                        if (strGroup8 == null) {
                                                                            throw r19;
                                                                        }
                                                                        int i22 = Integer.parseInt(strGroup8);
                                                                        float f11 = i21 / r16.a;
                                                                        f4 = i22 / r16.b;
                                                                        f5 = f11;
                                                                    } catch (NumberFormatException unused7) {
                                                                        uwm.T("TtmlParser", "Ignoring region with malformed origin: ".concat(strA7));
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            str4 = str9;
                                                            str5 = str10;
                                                            map4 = map7;
                                                            f3 = 100.0f;
                                                            f4 = 0.0f;
                                                            f5 = 0.0f;
                                                        }
                                                        String strA8 = kj50.a(xmlPullParserNewPullParser, "extent");
                                                        if (strA8 == null && (strA2 = kj50.a(xmlPullParserNewPullParser, "style")) != null && (gy30Var = (gy30) map5.get(strA2)) != null) {
                                                            strA8 = gy30Var.u;
                                                        }
                                                        if (strA8 != null) {
                                                            Matcher matcher5 = pattern2.matcher(strA8);
                                                            Matcher matcher6 = pattern.matcher(strA8);
                                                            if (matcher5.matches()) {
                                                                try {
                                                                    String strGroup9 = matcher5.group(1);
                                                                    if (strGroup9 == null) {
                                                                        throw r19;
                                                                    }
                                                                    float f12 = Float.parseFloat(strGroup9) / f3;
                                                                    String strGroup10 = matcher5.group(2);
                                                                    if (strGroup10 == null) {
                                                                        throw r19;
                                                                    }
                                                                    f7 = Float.parseFloat(strGroup10) / f3;
                                                                    f6 = f12;
                                                                } catch (NumberFormatException unused8) {
                                                                    uwm.T("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA7)));
                                                                    fy30Var = r19;
                                                                }
                                                            } else if (!matcher6.matches()) {
                                                                uwm.T("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strA7)));
                                                            } else if (r16 == 0) {
                                                                uwm.T("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strA7)));
                                                            } else {
                                                                try {
                                                                    String strGroup11 = matcher6.group(1);
                                                                    if (strGroup11 == null) {
                                                                        throw r19;
                                                                    }
                                                                    int i23 = Integer.parseInt(strGroup11);
                                                                    String strGroup12 = matcher6.group(2);
                                                                    if (strGroup12 == null) {
                                                                        throw r19;
                                                                    }
                                                                    int i24 = Integer.parseInt(strGroup12);
                                                                    float f13 = i23 / r16.a;
                                                                    f7 = i24 / r16.b;
                                                                    f6 = f13;
                                                                } catch (NumberFormatException unused9) {
                                                                    uwm.T("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA7)));
                                                                    fy30Var = r19;
                                                                }
                                                            }
                                                            if (fy30Var != 0) {
                                                                map = map3;
                                                                map.put(fy30Var.a, fy30Var);
                                                            } else {
                                                                map = map3;
                                                            }
                                                        } else {
                                                            f6 = 1.0f;
                                                            f7 = 1.0f;
                                                        }
                                                        String strA9 = kj50.a(xmlPullParserNewPullParser, "displayAlign");
                                                        if (strA9 != null) {
                                                            String strB = gz50.b(strA9);
                                                            int iHashCode = strB.hashCode();
                                                            if (iHashCode != -1364013995) {
                                                                if (iHashCode == 92734940 && strB.equals("after")) {
                                                                    f8 = f4 + f7;
                                                                    i7 = 2;
                                                                } else {
                                                                    f8 = f4;
                                                                    i7 = 0;
                                                                }
                                                            } else if (strB.equals("center")) {
                                                                f8 = f4 + (f7 / 2.0f);
                                                                i7 = 1;
                                                            } else {
                                                                f8 = f4;
                                                                i7 = 0;
                                                            }
                                                        } else {
                                                            f8 = f4;
                                                            i7 = 0;
                                                        }
                                                        float f14 = 1.0f / i10;
                                                        String strA10 = kj50.a(xmlPullParserNewPullParser, "writingMode");
                                                        if (strA10 != null) {
                                                            String strB2 = gz50.b(strA10);
                                                            int iHashCode2 = strB2.hashCode();
                                                            if (iHashCode2 != 3694) {
                                                                if (iHashCode2 != 3553396) {
                                                                    if (iHashCode2 == 3553576 && strB2.equals("tbrl")) {
                                                                        i8 = 1;
                                                                    }
                                                                } else if (strB2.equals("tblr")) {
                                                                    i8 = 2;
                                                                }
                                                                i8 = Integer.MIN_VALUE;
                                                            } else if (strB2.equals("tb")) {
                                                                i8 = 2;
                                                            } else {
                                                                i8 = Integer.MIN_VALUE;
                                                            }
                                                        } else {
                                                            i8 = Integer.MIN_VALUE;
                                                        }
                                                        fy30Var = new fy30(strA6, f5, f8, 0, i7, f6, f7, 1, f14, i8);
                                                        if (fy30Var != 0) {
                                                            map = map3;
                                                            map.put(fy30Var.a, fy30Var);
                                                        } else {
                                                            map = map3;
                                                        }
                                                    }
                                                    fy30Var = r19;
                                                    if (fy30Var != 0) {
                                                        map = map3;
                                                        map.put(fy30Var.a, fy30Var);
                                                    } else {
                                                        map = map3;
                                                    }
                                                } else if (kj50.e(xmlPullParserNewPullParser, str10)) {
                                                    do {
                                                        xmlPullParserNewPullParser.next();
                                                        if (kj50.e(xmlPullParserNewPullParser, str9) && (strA4 = kj50.a(xmlPullParserNewPullParser, "id")) != null) {
                                                            map7.put(strA4, xmlPullParserNewPullParser.nextText());
                                                        }
                                                    } while (!kj50.c(xmlPullParserNewPullParser, str10));
                                                }
                                                str6 = str11;
                                                if (kj50.c(xmlPullParserNewPullParser, str6)) {
                                                    dyuVar2 = dyuVar3;
                                                    arrayDeque = arrayDeque;
                                                } else {
                                                    str11 = str6;
                                                    map3 = map;
                                                    dyuVar5 = dyuVar3;
                                                    str12 = str12;
                                                    str9 = str4;
                                                    str10 = str5;
                                                    map7 = map4;
                                                    i11 = 0;
                                                }
                                            }
                                            str4 = str9;
                                            str5 = str10;
                                            map4 = map7;
                                            map = map3;
                                            str6 = str11;
                                            if (kj50.c(xmlPullParserNewPullParser, str6)) {
                                                dyuVar2 = dyuVar3;
                                                arrayDeque = arrayDeque;
                                            } else {
                                                str11 = str6;
                                                map3 = map;
                                                dyuVar5 = dyuVar3;
                                                str12 = str12;
                                                str9 = str4;
                                                str10 = str5;
                                                map7 = map4;
                                                i11 = 0;
                                            }
                                        }
                                    } else {
                                        map4 = map7;
                                        String str14 = "\\s+";
                                        dyu dyuVar7 = dyuVar5;
                                        map = map3;
                                        try {
                                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                            gy30 gy30VarE2 = e(xmlPullParserNewPullParser, r19);
                                            String str15 = str;
                                            int i25 = 0;
                                            long jB = -9223372036854775807L;
                                            long jB2 = -9223372036854775807L;
                                            long jB3 = -9223372036854775807L;
                                            String[] strArr = null;
                                            String strSubstring = null;
                                            while (i25 < attributeCount) {
                                                String attributeName = xmlPullParserNewPullParser.getAttributeName(i25);
                                                String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i25);
                                                switch (attributeName.hashCode()) {
                                                    case -934795532:
                                                        dyuVar2 = dyuVar7;
                                                        if (attributeName.equals("region") && map.containsKey(attributeValue6)) {
                                                            str15 = attributeValue6;
                                                        }
                                                        try {
                                                            i25++;
                                                            dyuVar7 = dyuVar2;
                                                        } catch (zzajc e3) {
                                                            e = e3;
                                                            arrayDeque = arrayDeque;
                                                            uwm.U("TtmlParser", "Suppressing parser error", e);
                                                            dyuVar5 = dyuVar2;
                                                            map2 = map4;
                                                            i9 = 1;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            map7 = map2;
                                                            map6 = map;
                                                            str7 = str;
                                                            dyuVar4 = dyuVar4;
                                                            str8 = str2;
                                                            obj = null;
                                                            r16 = r16;
                                                        }
                                                        break;
                                                    case 99841:
                                                        dyuVar2 = dyuVar7;
                                                        if (attributeName.equals("dur")) {
                                                            jB3 = b(attributeValue6, dyuVar2);
                                                        }
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                    case 100571:
                                                        dyuVar2 = dyuVar7;
                                                        if (attributeName.equals("end")) {
                                                            jB = b(attributeValue6, dyuVar2);
                                                        }
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                    case 93616297:
                                                        if (attributeName.equals("begin")) {
                                                            dyuVar2 = dyuVar7;
                                                            jB2 = b(attributeValue6, dyuVar2);
                                                        } else {
                                                            dyuVar2 = dyuVar7;
                                                        }
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                    case 109780401:
                                                        if (attributeName.equals("style")) {
                                                            try {
                                                                String strTrim2 = attributeValue6.trim();
                                                                if (strTrim2.isEmpty()) {
                                                                    strArrSplit = new String[0];
                                                                    str3 = str14;
                                                                } else {
                                                                    int i26 = vi50.a;
                                                                    str3 = str14;
                                                                    strArrSplit = strTrim2.split(str3, -1);
                                                                }
                                                                if (strArrSplit.length > 0) {
                                                                    strArr = strArrSplit;
                                                                }
                                                                str14 = str3;
                                                            } catch (zzajc e4) {
                                                                e = e4;
                                                                dyuVar2 = dyuVar7;
                                                                arrayDeque = arrayDeque;
                                                                uwm.U("TtmlParser", "Suppressing parser error", e);
                                                                dyuVar5 = dyuVar2;
                                                                map2 = map4;
                                                                i9 = 1;
                                                                xmlPullParserNewPullParser.next();
                                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                                map7 = map2;
                                                                map6 = map;
                                                                str7 = str;
                                                                dyuVar4 = dyuVar4;
                                                                str8 = str2;
                                                                obj = null;
                                                                r16 = r16;
                                                            }
                                                        }
                                                        dyuVar2 = dyuVar7;
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                    case 1292595405:
                                                        if (attributeName.equals("backgroundImage")) {
                                                            try {
                                                                if (attributeValue6.startsWith("#")) {
                                                                    strSubstring = attributeValue6.substring(1);
                                                                }
                                                            } catch (zzajc e5) {
                                                                e = e5;
                                                                dyuVar2 = dyuVar7;
                                                                arrayDeque = arrayDeque;
                                                                uwm.U("TtmlParser", "Suppressing parser error", e);
                                                                dyuVar5 = dyuVar2;
                                                                map2 = map4;
                                                                i9 = 1;
                                                                xmlPullParserNewPullParser.next();
                                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                                map7 = map2;
                                                                map6 = map;
                                                                str7 = str;
                                                                dyuVar4 = dyuVar4;
                                                                str8 = str2;
                                                                obj = null;
                                                                r16 = r16;
                                                            }
                                                        }
                                                        dyuVar2 = dyuVar7;
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                    default:
                                                        dyuVar2 = dyuVar7;
                                                        i25++;
                                                        dyuVar7 = dyuVar2;
                                                        break;
                                                }
                                            }
                                            dyuVar2 = dyuVar7;
                                            if (dy30Var3 != null) {
                                                dy30Var = dy30Var3;
                                                long j4 = dy30Var.d;
                                                if (j4 == -9223372036854775807L) {
                                                    dy30Var2 = dy30Var;
                                                } else {
                                                    jB2 = jB2 != -9223372036854775807L ? jB2 + j4 : -9223372036854775807L;
                                                    if (jB != -9223372036854775807L) {
                                                        jB += j4;
                                                        dy30Var2 = dy30Var;
                                                    } else {
                                                        dy30Var2 = dy30Var;
                                                        jB = -9223372036854775807L;
                                                    }
                                                }
                                            } else {
                                                dy30Var = dy30Var3;
                                                dy30Var2 = null;
                                            }
                                            if (jB == -9223372036854775807L) {
                                                if (jB3 != -9223372036854775807L) {
                                                    j3 = jB2 + jB3;
                                                } else {
                                                    if (dy30Var2 != null) {
                                                        j3 = dy30Var2.e;
                                                        if (j3 != -9223372036854775807L) {
                                                        }
                                                    }
                                                    j2 = -9223372036854775807L;
                                                }
                                                j2 = j3;
                                            } else {
                                                j2 = jB;
                                            }
                                            dy30 dy30VarB = dy30.b(xmlPullParserNewPullParser.getName(), jB2, j2, gy30VarE2, strArr, str15, strSubstring, dy30Var2);
                                            arrayDeque = arrayDeque;
                                            try {
                                                arrayDeque.push(dy30VarB);
                                                if (dy30Var != null) {
                                                    ArrayList arrayList = dy30Var.m;
                                                    if (arrayList == null) {
                                                        arrayList = new ArrayList();
                                                        dy30Var.m = arrayList;
                                                    }
                                                    arrayList.add(dy30VarB);
                                                }
                                            } catch (zzajc e6) {
                                                e = e6;
                                                uwm.U("TtmlParser", "Suppressing parser error", e);
                                                dyuVar5 = dyuVar2;
                                                map2 = map4;
                                                i9 = 1;
                                            }
                                        } catch (zzajc e7) {
                                            e = e7;
                                        }
                                    }
                                    r16 = r16;
                                    dyuVar5 = dyuVar2;
                                    f2wVar2 = f2wVar2;
                                    i9 = i12;
                                    map2 = map4;
                                } else {
                                    uwm.S("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                                    map2 = map7;
                                    arrayDeque = arrayDeque;
                                    map = map3;
                                }
                                i9 = 1;
                            } else {
                                str2 = str8;
                                map = map6;
                                HashMap map8 = map7;
                                dyuVar4 = dyuVar4;
                                f2wVar = f2wVar2;
                                i4 = i9;
                                if (eventType != 4) {
                                    if (eventType == 3) {
                                        if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                            dy30 dy30Var4 = (dy30) arrayDeque.peek();
                                            if (dy30Var4 == null) {
                                                throw null;
                                            }
                                            map2 = map8;
                                            f2wVar2 = new f2w(dy30Var4, map5, map, map2);
                                        } else {
                                            map2 = map8;
                                            f2wVar2 = f2wVar;
                                        }
                                        arrayDeque.pop();
                                    }
                                    i9 = i4;
                                } else {
                                    if (dy30Var3 == null) {
                                        throw null;
                                    }
                                    dy30 dy30VarC = dy30.c(xmlPullParserNewPullParser.getText());
                                    ArrayList arrayList2 = dy30Var3.m;
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        dy30Var3.m = arrayList2;
                                    }
                                    arrayList2.add(dy30VarC);
                                }
                                map2 = map8;
                                f2wVar2 = f2wVar;
                                i9 = i4;
                            }
                        } else {
                            str = str7;
                            str2 = str8;
                            map = map6;
                            map2 = map7;
                            dyuVar4 = dyuVar4;
                            f2wVar = f2wVar2;
                            i4 = i9;
                            if (eventType == 2) {
                                i9 = i4 + 1;
                            } else {
                                if (eventType == 3) {
                                    i9 = i4 - 1;
                                }
                                f2wVar2 = f2wVar;
                                i9 = i4;
                            }
                            f2wVar2 = f2wVar;
                        }
                        xmlPullParserNewPullParser.next();
                        eventType = xmlPullParserNewPullParser.getEventType();
                        map7 = map2;
                        map6 = map;
                        str7 = str;
                        dyuVar4 = dyuVar4;
                        str8 = str2;
                        obj = null;
                        r16 = r16;
                    }
                    f2w f2wVar3 = f2wVar2;
                    if (f2wVar3 != null) {
                        return f2wVar3;
                    }
                    throw null;
                } catch (XmlPullParserException e8) {
                    e = e8;
                    r18 = 0;
                }
            } catch (IOException e9) {
                i1f.n("Unexpected error when reading input.", e9);
                return null;
            }
        } catch (XmlPullParserException e10) {
            e = e10;
            r18 = 0;
        }
    }

    @Override // defpackage.kx30
    public final void g(int i2, int i3, v42 v42Var, byte[] bArr) {
        c8j.s0(a(bArr, i2, i3), v42Var);
    }
}
