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
/* JADX INFO: loaded from: classes5.dex */
public final class dy30 {
    public final String a;
    public final String b;
    public final boolean c;
    public final long d;
    public final long e;
    public final gy30 f;
    public final String[] g;
    public final String h;
    public final String i;
    public final dy30 j;
    public final HashMap k;
    public final HashMap l;
    public ArrayList m;

    public dy30(String str, String str2, long j, long j2, gy30 gy30Var, String[] strArr, String str3, String str4, dy30 dy30Var) {
        this.a = str;
        this.b = str2;
        this.i = str4;
        this.f = gy30Var;
        this.g = strArr;
        this.c = str2 != null;
        this.d = j;
        this.e = j2;
        str3.getClass();
        this.h = str3;
        this.j = dy30Var;
        this.k = new HashMap();
        this.l = new HashMap();
    }

    public static dy30 b(String str, long j, long j2, gy30 gy30Var, String[] strArr, String str2, String str3, dy30 dy30Var) {
        return new dy30(str, null, j, j2, gy30Var, strArr, str2, str3, dy30Var);
    }

    public static dy30 c(String str) {
        return new dy30(null, str.replaceAll(ServerSentEventKt.END_OF_LINE, "\n").replaceAll(" *\n *", "\n").replaceAll("\n", ServerSentEventKt.SPACE).replaceAll("[ \t\\x0B\f\r]+", ServerSentEventKt.SPACE), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    public static SpannableStringBuilder f(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            vw40 vw40Var = new vw40();
            vw40Var.a = new SpannableStringBuilder();
            treeMap.put(str, vw40Var);
        }
        CharSequence charSequence = ((vw40) treeMap.get(str)).a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final int a() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final dy30 d(int i) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (dy30) arrayList.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final boolean e(long j) {
        long j2 = this.d;
        long j3 = this.e;
        if (j2 == -9223372036854775807L) {
            if (j3 == -9223372036854775807L) {
                return true;
            }
            j2 = -9223372036854775807L;
        }
        if (j2 <= j && j3 == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= j3) {
            return j2 <= j && j < j3;
        }
        return true;
    }

    public final void g(TreeSet treeSet, boolean z) {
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
        if (this.m != null) {
            for (int i = 0; i < this.m.size(); i++) {
                dy30 dy30Var = (dy30) this.m.get(i);
                boolean z2 = true;
                if (!z && !zEquals) {
                    z2 = false;
                }
                dy30Var.g(treeSet, z2);
            }
        }
    }

    public final void h(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.h;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (e(j) && "div".equals(this.a) && (str2 = this.i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i = 0; i < a(); i++) {
            d(i).h(j, str, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x020c  */
    /* JADX WARN: Code duplicated, block: B:143:0x021a  */
    /* JADX WARN: Code duplicated, block: B:145:0x021d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0220  */
    /* JADX WARN: Code duplicated, block: B:148:0x0226  */
    /* JADX WARN: Code duplicated, block: B:150:0x0239  */
    /* JADX WARN: Code duplicated, block: B:162:0x026b  */
    /* JADX WARN: Code duplicated, block: B:165:0x0283  */
    /* JADX WARN: Code duplicated, block: B:166:0x0292  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:174:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:177:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    public final void i(long j, Map map, HashMap map2, String str, TreeMap treeMap) {
        int i;
        dy30 dy30Var;
        int i2;
        int i3;
        int i4;
        gy30 gy30VarV;
        int i5;
        float f;
        Iterator it;
        float f2;
        float f3;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        RelativeSizeSpan[] relativeSizeSpanArr;
        int length;
        float sizeChange;
        int i6;
        RelativeSizeSpan relativeSizeSpan;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        Map map3 = map;
        if (e(j)) {
            String str2 = this.h;
            String str3 = !"".equals(str2) ? str2 : str;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap map4 = this.k;
                int iIntValue = map4.containsKey(str4) ? ((Integer) map4.get(str4)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    vw40 vw40Var = (vw40) treeMap.get(str4);
                    vw40Var.getClass();
                    fy30 fy30Var = (fy30) map2.get(str3);
                    fy30Var.getClass();
                    int i12 = fy30Var.j;
                    gy30 gy30VarV2 = e9j.V(this.f, this.g, map3);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) vw40Var.a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        vw40Var.a = spannableStringBuilder;
                    }
                    if (gy30VarV2 != null) {
                        int i13 = gy30VarV2.h;
                        int i14 = -1;
                        int i15 = 1;
                        if (((i13 == -1 && gy30VarV2.i == -1) ? -1 : (i13 == 1 ? (char) 1 : (char) 0) | (gy30VarV2.i == 1 ? (char) 2 : (char) 0)) != -1) {
                            int i16 = gy30VarV2.h;
                            if (i16 != -1) {
                                if (i16 == i15) {
                                    i9 = i15;
                                } else {
                                    i9 = 0;
                                }
                                if (gy30VarV2.i == i15) {
                                    i10 = 2;
                                } else {
                                    i10 = 0;
                                }
                                i11 = i9 | i10;
                            } else if (gy30VarV2.i != -1) {
                                i15 = 1;
                                if (i16 == i15) {
                                    i9 = i15;
                                } else {
                                    i9 = 0;
                                }
                                if (gy30VarV2.i == i15) {
                                    i10 = 2;
                                } else {
                                    i10 = 0;
                                }
                                i11 = i9 | i10;
                            } else {
                                i11 = -1;
                                i15 = 1;
                            }
                            StyleSpan styleSpan = new StyleSpan(i11);
                            i = 33;
                            spannableStringBuilder.setSpan(styleSpan, iIntValue, iIntValue2, 33);
                        } else {
                            i = 33;
                        }
                        if (gy30VarV2.f == i15) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), iIntValue, iIntValue2, i);
                        }
                        if (gy30VarV2.g == i15) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), iIntValue, iIntValue2, i);
                        }
                        if (gy30VarV2.c) {
                            if (!gy30VarV2.c) {
                                k530.f("Font color has not been defined.");
                                return;
                            }
                            a050.d(spannableStringBuilder, new ForegroundColorSpan(gy30VarV2.b), iIntValue, iIntValue2);
                        }
                        if (gy30VarV2.e) {
                            if (!gy30VarV2.e) {
                                k530.f("Background color has not been defined.");
                                return;
                            }
                            a050.d(spannableStringBuilder, new BackgroundColorSpan(gy30VarV2.d), iIntValue, iIntValue2);
                        }
                        if (gy30VarV2.a != null) {
                            a050.d(spannableStringBuilder, new TypefaceSpan(gy30VarV2.a), iIntValue, iIntValue2);
                        }
                        cy30 cy30Var = gy30VarV2.r;
                        if (cy30Var != null) {
                            int i17 = cy30Var.a;
                            if (i17 == -1) {
                                i17 = (i12 == 2 || i12 == 1) ? 3 : 1;
                                i8 = 1;
                            } else {
                                i8 = cy30Var.b;
                            }
                            int i18 = cy30Var.c;
                            if (i18 == -2) {
                                i18 = 1;
                            }
                            a050.d(spannableStringBuilder, new f050(i17, i8, i18), iIntValue, iIntValue2);
                        } else {
                            i14 = -1;
                        }
                        int i19 = gy30VarV2.m;
                        if (i19 == 2) {
                            dy30 dy30Var2 = this.j;
                            while (true) {
                                if (dy30Var2 == null) {
                                    dy30Var2 = null;
                                    break;
                                }
                                gy30 gy30VarV3 = e9j.V(dy30Var2.f, dy30Var2.g, map3);
                                if (gy30VarV3 != null && gy30VarV3.m == 1) {
                                    break;
                                } else {
                                    dy30Var2 = dy30Var2.j;
                                }
                            }
                            if (dy30Var2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(dy30Var2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        dy30Var = null;
                                        break;
                                    }
                                    dy30 dy30Var3 = (dy30) arrayDeque.pop();
                                    gy30 gy30VarV4 = e9j.V(dy30Var3.f, dy30Var3.g, map3);
                                    if (gy30VarV4 != null && gy30VarV4.m == 3) {
                                        dy30Var = dy30Var3;
                                        break;
                                    }
                                    for (int iA = dy30Var3.a() - 1; iA >= 0; iA--) {
                                        arrayDeque.push(dy30Var3.d(iA));
                                    }
                                }
                                if (dy30Var != null) {
                                    if (dy30Var.a() == 1) {
                                        i2 = 0;
                                        if (dy30Var.d(0).b != null) {
                                            String str5 = dy30Var.d(0).b;
                                            int i20 = vi50.a;
                                            gy30 gy30VarV5 = e9j.V(dy30Var.f, dy30Var.g, map3);
                                            if (gy30VarV5 != null) {
                                                i3 = gy30VarV5.n;
                                                i4 = i14;
                                            } else {
                                                i3 = i14;
                                                i4 = i3;
                                            }
                                            if (i3 == i4 && (gy30VarV = e9j.V(dy30Var2.f, dy30Var2.g, map3)) != null) {
                                                i3 = gy30VarV.n;
                                            }
                                            spannableStringBuilder.setSpan(new rz40(str5, i3), iIntValue, iIntValue2, 33);
                                        }
                                    } else {
                                        i2 = 0;
                                    }
                                    uwm.S("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                }
                            }
                            if (gy30VarV2.q == 1) {
                                a050.d(spannableStringBuilder, new iz40(), iIntValue, iIntValue2);
                            }
                            i5 = gy30VarV2.j;
                            f = 100.0f;
                            if (i5 != 1) {
                                it = it2;
                                f2 = 100.0f;
                                a050.d(spannableStringBuilder, new AbsoluteSizeSpan((int) gy30VarV2.k, true), iIntValue, iIntValue2);
                            } else if (i5 != 2) {
                                it = it2;
                                f2 = 100.0f;
                                a050.d(spannableStringBuilder, new RelativeSizeSpan(gy30VarV2.k), iIntValue, iIntValue2);
                            } else if (i5 != 3) {
                                it = it2;
                                f2 = 100.0f;
                            } else {
                                float f4 = gy30VarV2.k / 100.0f;
                                relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                                length = relativeSizeSpanArr.length;
                                int i21 = i2;
                                sizeChange = f4;
                                i6 = i21;
                                while (i6 < length) {
                                    float f5 = f;
                                    relativeSizeSpan = relativeSizeSpanArr[i6];
                                    Iterator it3 = it2;
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= iIntValue2) {
                                        sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                    }
                                    if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue || spannableStringBuilder.getSpanEnd(relativeSizeSpan) != iIntValue2) {
                                        i7 = i6;
                                    } else {
                                        i7 = i6;
                                        if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                            spannableStringBuilder.removeSpan(relativeSizeSpan);
                                        }
                                    }
                                    i6 = i7 + 1;
                                    f = f5;
                                    it2 = it3;
                                }
                                it = it2;
                                f2 = f;
                                spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                            }
                            if ("p".equals(this.a)) {
                                f3 = gy30VarV2.s;
                                if (f3 != Float.MAX_VALUE) {
                                    vw40Var.o = (f3 * (-90.0f)) / f2;
                                }
                                alignment = gy30VarV2.o;
                                if (alignment != null) {
                                    vw40Var.c = alignment;
                                }
                                alignment2 = gy30VarV2.p;
                                if (alignment2 != null) {
                                    vw40Var.d = alignment2;
                                }
                            }
                            it2 = it;
                        } else if (i19 == 3 || i19 == 4) {
                            spannableStringBuilder.setSpan(new by30(), iIntValue, iIntValue2, 33);
                        }
                        i2 = 0;
                        if (gy30VarV2.q == 1) {
                            a050.d(spannableStringBuilder, new iz40(), iIntValue, iIntValue2);
                        }
                        i5 = gy30VarV2.j;
                        f = 100.0f;
                        if (i5 != 1) {
                            it = it2;
                            f2 = 100.0f;
                            a050.d(spannableStringBuilder, new AbsoluteSizeSpan((int) gy30VarV2.k, true), iIntValue, iIntValue2);
                        } else if (i5 != 2) {
                            it = it2;
                            f2 = 100.0f;
                            a050.d(spannableStringBuilder, new RelativeSizeSpan(gy30VarV2.k), iIntValue, iIntValue2);
                        } else if (i5 != 3) {
                            it = it2;
                            f2 = 100.0f;
                        } else {
                            float f6 = gy30VarV2.k / 100.0f;
                            relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(iIntValue, iIntValue2, RelativeSizeSpan.class);
                            length = relativeSizeSpanArr.length;
                            int i22 = i2;
                            sizeChange = f6;
                            i6 = i22;
                            while (i6 < length) {
                                float f7 = f;
                                relativeSizeSpan = relativeSizeSpanArr[i6];
                                Iterator it4 = it2;
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= iIntValue) {
                                    sizeChange = relativeSizeSpan.getSizeChange() * sizeChange;
                                }
                                if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == iIntValue) {
                                    i7 = i6;
                                } else {
                                    i7 = i6;
                                }
                                i6 = i7 + 1;
                                f = f7;
                                it2 = it4;
                            }
                            it = it2;
                            f2 = f;
                            spannableStringBuilder.setSpan(new RelativeSizeSpan(sizeChange), iIntValue, iIntValue2, 33);
                        }
                        if ("p".equals(this.a)) {
                            f3 = gy30VarV2.s;
                            if (f3 != Float.MAX_VALUE) {
                                vw40Var.o = (f3 * (-90.0f)) / f2;
                            }
                            alignment = gy30VarV2.o;
                            if (alignment != null) {
                                vw40Var.c = alignment;
                            }
                            alignment2 = gy30VarV2.p;
                            if (alignment2 != null) {
                                vw40Var.d = alignment2;
                            }
                        }
                        it2 = it;
                    } else {
                        continue;
                    }
                }
            }
            int i23 = 0;
            while (i23 < a()) {
                d(i23).i(j, map3, map2, str3, treeMap);
                i23++;
                map3 = map;
            }
        }
    }

    public final void j(long j, boolean z, String str, TreeMap treeMap) {
        HashMap map = this.k;
        map.clear();
        HashMap map2 = this.l;
        map2.clear();
        String str2 = this.a;
        if ("metadata".equals(str2)) {
            return;
        }
        String str3 = this.h;
        String str4 = !"".equals(str3) ? str3 : str;
        if (this.c && z) {
            SpannableStringBuilder spannableStringBuilderF = f(str4, treeMap);
            String str5 = this.b;
            str5.getClass();
            spannableStringBuilderF.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z) {
            f(str4, treeMap).append('\n');
            return;
        }
        if (e(j)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((vw40) entry.getValue()).a;
                charSequence.getClass();
                map.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean zEquals = "p".equals(str2);
            for (int i = 0; i < a(); i++) {
                d(i).j(j, z || zEquals, str4, treeMap);
            }
            if (zEquals) {
                SpannableStringBuilder spannableStringBuilderF2 = f(str4, treeMap);
                int length = spannableStringBuilderF2.length();
                do {
                    length--;
                    if (length < 0) {
                        break;
                    }
                } while (spannableStringBuilderF2.charAt(length) == ' ');
                if (length >= 0 && spannableStringBuilderF2.charAt(length) != '\n') {
                    spannableStringBuilderF2.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((vw40) entry2.getValue()).a;
                charSequence2.getClass();
                map2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
