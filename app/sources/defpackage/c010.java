package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c010 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final f010 f;
    public final String[] g;
    public final String h;
    public final String i;
    public final c010 j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public c010(String str, String str2, long j, long j2, f010 f010Var, String[] strArr, String str3, String str4, c010 c010Var) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = f010Var;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.h = str3;
        this.j = c010Var;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static c010 a(String str) {
        return new c010(null, str.replaceAll(ServerSentEventKt.END_OF_LINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", ServerSentEventKt.SPACE).replaceAll("[ \t\\x0B\f\r]+", ServerSentEventKt.SPACE), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            wz6 wz6Var = new wz6();
            wz6Var.a = new SpannableStringBuilder();
            wz6Var.b = null;
            treeMap.put(str, wz6Var);
        }
        CharSequence charSequence = ((wz6) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c010 b(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (c010) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z) {
        String str = this.a;
        boolean zEquals = "p".equals(str);
        boolean zEquals2 = "div".equals(str);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            ((c010) this.m.get(i)).d(treeSet, z || zEquals);
        }
    }

    public final boolean f(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == -9223372036854775807L && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (f(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < c(); i++) {
            b(i).g(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x020a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0218  */
    /* JADX WARN: Code duplicated, block: B:148:0x021b  */
    /* JADX WARN: Code duplicated, block: B:150:0x021e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0224  */
    /* JADX WARN: Code duplicated, block: B:153:0x0237  */
    /* JADX WARN: Code duplicated, block: B:165:0x0269  */
    /* JADX WARN: Code duplicated, block: B:168:0x0281  */
    /* JADX WARN: Code duplicated, block: B:169:0x0290  */
    /* JADX WARN: Code duplicated, block: B:172:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:177:0x02be  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:193:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00be  */
    public final void h(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        Iterator it;
        int i;
        c010 c010Var;
        int i2;
        f010 f010VarJ;
        int i3;
        float f;
        float f2;
        float f3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i4;
        RelativeSizeSpan relativeSizeSpan;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Map map3 = map;
        if (f(j)) {
            String str2 = this.h;
            String str3 = "".equals(str2) ? str : str2;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    wz6 wz6Var = (wz6) treeMap.get(str4);
                    wz6Var.getClass();
                    e010 e010Var = (e010) map2.get(str3);
                    e010Var.getClass();
                    int i10 = e010Var.j;
                    f010 f010VarJ2 = tsi.J(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) wz6Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        wz6Var.a = spannableStringBuilder;
                        wz6Var.b = null;
                    }
                    if (f010VarJ2 != null) {
                        int i11 = f010VarJ2.h;
                        int i12 = 1;
                        if (((i11 == -1 && f010VarJ2.i == -1) ? -1 : (i11 == 1 ? (char) 1 : (char) 0) | (f010VarJ2.i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i13 = f010VarJ2.h;
                            if (i13 != -1) {
                                if (i13 == i12) {
                                    i7 = i12;
                                } else {
                                    i7 = 0;
                                }
                                if (f010VarJ2.i == i12) {
                                    i8 = 2;
                                } else {
                                    i8 = 0;
                                }
                                i9 = i7 | i8;
                            } else if (f010VarJ2.i == -1) {
                                i9 = -1;
                                i12 = 1;
                            } else {
                                i12 = 1;
                                if (i13 == i12) {
                                    i7 = i12;
                                } else {
                                    i7 = 0;
                                }
                                if (f010VarJ2.i == i12) {
                                    i8 = 2;
                                } else {
                                    i8 = 0;
                                }
                                i9 = i7 | i8;
                            }
                            StyleSpan styleSpan = new StyleSpan(i9);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (f010VarJ2.f == i12) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i);
                        }
                        if (f010VarJ2.g == i12) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i);
                        }
                        if (f010VarJ2.c) {
                            if (!f010VarJ2.c) {
                                k530.f("Font color has not been defined.");
                                return;
                            }
                            iaj.P(spannableStringBuilder, new ForegroundColorSpan(f010VarJ2.b), iIntValue, iIntValue2);
                        }
                        if (f010VarJ2.e) {
                            if (!f010VarJ2.e) {
                                k530.f("Background color has not been defined.");
                                return;
                            }
                            iaj.P(spannableStringBuilder, new BackgroundColorSpan(f010VarJ2.d), iIntValue, iIntValue2);
                        }
                        if (f010VarJ2.a != null) {
                            iaj.P(spannableStringBuilder, new TypefaceSpan(f010VarJ2.a), iIntValue, iIntValue2);
                        }
                        dky dkyVar = f010VarJ2.r;
                        if (dkyVar != null) {
                            int i14 = dkyVar.a;
                            if (i14 == -1) {
                                i14 = (i10 == 2 || i10 == 1) ? 3 : 1;
                                i6 = 1;
                            } else {
                                i6 = dkyVar.b;
                            }
                            int i15 = dkyVar.c;
                            if (i15 == -2) {
                                i15 = 1;
                            }
                            iaj.P(spannableStringBuilder, new eky(i14, i6, i15), iIntValue, iIntValue2);
                        }
                        int i16 = f010VarJ2.m;
                        if (i16 == 2) {
                            c010 c010Var2 = this.j;
                            while (true) {
                                if (c010Var2 == null) {
                                    c010Var2 = null;
                                    break;
                                }
                                f010 f010VarJ3 = tsi.J(c010Var2.f, c010Var2.g, map3);
                                if (f010VarJ3 != null && f010VarJ3.m == 1) {
                                    break;
                                } else {
                                    c010Var2 = c010Var2.j;
                                }
                            }
                            if (c010Var2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(c010Var2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        c010Var = null;
                                        break;
                                    }
                                    c010 c010Var3 = (c010) arrayDeque.pop();
                                    f010 f010VarJ4 = tsi.J(c010Var3.f, c010Var3.g, map3);
                                    if (f010VarJ4 != null && f010VarJ4.m == 3) {
                                        c010Var = c010Var3;
                                        break;
                                    }
                                    for (int iC = c010Var3.c() - 1; iC >= 0; iC--) {
                                        arrayDeque.push(c010Var3.b(iC));
                                    }
                                }
                                if (c010Var != null) {
                                    if (c010Var.c() == 1) {
                                        i2 = 0;
                                        if (c010Var.b(0).b != null) {
                                            String str5 = c010Var.b(0).b;
                                            String str6 = va20.a;
                                            f010 f010VarJ5 = tsi.J(c010Var.f, c010Var.g, map3);
                                            int i17 = f010VarJ5 != null ? f010VarJ5.n : -1;
                                            if (i17 == -1 && (f010VarJ = tsi.J(c010Var2.f, c010Var2.g, map3)) != null) {
                                                i17 = f010VarJ.n;
                                            }
                                            spannableStringBuilder.setSpan(new odu(str5, i17), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    sm30.y("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (f010VarJ2.q == 1) {
                                iaj.P(spannableStringBuilder, new w0g(), iIntValue, iIntValue2);
                            }
                            i3 = f010VarJ2.j;
                            f = 100.0f;
                            if (i3 != 1) {
                                it = it2;
                                f2 = 100.0f;
                                iaj.P(spannableStringBuilder, new AbsoluteSizeSpan((int) f010VarJ2.k, true), iIntValue, iIntValue2);
                            } else if (i3 != 2) {
                                it = it2;
                                f2 = 100.0f;
                                iaj.P(spannableStringBuilder, new RelativeSizeSpan(f010VarJ2.k), iIntValue, iIntValue2);
                            } else if (i3 != 3) {
                                it = it2;
                                f2 = 100.0f;
                            } else {
                                float f4 = f010VarJ2.k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i18 = i2;
                                sizeChange = f4;
                                i4 = i18;
                                while (i4 < length) {
                                    float f5 = f;
                                    relativeSizeSpan = relativeSizeSpanArr[i4];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i5 = i4;
                                    } else {
                                        i5 = i4;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i4 = i5 + 1;
                                    f = f5;
                                    it2 = it3;
                                }
                                it = it2;
                                f2 = f;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.a)) {
                                f3 = f010VarJ2.s;
                                if (f3 != Float.MAX_VALUE) {
                                    wz6Var.q = (f3 * (-90.0f)) / f2;
                                }
                                alignment = f010VarJ2.o;
                                if (alignment != null) {
                                    wz6Var.c = alignment;
                                }
                                alignment2 = f010VarJ2.p;
                                if (alignment2 != null) {
                                    wz6Var.d = alignment2;
                                }
                            }
                        } else if (i16 == 3 || i16 == 4) {
                            spannableStringBuilder.setSpan(new sv8(), iIntValue, iIntValue2, 33);
                        }
                        i2 = 0;
                        if (f010VarJ2.q == 1) {
                            iaj.P(spannableStringBuilder, new w0g(), iIntValue, iIntValue2);
                        }
                        i3 = f010VarJ2.j;
                        f = 100.0f;
                        if (i3 != 1) {
                            it = it2;
                            f2 = 100.0f;
                            iaj.P(spannableStringBuilder, new AbsoluteSizeSpan((int) f010VarJ2.k, true), iIntValue, iIntValue2);
                        } else if (i3 != 2) {
                            it = it2;
                            f2 = 100.0f;
                            iaj.P(spannableStringBuilder, new RelativeSizeSpan(f010VarJ2.k), iIntValue, iIntValue2);
                        } else if (i3 != 3) {
                            it = it2;
                            f2 = 100.0f;
                        } else {
                            float f6 = f010VarJ2.k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i19 = i2;
                            sizeChange = f6;
                            i4 = i19;
                            while (i4 < length) {
                                float f7 = f;
                                relativeSizeSpan = relativeSizeSpanArr[i4];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i5 = i4;
                                } else {
                                    i5 = i4;
                                }
                                i4 = i5 + 1;
                                f = f7;
                                it2 = it4;
                            }
                            it = it2;
                            f2 = f;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.a)) {
                            f3 = f010VarJ2.s;
                            if (f3 != Float.MAX_VALUE) {
                                wz6Var.q = (f3 * (-90.0f)) / f2;
                            }
                            alignment = f010VarJ2.o;
                            if (alignment != null) {
                                wz6Var.c = alignment;
                            }
                            alignment2 = f010VarJ2.p;
                            if (alignment2 != null) {
                                wz6Var.d = alignment2;
                            }
                        }
                    }
                    it2 = it;
                }
                it = it2;
                it2 = it;
            }
            int i20 = 0;
            while (i20 < c()) {
                b(i20).h(j, map3, map2, str3, treeMap);
                i20++;
                map3 = map;
            }
        }
    }

    public final void i(long j, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.l;
        map2.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = "".equals(str3) ? str : str3;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderE = e(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderE.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((wz6) entry.getValue()).a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i = 0; i < c(); i++) {
                b(i).i(j, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderE2 = e(str4, treeMap);
                int length = spannableStringBuilderE2.length() - 1;
                while (length >= 0 && spannableStringBuilderE2.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && spannableStringBuilderE2.charAt(length) != '\n') {
                    spannableStringBuilderE2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((wz6) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
