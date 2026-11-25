package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.SparseArray;
import android.widget.FrameLayout;
import io.netty.handler.codec.http.HttpHeaders;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q130 extends FrameLayout implements nox {
    public final p74 b;
    public final l030 c;
    public List d;
    public v74 e;
    public float f;
    public float g;

    public q130(Context context) {
        super(context, null);
        this.d = Collections.EMPTY_LIST;
        this.e = v74.g;
        this.f = 0.0533f;
        this.g = 0.08f;
        p74 p74Var = new p74(context, 0);
        this.b = p74Var;
        l030 l030Var = new l030(context, null);
        this.c = l030Var;
        l030Var.setBackgroundColor(0);
        l030Var.getSettings().setAllowContentAccess(false);
        addView(p74Var);
        addView(l030Var);
    }

    @Override // defpackage.nox
    public final void a(List list, v74 v74Var, float f, float f2) {
        this.e = v74Var;
        this.f = f;
        this.g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            yz6 yz6Var = (yz6) list.get(i);
            if (yz6Var.d != null) {
                arrayList.add(yz6Var);
            } else {
                arrayList2.add(yz6Var);
            }
        }
        if (!this.d.isEmpty() || !arrayList2.isEmpty()) {
            this.d = arrayList2;
            c();
        }
        this.b.a(arrayList, v74Var, f, f2);
        invalidate();
    }

    public final String b(int i, float f) {
        float fW = szi.W(i, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom(), f);
        if (fW == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fW / getContext().getResources().getDisplayMetrics().density)};
        String str = va20.a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0236  */
    /* JADX WARN: Code duplicated, block: B:104:0x024b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x0264  */
    /* JADX WARN: Code duplicated, block: B:109:0x0280 A[LOOP:2: B:108:0x027e->B:109:0x0280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a3 A[LOOP:3: B:111:0x029d->B:113:0x02a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:118:0x0304  */
    /* JADX WARN: Code duplicated, block: B:121:0x0314  */
    /* JADX WARN: Code duplicated, block: B:123:0x031a  */
    /* JADX WARN: Code duplicated, block: B:124:0x0332  */
    /* JADX WARN: Code duplicated, block: B:126:0x0338  */
    /* JADX WARN: Code duplicated, block: B:127:0x034e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0354  */
    /* JADX WARN: Code duplicated, block: B:130:0x0357  */
    /* JADX WARN: Code duplicated, block: B:132:0x035b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0364  */
    /* JADX WARN: Code duplicated, block: B:135:0x036a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0384  */
    /* JADX WARN: Code duplicated, block: B:139:0x0388  */
    /* JADX WARN: Code duplicated, block: B:140:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:152:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x03db  */
    /* JADX WARN: Code duplicated, block: B:156:0x03df  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:160:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:162:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:164:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:168:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:169:0x0402  */
    /* JADX WARN: Code duplicated, block: B:170:0x0406  */
    /* JADX WARN: Code duplicated, block: B:172:0x040a  */
    /* JADX WARN: Code duplicated, block: B:173:0x040e  */
    /* JADX WARN: Code duplicated, block: B:175:0x0412  */
    /* JADX WARN: Code duplicated, block: B:177:0x0423  */
    /* JADX WARN: Code duplicated, block: B:180:0x0427  */
    /* JADX WARN: Code duplicated, block: B:181:0x042d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0435  */
    /* JADX WARN: Code duplicated, block: B:185:0x0438 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:186:0x043a  */
    /* JADX WARN: Code duplicated, block: B:188:0x043d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0441  */
    /* JADX WARN: Code duplicated, block: B:190:0x0447  */
    /* JADX WARN: Code duplicated, block: B:191:0x044d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0453  */
    /* JADX WARN: Code duplicated, block: B:195:0x0461  */
    /* JADX WARN: Code duplicated, block: B:196:0x0464  */
    /* JADX WARN: Code duplicated, block: B:199:0x0477  */
    /* JADX WARN: Code duplicated, block: B:211:0x048f  */
    /* JADX WARN: Code duplicated, block: B:241:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:243:0x050a  */
    /* JADX WARN: Code duplicated, block: B:246:0x051f  */
    /* JADX WARN: Code duplicated, block: B:252:0x0550  */
    /* JADX WARN: Code duplicated, block: B:255:0x057c A[LOOP:6: B:253:0x0576->B:255:0x057c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:259:0x0597 A[LOOP:7: B:257:0x0591->B:259:0x0597, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:265:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:267:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:271:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:275:0x0612  */
    /* JADX WARN: Code duplicated, block: B:277:0x0615  */
    /* JADX WARN: Code duplicated, block: B:281:0x061c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0635  */
    /* JADX WARN: Code duplicated, block: B:287:0x0650  */
    /* JADX WARN: Code duplicated, block: B:289:0x065b  */
    /* JADX WARN: Code duplicated, block: B:291:0x065e  */
    /* JADX WARN: Code duplicated, block: B:292:0x0661  */
    /* JADX WARN: Code duplicated, block: B:293:0x0664  */
    /* JADX WARN: Code duplicated, block: B:295:0x0682  */
    /* JADX WARN: Code duplicated, block: B:313:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191  */
    /* JADX WARN: Code duplicated, block: B:62:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01be  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x020b  */
    /* JADX WARN: Instruction removed from duplicated block: B:113:0x02a3, please report this as an issue */
    public final void c() {
        String strConcat;
        String str;
        String str2;
        boolean z;
        float f;
        String str3;
        Layout.Alignment alignment;
        int i;
        Locale locale;
        int i2;
        Object obj;
        String str4;
        int i3;
        String str5;
        String str6;
        Object obj2;
        String str7;
        int i4;
        CharSequence charSequence;
        float f2;
        String str8;
        hqs hqsVar;
        String str9;
        Spanned spanned;
        HashSet hashSet;
        BackgroundColorSpan[] backgroundColorSpanArr;
        int length;
        int i5;
        HashMap map;
        Iterator it;
        float f3;
        SparseArray sparseArray;
        Object[] spans;
        int length2;
        int i6;
        StringBuilder sb;
        int i7;
        int i8;
        unm unmVar;
        Iterator it2;
        Iterator it3;
        Object obj3;
        boolean z2;
        boolean z3;
        int i9;
        eky ekyVar;
        int i10;
        int i11;
        StringBuilder sb2;
        int i12;
        String str10;
        String strB;
        int i13;
        int style;
        String family;
        AbsoluteSizeSpan absoluteSizeSpan;
        float size;
        String str11;
        int spanStart;
        int spanEnd;
        wvw wvwVar;
        wvw wvwVar2;
        String str12;
        float f4;
        String str13;
        Layout.Alignment alignment2;
        int i14;
        int i15;
        String str14;
        String str15;
        String str16;
        boolean z4;
        q130 q130Var = this;
        Locale locale2 = Locale.US;
        StringBuilder sb3 = new StringBuilder();
        String strU = hj30.U(q130Var.e.a);
        int i16 = 0;
        String strB2 = q130Var.b(0, q130Var.f);
        float f5 = 1.2f;
        Float fValueOf = Float.valueOf(1.2f);
        v74 v74Var = q130Var.e;
        int i17 = v74Var.d;
        int i18 = v74Var.e;
        int i19 = 2;
        int i20 = 1;
        if (i17 == 1) {
            Object[] objArr = {hj30.U(i18)};
            String str17 = va20.a;
            strConcat = String.format(locale2, "1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", objArr);
        } else if (i17 == 2) {
            String strU2 = hj30.U(i18);
            String str18 = va20.a;
            strConcat = "0.1em 0.12em 0.15em ".concat(strU2);
        } else if (i17 == 3) {
            String strU3 = hj30.U(i18);
            String str19 = va20.a;
            strConcat = "0.06em 0.08em 0.15em ".concat(strU3);
        } else if (i17 != 4) {
            strConcat = "unset";
        } else {
            String strU4 = hj30.U(i18);
            String str20 = va20.a;
            strConcat = "-0.05em -0.05em 0.15em ".concat(strU4);
        }
        Object[] objArr2 = {strU, strB2, fValueOf, strConcat};
        String str21 = va20.a;
        sb3.append(String.format(locale2, "<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", objArr2));
        HashMap map2 = new HashMap();
        String strU5 = hj30.U(q130Var.e.b);
        String str22 = "background-color:";
        StringBuilder sb4 = new StringBuilder("background-color:");
        sb4.append(strU5);
        String str23 = ";";
        sb4.append(";");
        map2.put(".default_bg,.default_bg *", sb4.toString());
        int i21 = 0;
        while (i21 < q130Var.d.size()) {
            yz6 yz6Var = (yz6) q130Var.d.get(i21);
            float f6 = yz6Var.h;
            int i22 = yz6Var.p;
            float f7 = f6 != -3.4028235E38f ? f6 * 100.0f : 50.0f;
            float f8 = f5;
            int i23 = yz6Var.i;
            int i24 = -100;
            int i25 = i23 != i20 ? i23 != i19 ? i16 : -100 : -50;
            float f9 = yz6Var.e;
            if (f9 != -3.4028235E38f) {
                if (yz6Var.f != i20) {
                    str = String.format(Locale.US, "%.2f%%", Float.valueOf(f9 * 100.0f));
                    int i26 = yz6Var.g;
                    if (i22 == i20) {
                        i24 = -(i26 != i20 ? i26 != 2 ? 0 : -100 : -50);
                    } else {
                        i24 = i26 != i20 ? i26 != 2 ? 0 : -100 : -50;
                    }
                } else {
                    i25 = i25;
                    if (f9 >= 0.0f) {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(f9 * f8));
                        z = false;
                    } else {
                        str2 = String.format(Locale.US, "%.2fem", Float.valueOf(((-f9) - 1.0f) * f8));
                        z = true;
                    }
                    i24 = 0;
                }
                f = yz6Var.j;
                if (f != -3.4028235E38f) {
                    str3 = String.format(locale2, "%.2f%%", Float.valueOf(f * 100.0f));
                } else {
                    str3 = "fit-content";
                }
                String str24 = str3;
                alignment = yz6Var.b;
                if (alignment == null) {
                    locale = locale2;
                    obj = "center";
                    i2 = 2;
                } else {
                    i = p130.a[alignment.ordinal()];
                    locale = locale2;
                    if (i != 1) {
                        i2 = 2;
                        if (i != 2) {
                            obj = "center";
                        } else {
                            obj = "end";
                        }
                    } else {
                        i2 = 2;
                        obj = "start";
                    }
                }
                if (i22 != 1) {
                    str4 = "vertical-rl";
                } else if (i22 != i2) {
                    str4 = "horizontal-tb";
                } else {
                    str4 = "vertical-lr";
                }
                String str25 = str4;
                String strB3 = q130Var.b(yz6Var.n, yz6Var.o);
                if (yz6Var.l) {
                    i3 = yz6Var.m;
                } else {
                    i3 = q130Var.e.c;
                }
                String strU6 = hj30.U(i3);
                if (i22 != 1) {
                    if (z) {
                        str5 = "left";
                    } else {
                        str5 = "right";
                    }
                    str6 = str5;
                    obj2 = "top";
                } else if (i22 != 2) {
                    obj2 = "left";
                    str6 = z ? "bottom" : "top";
                } else {
                    if (z) {
                        str5 = "right";
                    } else {
                        str5 = "left";
                    }
                    str6 = str5;
                    obj2 = "top";
                }
                if (i22 != 2 || i22 == 1) {
                    str7 = "height";
                    i4 = i24;
                    i24 = i25;
                } else {
                    str7 = "width";
                    i4 = i25;
                }
                String str26 = str7;
                charSequence = yz6Var.a;
                f2 = q130Var.getContext().getResources().getDisplayMetrics().density;
                Pattern pattern = xvw.a;
                int i27 = i4;
                int i28 = i21;
                str8 = "";
                hqsVar = hqs.h;
                if (charSequence == null) {
                    str9 = "end";
                    unmVar = new unm("", hqsVar, (byte) 20);
                } else {
                    str9 = "end";
                    if (charSequence instanceof Spanned) {
                        str8 = "";
                        spanned = (Spanned) charSequence;
                        hashSet = new HashSet();
                        backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                        length = backgroundColorSpanArr.length;
                        i5 = 0;
                        while (i5 < length) {
                            hashSet.add(Integer.valueOf(backgroundColorSpanArr[i5].getBackgroundColor()));
                            i5++;
                            backgroundColorSpanArr = backgroundColorSpanArr;
                        }
                        map = new HashMap();
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Integer) it.next()).intValue();
                            String strF = fbu.f(iIntValue, "bg_");
                            Iterator it4 = it;
                            String strK = u.k(".", strF, ",.", strF, " *");
                            String strU7 = hj30.U(iIntValue);
                            String str27 = va20.a;
                            Locale locale3 = Locale.US;
                            map.put(strK, str22 + strU7 + str23);
                            it = it4;
                            f7 = f7;
                        }
                        f3 = f7;
                        sparseArray = new SparseArray();
                        spans = spanned.getSpans(0, spanned.length(), Object.class);
                        i6 = 0;
                        for (length2 = spans.length; i6 < length2; length2 = i9) {
                            String str28 = str23;
                            obj3 = spans[i6];
                            String str29 = str22;
                            z2 = obj3 instanceof StrikethroughSpan;
                            String str30 = null;
                            if (z2) {
                                z3 = z2;
                                strB = "<span style='text-decoration:line-through;'>";
                            } else {
                                z3 = z2;
                                if (obj3 instanceof ForegroundColorSpan) {
                                    String strU8 = hj30.U(((ForegroundColorSpan) obj3).getForegroundColor());
                                    String str31 = va20.a;
                                    Locale locale4 = Locale.US;
                                    strB = d6e.B("<span style='color:", strU8, ";'>");
                                } else {
                                    spans = spans;
                                    if (obj3 instanceof BackgroundColorSpan) {
                                        int backgroundColor = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                        String str32 = va20.a;
                                        Locale locale5 = Locale.US;
                                        i9 = length2;
                                        strB = d6e.h(backgroundColor, "<span class='bg_", "'>");
                                    } else {
                                        i9 = length2;
                                        if (obj3 instanceof w0g) {
                                            strB = "<span style='text-combine-upright:all;'>";
                                        } else if (obj3 instanceof AbsoluteSizeSpan) {
                                            absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                            if (absoluteSizeSpan.getDip()) {
                                                size = absoluteSizeSpan.getSize();
                                            } else {
                                                size = absoluteSizeSpan.getSize() / f2;
                                            }
                                            Object[] objArr3 = {Float.valueOf(size)};
                                            String str33 = va20.a;
                                            strB = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr3);
                                        } else if (obj3 instanceof RelativeSizeSpan) {
                                            Object[] objArr4 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                            String str34 = va20.a;
                                            strB = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr4);
                                        } else if (obj3 instanceof TypefaceSpan) {
                                            family = ((TypefaceSpan) obj3).getFamily();
                                            if (family != null) {
                                                String str35 = va20.a;
                                                Locale locale6 = Locale.US;
                                                strB = d6e.B("<span style='font-family:\"", family, "\";'>");
                                            } else {
                                                strB = null;
                                            }
                                        } else if (obj3 instanceof StyleSpan) {
                                            style = ((StyleSpan) obj3).getStyle();
                                            if (style != 1) {
                                                strB = "<b>";
                                            } else if (style != 2) {
                                                strB = "<i>";
                                            } else if (style != 3) {
                                                strB = null;
                                            } else {
                                                strB = "<b><i>";
                                            }
                                        } else if (obj3 instanceof odu) {
                                            i13 = ((odu) obj3).b;
                                            if (i13 != -1) {
                                                strB = "<ruby style='ruby-position:unset;'>";
                                            } else if (i13 != 1) {
                                                strB = "<ruby style='ruby-position:over;'>";
                                            } else if (i13 != 2) {
                                                strB = null;
                                            } else {
                                                strB = "<ruby style='ruby-position:under;'>";
                                            }
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            strB = "<u>";
                                        } else if (obj3 instanceof eky) {
                                            ekyVar = (eky) obj3;
                                            i10 = ekyVar.a;
                                            i11 = ekyVar.b;
                                            sb2 = new StringBuilder();
                                            if (i11 != 1) {
                                                i12 = 2;
                                                if (i11 == 2) {
                                                    sb2.append("open ");
                                                }
                                            } else {
                                                i12 = 2;
                                                sb2.append("filled ");
                                            }
                                            if (i10 != 0) {
                                                sb2.append("none");
                                            } else if (i10 != 1) {
                                                sb2.append("circle");
                                            } else if (i10 != i12) {
                                                sb2.append("dot");
                                            } else if (i10 != 3) {
                                                sb2.append("unset");
                                            } else {
                                                sb2.append("sesame");
                                            }
                                            String string = sb2.toString();
                                            if (ekyVar.c != 2) {
                                                str10 = "over right";
                                            } else {
                                                str10 = "under left";
                                            }
                                            Object[] objArr5 = {string, str10};
                                            String str36 = va20.a;
                                            strB = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr5);
                                        } else {
                                            strB = null;
                                        }
                                    }
                                }
                                if (z3 && !(obj3 instanceof ForegroundColorSpan) && !(obj3 instanceof BackgroundColorSpan) && !(obj3 instanceof w0g) && !(obj3 instanceof AbsoluteSizeSpan) && !(obj3 instanceof RelativeSizeSpan) && !(obj3 instanceof eky)) {
                                    if (obj3 instanceof TypefaceSpan) {
                                        str11 = ((TypefaceSpan) obj3).getFamily() != null ? "</span>" : null;
                                    } else {
                                        if (obj3 instanceof StyleSpan) {
                                            int style2 = ((StyleSpan) obj3).getStyle();
                                            if (style2 == 1) {
                                                str30 = "</b>";
                                            } else if (style2 == 2) {
                                                str30 = "</i>";
                                            } else if (style2 == 3) {
                                                str30 = "</i></b>";
                                            }
                                        } else if (obj3 instanceof odu) {
                                            str30 = "<rt>" + xvw.a(((odu) obj3).a) + "</rt></ruby>";
                                        } else if (obj3 instanceof UnderlineSpan) {
                                            str30 = "</u>";
                                        }
                                        str11 = str30;
                                    }
                                }
                                spanStart = spanned.getSpanStart(obj3);
                                spanEnd = spanned.getSpanEnd(obj3);
                                if (strB != null) {
                                    str11.getClass();
                                    vvw vvwVar = new vvw(strB, spanStart, spanEnd, str11);
                                    wvwVar = (wvw) sparseArray.get(spanStart);
                                    if (wvwVar == null) {
                                        wvwVar = new wvw();
                                        sparseArray.put(spanStart, wvwVar);
                                    }
                                    wvwVar.a.add(vvwVar);
                                    wvwVar2 = (wvw) sparseArray.get(spanEnd);
                                    if (wvwVar2 == null) {
                                        wvwVar2 = new wvw();
                                        sparseArray.put(spanEnd, wvwVar2);
                                    }
                                    wvwVar2.b.add(vvwVar);
                                }
                                i6++;
                                spans = spans;
                                str23 = str28;
                                str22 = str29;
                            }
                            i9 = length2;
                            str11 = z3 ? "</span>" : "</span>";
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strB != null) {
                                str11.getClass();
                                vvw vvwVar2 = new vvw(strB, spanStart, spanEnd, str11);
                                wvwVar = (wvw) sparseArray.get(spanStart);
                                if (wvwVar == null) {
                                    wvwVar = new wvw();
                                    sparseArray.put(spanStart, wvwVar);
                                }
                                wvwVar.a.add(vvwVar2);
                                wvwVar2 = (wvw) sparseArray.get(spanEnd);
                                if (wvwVar2 == null) {
                                    wvwVar2 = new wvw();
                                    sparseArray.put(spanEnd, wvwVar2);
                                }
                                wvwVar2.b.add(vvwVar2);
                            }
                            i6++;
                            spans = spans;
                            str23 = str28;
                            str22 = str29;
                        }
                        str23 = str23;
                        str22 = str22;
                        sb = new StringBuilder(spanned.length());
                        i7 = 0;
                        i8 = 0;
                        while (i8 < sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i8);
                            sb.append(xvw.a(spanned.subSequence(i7, iKeyAt)));
                            wvw wvwVar3 = (wvw) sparseArray.get(iKeyAt);
                            ArrayList arrayList = wvwVar3.b;
                            ArrayList arrayList2 = wvwVar3.a;
                            SparseArray sparseArray2 = sparseArray;
                            Collections.sort(arrayList, vvw.f);
                            it2 = wvwVar3.b.iterator();
                            while (it2.hasNext()) {
                                sb.append(((vvw) it2.next()).d);
                            }
                            Collections.sort(arrayList2, vvw.e);
                            it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                sb.append(((vvw) it3.next()).c);
                            }
                            i8++;
                            i7 = iKeyAt;
                            sparseArray = sparseArray2;
                        }
                        sb.append(xvw.a(spanned.subSequence(i7, spanned.length())));
                        unmVar = new unm(sb.toString(), map, (byte) 20);
                    } else {
                        unmVar = new unm(xvw.a(charSequence), hqsVar, (byte) 20);
                    }
                    str12 = (String) unmVar.c;
                    for (String str37 : map2.keySet()) {
                        str16 = (String) map2.put(str37, (String) map2.get(str37));
                        if (str16 != null || str16.equals(map2.get(str37))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ln1.F(z4);
                    }
                    Integer numValueOf = Integer.valueOf(i28);
                    Float fValueOf2 = Float.valueOf(f3);
                    Integer numValueOf2 = Integer.valueOf(i27);
                    Integer numValueOf3 = Integer.valueOf(i24);
                    f4 = yz6Var.q;
                    if (f4 != 0.0f) {
                        if (i22 != 2 || i22 == 1) {
                            str15 = "skewY";
                        } else {
                            str15 = "skewX";
                        }
                        Object[] objArr6 = {str15, Float.valueOf(f4)};
                        String str38 = va20.a;
                        str13 = String.format(Locale.US, "%s(%.2fdeg)", objArr6);
                    } else {
                        str13 = str8;
                    }
                    sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf, obj2, fValueOf2, str6, str2, str26, str24, obj, str25, strB3, strU6, numValueOf2, numValueOf3, str13));
                    sb3.append("<span class='default_bg'>");
                    alignment2 = yz6Var.c;
                    if (alignment2 != null) {
                        i15 = p130.a[alignment2.ordinal()];
                        if (i15 != 1) {
                            i14 = 2;
                            if (i15 != 2) {
                                str14 = "center";
                            } else {
                                str14 = str9;
                            }
                        } else {
                            i14 = 2;
                            str14 = "start";
                        }
                        sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                        sb3.append(str12);
                        sb3.append("</span>");
                    } else {
                        i14 = 2;
                        sb3.append(str12);
                    }
                    sb3.append("</span></div>");
                    i21 = i28 + 1;
                    i19 = i14;
                    locale2 = locale;
                    f5 = f8;
                    str23 = str23;
                    str22 = str22;
                    i16 = 0;
                    i20 = 1;
                    q130Var = this;
                }
                f3 = f7;
                str12 = (String) unmVar.c;
                while (r1.hasNext()) {
                    str16 = (String) map2.put(str37, (String) map2.get(str37));
                    if (str16 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    ln1.F(z4);
                }
                Integer numValueOf4 = Integer.valueOf(i28);
                Float fValueOf3 = Float.valueOf(f3);
                Integer numValueOf5 = Integer.valueOf(i27);
                Integer numValueOf6 = Integer.valueOf(i24);
                f4 = yz6Var.q;
                if (f4 != 0.0f) {
                    if (i22 != 2) {
                        str15 = "skewY";
                    } else {
                        str15 = "skewY";
                    }
                    Object[] objArr7 = {str15, Float.valueOf(f4)};
                    String str39 = va20.a;
                    str13 = String.format(Locale.US, "%s(%.2fdeg)", objArr7);
                } else {
                    str13 = str8;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf4, obj2, fValueOf3, str6, str2, str26, str24, obj, str25, strB3, strU6, numValueOf5, numValueOf6, str13));
                sb3.append("<span class='default_bg'>");
                alignment2 = yz6Var.c;
                if (alignment2 != null) {
                    i15 = p130.a[alignment2.ordinal()];
                    if (i15 != 1) {
                        i14 = 2;
                        if (i15 != 2) {
                            str14 = "center";
                        } else {
                            str14 = str9;
                        }
                    } else {
                        i14 = 2;
                        str14 = "start";
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                    sb3.append(str12);
                    sb3.append("</span>");
                } else {
                    i14 = 2;
                    sb3.append(str12);
                }
                sb3.append("</span></div>");
                i21 = i28 + 1;
                i19 = i14;
                locale2 = locale;
                f5 = f8;
                str23 = str23;
                str22 = str22;
                i16 = 0;
                i20 = 1;
                q130Var = this;
            } else {
                str = String.format(Locale.US, "%.2f%%", Float.valueOf((1.0f - q130Var.g) * 100.0f));
            }
            str2 = str;
            z = false;
            f = yz6Var.j;
            if (f != -3.4028235E38f) {
                str3 = String.format(locale2, "%.2f%%", Float.valueOf(f * 100.0f));
            } else {
                str3 = "fit-content";
            }
            String str210 = str3;
            alignment = yz6Var.b;
            if (alignment == null) {
                locale = locale2;
                obj = "center";
                i2 = 2;
            } else {
                i = p130.a[alignment.ordinal()];
                locale = locale2;
                if (i != 1) {
                    i2 = 2;
                    if (i != 2) {
                        obj = "center";
                    } else {
                        obj = "end";
                    }
                } else {
                    i2 = 2;
                    obj = "start";
                }
            }
            if (i22 != 1) {
                str4 = "vertical-rl";
            } else if (i22 != i2) {
                str4 = "horizontal-tb";
            } else {
                str4 = "vertical-lr";
            }
            String str211 = str4;
            String strB4 = q130Var.b(yz6Var.n, yz6Var.o);
            if (yz6Var.l) {
                i3 = yz6Var.m;
            } else {
                i3 = q130Var.e.c;
            }
            String strU9 = hj30.U(i3);
            if (i22 != 1) {
                if (z) {
                    str5 = "left";
                } else {
                    str5 = "right";
                }
                str6 = str5;
                obj2 = "top";
            } else if (i22 != 2) {
                obj2 = "left";
                str6 = z ? "bottom" : "top";
            } else {
                if (z) {
                    str5 = "right";
                } else {
                    str5 = "left";
                }
                str6 = str5;
                obj2 = "top";
            }
            if (i22 != 2) {
                str7 = "height";
                i4 = i24;
                i24 = i25;
            } else {
                str7 = "height";
                i4 = i24;
                i24 = i25;
            }
            String str212 = str7;
            charSequence = yz6Var.a;
            f2 = q130Var.getContext().getResources().getDisplayMetrics().density;
            Pattern pattern2 = xvw.a;
            int i29 = i4;
            int i210 = i21;
            str8 = "";
            hqsVar = hqs.h;
            if (charSequence == null) {
                str9 = "end";
                unmVar = new unm("", hqsVar, (byte) 20);
            } else {
                str9 = "end";
                if (charSequence instanceof Spanned) {
                    unmVar = new unm(xvw.a(charSequence), hqsVar, (byte) 20);
                } else {
                    str8 = "";
                    spanned = (Spanned) charSequence;
                    hashSet = new HashSet();
                    backgroundColorSpanArr = (BackgroundColorSpan[]) spanned.getSpans(0, spanned.length(), BackgroundColorSpan.class);
                    length = backgroundColorSpanArr.length;
                    i5 = 0;
                    while (i5 < length) {
                        hashSet.add(Integer.valueOf(backgroundColorSpanArr[i5].getBackgroundColor()));
                        i5++;
                        backgroundColorSpanArr = backgroundColorSpanArr;
                    }
                    map = new HashMap();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                        int iIntValue2 = ((Integer) it.next()).intValue();
                        String strF2 = fbu.f(iIntValue2, "bg_");
                        Iterator it5 = it;
                        String strK2 = u.k(".", strF2, ",.", strF2, " *");
                        String strU10 = hj30.U(iIntValue2);
                        String str213 = va20.a;
                        Locale locale7 = Locale.US;
                        map.put(strK2, str22 + strU10 + str23);
                        it = it5;
                        f7 = f7;
                    }
                    f3 = f7;
                    sparseArray = new SparseArray();
                    spans = spanned.getSpans(0, spanned.length(), Object.class);
                    i6 = 0;
                    while (i6 < length2) {
                        String str214 = str23;
                        obj3 = spans[i6];
                        String str215 = str22;
                        z2 = obj3 instanceof StrikethroughSpan;
                        String str310 = null;
                        if (z2) {
                            z3 = z2;
                            strB = "<span style='text-decoration:line-through;'>";
                        } else {
                            z3 = z2;
                            if (obj3 instanceof ForegroundColorSpan) {
                                String strU11 = hj30.U(((ForegroundColorSpan) obj3).getForegroundColor());
                                String str311 = va20.a;
                                Locale locale8 = Locale.US;
                                strB = d6e.B("<span style='color:", strU11, ";'>");
                            } else {
                                spans = spans;
                                if (obj3 instanceof BackgroundColorSpan) {
                                    int backgroundColor2 = ((BackgroundColorSpan) obj3).getBackgroundColor();
                                    String str312 = va20.a;
                                    Locale locale9 = Locale.US;
                                    i9 = length2;
                                    strB = d6e.h(backgroundColor2, "<span class='bg_", "'>");
                                } else {
                                    i9 = length2;
                                    if (obj3 instanceof w0g) {
                                        strB = "<span style='text-combine-upright:all;'>";
                                    } else if (obj3 instanceof AbsoluteSizeSpan) {
                                        absoluteSizeSpan = (AbsoluteSizeSpan) obj3;
                                        if (absoluteSizeSpan.getDip()) {
                                            size = absoluteSizeSpan.getSize();
                                        } else {
                                            size = absoluteSizeSpan.getSize() / f2;
                                        }
                                        Object[] objArr8 = {Float.valueOf(size)};
                                        String str313 = va20.a;
                                        strB = String.format(Locale.US, "<span style='font-size:%.2fpx;'>", objArr8);
                                    } else if (obj3 instanceof RelativeSizeSpan) {
                                        Object[] objArr9 = {Float.valueOf(((RelativeSizeSpan) obj3).getSizeChange() * 100.0f)};
                                        String str314 = va20.a;
                                        strB = String.format(Locale.US, "<span style='font-size:%.2f%%;'>", objArr9);
                                    } else if (obj3 instanceof TypefaceSpan) {
                                        family = ((TypefaceSpan) obj3).getFamily();
                                        if (family != null) {
                                            String str315 = va20.a;
                                            Locale locale10 = Locale.US;
                                            strB = d6e.B("<span style='font-family:\"", family, "\";'>");
                                        } else {
                                            strB = null;
                                        }
                                    } else if (obj3 instanceof StyleSpan) {
                                        style = ((StyleSpan) obj3).getStyle();
                                        if (style != 1) {
                                            strB = "<b>";
                                        } else if (style != 2) {
                                            strB = "<i>";
                                        } else if (style != 3) {
                                            strB = null;
                                        } else {
                                            strB = "<b><i>";
                                        }
                                    } else if (obj3 instanceof odu) {
                                        i13 = ((odu) obj3).b;
                                        if (i13 != -1) {
                                            strB = "<ruby style='ruby-position:unset;'>";
                                        } else if (i13 != 1) {
                                            strB = "<ruby style='ruby-position:over;'>";
                                        } else if (i13 != 2) {
                                            strB = null;
                                        } else {
                                            strB = "<ruby style='ruby-position:under;'>";
                                        }
                                    } else if (obj3 instanceof UnderlineSpan) {
                                        strB = "<u>";
                                    } else if (obj3 instanceof eky) {
                                        ekyVar = (eky) obj3;
                                        i10 = ekyVar.a;
                                        i11 = ekyVar.b;
                                        sb2 = new StringBuilder();
                                        if (i11 != 1) {
                                            i12 = 2;
                                            if (i11 == 2) {
                                                sb2.append("open ");
                                            }
                                        } else {
                                            i12 = 2;
                                            sb2.append("filled ");
                                        }
                                        if (i10 != 0) {
                                            sb2.append("none");
                                        } else if (i10 != 1) {
                                            sb2.append("circle");
                                        } else if (i10 != i12) {
                                            sb2.append("dot");
                                        } else if (i10 != 3) {
                                            sb2.append("unset");
                                        } else {
                                            sb2.append("sesame");
                                        }
                                        String string2 = sb2.toString();
                                        if (ekyVar.c != 2) {
                                            str10 = "over right";
                                        } else {
                                            str10 = "under left";
                                        }
                                        Object[] objArr10 = {string2, str10};
                                        String str316 = va20.a;
                                        strB = String.format(Locale.US, "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", objArr10);
                                    } else {
                                        strB = null;
                                    }
                                }
                            }
                            if (z3) {
                            }
                            spanStart = spanned.getSpanStart(obj3);
                            spanEnd = spanned.getSpanEnd(obj3);
                            if (strB != null) {
                                str11.getClass();
                                vvw vvwVar3 = new vvw(strB, spanStart, spanEnd, str11);
                                wvwVar = (wvw) sparseArray.get(spanStart);
                                if (wvwVar == null) {
                                    wvwVar = new wvw();
                                    sparseArray.put(spanStart, wvwVar);
                                }
                                wvwVar.a.add(vvwVar3);
                                wvwVar2 = (wvw) sparseArray.get(spanEnd);
                                if (wvwVar2 == null) {
                                    wvwVar2 = new wvw();
                                    sparseArray.put(spanEnd, wvwVar2);
                                }
                                wvwVar2.b.add(vvwVar3);
                            }
                            i6++;
                            spans = spans;
                            str23 = str214;
                            str22 = str215;
                        }
                        i9 = length2;
                        if (z3) {
                        }
                        spanStart = spanned.getSpanStart(obj3);
                        spanEnd = spanned.getSpanEnd(obj3);
                        if (strB != null) {
                            str11.getClass();
                            vvw vvwVar4 = new vvw(strB, spanStart, spanEnd, str11);
                            wvwVar = (wvw) sparseArray.get(spanStart);
                            if (wvwVar == null) {
                                wvwVar = new wvw();
                                sparseArray.put(spanStart, wvwVar);
                            }
                            wvwVar.a.add(vvwVar4);
                            wvwVar2 = (wvw) sparseArray.get(spanEnd);
                            if (wvwVar2 == null) {
                                wvwVar2 = new wvw();
                                sparseArray.put(spanEnd, wvwVar2);
                            }
                            wvwVar2.b.add(vvwVar4);
                        }
                        i6++;
                        spans = spans;
                        str23 = str214;
                        str22 = str215;
                    }
                    str23 = str23;
                    str22 = str22;
                    sb = new StringBuilder(spanned.length());
                    i7 = 0;
                    i8 = 0;
                    while (i8 < sparseArray.size()) {
                        int iKeyAt2 = sparseArray.keyAt(i8);
                        sb.append(xvw.a(spanned.subSequence(i7, iKeyAt2)));
                        wvw wvwVar4 = (wvw) sparseArray.get(iKeyAt2);
                        ArrayList arrayList3 = wvwVar4.b;
                        ArrayList arrayList4 = wvwVar4.a;
                        SparseArray sparseArray3 = sparseArray;
                        Collections.sort(arrayList3, vvw.f);
                        it2 = wvwVar4.b.iterator();
                        while (it2.hasNext()) {
                            sb.append(((vvw) it2.next()).d);
                        }
                        Collections.sort(arrayList4, vvw.e);
                        it3 = arrayList4.iterator();
                        while (it3.hasNext()) {
                            sb.append(((vvw) it3.next()).c);
                        }
                        i8++;
                        i7 = iKeyAt2;
                        sparseArray = sparseArray3;
                    }
                    sb.append(xvw.a(spanned.subSequence(i7, spanned.length())));
                    unmVar = new unm(sb.toString(), map, (byte) 20);
                }
                str12 = (String) unmVar.c;
                while (r1.hasNext()) {
                    str16 = (String) map2.put(str37, (String) map2.get(str37));
                    if (str16 != null) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    ln1.F(z4);
                }
                Integer numValueOf7 = Integer.valueOf(i210);
                Float fValueOf4 = Float.valueOf(f3);
                Integer numValueOf8 = Integer.valueOf(i29);
                Integer numValueOf9 = Integer.valueOf(i24);
                f4 = yz6Var.q;
                if (f4 != 0.0f) {
                    if (i22 != 2) {
                        str15 = "skewY";
                    } else {
                        str15 = "skewY";
                    }
                    Object[] objArr11 = {str15, Float.valueOf(f4)};
                    String str317 = va20.a;
                    str13 = String.format(Locale.US, "%s(%.2fdeg)", objArr11);
                } else {
                    str13 = str8;
                }
                sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf7, obj2, fValueOf4, str6, str2, str212, str210, obj, str211, strB4, strU9, numValueOf8, numValueOf9, str13));
                sb3.append("<span class='default_bg'>");
                alignment2 = yz6Var.c;
                if (alignment2 != null) {
                    i15 = p130.a[alignment2.ordinal()];
                    if (i15 != 1) {
                        i14 = 2;
                        if (i15 != 2) {
                            str14 = "center";
                        } else {
                            str14 = str9;
                        }
                    } else {
                        i14 = 2;
                        str14 = "start";
                    }
                    sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                    sb3.append(str12);
                    sb3.append("</span>");
                } else {
                    i14 = 2;
                    sb3.append(str12);
                }
                sb3.append("</span></div>");
                i21 = i210 + 1;
                i19 = i14;
                locale2 = locale;
                f5 = f8;
                str23 = str23;
                str22 = str22;
                i16 = 0;
                i20 = 1;
                q130Var = this;
            }
            f3 = f7;
            str12 = (String) unmVar.c;
            while (r1.hasNext()) {
                str16 = (String) map2.put(str37, (String) map2.get(str37));
                if (str16 != null) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                ln1.F(z4);
            }
            Integer numValueOf10 = Integer.valueOf(i210);
            Float fValueOf5 = Float.valueOf(f3);
            Integer numValueOf11 = Integer.valueOf(i29);
            Integer numValueOf12 = Integer.valueOf(i24);
            f4 = yz6Var.q;
            if (f4 != 0.0f) {
                if (i22 != 2) {
                    str15 = "skewY";
                } else {
                    str15 = "skewY";
                }
                Object[] objArr12 = {str15, Float.valueOf(f4)};
                String str318 = va20.a;
                str13 = String.format(Locale.US, "%s(%.2fdeg)", objArr12);
            } else {
                str13 = str8;
            }
            sb3.append(String.format(Locale.US, "<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", numValueOf10, obj2, fValueOf5, str6, str2, str212, str210, obj, str211, strB4, strU9, numValueOf11, numValueOf12, str13));
            sb3.append("<span class='default_bg'>");
            alignment2 = yz6Var.c;
            if (alignment2 != null) {
                i15 = p130.a[alignment2.ordinal()];
                if (i15 != 1) {
                    i14 = 2;
                    if (i15 != 2) {
                        str14 = "center";
                    } else {
                        str14 = str9;
                    }
                } else {
                    i14 = 2;
                    str14 = "start";
                }
                sb3.append("<span style='display:inline-block; text-align:" + str14 + ";'>");
                sb3.append(str12);
                sb3.append("</span>");
            } else {
                i14 = 2;
                sb3.append(str12);
            }
            sb3.append("</span></div>");
            i21 = i210 + 1;
            i19 = i14;
            locale2 = locale;
            f5 = f8;
            str23 = str23;
            str22 = str22;
            i16 = 0;
            i20 = 1;
            q130Var = this;
        }
        sb3.append("</div></body></html>");
        StringBuilder sb5 = new StringBuilder();
        sb5.append("<html><head><style>");
        for (String str40 : map2.keySet()) {
            sb5.append(str40);
            sb5.append("{");
            sb5.append((String) map2.get(str40));
            sb5.append("}");
        }
        sb5.append("</style></head>");
        sb3.insert(0, (CharSequence) sb5);
        this.c.loadData(Base64.encodeToString(sb3.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", HttpHeaders.Values.BASE64);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.d.isEmpty()) {
            return;
        }
        c();
    }
}
