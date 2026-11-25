package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x170 extends qw60 {
    public String f;
    public HashSet g;
    public j52 h;
    public Long i;
    public Long j;

    @Override // defpackage.qw60
    public final boolean Z1() {
        return false;
    }

    public final ArrayList a2(String str, List list, List list2, Long l, Long l2) {
        return b2(str, list, list2, l, l2, false);
    }

    /* JADX WARN: Code duplicated, block: B:241:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:58:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList b2(String str, List list, List list2, Long l, Long l2, boolean z) throws Throwable {
        boolean z2;
        ?? r12;
        Cursor cursorQuery;
        Map map;
        Map map2;
        boolean z3;
        Map map3;
        List<uw50> list3;
        boolean z4;
        ?? r13;
        Cursor cursorRawQuery;
        Map map4;
        Map map5;
        boolean z5;
        Cursor cursor;
        Cursor cursorQuery2;
        ln60 ln60Var = (ln60) this.c;
        cn1.u(str);
        cn1.x(list);
        cn1.x(list2);
        this.f = str;
        this.g = new HashSet();
        int i = 0;
        this.h = new j52(0);
        this.i = l;
        this.j = l2;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z2 = false;
                break;
            }
            if ("_s".equals(((c360) it.next()).A())) {
                z2 = true;
                break;
            }
        }
        ay60.a();
        wu30 wu30Var = ln60Var.h;
        wu30 wu30Var2 = ln60Var.h;
        boolean zE2 = wu30Var.e2(this.f, se40.o0);
        ay60.a();
        boolean zE3 = wu30Var2.e2(this.f, se40.n0);
        if (z2) {
            vy30 vy30VarW1 = W1();
            String str2 = this.f;
            vy30VarW1.Y1();
            vy30VarW1.S1();
            cn1.u(str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("current_session_count", (Integer) 0);
            try {
                vy30VarW1.a2().update("events", contentValues, "app_id = ?", new String[]{str2});
            } catch (SQLiteException e) {
                vy30VarW1.j().h.c("Error resetting session-scoped event counts. appId", qc60.a2(str2), e);
            }
        }
        Map map6 = Collections.EMPTY_MAP;
        if (zE3 && zE2) {
            vy30 vy30VarW2 = W1();
            String str3 = this.f;
            cn1.u(str3);
            j52 j52Var = new j52(0);
            try {
                cursorQuery2 = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str3}, null, null, null);
                try {
                    try {
                        if (cursorQuery2.moveToFirst()) {
                            while (true) {
                                try {
                                    uw50 uw50Var = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery2.getBlob(1))).d();
                                    if (uw50Var.y()) {
                                        int i2 = cursorQuery2.getInt(i);
                                        List arrayList = (List) j52Var.get(Integer.valueOf(i2));
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            j52Var.put(Integer.valueOf(i2), arrayList);
                                        }
                                        arrayList.add(uw50Var);
                                    }
                                } catch (IOException e2) {
                                    vy30VarW2.j().h.c("Failed to merge filter. appId", qc60.a2(str3), e2);
                                }
                                try {
                                    if (!cursorQuery2.moveToNext()) {
                                        break;
                                    }
                                    z2 = z2;
                                    i = 0;
                                } catch (SQLiteException e3) {
                                    e = e3;
                                    vy30VarW2.j().h.c("Database error querying filters. appId", qc60.a2(str3), e);
                                    map6 = Collections.EMPTY_MAP;
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                }
                            }
                            cursorQuery2.close();
                            map6 = j52Var;
                        } else {
                            cursorQuery2.close();
                            z2 = z2;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                        z2 = z2;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e5) {
                e = e5;
                z2 = z2;
                cursorQuery2 = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } else {
            z2 = z2;
        }
        Map map7 = map6;
        vy30 vy30VarW3 = W1();
        String str4 = this.f;
        vy30VarW3.Y1();
        vy30VarW3.S1();
        cn1.u(str4);
        try {
            try {
                cursorQuery = vy30VarW3.a2().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str4}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst()) {
                        int i3 = 0;
                        j52 j52Var2 = new j52(0);
                        while (true) {
                            int i4 = cursorQuery.getInt(i3);
                            try {
                                j52Var2.put(Integer.valueOf(i4), (n360) ((m360) pe60.o2(n360.y(), cursorQuery.getBlob(1))).d());
                            } catch (IOException e6) {
                                vy30VarW3.j().h.d("Failed to merge filter results. appId, audienceId, error", qc60.a2(str4), Integer.valueOf(i4), e6);
                            }
                            try {
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                }
                                vy30VarW3 = vy30VarW3;
                                i3 = 0;
                            } catch (SQLiteException e7) {
                                e = e7;
                                vy30VarW3.j().h.c("Database error querying filter results. appId", qc60.a2(str4), e);
                                map = Collections.EMPTY_MAP;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                map2 = map;
                            }
                        }
                        cursorQuery.close();
                        map2 = j52Var2;
                    } else {
                        map = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map2 = map;
                    }
                } catch (SQLiteException e8) {
                    e = e8;
                    vy30VarW3 = vy30VarW3;
                }
            } catch (Throwable th3) {
                th = th3;
                r12 = "audience_id";
                if (r12 != 0) {
                    r12.close();
                }
                throw th;
            }
        } catch (SQLiteException e9) {
            e = e9;
            vy30VarW3 = vy30VarW3;
            cursorQuery = null;
        } catch (Throwable th4) {
            th = th4;
            r12 = 0;
            if (r12 != 0) {
                r12.close();
            }
            throw th;
        }
        if (!map2.isEmpty()) {
            HashSet<Integer> hashSet = new HashSet(map2.keySet());
            if (z2) {
                String str5 = this.f;
                vy30 vy30VarW4 = W1();
                String str6 = this.f;
                vy30VarW4.Y1();
                vy30VarW4.S1();
                cn1.u(str6);
                j52 j52Var3 = new j52(0);
                try {
                    try {
                        cursorRawQuery = vy30VarW4.a2().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                do {
                                    int i5 = cursorRawQuery.getInt(0);
                                    List arrayList2 = (List) j52Var3.get(Integer.valueOf(i5));
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                        j52Var3.put(Integer.valueOf(i5), arrayList2);
                                    }
                                    arrayList2.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                } while (cursorRawQuery.moveToNext());
                                cursorRawQuery.close();
                                map4 = j52Var3;
                            } else {
                                Map map8 = Collections.EMPTY_MAP;
                                cursorRawQuery.close();
                                map4 = map8;
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            vy30VarW4.j().h.c("Database error querying scoped filters. appId", qc60.a2(str6), e);
                            Map map9 = Collections.EMPTY_MAP;
                            map4 = map9;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                map4 = map9;
                            }
                        }
                    } catch (SQLiteException e11) {
                        e = e11;
                        cursorRawQuery = null;
                    } catch (Throwable th5) {
                        th = th5;
                        r13 = 0;
                        if (r13 != 0) {
                            r13.close();
                        }
                        throw th;
                    }
                    cn1.u(str5);
                    j52 j52Var4 = new j52(0);
                    if (!map2.isEmpty()) {
                        Iterator it2 = map2.keySet().iterator();
                        while (it2.hasNext()) {
                            Integer num = (Integer) it2.next();
                            num.getClass();
                            n360 n360Var = (n360) map2.get(num);
                            List list4 = (List) map4.get(num);
                            if (list4 == null || list4.isEmpty()) {
                                map5 = map4;
                                z5 = zE2;
                                j52Var4.put(num, n360Var);
                                map4 = map5;
                                it2 = it2;
                                zE2 = z5;
                            } else {
                                Map map10 = map4;
                                List listL2 = V1().l2((pr60) n360Var.B(), list4);
                                if (listL2.isEmpty()) {
                                    map4 = map10;
                                } else {
                                    m360 m360Var = (m360) n360Var.i();
                                    m360Var.e();
                                    n360.q((n360) m360Var.c);
                                    m360Var.e();
                                    n360.r((n360) m360Var.c, listL2);
                                    List listL3 = V1().l2((pr60) n360Var.D(), list4);
                                    m360Var.e();
                                    n360.w((n360) m360Var.c);
                                    m360Var.e();
                                    n360.x((n360) m360Var.c, listL3);
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it3 = n360Var.A().iterator();
                                    while (it3.hasNext()) {
                                        Iterator it4 = it3;
                                        a360 a360Var = (a360) it3.next();
                                        boolean z6 = zE2;
                                        if (!list4.contains(Integer.valueOf(a360Var.m()))) {
                                            arrayList3.add(a360Var);
                                        }
                                        it3 = it4;
                                        zE2 = z6;
                                    }
                                    z5 = zE2;
                                    m360Var.e();
                                    n360.n((n360) m360Var.c);
                                    m360Var.e();
                                    n360.o((n360) m360Var.c, arrayList3);
                                    ArrayList arrayList4 = new ArrayList();
                                    for (p360 p360Var : n360Var.C()) {
                                        if (!list4.contains(Integer.valueOf(p360Var.q()))) {
                                            arrayList4.add(p360Var);
                                        }
                                    }
                                    m360Var.e();
                                    n360.t((n360) m360Var.c);
                                    m360Var.e();
                                    n360.u((n360) m360Var.c, arrayList4);
                                    j52Var4.put(num, (n360) m360Var.d());
                                    map5 = map10;
                                    map4 = map5;
                                    it2 = it2;
                                    zE2 = z5;
                                }
                            }
                        }
                    }
                    z3 = zE2;
                    map3 = j52Var4;
                } catch (Throwable th6) {
                    th = th6;
                    r13 = hashSet;
                }
            } else {
                z3 = zE2;
                map3 = map2;
            }
            for (Integer num2 : hashSet) {
                num2.getClass();
                n360 n360Var2 = (n360) map3.get(num2);
                BitSet bitSet = new BitSet();
                BitSet bitSet2 = new BitSet();
                j52 j52Var5 = new j52(0);
                if (n360Var2 != null && n360Var2.m() != 0) {
                    for (a360 a360Var2 : n360Var2.A()) {
                        if (a360Var2.s()) {
                            j52Var5.put(Integer.valueOf(a360Var2.m()), a360Var2.r() ? Long.valueOf(a360Var2.p()) : null);
                        }
                        n360Var2 = n360Var2;
                    }
                }
                n360 n360Var3 = n360Var2;
                j52 j52Var6 = new j52(0);
                if (n360Var3 != null && n360Var3.s() != 0) {
                    Iterator it5 = n360Var3.C().iterator();
                    while (it5.hasNext()) {
                        p360 p360Var2 = (p360) it5.next();
                        if (p360Var2.t() && p360Var2.m() > 0) {
                            j52Var6.put(Integer.valueOf(p360Var2.q()), Long.valueOf(p360Var2.n(p360Var2.m() - 1)));
                        }
                        it5 = it5;
                        map3 = map3;
                    }
                }
                Map map11 = map3;
                if (n360Var3 != null) {
                    int i6 = 0;
                    while (i6 < (n360Var3.v() << 6)) {
                        if (pe60.D2((pr60) n360Var3.D(), i6)) {
                            z4 = zE3;
                            j().p.c("Filter already evaluated. audience ID, filter ID", num2, Integer.valueOf(i6));
                            bitSet2.set(i6);
                            if (pe60.D2((pr60) n360Var3.B(), i6)) {
                                bitSet.set(i6);
                            }
                            i6++;
                            zE3 = z4;
                        } else {
                            z4 = zE3;
                        }
                        j52Var5.remove(Integer.valueOf(i6));
                        i6++;
                        zE3 = z4;
                    }
                }
                boolean z7 = zE3;
                n360 n360Var4 = (n360) map2.get(num2);
                if (z7 && z3 && (list3 = (List) map7.get(num2)) != null && this.j != null && this.i != null) {
                    for (uw50 uw50Var2 : list3) {
                        int iQ = uw50Var2.q();
                        Integer num3 = num2;
                        long jLongValue = this.j.longValue() / 1000;
                        if (uw50Var2.w()) {
                            jLongValue = this.i.longValue() / 1000;
                        }
                        if (j52Var5.containsKey(Integer.valueOf(iQ))) {
                            j52Var5.put(Integer.valueOf(iQ), Long.valueOf(jLongValue));
                        }
                        if (j52Var6.containsKey(Integer.valueOf(iQ))) {
                            j52Var6.put(Integer.valueOf(iQ), Long.valueOf(jLongValue));
                        }
                        num2 = num3;
                    }
                }
                this.h.put(num2, new x370(this, this.f, n360Var4, bitSet, bitSet2, j52Var5, j52Var6));
                zE3 = z7;
                map3 = map11;
            }
        }
        iw60.a();
        if (!wu30Var2.e2(null, se40.X0)) {
            c2(list, true);
            d2(list2);
            return e2();
        }
        c2(list, z);
        if (z) {
            return new ArrayList();
        }
        d2(list2);
        return e2();
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0275  */
    /* JADX WARN: Code duplicated, block: B:116:0x028b  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:120:0x0310 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x0318  */
    /* JADX WARN: Code duplicated, block: B:125:0x0324  */
    /* JADX WARN: Code duplicated, block: B:136:0x0375  */
    /* JADX WARN: Code duplicated, block: B:143:0x039d A[Catch: all -> 0x03b7, SQLiteException -> 0x03bb, TRY_LEAVE, TryCatch #12 {all -> 0x03b7, blocks: (B:127:0x035a, B:138:0x0378, B:139:0x037c, B:141:0x038d, B:143:0x039d), top: B:422:0x035a }] */
    /* JADX WARN: Code duplicated, block: B:155:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:164:0x03e6 A[LOOP:1: B:137:0x0377->B:164:0x03e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:175:0x040d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0416  */
    /* JADX WARN: Code duplicated, block: B:180:0x041a  */
    /* JADX WARN: Code duplicated, block: B:184:0x042c  */
    /* JADX WARN: Code duplicated, block: B:190:0x045a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0482  */
    /* JADX WARN: Code duplicated, block: B:193:0x0484  */
    /* JADX WARN: Code duplicated, block: B:196:0x049f  */
    /* JADX WARN: Code duplicated, block: B:198:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:205:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:208:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:209:0x0507  */
    /* JADX WARN: Code duplicated, block: B:212:0x0535  */
    /* JADX WARN: Code duplicated, block: B:215:0x0541  */
    /* JADX WARN: Code duplicated, block: B:218:0x0551  */
    /* JADX WARN: Code duplicated, block: B:221:0x0564 A[LOOP:4: B:219:0x055e->B:221:0x0564, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:223:0x0582  */
    /* JADX WARN: Code duplicated, block: B:226:0x0591  */
    /* JADX WARN: Code duplicated, block: B:254:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:257:0x0610  */
    /* JADX WARN: Code duplicated, block: B:260:0x0630 A[LOOP:5: B:255:0x060a->B:260:0x0630, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:264:0x064c  */
    /* JADX WARN: Code duplicated, block: B:268:0x0662  */
    /* JADX WARN: Code duplicated, block: B:270:0x066c  */
    /* JADX WARN: Code duplicated, block: B:271:0x0677  */
    /* JADX WARN: Code duplicated, block: B:274:0x067e  */
    /* JADX WARN: Code duplicated, block: B:276:0x0684  */
    /* JADX WARN: Code duplicated, block: B:278:0x068e  */
    /* JADX WARN: Code duplicated, block: B:279:0x0697  */
    /* JADX WARN: Code duplicated, block: B:281:0x069c  */
    /* JADX WARN: Code duplicated, block: B:283:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:289:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:294:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:298:0x0708  */
    /* JADX WARN: Code duplicated, block: B:303:0x072b  */
    /* JADX WARN: Code duplicated, block: B:309:0x0746  */
    /* JADX WARN: Code duplicated, block: B:313:0x0754  */
    /* JADX WARN: Code duplicated, block: B:318:0x0773  */
    /* JADX WARN: Code duplicated, block: B:324:0x0790  */
    /* JADX WARN: Code duplicated, block: B:329:0x079e  */
    /* JADX WARN: Code duplicated, block: B:331:0x07a4  */
    /* JADX WARN: Code duplicated, block: B:332:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:334:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:336:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:338:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:345:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:348:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:352:0x0828 A[EDGE_INSN: B:352:0x0828->B:355:0x0855 BREAK  A[LOOP:5: B:255:0x060a->B:260:0x0630]] */
    /* JADX WARN: Code duplicated, block: B:353:0x083e  */
    /* JADX WARN: Code duplicated, block: B:382:0x08a8  */
    /* JADX WARN: Code duplicated, block: B:384:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:385:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:388:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:390:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:391:0x08df  */
    /* JADX WARN: Code duplicated, block: B:396:0x0912  */
    /* JADX WARN: Code duplicated, block: B:399:0x092b  */
    /* JADX WARN: Code duplicated, block: B:407:0x0360 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:418:0x07d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x03e1 A[EDGE_INSN: B:445:0x03e1->B:163:0x03e1 BREAK  A[LOOP:1: B:137:0x0377->B:164:0x03e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:448:0x043d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x0904 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x08fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0638 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0620 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x06ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:460:0x06c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:461:0x06ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x065c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x05f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x0796 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x06f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x0716 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x05f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x074c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:473:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:474:0x075e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:475:0x0826 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x0811 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x07fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:478:0x05f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:479:0x07f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:480:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0758 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0140  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fd  */
    public final void c2(List list, boolean z) throws Throwable {
        Iterator it;
        Iterable iterable;
        c360 c360Var;
        vy30 vy30VarW1;
        String str;
        String strA;
        ta40 ta40VarQ2;
        ta40 ta40Var;
        wu30 wu30Var;
        o960 o960Var;
        String strA2;
        Map map;
        c360 c360Var2;
        Iterator it2;
        Integer num;
        Iterator it3;
        boolean z2;
        obw obwVar;
        Map map2;
        ln60 ln60Var;
        obw obwVar2;
        Iterator it4;
        uw50 uw50Var;
        n570 n570Var;
        String str2;
        int iQ;
        obw obwVar3;
        x370 x370Var;
        boolean z3;
        long j;
        boolean z4;
        Integer numValueOf;
        x370 x370Var2;
        HashSet hashSet;
        Iterator it5;
        j52 j52Var;
        Iterator it6;
        Iterator it7;
        Boolean bool;
        ww50 ww50Var;
        boolean z5;
        String strQ;
        Object obj;
        Boolean boolH;
        Boolean boolH2;
        String str3;
        zw50 zw50VarO;
        Iterator it8;
        j52 j52Var2;
        long j2;
        Boolean boolH3;
        f360 f360Var;
        Double dValueOf;
        Long lValueOf;
        ww50 ww50Var2;
        Boolean boolH4;
        Integer numValueOf2;
        pe60 pe60VarV1;
        StringBuilder sbN;
        int i;
        String strI2;
        Iterator it9;
        vy30 vy30VarW2;
        String str4;
        j52 j52Var3;
        Cursor cursorQuery;
        Cursor cursor;
        int i2;
        List arrayList;
        Cursor cursor2;
        c360 c360Var3;
        Cursor cursorRawQuery;
        Pair pairCreate;
        Object obj2;
        Cursor cursor3;
        Iterable iterable2;
        ln60 ln60Var2 = (ln60) this.c;
        if (list.isEmpty()) {
            return;
        }
        boolean z6 = false;
        j52 j52Var4 = new j52(0);
        Iterator it10 = list.iterator();
        c360 c360Var4 = null;
        Long l = null;
        long jLongValue = 0;
        obw obwVar4 = j52Var4;
        while (it10.hasNext()) {
            c360 c360Var5 = (c360) it10.next();
            String str5 = this.f;
            String strA3 = c360Var5.A();
            ks60 ks60VarB = c360Var5.B();
            V1();
            Long l2 = (Long) pe60.F2(c360Var5, "_eid");
            boolean z7 = l2 != null ? true : z6;
            if (z7 && strA3.equals("_ep")) {
                cn1.x(l2);
                V1();
                String str6 = (String) pe60.F2(c360Var5, "_en");
                if (TextUtils.isEmpty(str6)) {
                    j().i.a(l2, "Extra parameter without an event name. eventId");
                    it = it10;
                } else {
                    if (c360Var4 == null || l == null || l2.longValue() != l.longValue()) {
                        vy30 vy30VarW3 = W1();
                        vy30VarW3.S1();
                        vy30VarW3.Y1();
                        try {
                            try {
                                it = it10;
                                try {
                                    cursorRawQuery = vy30VarW3.a2().rawQuery("select main_event, children_to_process from main_event_params where app_id=? and event_id=?", new String[]{str5, String.valueOf(l2)});
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            cursor3 = cursorRawQuery;
                                            try {
                                                try {
                                                    try {
                                                        pairCreate = Pair.create((c360) ((b360) pe60.o2(c360.z(), cursorRawQuery.getBlob(0))).d(), Long.valueOf(cursorRawQuery.getLong(1)));
                                                        cursor3.close();
                                                        c360Var3 = c360Var4;
                                                    } catch (IOException e) {
                                                        c360Var3 = c360Var4;
                                                        try {
                                                            vy30VarW3.j().h.d("Failed to merge main event. appId, eventId", qc60.a2(str5), l2, e);
                                                            cursor3.close();
                                                        } catch (SQLiteException e2) {
                                                            e = e2;
                                                            cursorRawQuery = cursor3;
                                                            vy30VarW3.j().h.a(e, "Error selecting main event");
                                                            if (cursorRawQuery != null) {
                                                                cursorRawQuery.close();
                                                            }
                                                        }
                                                        pairCreate = null;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    cursor2 = cursor3;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e3) {
                                                e = e3;
                                                c360Var3 = c360Var4;
                                                cursorRawQuery = cursor3;
                                                vy30VarW3.j().h.a(e, "Error selecting main event");
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                pairCreate = null;
                                            }
                                            if (pairCreate != null || (obj2 = pairCreate.first) == null) {
                                                j().i.c("Extra parameter without existing main event. eventName, eventId", str6, l2);
                                                c360Var4 = c360Var3;
                                            } else {
                                                c360Var4 = (c360) obj2;
                                                jLongValue = ((Long) pairCreate.second).longValue();
                                                V1();
                                                l = (Long) pe60.F2(c360Var4, "_eid");
                                            }
                                        } else {
                                            try {
                                                try {
                                                    vy30VarW3.j().p.b("Main event not found");
                                                    cursorRawQuery.close();
                                                    c360Var3 = c360Var4;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    cursor2 = cursorRawQuery;
                                                    if (cursor2 != null) {
                                                        cursor2.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e4) {
                                                e = e4;
                                                c360Var3 = c360Var4;
                                                vy30VarW3.j().h.a(e, "Error selecting main event");
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                            }
                                        }
                                    } catch (SQLiteException e5) {
                                        e = e5;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        cursor3 = cursorRawQuery;
                                    }
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    c360Var3 = c360Var4;
                                    cursorRawQuery = null;
                                    vy30VarW3.j().h.a(e, "Error selecting main event");
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    pairCreate = null;
                                    if (pairCreate != null) {
                                    }
                                    j().i.c("Extra parameter without existing main event. eventName, eventId", str6, l2);
                                    c360Var4 = c360Var3;
                                    c360Var = null;
                                    if (c360Var != null) {
                                        vy30VarW1 = W1();
                                        str = this.f;
                                        strA = c360Var.A();
                                        ta40VarQ2 = vy30VarW1.Q2("events", str, c360Var5.A());
                                        if (ta40VarQ2 == null) {
                                            vy30VarW1.j().k.c("Event aggregate wasn't created during raw event logging. appId, event", qc60.a2(str), ((ln60) vy30VarW1.c).n.c(strA));
                                            ta40Var = new ta40(str, c360Var5.A(), 1L, 1L, 1L, c360Var5.y(), 0L, null, null, null, null);
                                        } else {
                                            ta40Var = new ta40(ta40VarQ2.a, ta40VarQ2.b, ta40VarQ2.c + 1, ta40VarQ2.d + 1, ta40VarQ2.e + 1, ta40VarQ2.f, ta40VarQ2.g, ta40VarQ2.h, ta40VarQ2.i, ta40VarQ2.j, ta40VarQ2.k);
                                        }
                                        W1().t2("events", ta40Var);
                                        iw60.a();
                                        wu30Var = ln60Var2.h;
                                        o960Var = ln60Var2.n;
                                        if (wu30Var.e2(null, se40.X0)) {
                                            strA2 = c360Var.A();
                                            map = (Map) obwVar4.get(strA2);
                                            if (map == null) {
                                                vy30VarW2 = W1();
                                                str4 = this.f;
                                                vy30VarW2.Y1();
                                                vy30VarW2.S1();
                                                cn1.u(str4);
                                                cn1.u(strA2);
                                                j52Var3 = new j52(0);
                                                try {
                                                    cursorQuery = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str4, strA2}, null, null, null);
                                                    try {
                                                        try {
                                                            if (cursorQuery.moveToFirst()) {
                                                                c360Var2 = c360Var;
                                                                while (true) {
                                                                    try {
                                                                        try {
                                                                            uw50 uw50Var2 = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery.getBlob(1))).d();
                                                                            i2 = cursorQuery.getInt(0);
                                                                            arrayList = (List) j52Var3.get(Integer.valueOf(i2));
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                cursor = cursorQuery;
                                                                                try {
                                                                                    try {
                                                                                        j52Var3.put(Integer.valueOf(i2), arrayList);
                                                                                    } catch (Throwable th4) {
                                                                                        th = th4;
                                                                                        cursorQuery = cursor;
                                                                                        if (cursorQuery != null) {
                                                                                            cursorQuery.close();
                                                                                        }
                                                                                        throw th;
                                                                                    }
                                                                                } catch (SQLiteException e7) {
                                                                                    e = e7;
                                                                                    c360Var4 = c360Var4;
                                                                                    cursorQuery = cursor;
                                                                                    vy30VarW2.j().h.c("Database error querying filters. appId", qc60.a2(str4), e);
                                                                                    map = Collections.EMPTY_MAP;
                                                                                    if (cursorQuery != null) {
                                                                                        cursorQuery.close();
                                                                                    }
                                                                                    obwVar4.put(strA2, map);
                                                                                    it2 = map.keySet().iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        num = (Integer) it2.next();
                                                                                        num.getClass();
                                                                                        if (this.g.contains(num)) {
                                                                                            j().p.a(num, "Skipping failed audience ID");
                                                                                        } else {
                                                                                            it3 = ((List) map.get(num)).iterator();
                                                                                            z2 = true;
                                                                                            obwVar = obwVar4;
                                                                                            while (true) {
                                                                                                if (!it3.hasNext()) {
                                                                                                    map2 = map;
                                                                                                    ln60Var = ln60Var2;
                                                                                                    obwVar2 = obwVar;
                                                                                                    it4 = it2;
                                                                                                    ta40Var = ta40Var;
                                                                                                    l = l;
                                                                                                    break;
                                                                                                }
                                                                                                uw50Var = (uw50) it3.next();
                                                                                                str2 = this.f;
                                                                                                n570Var = new n570((byte) 0);
                                                                                                n570Var.f = uw50Var;
                                                                                                Long l3 = this.i;
                                                                                                map2 = map;
                                                                                                Long l4 = this.j;
                                                                                                iQ = uw50Var.q();
                                                                                                obwVar3 = obwVar;
                                                                                                x370Var = (x370) this.h.get(num);
                                                                                                if (x370Var == null) {
                                                                                                    z3 = false;
                                                                                                } else {
                                                                                                    z3 = x370Var.d.get(iQ);
                                                                                                }
                                                                                                ay60.a();
                                                                                                boolean z8 = z3;
                                                                                                boolean zE2 = ln60Var2.h.e2(str2, se40.o0);
                                                                                                ln60Var = ln60Var2;
                                                                                                if (uw50Var.x()) {
                                                                                                    j = ta40Var.e;
                                                                                                } else {
                                                                                                    j = ta40Var.c;
                                                                                                }
                                                                                                it4 = it2;
                                                                                                if (j().c2(2)) {
                                                                                                    vd60 vd60Var = j().p;
                                                                                                    if (uw50Var.z()) {
                                                                                                        numValueOf2 = Integer.valueOf(uw50Var.q());
                                                                                                    } else {
                                                                                                        numValueOf2 = null;
                                                                                                    }
                                                                                                    vd60Var.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                                                                                    vd60 vd60Var2 = j().p;
                                                                                                    pe60VarV1 = V1();
                                                                                                    sbN = coi.n("\nevent_filter {\n");
                                                                                                    if (uw50Var.z()) {
                                                                                                        i = 0;
                                                                                                        pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                                                                                    } else {
                                                                                                        i = 0;
                                                                                                    }
                                                                                                    pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                                                                                    strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                                                                                    if (!strI2.isEmpty()) {
                                                                                                        pe60.t2(sbN, 0, "filter_type", strI2);
                                                                                                    }
                                                                                                    if (uw50Var.y()) {
                                                                                                        pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                                                                                    }
                                                                                                    if (uw50Var.m() > 0) {
                                                                                                        sbN.append("  filters {\n");
                                                                                                        it9 = uw50Var.u().iterator();
                                                                                                        while (it9.hasNext()) {
                                                                                                            pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                                                                                        }
                                                                                                    }
                                                                                                    z4 = true;
                                                                                                    pe60.p2(1, sbN);
                                                                                                    sbN.append("}\n}\n");
                                                                                                    vd60Var2.a(sbN.toString(), "Filter definition");
                                                                                                } else {
                                                                                                    uw50Var = uw50Var;
                                                                                                    l = l;
                                                                                                    z4 = true;
                                                                                                }
                                                                                                if (!uw50Var.z()) {
                                                                                                    vd60 vd60Var3 = j().k;
                                                                                                    cd60 cd60VarA2 = qc60.a2(str2);
                                                                                                    if (uw50Var.z()) {
                                                                                                        numValueOf = Integer.valueOf(uw50Var.q());
                                                                                                    } else {
                                                                                                        numValueOf = null;
                                                                                                    }
                                                                                                    vd60Var3.c("Invalid event filter ID. appId, id", cd60VarA2, String.valueOf(numValueOf));
                                                                                                    z2 = false;
                                                                                                } else {
                                                                                                    vd60 vd60Var4 = j().k;
                                                                                                    cd60 cd60VarA3 = qc60.a2(str2);
                                                                                                    if (uw50Var.z()) {
                                                                                                        numValueOf = Integer.valueOf(uw50Var.q());
                                                                                                    } else {
                                                                                                        numValueOf = null;
                                                                                                    }
                                                                                                    vd60Var4.c("Invalid event filter ID. appId, id", cd60VarA3, String.valueOf(numValueOf));
                                                                                                    z2 = false;
                                                                                                }
                                                                                                if (z2) {
                                                                                                    this.g.add(num);
                                                                                                    obwVar2 = obwVar3;
                                                                                                    break;
                                                                                                }
                                                                                                if (this.h.containsKey(num)) {
                                                                                                    x370Var2 = (x370) this.h.get(num);
                                                                                                } else {
                                                                                                    x370Var2 = new x370(this, this.f);
                                                                                                    this.h.put(num, x370Var2);
                                                                                                }
                                                                                                x370Var2.a(n570Var);
                                                                                                map = map2;
                                                                                                obwVar = obwVar3;
                                                                                                ln60Var2 = ln60Var;
                                                                                                it2 = it4;
                                                                                                ta40Var = ta40Var;
                                                                                                it3 = it3;
                                                                                                l = l;
                                                                                            }
                                                                                            if (!z2) {
                                                                                                this.g.add(num);
                                                                                            }
                                                                                            map = map2;
                                                                                            obwVar4 = obwVar2;
                                                                                            ln60Var2 = ln60Var;
                                                                                            it2 = it4;
                                                                                            ta40Var = ta40Var;
                                                                                            l = l;
                                                                                        }
                                                                                    }
                                                                                    c360Var4 = c360Var4;
                                                                                    it10 = it;
                                                                                    z6 = false;
                                                                                    obwVar4 = obwVar4;
                                                                                }
                                                                            } else {
                                                                                cursor = cursorQuery;
                                                                            }
                                                                            arrayList.add(uw50Var2);
                                                                        } catch (IOException e8) {
                                                                            cursor = cursorQuery;
                                                                            vy30VarW2.j().h.c("Failed to merge filter. appId", qc60.a2(str4), e8);
                                                                        }
                                                                        try {
                                                                            if (!cursor.moveToNext()) {
                                                                                break;
                                                                            }
                                                                            c360Var4 = c360Var4;
                                                                            cursorQuery = cursor;
                                                                        } catch (SQLiteException e9) {
                                                                            e = e9;
                                                                            cursorQuery = cursor;
                                                                            vy30VarW2.j().h.c("Database error querying filters. appId", qc60.a2(str4), e);
                                                                            map = Collections.EMPTY_MAP;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                        }
                                                                    } catch (SQLiteException e10) {
                                                                        e = e10;
                                                                        c360Var4 = c360Var4;
                                                                        vy30VarW2.j().h.c("Database error querying filters. appId", qc60.a2(str4), e);
                                                                        map = Collections.EMPTY_MAP;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        obwVar4.put(strA2, map);
                                                                        it2 = map.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.getClass();
                                                                            if (this.g.contains(num)) {
                                                                                j().p.a(num, "Skipping failed audience ID");
                                                                            } else {
                                                                                it3 = ((List) map.get(num)).iterator();
                                                                                z2 = true;
                                                                                obwVar = obwVar4;
                                                                                while (true) {
                                                                                    if (!it3.hasNext()) {
                                                                                        map2 = map;
                                                                                        ln60Var = ln60Var2;
                                                                                        obwVar2 = obwVar;
                                                                                        it4 = it2;
                                                                                        ta40Var = ta40Var;
                                                                                        l = l;
                                                                                        break;
                                                                                    }
                                                                                    uw50Var = (uw50) it3.next();
                                                                                    str2 = this.f;
                                                                                    n570Var = new n570((byte) 0);
                                                                                    n570Var.f = uw50Var;
                                                                                    Long l5 = this.i;
                                                                                    map2 = map;
                                                                                    Long l6 = this.j;
                                                                                    iQ = uw50Var.q();
                                                                                    obwVar3 = obwVar;
                                                                                    x370Var = (x370) this.h.get(num);
                                                                                    if (x370Var == null) {
                                                                                        z3 = false;
                                                                                    } else {
                                                                                        z3 = x370Var.d.get(iQ);
                                                                                    }
                                                                                    ay60.a();
                                                                                    boolean z9 = z3;
                                                                                    boolean zE3 = ln60Var2.h.e2(str2, se40.o0);
                                                                                    ln60Var = ln60Var2;
                                                                                    if (uw50Var.x()) {
                                                                                        j = ta40Var.e;
                                                                                    } else {
                                                                                        j = ta40Var.c;
                                                                                    }
                                                                                    it4 = it2;
                                                                                    if (j().c2(2)) {
                                                                                        vd60 vd60Var5 = j().p;
                                                                                        if (uw50Var.z()) {
                                                                                            numValueOf2 = Integer.valueOf(uw50Var.q());
                                                                                        } else {
                                                                                            numValueOf2 = null;
                                                                                        }
                                                                                        vd60Var5.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                                                                        vd60 vd60Var6 = j().p;
                                                                                        pe60VarV1 = V1();
                                                                                        sbN = coi.n("\nevent_filter {\n");
                                                                                        if (uw50Var.z()) {
                                                                                            i = 0;
                                                                                            pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                                                                        } else {
                                                                                            i = 0;
                                                                                        }
                                                                                        pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                                                                        strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                                                                        if (!strI2.isEmpty()) {
                                                                                            pe60.t2(sbN, 0, "filter_type", strI2);
                                                                                        }
                                                                                        if (uw50Var.y()) {
                                                                                            pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                                                                        }
                                                                                        if (uw50Var.m() > 0) {
                                                                                            sbN.append("  filters {\n");
                                                                                            it9 = uw50Var.u().iterator();
                                                                                            while (it9.hasNext()) {
                                                                                                pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                                                                            }
                                                                                        }
                                                                                        z4 = true;
                                                                                        pe60.p2(1, sbN);
                                                                                        sbN.append("}\n}\n");
                                                                                        vd60Var6.a(sbN.toString(), "Filter definition");
                                                                                    } else {
                                                                                        uw50Var = uw50Var;
                                                                                        l = l;
                                                                                        z4 = true;
                                                                                    }
                                                                                    if (!uw50Var.z()) {
                                                                                        vd60 vd60Var7 = j().k;
                                                                                        cd60 cd60VarA4 = qc60.a2(str2);
                                                                                        if (uw50Var.z()) {
                                                                                            numValueOf = Integer.valueOf(uw50Var.q());
                                                                                        } else {
                                                                                            numValueOf = null;
                                                                                        }
                                                                                        vd60Var7.c("Invalid event filter ID. appId, id", cd60VarA4, String.valueOf(numValueOf));
                                                                                        z2 = false;
                                                                                    } else {
                                                                                        vd60 vd60Var8 = j().k;
                                                                                        cd60 cd60VarA5 = qc60.a2(str2);
                                                                                        if (uw50Var.z()) {
                                                                                            numValueOf = Integer.valueOf(uw50Var.q());
                                                                                        } else {
                                                                                            numValueOf = null;
                                                                                        }
                                                                                        vd60Var8.c("Invalid event filter ID. appId, id", cd60VarA5, String.valueOf(numValueOf));
                                                                                        z2 = false;
                                                                                    }
                                                                                    if (z2) {
                                                                                        this.g.add(num);
                                                                                        obwVar2 = obwVar3;
                                                                                        break;
                                                                                    }
                                                                                    if (this.h.containsKey(num)) {
                                                                                        x370Var2 = (x370) this.h.get(num);
                                                                                    } else {
                                                                                        x370Var2 = new x370(this, this.f);
                                                                                        this.h.put(num, x370Var2);
                                                                                    }
                                                                                    x370Var2.a(n570Var);
                                                                                    map = map2;
                                                                                    obwVar = obwVar3;
                                                                                    ln60Var2 = ln60Var;
                                                                                    it2 = it4;
                                                                                    ta40Var = ta40Var;
                                                                                    it3 = it3;
                                                                                    l = l;
                                                                                }
                                                                                if (!z2) {
                                                                                    this.g.add(num);
                                                                                }
                                                                                map = map2;
                                                                                obwVar4 = obwVar2;
                                                                                ln60Var2 = ln60Var;
                                                                                it2 = it4;
                                                                                ta40Var = ta40Var;
                                                                                l = l;
                                                                            }
                                                                        }
                                                                        c360Var4 = c360Var4;
                                                                        it10 = it;
                                                                        z6 = false;
                                                                        obwVar4 = obwVar4;
                                                                    }
                                                                }
                                                                cursor.close();
                                                                map = j52Var3;
                                                            } else {
                                                                try {
                                                                    try {
                                                                        map = Collections.EMPTY_MAP;
                                                                        cursorQuery.close();
                                                                        c360Var2 = c360Var;
                                                                        c360Var4 = c360Var4;
                                                                    } catch (Throwable th5) {
                                                                        th = th5;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        throw th;
                                                                    }
                                                                } catch (SQLiteException e11) {
                                                                    e = e11;
                                                                    c360Var2 = c360Var;
                                                                    c360Var4 = c360Var4;
                                                                    vy30VarW2.j().h.c("Database error querying filters. appId", qc60.a2(str4), e);
                                                                    map = Collections.EMPTY_MAP;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                        }
                                                    } catch (SQLiteException e12) {
                                                        e = e12;
                                                        c360Var2 = c360Var;
                                                    }
                                                } catch (SQLiteException e13) {
                                                    e = e13;
                                                    c360Var2 = c360Var;
                                                    c360Var4 = c360Var4;
                                                    cursorQuery = null;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    cursorQuery = null;
                                                }
                                                obwVar4.put(strA2, map);
                                            } else {
                                                c360Var2 = c360Var;
                                                c360Var4 = c360Var4;
                                            }
                                            it2 = map.keySet().iterator();
                                            while (it2.hasNext()) {
                                                num = (Integer) it2.next();
                                                num.getClass();
                                                if (this.g.contains(num)) {
                                                    j().p.a(num, "Skipping failed audience ID");
                                                } else {
                                                    it3 = ((List) map.get(num)).iterator();
                                                    z2 = true;
                                                    obwVar = obwVar4;
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            map2 = map;
                                                            ln60Var = ln60Var2;
                                                            obwVar2 = obwVar;
                                                            it4 = it2;
                                                            ta40Var = ta40Var;
                                                            l = l;
                                                            break;
                                                        }
                                                        uw50Var = (uw50) it3.next();
                                                        str2 = this.f;
                                                        n570Var = new n570((byte) 0);
                                                        n570Var.f = uw50Var;
                                                        Long l7 = this.i;
                                                        map2 = map;
                                                        Long l8 = this.j;
                                                        iQ = uw50Var.q();
                                                        obwVar3 = obwVar;
                                                        x370Var = (x370) this.h.get(num);
                                                        if (x370Var == null) {
                                                            z3 = false;
                                                        } else {
                                                            z3 = x370Var.d.get(iQ);
                                                        }
                                                        ay60.a();
                                                        boolean z10 = z3;
                                                        boolean zE4 = ln60Var2.h.e2(str2, se40.o0);
                                                        ln60Var = ln60Var2;
                                                        if (uw50Var.x()) {
                                                            j = ta40Var.e;
                                                        } else {
                                                            j = ta40Var.c;
                                                        }
                                                        it4 = it2;
                                                        if (j().c2(2)) {
                                                            vd60 vd60Var9 = j().p;
                                                            if (uw50Var.z()) {
                                                                numValueOf2 = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf2 = null;
                                                            }
                                                            vd60Var9.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                                            vd60 vd60Var10 = j().p;
                                                            pe60VarV1 = V1();
                                                            sbN = coi.n("\nevent_filter {\n");
                                                            if (uw50Var.z()) {
                                                                i = 0;
                                                                pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                                            } else {
                                                                i = 0;
                                                            }
                                                            pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                                            strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                                            if (!strI2.isEmpty()) {
                                                                pe60.t2(sbN, 0, "filter_type", strI2);
                                                            }
                                                            if (uw50Var.y()) {
                                                                pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                                            }
                                                            if (uw50Var.m() > 0) {
                                                                sbN.append("  filters {\n");
                                                                it9 = uw50Var.u().iterator();
                                                                while (it9.hasNext()) {
                                                                    pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                                                }
                                                            }
                                                            z4 = true;
                                                            pe60.p2(1, sbN);
                                                            sbN.append("}\n}\n");
                                                            vd60Var10.a(sbN.toString(), "Filter definition");
                                                        } else {
                                                            uw50Var = uw50Var;
                                                            l = l;
                                                            z4 = true;
                                                        }
                                                        if (!uw50Var.z()) {
                                                            vd60 vd60Var11 = j().k;
                                                            cd60 cd60VarA6 = qc60.a2(str2);
                                                            if (uw50Var.z()) {
                                                                numValueOf = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            vd60Var11.c("Invalid event filter ID. appId, id", cd60VarA6, String.valueOf(numValueOf));
                                                            z2 = false;
                                                        } else {
                                                            vd60 vd60Var12 = j().k;
                                                            cd60 cd60VarA7 = qc60.a2(str2);
                                                            if (uw50Var.z()) {
                                                                numValueOf = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            vd60Var12.c("Invalid event filter ID. appId, id", cd60VarA7, String.valueOf(numValueOf));
                                                            z2 = false;
                                                        }
                                                        if (z2) {
                                                            this.g.add(num);
                                                            obwVar2 = obwVar3;
                                                            break;
                                                        }
                                                        if (this.h.containsKey(num)) {
                                                            x370Var2 = (x370) this.h.get(num);
                                                        } else {
                                                            x370Var2 = new x370(this, this.f);
                                                            this.h.put(num, x370Var2);
                                                        }
                                                        x370Var2.a(n570Var);
                                                        map = map2;
                                                        obwVar = obwVar3;
                                                        ln60Var2 = ln60Var;
                                                        it2 = it4;
                                                        ta40Var = ta40Var;
                                                        it3 = it3;
                                                        l = l;
                                                    }
                                                    if (!z2) {
                                                        this.g.add(num);
                                                    }
                                                    map = map2;
                                                    obwVar4 = obwVar2;
                                                    ln60Var2 = ln60Var;
                                                    it2 = it4;
                                                    ta40Var = ta40Var;
                                                    l = l;
                                                }
                                            }
                                            c360Var4 = c360Var4;
                                        } else {
                                            strA2 = c360Var.A();
                                            map = (Map) obwVar4.get(strA2);
                                            if (map == null) {
                                                vy30VarW2 = W1();
                                                str4 = this.f;
                                                vy30VarW2.Y1();
                                                vy30VarW2.S1();
                                                cn1.u(str4);
                                                cn1.u(strA2);
                                                j52Var3 = new j52(0);
                                                cursorQuery = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str4, strA2}, null, null, null);
                                                if (cursorQuery.moveToFirst()) {
                                                    map = Collections.EMPTY_MAP;
                                                    cursorQuery.close();
                                                    c360Var2 = c360Var;
                                                    c360Var4 = c360Var4;
                                                } else {
                                                    c360Var2 = c360Var;
                                                    while (true) {
                                                        uw50 uw50Var3 = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery.getBlob(1))).d();
                                                        i2 = cursorQuery.getInt(0);
                                                        arrayList = (List) j52Var3.get(Integer.valueOf(i2));
                                                        if (arrayList == null) {
                                                            arrayList = new ArrayList();
                                                            cursor = cursorQuery;
                                                            j52Var3.put(Integer.valueOf(i2), arrayList);
                                                        } else {
                                                            cursor = cursorQuery;
                                                        }
                                                        arrayList.add(uw50Var3);
                                                        if (!cursor.moveToNext()) {
                                                            break;
                                                            break;
                                                        } else {
                                                            c360Var4 = c360Var4;
                                                            cursorQuery = cursor;
                                                        }
                                                    }
                                                    cursor.close();
                                                    map = j52Var3;
                                                }
                                                obwVar4.put(strA2, map);
                                            } else {
                                                c360Var2 = c360Var;
                                                c360Var4 = c360Var4;
                                            }
                                            it2 = map.keySet().iterator();
                                            while (it2.hasNext()) {
                                                num = (Integer) it2.next();
                                                num.getClass();
                                                if (this.g.contains(num)) {
                                                    j().p.a(num, "Skipping failed audience ID");
                                                } else {
                                                    it3 = ((List) map.get(num)).iterator();
                                                    z2 = true;
                                                    obwVar = obwVar4;
                                                    while (true) {
                                                        if (!it3.hasNext()) {
                                                            map2 = map;
                                                            ln60Var = ln60Var2;
                                                            obwVar2 = obwVar;
                                                            it4 = it2;
                                                            ta40Var = ta40Var;
                                                            l = l;
                                                            break;
                                                        }
                                                        uw50Var = (uw50) it3.next();
                                                        str2 = this.f;
                                                        n570Var = new n570((byte) 0);
                                                        n570Var.f = uw50Var;
                                                        Long l9 = this.i;
                                                        map2 = map;
                                                        Long l10 = this.j;
                                                        iQ = uw50Var.q();
                                                        obwVar3 = obwVar;
                                                        x370Var = (x370) this.h.get(num);
                                                        if (x370Var == null) {
                                                            z3 = false;
                                                        } else {
                                                            z3 = x370Var.d.get(iQ);
                                                        }
                                                        ay60.a();
                                                        boolean z11 = z3;
                                                        boolean zE5 = ln60Var2.h.e2(str2, se40.o0);
                                                        ln60Var = ln60Var2;
                                                        if (uw50Var.x()) {
                                                            j = ta40Var.e;
                                                        } else {
                                                            j = ta40Var.c;
                                                        }
                                                        it4 = it2;
                                                        if (j().c2(2)) {
                                                            vd60 vd60Var13 = j().p;
                                                            if (uw50Var.z()) {
                                                                numValueOf2 = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf2 = null;
                                                            }
                                                            vd60Var13.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                                            vd60 vd60Var14 = j().p;
                                                            pe60VarV1 = V1();
                                                            sbN = coi.n("\nevent_filter {\n");
                                                            if (uw50Var.z()) {
                                                                i = 0;
                                                                pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                                            } else {
                                                                i = 0;
                                                            }
                                                            pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                                            strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                                            if (!strI2.isEmpty()) {
                                                                pe60.t2(sbN, 0, "filter_type", strI2);
                                                            }
                                                            if (uw50Var.y()) {
                                                                pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                                            }
                                                            if (uw50Var.m() > 0) {
                                                                sbN.append("  filters {\n");
                                                                it9 = uw50Var.u().iterator();
                                                                while (it9.hasNext()) {
                                                                    pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                                                }
                                                            }
                                                            z4 = true;
                                                            pe60.p2(1, sbN);
                                                            sbN.append("}\n}\n");
                                                            vd60Var14.a(sbN.toString(), "Filter definition");
                                                        } else {
                                                            uw50Var = uw50Var;
                                                            l = l;
                                                            z4 = true;
                                                        }
                                                        if (!uw50Var.z()) {
                                                            vd60 vd60Var15 = j().k;
                                                            cd60 cd60VarA8 = qc60.a2(str2);
                                                            if (uw50Var.z()) {
                                                                numValueOf = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            vd60Var15.c("Invalid event filter ID. appId, id", cd60VarA8, String.valueOf(numValueOf));
                                                            z2 = false;
                                                        } else {
                                                            vd60 vd60Var16 = j().k;
                                                            cd60 cd60VarA9 = qc60.a2(str2);
                                                            if (uw50Var.z()) {
                                                                numValueOf = Integer.valueOf(uw50Var.q());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            vd60Var16.c("Invalid event filter ID. appId, id", cd60VarA9, String.valueOf(numValueOf));
                                                            z2 = false;
                                                        }
                                                        if (z2) {
                                                            this.g.add(num);
                                                            obwVar2 = obwVar3;
                                                            break;
                                                        }
                                                        if (this.h.containsKey(num)) {
                                                            x370Var2 = (x370) this.h.get(num);
                                                        } else {
                                                            x370Var2 = new x370(this, this.f);
                                                            this.h.put(num, x370Var2);
                                                        }
                                                        x370Var2.a(n570Var);
                                                        map = map2;
                                                        obwVar = obwVar3;
                                                        ln60Var2 = ln60Var;
                                                        it2 = it4;
                                                        ta40Var = ta40Var;
                                                        it3 = it3;
                                                        l = l;
                                                    }
                                                    if (!z2) {
                                                        this.g.add(num);
                                                    }
                                                    map = map2;
                                                    obwVar4 = obwVar2;
                                                    ln60Var2 = ln60Var;
                                                    it2 = it4;
                                                    ta40Var = ta40Var;
                                                    l = l;
                                                }
                                            }
                                            c360Var4 = c360Var4;
                                        }
                                    }
                                    it10 = it;
                                    z6 = false;
                                    obwVar4 = obwVar4;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                cursor2 = null;
                            }
                        } catch (SQLiteException e14) {
                            e = e14;
                            it = it10;
                        }
                        pairCreate = null;
                        if (pairCreate != null) {
                        }
                        j().i.c("Extra parameter without existing main event. eventName, eventId", str6, l2);
                        c360Var4 = c360Var3;
                    } else {
                        it = it10;
                    }
                    c360 c360Var6 = c360Var4;
                    long j3 = jLongValue - 1;
                    if (j3 <= 0) {
                        vy30 vy30VarW4 = W1();
                        vy30VarW4.S1();
                        vy30VarW4.j().p.a(str5, "Clearing complex main event info. appId");
                        try {
                            vy30VarW4.a2().execSQL("delete from main_event_params where app_id=?", new String[]{str5});
                        } catch (SQLiteException e15) {
                            vy30VarW4.j().h.a(e15, "Error clearing complex main event");
                        }
                    } else {
                        W1().r2(str5, l2, j3, c360Var6);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (f360 f360Var2 : c360Var6.B()) {
                        V1();
                        if (pe60.n2(c360Var5, f360Var2.B()) == null) {
                            arrayList2.add(f360Var2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        j().i.a(str6, "No unique parameters in main event. eventName");
                        iterable2 = ks60VarB;
                    } else {
                        arrayList2.addAll(ks60VarB);
                        iterable2 = arrayList2;
                    }
                    strA3 = str6;
                    c360Var5 = c360Var5;
                    jLongValue = j3;
                    c360Var4 = c360Var6;
                    iterable = iterable2;
                }
                c360Var = null;
                if (c360Var != null) {
                    vy30VarW1 = W1();
                    str = this.f;
                    strA = c360Var.A();
                    ta40VarQ2 = vy30VarW1.Q2("events", str, c360Var5.A());
                    if (ta40VarQ2 == null) {
                        vy30VarW1.j().k.c("Event aggregate wasn't created during raw event logging. appId, event", qc60.a2(str), ((ln60) vy30VarW1.c).n.c(strA));
                        ta40Var = new ta40(str, c360Var5.A(), 1L, 1L, 1L, c360Var5.y(), 0L, null, null, null, null);
                    } else {
                        ta40Var = new ta40(ta40VarQ2.a, ta40VarQ2.b, ta40VarQ2.c + 1, ta40VarQ2.d + 1, ta40VarQ2.e + 1, ta40VarQ2.f, ta40VarQ2.g, ta40VarQ2.h, ta40VarQ2.i, ta40VarQ2.j, ta40VarQ2.k);
                    }
                    W1().t2("events", ta40Var);
                    iw60.a();
                    wu30Var = ln60Var2.h;
                    o960Var = ln60Var2.n;
                    if (wu30Var.e2(null, se40.X0) || !z) {
                        strA2 = c360Var.A();
                        map = (Map) obwVar4.get(strA2);
                        if (map == null) {
                            vy30VarW2 = W1();
                            str4 = this.f;
                            vy30VarW2.Y1();
                            vy30VarW2.S1();
                            cn1.u(str4);
                            cn1.u(strA2);
                            j52Var3 = new j52(0);
                            cursorQuery = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str4, strA2}, null, null, null);
                            if (cursorQuery.moveToFirst()) {
                                map = Collections.EMPTY_MAP;
                                cursorQuery.close();
                                c360Var2 = c360Var;
                                c360Var4 = c360Var4;
                            } else {
                                c360Var2 = c360Var;
                                while (true) {
                                    uw50 uw50Var4 = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery.getBlob(1))).d();
                                    i2 = cursorQuery.getInt(0);
                                    arrayList = (List) j52Var3.get(Integer.valueOf(i2));
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        cursor = cursorQuery;
                                        j52Var3.put(Integer.valueOf(i2), arrayList);
                                    } else {
                                        cursor = cursorQuery;
                                    }
                                    arrayList.add(uw50Var4);
                                    if (!cursor.moveToNext()) {
                                        break;
                                        break;
                                    } else {
                                        c360Var4 = c360Var4;
                                        cursorQuery = cursor;
                                    }
                                }
                                cursor.close();
                                map = j52Var3;
                            }
                            obwVar4.put(strA2, map);
                        } else {
                            c360Var2 = c360Var;
                            c360Var4 = c360Var4;
                        }
                        it2 = map.keySet().iterator();
                        while (it2.hasNext()) {
                            num = (Integer) it2.next();
                            num.getClass();
                            if (this.g.contains(num)) {
                                j().p.a(num, "Skipping failed audience ID");
                            } else {
                                it3 = ((List) map.get(num)).iterator();
                                z2 = true;
                                obwVar = obwVar4;
                                while (true) {
                                    if (!it3.hasNext()) {
                                        map2 = map;
                                        ln60Var = ln60Var2;
                                        obwVar2 = obwVar;
                                        it4 = it2;
                                        ta40Var = ta40Var;
                                        l = l;
                                        break;
                                    }
                                    uw50Var = (uw50) it3.next();
                                    str2 = this.f;
                                    n570Var = new n570((byte) 0);
                                    n570Var.f = uw50Var;
                                    Long l11 = this.i;
                                    map2 = map;
                                    Long l12 = this.j;
                                    iQ = uw50Var.q();
                                    obwVar3 = obwVar;
                                    x370Var = (x370) this.h.get(num);
                                    if (x370Var == null) {
                                        z3 = false;
                                    } else {
                                        z3 = x370Var.d.get(iQ);
                                    }
                                    ay60.a();
                                    boolean z12 = z3;
                                    boolean zE6 = ln60Var2.h.e2(str2, se40.o0);
                                    ln60Var = ln60Var2;
                                    if (uw50Var.x()) {
                                        j = ta40Var.e;
                                    } else {
                                        j = ta40Var.c;
                                    }
                                    it4 = it2;
                                    if (j().c2(2)) {
                                        vd60 vd60Var17 = j().p;
                                        if (uw50Var.z()) {
                                            numValueOf2 = Integer.valueOf(uw50Var.q());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        vd60Var17.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                        vd60 vd60Var18 = j().p;
                                        pe60VarV1 = V1();
                                        sbN = coi.n("\nevent_filter {\n");
                                        if (uw50Var.z()) {
                                            i = 0;
                                            pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                        } else {
                                            i = 0;
                                        }
                                        pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                        strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                        if (!strI2.isEmpty()) {
                                            pe60.t2(sbN, 0, "filter_type", strI2);
                                        }
                                        if (uw50Var.y()) {
                                            pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                        }
                                        if (uw50Var.m() > 0) {
                                            sbN.append("  filters {\n");
                                            it9 = uw50Var.u().iterator();
                                            while (it9.hasNext()) {
                                                pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                            }
                                        }
                                        z4 = true;
                                        pe60.p2(1, sbN);
                                        sbN.append("}\n}\n");
                                        vd60Var18.a(sbN.toString(), "Filter definition");
                                    } else {
                                        uw50Var = uw50Var;
                                        l = l;
                                        z4 = true;
                                    }
                                    if (!uw50Var.z() && uw50Var.q() <= 256) {
                                        boolean z13 = (uw50Var.v() || uw50Var.w() || uw50Var.x()) ? z4 : false;
                                        if (!z12 || z13) {
                                            String strA4 = c360Var2.A();
                                            if (!uw50Var.y()) {
                                                hashSet = new HashSet();
                                                it5 = uw50Var.u().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        j52Var = new j52(0);
                                                        it6 = c360Var2.B().iterator();
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                it7 = uw50Var.u().iterator();
                                                                while (true) {
                                                                    if (it7.hasNext()) {
                                                                        bool = Boolean.TRUE;
                                                                        break;
                                                                    }
                                                                    ww50Var = (ww50) it7.next();
                                                                    if (ww50Var.s()) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    strQ = ww50Var.q();
                                                                    if (strQ.isEmpty()) {
                                                                        j().k.a(o960Var.c(strA4), "Event has empty param name. event");
                                                                    } else {
                                                                        obj = j52Var.get(strQ);
                                                                        if (obj instanceof Long) {
                                                                            if (!ww50Var.t()) {
                                                                                boolH = wis.h(new BigDecimal(((Long) obj).longValue()), ww50Var.o(), 0.0d);
                                                                                if (boolH == null) {
                                                                                    if (boolH.booleanValue() == z5) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                j().k.c("No number filter for long param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                        } else if (obj instanceof Double) {
                                                                            if (!ww50Var.t()) {
                                                                                double dDoubleValue = ((Double) obj).doubleValue();
                                                                                boolH2 = wis.h(new BigDecimal(dDoubleValue), ww50Var.o(), Math.ulp(dDoubleValue));
                                                                                if (boolH2 == null) {
                                                                                    if (boolH2.booleanValue() == z5) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                j().k.c("No number filter for double param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                        } else if (obj instanceof String) {
                                                                            if (ww50Var.v()) {
                                                                                boolH3 = wis.g((String) obj, ww50Var.p(), j());
                                                                                it8 = it7;
                                                                                j52Var2 = j52Var;
                                                                                j2 = 0;
                                                                            } else if (ww50Var.t()) {
                                                                                str3 = (String) obj;
                                                                                if (pe60.G2(str3)) {
                                                                                    zw50VarO = ww50Var.o();
                                                                                    if (pe60.G2(str3)) {
                                                                                        it8 = it7;
                                                                                        j52Var2 = j52Var;
                                                                                        j2 = 0;
                                                                                        boolH3 = wis.h(new BigDecimal(str3), zw50VarO, 0.0d);
                                                                                    } else {
                                                                                        it8 = it7;
                                                                                        j52Var2 = j52Var;
                                                                                        j2 = 0;
                                                                                        boolH3 = null;
                                                                                    }
                                                                                } else {
                                                                                    j().k.c("Invalid param value for number filter. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                                }
                                                                            } else {
                                                                                j().k.c("No filter for String param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                            if (boolH3 == null) {
                                                                                if (boolH3.booleanValue() == z5) {
                                                                                    bool = Boolean.FALSE;
                                                                                    break;
                                                                                } else {
                                                                                    j52Var = j52Var2;
                                                                                    it7 = it8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (obj == null) {
                                                                                j().p.c("Missing param for filter. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                            j().k.c("Unknown param type. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                f360Var = (f360) it6.next();
                                                                if (!hashSet.contains(f360Var.B())) {
                                                                    if (f360Var.G()) {
                                                                        String strB = f360Var.B();
                                                                        if (f360Var.G()) {
                                                                            lValueOf = Long.valueOf(f360Var.y());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        j52Var.put(strB, lValueOf);
                                                                    } else if (f360Var.E()) {
                                                                        String strB2 = f360Var.B();
                                                                        if (f360Var.E()) {
                                                                            dValueOf = Double.valueOf(f360Var.m());
                                                                        } else {
                                                                            dValueOf = null;
                                                                        }
                                                                        j52Var.put(strB2, dValueOf);
                                                                    } else if (f360Var.I()) {
                                                                        j52Var.put(f360Var.B(), f360Var.C());
                                                                    } else {
                                                                        j().k.c("Unknown value for param. event, param", o960Var.c(strA4), o960Var.f(f360Var.B()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        ww50Var2 = (ww50) it5.next();
                                                        if (ww50Var2.q().isEmpty()) {
                                                            j().k.a(o960Var.c(strA4), "null or empty param name in filter. event");
                                                        } else {
                                                            hashSet.add(ww50Var2.q());
                                                        }
                                                    }
                                                    bool = null;
                                                    break;
                                                }
                                            }
                                            try {
                                                boolH4 = wis.h(new BigDecimal(j), uw50Var.s(), 0.0d);
                                            } catch (NumberFormatException unused) {
                                                boolH4 = null;
                                            }
                                            if (boolH4 == null) {
                                                bool = null;
                                                break;
                                            }
                                            if (boolH4.booleanValue()) {
                                                hashSet = new HashSet();
                                                it5 = uw50Var.u().iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        j52Var = new j52(0);
                                                        it6 = c360Var2.B().iterator();
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                it7 = uw50Var.u().iterator();
                                                                while (true) {
                                                                    if (it7.hasNext()) {
                                                                        bool = Boolean.TRUE;
                                                                        break;
                                                                    }
                                                                    ww50Var = (ww50) it7.next();
                                                                    if (ww50Var.s() || !ww50Var.r()) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = true;
                                                                    }
                                                                    strQ = ww50Var.q();
                                                                    if (strQ.isEmpty()) {
                                                                        j().k.a(o960Var.c(strA4), "Event has empty param name. event");
                                                                    } else {
                                                                        obj = j52Var.get(strQ);
                                                                        if (obj instanceof Long) {
                                                                            if (!ww50Var.t()) {
                                                                                try {
                                                                                    boolH = wis.h(new BigDecimal(((Long) obj).longValue()), ww50Var.o(), 0.0d);
                                                                                } catch (NumberFormatException unused2) {
                                                                                    boolH = null;
                                                                                }
                                                                                if (boolH == null) {
                                                                                    if (boolH.booleanValue() == z5) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                j().k.c("No number filter for long param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                        } else if (obj instanceof Double) {
                                                                            if (!ww50Var.t()) {
                                                                                double dDoubleValue2 = ((Double) obj).doubleValue();
                                                                                try {
                                                                                    boolH2 = wis.h(new BigDecimal(dDoubleValue2), ww50Var.o(), Math.ulp(dDoubleValue2));
                                                                                } catch (NumberFormatException unused3) {
                                                                                    boolH2 = null;
                                                                                }
                                                                                if (boolH2 == null) {
                                                                                    if (boolH2.booleanValue() == z5) {
                                                                                        bool = Boolean.FALSE;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                j().k.c("No number filter for double param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                        } else if (obj instanceof String) {
                                                                            if (ww50Var.v()) {
                                                                                boolH3 = wis.g((String) obj, ww50Var.p(), j());
                                                                                it8 = it7;
                                                                                j52Var2 = j52Var;
                                                                                j2 = 0;
                                                                            } else if (ww50Var.t()) {
                                                                                str3 = (String) obj;
                                                                                if (pe60.G2(str3)) {
                                                                                    zw50VarO = ww50Var.o();
                                                                                    if (pe60.G2(str3)) {
                                                                                        it8 = it7;
                                                                                        j52Var2 = j52Var;
                                                                                        j2 = 0;
                                                                                        boolH3 = null;
                                                                                    } else {
                                                                                        try {
                                                                                            it8 = it7;
                                                                                            j52Var2 = j52Var;
                                                                                            j2 = 0;
                                                                                            try {
                                                                                                boolH3 = wis.h(new BigDecimal(str3), zw50VarO, 0.0d);
                                                                                            } catch (NumberFormatException unused4) {
                                                                                                boolH3 = null;
                                                                                            }
                                                                                        } catch (NumberFormatException unused5) {
                                                                                            it8 = it7;
                                                                                            j52Var2 = j52Var;
                                                                                            j2 = 0;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    j().k.c("Invalid param value for number filter. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                                }
                                                                            } else {
                                                                                j().k.c("No filter for String param. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                            }
                                                                            if (boolH3 == null) {
                                                                                if (boolH3.booleanValue() == z5) {
                                                                                    bool = Boolean.FALSE;
                                                                                    break;
                                                                                } else {
                                                                                    j52Var = j52Var2;
                                                                                    it7 = it8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (obj == null) {
                                                                                j().p.c("Missing param for filter. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                                bool = Boolean.FALSE;
                                                                                break;
                                                                            }
                                                                            j().k.c("Unknown param type. event, param", o960Var.c(strA4), o960Var.f(strQ));
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                f360Var = (f360) it6.next();
                                                                if (!hashSet.contains(f360Var.B())) {
                                                                    if (f360Var.G()) {
                                                                        String strB3 = f360Var.B();
                                                                        if (f360Var.G()) {
                                                                            lValueOf = Long.valueOf(f360Var.y());
                                                                        } else {
                                                                            lValueOf = null;
                                                                        }
                                                                        j52Var.put(strB3, lValueOf);
                                                                    } else if (f360Var.E()) {
                                                                        String strB4 = f360Var.B();
                                                                        if (f360Var.E()) {
                                                                            dValueOf = Double.valueOf(f360Var.m());
                                                                        } else {
                                                                            dValueOf = null;
                                                                        }
                                                                        j52Var.put(strB4, dValueOf);
                                                                    } else if (f360Var.I()) {
                                                                        j52Var.put(f360Var.B(), f360Var.C());
                                                                    } else {
                                                                        j().k.c("Unknown value for param. event, param", o960Var.c(strA4), o960Var.f(f360Var.B()));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        ww50Var2 = (ww50) it5.next();
                                                        if (ww50Var2.q().isEmpty()) {
                                                            j().k.a(o960Var.c(strA4), "null or empty param name in filter. event");
                                                        } else {
                                                            hashSet.add(ww50Var2.q());
                                                        }
                                                    }
                                                    bool = null;
                                                    break;
                                                }
                                            }
                                            bool = Boolean.FALSE;
                                            j().p.a(bool == null ? "null" : bool, "Event filter result");
                                            if (bool != null) {
                                                Boolean bool2 = Boolean.TRUE;
                                                n570Var.a = bool2;
                                                if (bool.booleanValue()) {
                                                    n570Var.b = bool2;
                                                    if (z13 && c360Var2.E()) {
                                                        Long lValueOf2 = Long.valueOf(c360Var2.y());
                                                        if (uw50Var.w()) {
                                                            if (!zE6 || !uw50Var.y()) {
                                                                l11 = lValueOf2;
                                                            }
                                                            n570Var.d = l11;
                                                        } else {
                                                            if (zE6 && uw50Var.y()) {
                                                                lValueOf2 = l12;
                                                            }
                                                            n570Var.c = lValueOf2;
                                                        }
                                                    }
                                                }
                                                z2 = true;
                                            }
                                        } else {
                                            j().p.c("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", num, uw50Var.z() ? Integer.valueOf(uw50Var.q()) : null);
                                            z2 = z4;
                                        }
                                        if (z2) {
                                            this.g.add(num);
                                            obwVar2 = obwVar3;
                                            break;
                                        }
                                        if (this.h.containsKey(num)) {
                                            x370Var2 = (x370) this.h.get(num);
                                        } else {
                                            x370Var2 = new x370(this, this.f);
                                            this.h.put(num, x370Var2);
                                        }
                                        x370Var2.a(n570Var);
                                        map = map2;
                                        obwVar = obwVar3;
                                        ln60Var2 = ln60Var;
                                        it2 = it4;
                                        ta40Var = ta40Var;
                                        it3 = it3;
                                        l = l;
                                    } else {
                                        vd60 vd60Var19 = j().k;
                                        cd60 cd60VarA10 = qc60.a2(str2);
                                        if (uw50Var.z()) {
                                            numValueOf = Integer.valueOf(uw50Var.q());
                                        } else {
                                            numValueOf = null;
                                        }
                                        vd60Var19.c("Invalid event filter ID. appId, id", cd60VarA10, String.valueOf(numValueOf));
                                    }
                                    z2 = false;
                                    if (z2) {
                                        this.g.add(num);
                                        obwVar2 = obwVar3;
                                        break;
                                    }
                                    if (this.h.containsKey(num)) {
                                        x370Var2 = (x370) this.h.get(num);
                                    } else {
                                        x370Var2 = new x370(this, this.f);
                                        this.h.put(num, x370Var2);
                                    }
                                    x370Var2.a(n570Var);
                                    map = map2;
                                    obwVar = obwVar3;
                                    ln60Var2 = ln60Var;
                                    it2 = it4;
                                    ta40Var = ta40Var;
                                    it3 = it3;
                                    l = l;
                                }
                                if (!z2) {
                                    this.g.add(num);
                                }
                                map = map2;
                                obwVar4 = obwVar2;
                                ln60Var2 = ln60Var;
                                it2 = it4;
                                ta40Var = ta40Var;
                                l = l;
                            }
                        }
                        c360Var4 = c360Var4;
                    }
                }
                it10 = it;
                z6 = false;
                obwVar4 = obwVar4;
            } else {
                it = it10;
                c360 c360Var7 = c360Var4;
                if (z7) {
                    V1();
                    Serializable serializableF2 = pe60.F2(c360Var5, "_epc");
                    long jLongValue2 = ((Long) (serializableF2 != null ? serializableF2 : 0L)).longValue();
                    if (jLongValue2 <= 0) {
                        j().i.a(strA3, "Complex event with zero extra param count. eventName");
                        c360Var5 = c360Var5;
                    } else {
                        vy30 vy30VarW5 = W1();
                        cn1.x(l2);
                        vy30VarW5.r2(str5, l2, jLongValue2, c360Var5);
                        c360Var5 = c360Var5;
                    }
                    c360Var4 = c360Var5;
                    l = l2;
                    jLongValue = jLongValue2;
                } else {
                    c360Var5 = c360Var5;
                    c360Var4 = c360Var7;
                }
                iterable = ks60VarB;
            }
            b360 b360Var = (b360) c360Var5.i();
            b360Var.e();
            c360.t((c360) b360Var.c, strA3);
            b360Var.e();
            c360.q((c360) b360Var.c);
            b360Var.e();
            c360.s((c360) b360Var.c, iterable);
            c360Var = (c360) b360Var.d();
            if (c360Var != null) {
                vy30VarW1 = W1();
                str = this.f;
                strA = c360Var.A();
                ta40VarQ2 = vy30VarW1.Q2("events", str, c360Var5.A());
                if (ta40VarQ2 == null) {
                    vy30VarW1.j().k.c("Event aggregate wasn't created during raw event logging. appId, event", qc60.a2(str), ((ln60) vy30VarW1.c).n.c(strA));
                    ta40Var = new ta40(str, c360Var5.A(), 1L, 1L, 1L, c360Var5.y(), 0L, null, null, null, null);
                } else {
                    ta40Var = new ta40(ta40VarQ2.a, ta40VarQ2.b, ta40VarQ2.c + 1, ta40VarQ2.d + 1, ta40VarQ2.e + 1, ta40VarQ2.f, ta40VarQ2.g, ta40VarQ2.h, ta40VarQ2.i, ta40VarQ2.j, ta40VarQ2.k);
                }
                W1().t2("events", ta40Var);
                iw60.a();
                wu30Var = ln60Var2.h;
                o960Var = ln60Var2.n;
                if (wu30Var.e2(null, se40.X0)) {
                    strA2 = c360Var.A();
                    map = (Map) obwVar4.get(strA2);
                    if (map == null) {
                        vy30VarW2 = W1();
                        str4 = this.f;
                        vy30VarW2.Y1();
                        vy30VarW2.S1();
                        cn1.u(str4);
                        cn1.u(strA2);
                        j52Var3 = new j52(0);
                        cursorQuery = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str4, strA2}, null, null, null);
                        if (cursorQuery.moveToFirst()) {
                            map = Collections.EMPTY_MAP;
                            cursorQuery.close();
                            c360Var2 = c360Var;
                            c360Var4 = c360Var4;
                        } else {
                            c360Var2 = c360Var;
                            while (true) {
                                uw50 uw50Var5 = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery.getBlob(1))).d();
                                i2 = cursorQuery.getInt(0);
                                arrayList = (List) j52Var3.get(Integer.valueOf(i2));
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    cursor = cursorQuery;
                                    j52Var3.put(Integer.valueOf(i2), arrayList);
                                } else {
                                    cursor = cursorQuery;
                                }
                                arrayList.add(uw50Var5);
                                if (!cursor.moveToNext()) {
                                    break;
                                    break;
                                } else {
                                    c360Var4 = c360Var4;
                                    cursorQuery = cursor;
                                }
                            }
                            cursor.close();
                            map = j52Var3;
                        }
                        obwVar4.put(strA2, map);
                    } else {
                        c360Var2 = c360Var;
                        c360Var4 = c360Var4;
                    }
                    it2 = map.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.getClass();
                        if (this.g.contains(num)) {
                            j().p.a(num, "Skipping failed audience ID");
                        } else {
                            it3 = ((List) map.get(num)).iterator();
                            z2 = true;
                            obwVar = obwVar4;
                            while (true) {
                                if (!it3.hasNext()) {
                                    map2 = map;
                                    ln60Var = ln60Var2;
                                    obwVar2 = obwVar;
                                    it4 = it2;
                                    ta40Var = ta40Var;
                                    l = l;
                                    break;
                                }
                                uw50Var = (uw50) it3.next();
                                str2 = this.f;
                                n570Var = new n570((byte) 0);
                                n570Var.f = uw50Var;
                                Long l13 = this.i;
                                map2 = map;
                                Long l14 = this.j;
                                iQ = uw50Var.q();
                                obwVar3 = obwVar;
                                x370Var = (x370) this.h.get(num);
                                if (x370Var == null) {
                                    z3 = false;
                                } else {
                                    z3 = x370Var.d.get(iQ);
                                }
                                ay60.a();
                                boolean z14 = z3;
                                boolean zE7 = ln60Var2.h.e2(str2, se40.o0);
                                ln60Var = ln60Var2;
                                if (uw50Var.x()) {
                                    j = ta40Var.e;
                                } else {
                                    j = ta40Var.c;
                                }
                                it4 = it2;
                                if (j().c2(2)) {
                                    vd60 vd60Var110 = j().p;
                                    if (uw50Var.z()) {
                                        numValueOf2 = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    vd60Var110.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                    vd60 vd60Var111 = j().p;
                                    pe60VarV1 = V1();
                                    sbN = coi.n("\nevent_filter {\n");
                                    if (uw50Var.z()) {
                                        i = 0;
                                        pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                    } else {
                                        i = 0;
                                    }
                                    pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                    strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                    if (!strI2.isEmpty()) {
                                        pe60.t2(sbN, 0, "filter_type", strI2);
                                    }
                                    if (uw50Var.y()) {
                                        pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                    }
                                    if (uw50Var.m() > 0) {
                                        sbN.append("  filters {\n");
                                        it9 = uw50Var.u().iterator();
                                        while (it9.hasNext()) {
                                            pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                        }
                                    }
                                    z4 = true;
                                    pe60.p2(1, sbN);
                                    sbN.append("}\n}\n");
                                    vd60Var111.a(sbN.toString(), "Filter definition");
                                } else {
                                    uw50Var = uw50Var;
                                    l = l;
                                    z4 = true;
                                }
                                if (!uw50Var.z()) {
                                    vd60 vd60Var112 = j().k;
                                    cd60 cd60VarA11 = qc60.a2(str2);
                                    if (uw50Var.z()) {
                                        numValueOf = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf = null;
                                    }
                                    vd60Var112.c("Invalid event filter ID. appId, id", cd60VarA11, String.valueOf(numValueOf));
                                    z2 = false;
                                } else {
                                    vd60 vd60Var113 = j().k;
                                    cd60 cd60VarA12 = qc60.a2(str2);
                                    if (uw50Var.z()) {
                                        numValueOf = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf = null;
                                    }
                                    vd60Var113.c("Invalid event filter ID. appId, id", cd60VarA12, String.valueOf(numValueOf));
                                    z2 = false;
                                }
                                if (z2) {
                                    this.g.add(num);
                                    obwVar2 = obwVar3;
                                    break;
                                }
                                if (this.h.containsKey(num)) {
                                    x370Var2 = (x370) this.h.get(num);
                                } else {
                                    x370Var2 = new x370(this, this.f);
                                    this.h.put(num, x370Var2);
                                }
                                x370Var2.a(n570Var);
                                map = map2;
                                obwVar = obwVar3;
                                ln60Var2 = ln60Var;
                                it2 = it4;
                                ta40Var = ta40Var;
                                it3 = it3;
                                l = l;
                            }
                            if (!z2) {
                                this.g.add(num);
                            }
                            map = map2;
                            obwVar4 = obwVar2;
                            ln60Var2 = ln60Var;
                            it2 = it4;
                            ta40Var = ta40Var;
                            l = l;
                        }
                    }
                    c360Var4 = c360Var4;
                } else {
                    strA2 = c360Var.A();
                    map = (Map) obwVar4.get(strA2);
                    if (map == null) {
                        vy30VarW2 = W1();
                        str4 = this.f;
                        vy30VarW2.Y1();
                        vy30VarW2.S1();
                        cn1.u(str4);
                        cn1.u(strA2);
                        j52Var3 = new j52(0);
                        cursorQuery = vy30VarW2.a2().query("event_filters", new String[]{"audience_id", "data"}, "app_id=? AND event_name=?", new String[]{str4, strA2}, null, null, null);
                        if (cursorQuery.moveToFirst()) {
                            map = Collections.EMPTY_MAP;
                            cursorQuery.close();
                            c360Var2 = c360Var;
                            c360Var4 = c360Var4;
                        } else {
                            c360Var2 = c360Var;
                            while (true) {
                                uw50 uw50Var6 = (uw50) ((tw50) pe60.o2(uw50.r(), cursorQuery.getBlob(1))).d();
                                i2 = cursorQuery.getInt(0);
                                arrayList = (List) j52Var3.get(Integer.valueOf(i2));
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    cursor = cursorQuery;
                                    j52Var3.put(Integer.valueOf(i2), arrayList);
                                } else {
                                    cursor = cursorQuery;
                                }
                                arrayList.add(uw50Var6);
                                if (!cursor.moveToNext()) {
                                    break;
                                    break;
                                } else {
                                    c360Var4 = c360Var4;
                                    cursorQuery = cursor;
                                }
                            }
                            cursor.close();
                            map = j52Var3;
                        }
                        obwVar4.put(strA2, map);
                    } else {
                        c360Var2 = c360Var;
                        c360Var4 = c360Var4;
                    }
                    it2 = map.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.getClass();
                        if (this.g.contains(num)) {
                            j().p.a(num, "Skipping failed audience ID");
                        } else {
                            it3 = ((List) map.get(num)).iterator();
                            z2 = true;
                            obwVar = obwVar4;
                            while (true) {
                                if (!it3.hasNext()) {
                                    map2 = map;
                                    ln60Var = ln60Var2;
                                    obwVar2 = obwVar;
                                    it4 = it2;
                                    ta40Var = ta40Var;
                                    l = l;
                                    break;
                                }
                                uw50Var = (uw50) it3.next();
                                str2 = this.f;
                                n570Var = new n570((byte) 0);
                                n570Var.f = uw50Var;
                                Long l15 = this.i;
                                map2 = map;
                                Long l16 = this.j;
                                iQ = uw50Var.q();
                                obwVar3 = obwVar;
                                x370Var = (x370) this.h.get(num);
                                if (x370Var == null) {
                                    z3 = false;
                                } else {
                                    z3 = x370Var.d.get(iQ);
                                }
                                ay60.a();
                                boolean z15 = z3;
                                boolean zE8 = ln60Var2.h.e2(str2, se40.o0);
                                ln60Var = ln60Var2;
                                if (uw50Var.x()) {
                                    j = ta40Var.e;
                                } else {
                                    j = ta40Var.c;
                                }
                                it4 = it2;
                                if (j().c2(2)) {
                                    vd60 vd60Var114 = j().p;
                                    if (uw50Var.z()) {
                                        numValueOf2 = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    vd60Var114.d("Evaluating filter. audience, filter, event", num, numValueOf2, o960Var.c(uw50Var.t()));
                                    vd60 vd60Var115 = j().p;
                                    pe60VarV1 = V1();
                                    sbN = coi.n("\nevent_filter {\n");
                                    if (uw50Var.z()) {
                                        i = 0;
                                        pe60.t2(sbN, 0, "filter_id", Integer.valueOf(uw50Var.q()));
                                    } else {
                                        i = 0;
                                    }
                                    pe60.t2(sbN, i, "event_name", ((ln60) pe60VarV1.c).n.c(uw50Var.t()));
                                    strI2 = pe60.i2(uw50Var.v(), uw50Var.w(), uw50Var.x());
                                    if (!strI2.isEmpty()) {
                                        pe60.t2(sbN, 0, "filter_type", strI2);
                                    }
                                    if (uw50Var.y()) {
                                        pe60.u2(sbN, 1, "event_count_filter", uw50Var.s());
                                    }
                                    if (uw50Var.m() > 0) {
                                        sbN.append("  filters {\n");
                                        it9 = uw50Var.u().iterator();
                                        while (it9.hasNext()) {
                                            pe60VarV1.v2(sbN, 2, (ww50) it9.next());
                                        }
                                    }
                                    z4 = true;
                                    pe60.p2(1, sbN);
                                    sbN.append("}\n}\n");
                                    vd60Var115.a(sbN.toString(), "Filter definition");
                                } else {
                                    uw50Var = uw50Var;
                                    l = l;
                                    z4 = true;
                                }
                                if (!uw50Var.z()) {
                                    vd60 vd60Var116 = j().k;
                                    cd60 cd60VarA13 = qc60.a2(str2);
                                    if (uw50Var.z()) {
                                        numValueOf = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf = null;
                                    }
                                    vd60Var116.c("Invalid event filter ID. appId, id", cd60VarA13, String.valueOf(numValueOf));
                                    z2 = false;
                                } else {
                                    vd60 vd60Var117 = j().k;
                                    cd60 cd60VarA14 = qc60.a2(str2);
                                    if (uw50Var.z()) {
                                        numValueOf = Integer.valueOf(uw50Var.q());
                                    } else {
                                        numValueOf = null;
                                    }
                                    vd60Var117.c("Invalid event filter ID. appId, id", cd60VarA14, String.valueOf(numValueOf));
                                    z2 = false;
                                }
                                if (z2) {
                                    this.g.add(num);
                                    obwVar2 = obwVar3;
                                    break;
                                }
                                if (this.h.containsKey(num)) {
                                    x370Var2 = (x370) this.h.get(num);
                                } else {
                                    x370Var2 = new x370(this, this.f);
                                    this.h.put(num, x370Var2);
                                }
                                x370Var2.a(n570Var);
                                map = map2;
                                obwVar = obwVar3;
                                ln60Var2 = ln60Var;
                                it2 = it4;
                                ta40Var = ta40Var;
                                it3 = it3;
                                l = l;
                            }
                            if (!z2) {
                                this.g.add(num);
                            }
                            map = map2;
                            obwVar4 = obwVar2;
                            ln60Var2 = ln60Var;
                            it2 = it4;
                            ta40Var = ta40Var;
                            l = l;
                        }
                    }
                    c360Var4 = c360Var4;
                }
            }
            it10 = it;
            z6 = false;
            obwVar4 = obwVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0403  */
    /* JADX WARN: Code duplicated, block: B:171:0x040b  */
    /* JADX WARN: Code duplicated, block: B:172:0x0414  */
    /* JADX WARN: Code duplicated, block: B:213:0x0431 A[SYNTHETIC] */
    public final void d2(List list) throws Throwable {
        Map map;
        ln60 ln60Var;
        Iterator it;
        r360 r360Var;
        Boolean boolF;
        Boolean boolH;
        Boolean boolH2;
        Boolean boolH3;
        x370 x370Var;
        Cursor cursor;
        Cursor cursorQuery;
        ln60 ln60Var2 = (ln60) this.c;
        if (list.isEmpty()) {
            return;
        }
        int i = 0;
        j52 j52Var = new j52(0);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            r360 r360Var2 = (r360) it2.next();
            String strZ = r360Var2.z();
            Map map2 = (Map) j52Var.get(strZ);
            boolean z = true;
            if (map2 == null) {
                vy30 vy30VarW1 = W1();
                String str = this.f;
                vy30VarW1.Y1();
                vy30VarW1.S1();
                cn1.u(str);
                cn1.u(strZ);
                j52 j52Var2 = new j52(i);
                try {
                    cursorQuery = vy30VarW1.a2().query("property_filters", new String[]{"audience_id", "data"}, "app_id=? AND property_name=?", new String[]{str, strZ}, null, null, null);
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                do {
                                    try {
                                        bx50 bx50Var = (bx50) ((ax50) pe60.o2(bx50.p(), cursorQuery.getBlob(1))).d();
                                        int i2 = cursorQuery.getInt(i);
                                        List arrayList = (List) j52Var2.get(Integer.valueOf(i2));
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            j52Var2.put(Integer.valueOf(i2), arrayList);
                                        }
                                        arrayList.add(bx50Var);
                                    } catch (IOException e) {
                                        vy30VarW1.j().h.c("Failed to merge filter", qc60.a2(str), e);
                                    }
                                } while (cursorQuery.moveToNext());
                                cursorQuery.close();
                                map2 = j52Var2;
                            } else {
                                map2 = Collections.EMPTY_MAP;
                                cursorQuery.close();
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            vy30VarW1.j().h.c("Database error querying filters. appId", qc60.a2(str), e);
                            map2 = Collections.EMPTY_MAP;
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    cursorQuery = null;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = null;
                }
                j52Var.put(strZ, map2);
            }
            Iterator it3 = map2.keySet().iterator();
            while (it3.hasNext()) {
                Integer num = (Integer) it3.next();
                num.getClass();
                if (this.g.contains(num)) {
                    j().p.a(num, "Skipping failed audience ID");
                    break;
                }
                Iterator it4 = ((List) map2.get(num)).iterator();
                boolean z2 = z;
                while (true) {
                    if (!it4.hasNext()) {
                        map = map2;
                        ln60Var = ln60Var2;
                        it = it2;
                        r360Var = r360Var2;
                        it3 = it3;
                        break;
                    }
                    bx50 bx50Var2 = (bx50) it4.next();
                    if (j().c2(2)) {
                        j().p.d("Evaluating filter. audience, filter, property", num, bx50Var2.u() ? Integer.valueOf(bx50Var2.m()) : null, ln60Var2.n.g(bx50Var2.q()));
                        vd60 vd60Var = j().p;
                        pe60 pe60VarV1 = V1();
                        StringBuilder sbN = coi.n("\nproperty_filter {\n");
                        if (bx50Var2.u()) {
                            pe60.t2(sbN, i, "filter_id", Integer.valueOf(bx50Var2.m()));
                        }
                        pe60.t2(sbN, i, "property_name", ((ln60) pe60VarV1.c).n.g(bx50Var2.q()));
                        String strI2 = pe60.i2(bx50Var2.r(), bx50Var2.s(), bx50Var2.t());
                        if (!strI2.isEmpty()) {
                            pe60.t2(sbN, 0, "filter_type", strI2);
                        }
                        pe60VarV1.v2(sbN, 1, bx50Var2.o());
                        sbN.append("}\n");
                        vd60Var.a(sbN.toString(), "Filter definition");
                    }
                    if (bx50Var2.u() && bx50Var2.m() <= 256) {
                        String str2 = this.f;
                        n570 n570Var = new n570((byte) 1);
                        n570Var.f = bx50Var2;
                        Long l = this.i;
                        Long l2 = this.j;
                        int iM = bx50Var2.m();
                        x370 x370Var2 = (x370) this.h.get(num);
                        boolean z3 = x370Var2 == null ? false : x370Var2.d.get(iM);
                        ay60.a();
                        wu30 wu30Var = ln60Var2.h;
                        map = map2;
                        o960 o960Var = ln60Var2.n;
                        ln60Var = ln60Var2;
                        boolean zE2 = wu30Var.e2(str2, se40.m0);
                        boolean zR = bx50Var2.r();
                        boolean zS = bx50Var2.s();
                        boolean zT = bx50Var2.t();
                        boolean z4 = zR || zS || zT;
                        if (!z3 || z4) {
                            ww50 ww50VarO = bx50Var2.o();
                            boolean zR2 = ww50VarO.r();
                            it = it2;
                            r360Var = r360Var2;
                            if (!r360Var2.D()) {
                                if (!r360Var.B()) {
                                    if (!r360Var.F()) {
                                        j().k.a(o960Var.g(r360Var.z()), "User property has no value, property");
                                    } else if (ww50VarO.v()) {
                                        it3 = it3;
                                        z4 = z4;
                                        boolF = wis.f(wis.g(r360Var.A(), ww50VarO.p(), j()), zR2);
                                    } else if (!ww50VarO.t()) {
                                        j().k.a(o960Var.g(r360Var.z()), "No string or number filter defined. property");
                                    } else if (pe60.G2(r360Var.A())) {
                                        String strA = r360Var.A();
                                        zw50 zw50VarO = ww50VarO.o();
                                        if (pe60.G2(strA)) {
                                            try {
                                                it3 = it3;
                                                z4 = z4;
                                                try {
                                                    boolH = wis.h(new BigDecimal(strA), zw50VarO, 0.0d);
                                                } catch (NumberFormatException unused) {
                                                    boolH = null;
                                                }
                                            } catch (NumberFormatException unused2) {
                                                it3 = it3;
                                                z4 = z4;
                                            }
                                        } else {
                                            it3 = it3;
                                            z4 = z4;
                                            boolH = null;
                                        }
                                        boolF = wis.f(boolH, zR2);
                                    } else {
                                        j().k.c("Invalid user property value for Numeric number filter. property, value", o960Var.g(r360Var.z()), r360Var.A());
                                    }
                                    boolF = null;
                                } else if (ww50VarO.t()) {
                                    double dM = r360Var.m();
                                    try {
                                        boolH2 = wis.h(new BigDecimal(dM), ww50VarO.o(), Math.ulp(dM));
                                    } catch (NumberFormatException unused3) {
                                        boolH2 = null;
                                    }
                                    boolF = wis.f(boolH2, zR2);
                                    it3 = it3;
                                    z4 = z4;
                                } else {
                                    j().k.a(o960Var.g(r360Var.z()), "No number filter for double property. property");
                                }
                                boolF = null;
                            } else if (ww50VarO.t()) {
                                try {
                                    boolH3 = wis.h(new BigDecimal(r360Var.v()), ww50VarO.o(), 0.0d);
                                } catch (NumberFormatException unused4) {
                                    boolH3 = null;
                                }
                                boolF = wis.f(boolH3, zR2);
                                it3 = it3;
                                z4 = z4;
                            } else {
                                j().k.a(o960Var.g(r360Var.z()), "No number filter for long property. property");
                                boolF = null;
                            }
                            j().p.a(boolF == null ? "null" : boolF, "Property filter result");
                            if (boolF == null) {
                                z2 = false;
                            } else {
                                n570Var.a = Boolean.TRUE;
                                if (!zT || boolF.booleanValue()) {
                                    if (!z3 || bx50Var2.r()) {
                                        n570Var.b = boolF;
                                    }
                                    if (boolF.booleanValue() && z4 && r360Var.E()) {
                                        long jX = r360Var.x();
                                        if (l != null) {
                                            jX = l.longValue();
                                        }
                                        if (zE2 && bx50Var2.r() && !bx50Var2.s() && l2 != null) {
                                            jX = l2.longValue();
                                        }
                                        if (bx50Var2.s()) {
                                            n570Var.d = Long.valueOf(jX);
                                        } else {
                                            n570Var.c = Long.valueOf(jX);
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                this.g.add(num);
                                break;
                            }
                            if (this.h.containsKey(num)) {
                                x370Var = (x370) this.h.get(num);
                            } else {
                                x370Var = new x370(this, this.f);
                                this.h.put(num, x370Var);
                            }
                            x370Var.a(n570Var);
                            map2 = map;
                            ln60Var2 = ln60Var;
                            it3 = it3;
                            it2 = it;
                            r360Var2 = r360Var;
                            i = 0;
                        } else {
                            j().p.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", num, bx50Var2.u() ? Integer.valueOf(bx50Var2.m()) : null);
                            it = it2;
                            r360Var = r360Var2;
                            it3 = it3;
                        }
                        z2 = true;
                        if (z2) {
                            this.g.add(num);
                            break;
                        }
                        if (this.h.containsKey(num)) {
                            x370Var = (x370) this.h.get(num);
                        } else {
                            x370Var = new x370(this, this.f);
                            this.h.put(num, x370Var);
                        }
                        x370Var.a(n570Var);
                        map2 = map;
                        ln60Var2 = ln60Var;
                        it3 = it3;
                        it2 = it;
                        r360Var2 = r360Var;
                        i = 0;
                    } else {
                        map = map2;
                        ln60Var = ln60Var2;
                        it = it2;
                        r360Var = r360Var2;
                        it3 = it3;
                        j().k.c("Invalid property filter ID. appId, id", qc60.a2(this.f), String.valueOf(bx50Var2.u() ? Integer.valueOf(bx50Var2.m()) : null));
                        z2 = false;
                        break;
                    }
                }
                if (!z2) {
                    this.g.add(num);
                }
                map2 = map;
                ln60Var2 = ln60Var;
                it3 = it3;
                it2 = it;
                r360Var2 = r360Var;
                i = 0;
                z = true;
            }
        }
    }

    public final ArrayList e2() {
        ArrayList arrayList;
        List list;
        ArrayList arrayList2 = new ArrayList();
        e52<Integer> e52Var = (e52) this.h.keySet();
        e52Var.removeAll(this.g);
        for (Integer num : e52Var) {
            int iIntValue = num.intValue();
            x370 x370Var = (x370) this.h.get(num);
            cn1.x(x370Var);
            j52 j52Var = x370Var.g;
            j52 j52Var2 = x370Var.f;
            x260 x260VarQ = y260.q();
            x260VarQ.e();
            y260.n((y260) x260VarQ.c, iIntValue);
            boolean z = x370Var.b;
            x260VarQ.e();
            y260.p((y260) x260VarQ.c, z);
            n360 n360Var = x370Var.c;
            if (n360Var != null) {
                x260VarQ.e();
                y260.r((y260) x260VarQ.c, n360Var);
            }
            m360 m360VarY = n360.y();
            ArrayList arrayListJ2 = pe60.j2(x370Var.d);
            m360VarY.e();
            n360.r((n360) m360VarY.c, arrayListJ2);
            ArrayList arrayListJ3 = pe60.j2(x370Var.e);
            m360VarY.e();
            n360.x((n360) m360VarY.c, arrayListJ3);
            if (j52Var2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(j52Var2.d);
                for (Integer num2 : (e52) j52Var2.keySet()) {
                    int iIntValue2 = num2.intValue();
                    Long l = (Long) j52Var2.get(num2);
                    if (l != null) {
                        z260 z260VarQ = a360.q();
                        z260VarQ.e();
                        a360.n((a360) z260VarQ.c, iIntValue2);
                        long jLongValue = l.longValue();
                        z260VarQ.e();
                        a360.o((a360) z260VarQ.c, jLongValue);
                        arrayList.add((a360) z260VarQ.d());
                    }
                }
            }
            if (arrayList != null) {
                m360VarY.e();
                n360.o((n360) m360VarY.c, arrayList);
            }
            if (j52Var == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ArrayList arrayList3 = new ArrayList(j52Var.d);
                Iterator it = ((e52) j52Var.keySet()).iterator();
                while (true) {
                    hig higVar = (hig) it;
                    if (!higVar.hasNext()) {
                        break;
                    }
                    Integer num3 = (Integer) higVar.next();
                    o360 o360VarR = p360.r();
                    int iIntValue3 = num3.intValue();
                    o360VarR.e();
                    p360.o((p360) o360VarR.c, iIntValue3);
                    List list2 = (List) j52Var.get(num3);
                    if (list2 != null) {
                        Collections.sort(list2);
                        o360VarR.e();
                        p360.p((p360) o360VarR.c, list2);
                    }
                    arrayList3.add((p360) o360VarR.d());
                }
                list = arrayList3;
            }
            m360VarY.e();
            n360.u((n360) m360VarY.c, list);
            x260VarQ.e();
            y260.o((y260) x260VarQ.c, (n360) m360VarY.d());
            y260 y260Var = (y260) x260VarQ.d();
            arrayList2.add(y260Var);
            vy30 vy30VarW1 = W1();
            String str = this.f;
            n360 n360VarS = y260Var.s();
            vy30VarW1.Y1();
            vy30VarW1.S1();
            cn1.u(str);
            cn1.x(n360VarS);
            byte[] bArrB = n360VarS.b();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("audience_id", num);
            contentValues.put("current_results", bArrB);
            try {
                if (vy30VarW1.a2().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                    vy30VarW1.j().h.a(qc60.a2(str), "Failed to insert filter results (got -1). appId");
                }
            } catch (SQLiteException e) {
                vy30VarW1.j().h.c("Error storing filter results. appId", qc60.a2(str), e);
            }
        }
        return arrayList2;
    }
}
