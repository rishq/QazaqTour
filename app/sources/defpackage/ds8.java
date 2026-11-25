package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.media3.common.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ds8 {
    public static final hbo k = new yc5(new p((byte) 8));
    public v2b a;
    public nl8 b;
    public final Context c;
    public final e0t d;
    public yr8 e;
    public yr8 f;
    public volatile Thread g;
    public fww h;
    public pc2 i;
    public Boolean j;

    public ds8(Context context) {
        e0t e0tVar = new e0t();
        yr8 yr8Var = yr8.G;
        this.c = context != null ? context.getApplicationContext() : null;
        this.d = e0tVar;
        if (yr8Var == null) {
            yr8Var.getClass();
            xr8 xr8Var = new xr8(yr8Var);
            xr8Var.c(yr8Var);
            yr8Var = new yr8(xr8Var);
        }
        this.e = yr8Var;
        this.f = yr8Var;
        this.i = pc2.c;
        if (yr8Var.B && context == null) {
            sm30.I("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void a(ojk ojkVar, yr8 yr8Var, w2b[] w2bVarArr) {
        int i = ojkVar.a;
        for (int i2 = 0; i2 < i; i2++) {
            hbz hbzVar = ojkVar.c[i2];
            Map map = (Map) yr8Var.E.get(i2);
            if (map != null && map.containsKey(hbzVar)) {
                Map map2 = (Map) yr8Var.E.get(i2);
                if (map2 != null && map2.get(hbzVar) != null) {
                    rbc.f();
                    return;
                }
                w2bVarArr[i2] = null;
            }
        }
    }

    public static void b(ojk ojkVar, yr8 yr8Var, w2b[] w2bVarArr) {
        for (int i = 0; i < ojkVar.a; i++) {
            int i2 = ojkVar.b[i];
            if (yr8Var.F.get(i) || yr8Var.w.contains(Integer.valueOf(i2))) {
                w2bVarArr[i] = null;
            }
        }
    }

    public static void c(ojk ojkVar, yr8 yr8Var, w2b[] w2bVarArr) {
        int i = ojkVar.a;
        hbz[] hbzVarArr = ojkVar.c;
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            d(hbzVarArr[i2], yr8Var, map);
        }
        d(ojkVar.f, yr8Var, map);
        for (int i3 = 0; i3 < i; i3++) {
            vez vezVar = (vez) map.get(Integer.valueOf(ojkVar.b[i3]));
            if (vezVar != null) {
                gbz gbzVar = vezVar.a;
                sfg sfgVar = vezVar.b;
                w2bVarArr[i3] = (sfgVar.isEmpty() || hbzVarArr[i3].b(gbzVar) == -1) ? null : new w2b(gbzVar, j62.W(sfgVar));
            }
        }
    }

    public static void d(hbz hbzVar, yez yezVar, HashMap map) {
        for (int i = 0; i < hbzVar.a; i++) {
            vez vezVar = (vez) yezVar.v.get(hbzVar.a(i));
            if (vezVar != null) {
                int i2 = vezVar.a.c;
                vez vezVar2 = (vez) map.get(Integer.valueOf(i2));
                if (vezVar2 == null || (vezVar2.b.isEmpty() && !vezVar.b.isEmpty())) {
                    map.put(Integer.valueOf(i2), vezVar);
                }
            }
        }
    }

    public static Pair e(w2b[] w2bVarArr, int i) {
        for (int i2 = 0; i2 < w2bVarArr.length; i2++) {
            w2b w2bVar = w2bVarArr[i2];
            if (w2bVar != null && w2bVar.a.c == i) {
                return Pair.create(w2bVar, Integer.valueOf(i2));
            }
        }
        return null;
    }

    public static int f(a aVar, sfg sfgVar) {
        for (int i = 0; i < sfgVar.size(); i++) {
            for (int i2 = 0; i2 < aVar.c.size(); i2++) {
                if (((pnh) aVar.c.get(i2)).b.equals(sfgVar.get(i))) {
                    return i;
                }
            }
        }
        return Integer.MAX_VALUE;
    }

    public static int g(a aVar, String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(aVar.d)) {
            return 4;
        }
        String strH = h(str);
        String strH2 = h(aVar.d);
        if (strH2 == null || strH == null) {
            return (z && strH2 == null) ? 1 : 0;
        }
        if (strH2.startsWith(strH) || strH.startsWith(strH2)) {
            return 3;
        }
        String str2 = va20.a;
        return strH2.split("-", 2)[0].equals(strH.split("-", 2)[0]) ? 2 : 0;
    }

    public static String h(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0049  */
    public static w2b j(hbz hbzVar, int[][] iArr, yr8 yr8Var) {
        yr8Var.q.getClass();
        gbz gbzVar = null;
        wr8 wr8Var = null;
        int i = 0;
        for (int i2 = 0; i2 < hbzVar.a; i2++) {
            gbz gbzVarA = hbzVar.a(i2);
            int[] iArr2 = iArr[i2];
            for (int i3 = 0; i3 < gbzVarA.a; i3++) {
                if (f63.n(iArr2[i3], yr8Var.C)) {
                    wr8 wr8Var2 = new wr8(gbzVarA.d[i3], iArr2[i3]);
                    if (wr8Var != null) {
                        if (cd5.a.c(wr8Var2.c, wr8Var.c).c(wr8Var2.b, wr8Var.b).e() > 0) {
                            gbzVar = gbzVarA;
                            i = i3;
                            wr8Var = wr8Var2;
                        }
                    } else {
                        gbzVar = gbzVarA;
                        i = i3;
                        wr8Var = wr8Var2;
                    }
                }
            }
        }
        if (gbzVar == null) {
            return null;
        }
        return new w2b(gbzVar, i);
    }

    public static Pair k(int i, ojk ojkVar, int[][][] iArr, as8 as8Var, Comparator comparator) {
        int i2;
        RandomAccess randomAccessZ;
        ojk ojkVar2 = ojkVar;
        ArrayList arrayList = new ArrayList();
        int i3 = ojkVar2.a;
        int i4 = 0;
        while (i4 < i3) {
            if (i == ojkVar2.b[i4]) {
                hbz hbzVar = ojkVar2.c[i4];
                for (int i5 = 0; i5 < hbzVar.a; i5++) {
                    gbz gbzVarA = hbzVar.a(i5);
                    cqs cqsVarB = as8Var.b(i4, gbzVarA, iArr[i4][i5]);
                    int i6 = gbzVarA.a;
                    boolean[] zArr = new boolean[i6];
                    int i7 = 0;
                    while (i7 < i6) {
                        bs8 bs8Var = (bs8) cqsVarB.get(i7);
                        int iA = bs8Var.a();
                        if (zArr[i7] || iA == 0) {
                            i2 = i3;
                        } else {
                            if (iA == 1) {
                                randomAccessZ = sfg.z(bs8Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(bs8Var);
                                int i8 = i7 + 1;
                                while (i8 < i6) {
                                    bs8 bs8Var2 = (bs8) cqsVarB.get(i8);
                                    int i9 = i3;
                                    if (bs8Var2.a() == 2 && bs8Var.b(bs8Var2)) {
                                        arrayList2.add(bs8Var2);
                                        zArr[i8] = true;
                                    }
                                    i8++;
                                    i3 = i9;
                                }
                                randomAccessZ = arrayList2;
                            }
                            i2 = i3;
                            arrayList.add(randomAccessZ);
                        }
                        i7++;
                        i3 = i2;
                    }
                }
            }
            i4++;
            ojkVar2 = ojkVar;
            i3 = i3;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr2[i10] = ((bs8) list.get(i10)).d;
        }
        bs8 bs8Var3 = (bs8) list.get(0);
        return Pair.create(new w2b(bs8Var3.c, iArr2), Integer.valueOf(bs8Var3.b));
    }

    public final void i(yez yezVar) {
        if (yezVar == null) {
            return;
        }
        if (yezVar instanceof yr8) {
            this.f = (yr8) yezVar;
            return;
        }
        xr8 xr8Var = new xr8(this.f);
        xr8Var.c(yezVar);
        this.f = new yr8(xr8Var);
    }

    public final void l(yez yezVar) {
        if (yezVar instanceof yr8) {
            m((yr8) yezVar);
        }
        xr8 xr8Var = new xr8(this.e);
        xr8Var.c(yezVar);
        m(new yr8(xr8Var));
    }

    public final void m(yr8 yr8Var) {
        boolean zEquals = this.e.equals(yr8Var);
        this.e = yr8Var;
        if (zEquals) {
            return;
        }
        if (yr8Var.B && this.c == null) {
            sm30.I("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        v2b v2bVar = this.a;
        if (v2bVar != null) {
            v2bVar.h.c(10, yr8Var).b();
        }
    }
}
