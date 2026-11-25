package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzkb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mm60 extends qw60 implements qw30 {
    public final j52 f;
    public final j52 g;
    public final j52 h;
    public final j52 i;
    public final j52 j;
    public final j52 k;
    public final h36 l;
    public final ym60 m;
    public final j52 n;
    public final j52 o;
    public final j52 p;

    public mm60(ax60 ax60Var) {
        super(ax60Var);
        this.f = new j52(0);
        this.g = new j52(0);
        this.h = new j52(0);
        this.i = new j52(0);
        this.j = new j52(0);
        this.n = new j52(0);
        this.o = new j52(0);
        this.p = new j52(0);
        this.k = new j52(0);
        this.l = new h36(this);
        this.m = new ym60((Object) this, (byte) 0);
    }

    public static j52 b2(oy50 oy50Var) {
        j52 j52Var = new j52(0);
        for (sy50 sy50Var : oy50Var.B()) {
            j52Var.put(sy50Var.m(), sy50Var.n());
        }
        return j52Var;
    }

    public static xp60 d2(hy50 hy50Var) {
        int i = an60.b[hy50Var.ordinal()];
        if (i == 1) {
            return xp60.AD_STORAGE;
        }
        if (i == 2) {
            return xp60.ANALYTICS_STORAGE;
        }
        if (i == 3) {
            return xp60.AD_USER_DATA;
        }
        if (i != 4) {
            return null;
        }
        return xp60.AD_PERSONALIZATION;
    }

    public final long a2(String str) {
        String strY = y(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(strY)) {
            return 0L;
        }
        try {
            return Long.parseLong(strY);
        } catch (NumberFormatException e) {
            j().k.c("Unable to parse timezone offset. appId", qc60.a2(str), e);
            return 0L;
        }
    }

    public final oy50 c2(String str, byte[] bArr) {
        if (bArr == null) {
            return oy50.u();
        }
        try {
            oy50 oy50Var = (oy50) ((ny50) pe60.o2(oy50.t(), bArr)).d();
            j().p.c("Parsed config. version, gmp_app_id", oy50Var.F() ? Long.valueOf(oy50Var.r()) : null, oy50Var.D() ? oy50Var.w() : null);
            return oy50Var;
        } catch (zzkb e) {
            j().k.c("Unable to merge remote config. appId", qc60.a2(str), e);
            return oy50.u();
        } catch (RuntimeException e2) {
            j().k.c("Unable to merge remote config. appId", qc60.a2(str), e2);
            return oy50.u();
        }
    }

    public final gq60 e2(String str, xp60 xp60Var) {
        S1();
        r2(str);
        jy50 jy50VarJ2 = j2(str);
        if (jy50VarJ2 == null) {
            return gq60.UNINITIALIZED;
        }
        for (ey50 ey50Var : jy50VarJ2.q()) {
            if (d2(ey50Var.n()) == xp60Var) {
                int i = an60.c[ey50Var.m().ordinal()];
                if (i != 1) {
                    return i != 2 ? gq60.UNINITIALIZED : gq60.GRANTED;
                }
                return gq60.DENIED;
            }
        }
        return gq60.UNINITIALIZED;
    }

    public final void f2(String str, String str2, String str3, byte[] bArr) {
        byte[] bArrB;
        boolean z;
        boolean z2;
        Y1();
        S1();
        cn1.u(str);
        ny50 ny50Var = (ny50) c2(str, bArr).i();
        g2(str, ny50Var);
        h2(str, (oy50) ny50Var.d());
        oy50 oy50Var = (oy50) ny50Var.d();
        j52 j52Var = this.j;
        j52Var.put(str, oy50Var);
        this.n.put(str, ((oy50) ny50Var.c).x());
        this.o.put(str, str2);
        this.p.put(str, str3);
        this.f.put(str, b2((oy50) ny50Var.d()));
        vy30 vy30VarW1 = W1();
        ArrayList<sw50> arrayList = new ArrayList(Collections.unmodifiableList(((oy50) ny50Var.c).y()));
        int i = 0;
        while (i < arrayList.size()) {
            rw50 rw50Var = (rw50) ((sw50) arrayList.get(i)).i();
            if (((sw50) rw50Var.c).q() != 0) {
                int i2 = 0;
                while (i2 < ((sw50) rw50Var.c).q()) {
                    tw50 tw50Var = (tw50) ((sw50) rw50Var.c).n(i2).i();
                    tw50 tw50Var2 = (tw50) ((cr60) tw50Var.clone());
                    j52 j52Var2 = j52Var;
                    String strB = d160.b(((uw50) tw50Var.c).t(), si3.k, si3.m);
                    if (strB != null) {
                        tw50Var2.e();
                        uw50.p((uw50) tw50Var2.c, strB);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    int i3 = 0;
                    while (i3 < ((uw50) tw50Var.c).m()) {
                        ww50 ww50VarN = ((uw50) tw50Var.c).n(i3);
                        tw50 tw50Var3 = tw50Var;
                        boolean z3 = z2;
                        String strB2 = d160.b(ww50VarN.q(), nw4.p, nw4.q);
                        if (strB2 != null) {
                            vw50 vw50Var = (vw50) ww50VarN.i();
                            vw50Var.e();
                            ww50.m((ww50) vw50Var.c, strB2);
                            ww50 ww50Var = (ww50) vw50Var.d();
                            tw50Var2.e();
                            uw50.o((uw50) tw50Var2.c, i3, ww50Var);
                            z2 = true;
                        } else {
                            z2 = z3;
                        }
                        i3++;
                        tw50Var = tw50Var3;
                    }
                    if (z2) {
                        rw50Var.e();
                        sw50.o((sw50) rw50Var.c, i2, (uw50) tw50Var2.d());
                        arrayList.set(i, (sw50) rw50Var.d());
                    }
                    i2++;
                    j52Var = j52Var2;
                }
            }
            j52 j52Var3 = j52Var;
            if (((sw50) rw50Var.c).s() != 0) {
                for (int i4 = 0; i4 < ((sw50) rw50Var.c).s(); i4++) {
                    bx50 bx50VarR = ((sw50) rw50Var.c).r(i4);
                    String strB3 = d160.b(bx50VarR.q(), u84.r, u84.s);
                    if (strB3 != null) {
                        ax50 ax50Var = (ax50) bx50VarR.i();
                        ax50Var.e();
                        bx50.n((bx50) ax50Var.c, strB3);
                        rw50Var.e();
                        sw50.p((sw50) rw50Var.c, i4, (bx50) ax50Var.d());
                        arrayList.set(i, (sw50) rw50Var.d());
                    }
                }
            }
            i++;
            j52Var = j52Var3;
        }
        j52 j52Var4 = j52Var;
        vy30VarW1.Y1();
        vy30VarW1.S1();
        cn1.u(str);
        SQLiteDatabase sQLiteDatabaseA2 = vy30VarW1.a2();
        sQLiteDatabaseA2.beginTransaction();
        try {
            vy30VarW1.Y1();
            vy30VarW1.S1();
            cn1.u(str);
            SQLiteDatabase sQLiteDatabaseA3 = vy30VarW1.a2();
            sQLiteDatabaseA3.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseA3.delete("event_filters", "app_id=?", new String[]{str});
            for (sw50 sw50Var : arrayList) {
                vy30VarW1.Y1();
                vy30VarW1.S1();
                cn1.u(str);
                cn1.x(sw50Var);
                if (sw50Var.v()) {
                    int iM = sw50Var.m();
                    Iterator it = sw50Var.t().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((uw50) it.next()).z()) {
                                vy30VarW1.j().k.c("Event filter with no ID. Audience definition ignored. appId, audienceId", qc60.a2(str), Integer.valueOf(iM));
                                break;
                            }
                        } else {
                            Iterator it2 = sw50Var.u().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    Iterator it3 = sw50Var.t().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (!vy30VarW1.A2(str, iM, (uw50) it3.next())) {
                                                z = false;
                                                break;
                                            }
                                        } else {
                                            z = true;
                                            break;
                                        }
                                    }
                                    if (z) {
                                        Iterator it4 = sw50Var.u().iterator();
                                        while (it4.hasNext()) {
                                            if (!vy30VarW1.B2(str, iM, (bx50) it4.next())) {
                                                z = false;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z) {
                                        vy30VarW1.Y1();
                                        vy30VarW1.S1();
                                        cn1.u(str);
                                        SQLiteDatabase sQLiteDatabaseA4 = vy30VarW1.a2();
                                        sQLiteDatabaseA4.delete("property_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM)});
                                        sQLiteDatabaseA4.delete("event_filters", "app_id=? and audience_id=?", new String[]{str, String.valueOf(iM)});
                                        break;
                                    }
                                    break;
                                }
                                if (!((bx50) it2.next()).u()) {
                                    vy30VarW1.j().k.c("Property filter with no ID. Audience definition ignored. appId, audienceId", qc60.a2(str), Integer.valueOf(iM));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    vy30VarW1.j().k.a(qc60.a2(str), "Audience with no ID. appId");
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (sw50 sw50Var2 : arrayList) {
                arrayList2.add(sw50Var2.v() ? Integer.valueOf(sw50Var2.m()) : null);
            }
            vy30VarW1.L2(str, arrayList2);
            sQLiteDatabaseA2.setTransactionSuccessful();
            sQLiteDatabaseA2.endTransaction();
            try {
                ny50Var.e();
                oy50.o((oy50) ny50Var.c);
                bArrB = ((oy50) ny50Var.d()).b();
            } catch (RuntimeException e) {
                j().k.c("Unable to serialize reduced-size config. Storing full config instead. appId", qc60.a2(str), e);
                bArrB = bArr;
            }
            vy30 vy30VarW2 = W1();
            cn1.u(str);
            vy30VarW2.S1();
            vy30VarW2.Y1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("remote_config", bArrB);
            contentValues.put("config_last_modified_time", str2);
            contentValues.put("e_tag", str3);
            try {
                if (vy30VarW2.a2().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                    vy30VarW2.j().h.a(qc60.a2(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e2) {
                vy30VarW2.j().h.c("Error storing remote config. appId", qc60.a2(str), e2);
            }
            j52Var4.put(str, (oy50) ny50Var.d());
        } catch (Throwable th) {
            sQLiteDatabaseA2.endTransaction();
            throw th;
        }
    }

    public final void g2(String str, ny50 ny50Var) {
        HashSet hashSet = new HashSet();
        j52 j52Var = new j52(0);
        j52 j52Var2 = new j52(0);
        j52 j52Var3 = new j52(0);
        Iterator it = Collections.unmodifiableList(((oy50) ny50Var.c).z()).iterator();
        while (it.hasNext()) {
            hashSet.add(((ky50) it.next()).m());
        }
        for (int i = 0; i < ((oy50) ny50Var.c).q(); i++) {
            ly50 ly50Var = (ly50) ((oy50) ny50Var.c).n(i).i();
            if (ly50Var.g().isEmpty()) {
                j().k.b("EventConfig contained null event name");
            } else {
                String strG = ly50Var.g();
                String strB = d160.b(ly50Var.g(), si3.k, si3.m);
                if (!TextUtils.isEmpty(strB)) {
                    ly50Var.e();
                    my50.n((my50) ly50Var.c, strB);
                    ny50Var.e();
                    oy50.p((oy50) ny50Var.c, i, (my50) ly50Var.d());
                }
                if (((my50) ly50Var.c).r() && ((my50) ly50Var.c).p()) {
                    j52Var.put(strG, Boolean.TRUE);
                }
                if (((my50) ly50Var.c).s() && ((my50) ly50Var.c).q()) {
                    j52Var2.put(ly50Var.g(), Boolean.TRUE);
                }
                if (((my50) ly50Var.c).t()) {
                    if (((my50) ly50Var.c).m() < 2 || ((my50) ly50Var.c).m() > 65535) {
                        j().k.c("Invalid sampling rate. Event name, sample rate", ly50Var.g(), Integer.valueOf(((my50) ly50Var.c).m()));
                    } else {
                        j52Var3.put(ly50Var.g(), Integer.valueOf(((my50) ly50Var.c).m()));
                    }
                }
            }
        }
        this.g.put(str, hashSet);
        this.h.put(str, j52Var);
        this.i.put(str, j52Var2);
        this.k.put(str, j52Var3);
    }

    public final void h2(String str, oy50 oy50Var) {
        int iM = oy50Var.m();
        h36 h36Var = this.l;
        if (iM == 0) {
            h36Var.e(str);
            return;
        }
        j().p.a(Integer.valueOf(oy50Var.m()), "EES programs found");
        l760 l760Var = (l760) oy50Var.A().get(0);
        try {
            l740 l740Var = new l740();
            gi40 gi40Var = l740Var.a;
            jm60 jm60Var = new jm60((byte) 2);
            jm60Var.c = this;
            jm60Var.d = str;
            ((j0f) gi40Var.f).a.put("internal.remoteConfig", jm60Var);
            jm60 jm60Var2 = new jm60((byte) 1);
            jm60Var2.c = this;
            jm60Var2.d = str;
            ((j0f) gi40Var.f).a.put("internal.appMetadata", jm60Var2);
            im50 im50Var = new im50();
            im50Var.c = this;
            ((j0f) gi40Var.f).a.put("internal.logger", im50Var);
            l740Var.a(l760Var);
            h36Var.d(str, l740Var);
            j().p.c("EES program loaded for appId, activities", str, Integer.valueOf(l760Var.m().m()));
            Iterator it = l760Var.m().o().iterator();
            while (it.hasNext()) {
                j().p.a(((k760) it.next()).m(), "EES program activity");
            }
        } catch (zzc unused) {
            j().h.a(str, "Failed to load EES program. appId");
        }
    }

    public final int i2(String str, String str2) {
        Integer num;
        S1();
        r2(str);
        Map map = (Map) this.k.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    public final jy50 j2(String str) {
        S1();
        r2(str);
        oy50 oy50VarK2 = k2(str);
        if (oy50VarK2 == null || !oy50VarK2.C()) {
            return null;
        }
        return oy50VarK2.s();
    }

    public final oy50 k2(String str) {
        Y1();
        S1();
        cn1.u(str);
        r2(str);
        return (oy50) this.j.get(str);
    }

    public final boolean l2(String str, String str2) {
        Boolean bool;
        S1();
        r2(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.i.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean m2(String str, xp60 xp60Var) {
        S1();
        r2(str);
        jy50 jy50VarJ2 = j2(str);
        if (jy50VarJ2 == null) {
            return false;
        }
        for (ey50 ey50Var : jy50VarJ2.o()) {
            if (xp60Var == d2(ey50Var.n())) {
                return ey50Var.m() == gy50.GRANTED;
            }
        }
        return false;
    }

    public final boolean n2(String str, String str2) {
        Boolean bool;
        S1();
        r2(str);
        if ("1".equals(y(str, "measurement.upload.blacklist_internal")) && qy60.a3(str2)) {
            return true;
        }
        if ("1".equals(y(str, "measurement.upload.blacklist_public")) && qy60.b3(str2)) {
            return true;
        }
        Map map = (Map) this.h.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String o2(String str) {
        S1();
        r2(str);
        return (String) this.n.get(str);
    }

    public final boolean p2(String str) {
        S1();
        r2(str);
        j52 j52Var = this.g;
        return j52Var.get(str) != null && ((Set) j52Var.get(str)).contains("app_instance_id");
    }

    public final boolean q2(String str) {
        S1();
        r2(str);
        j52 j52Var = this.g;
        if (j52Var.get(str) != null) {
            return ((Set) j52Var.get(str)).contains("os_version") || ((Set) j52Var.get(str)).contains("device_info");
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:37:0x0119  */
    /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
    public final void r2(String str) {
        Throwable th;
        Cursor cursorQuery;
        hys hysVar;
        j52 j52Var;
        j52 j52Var2;
        j52 j52Var3;
        j52 j52Var4;
        Y1();
        S1();
        cn1.u(str);
        j52 j52Var5 = this.j;
        if (j52Var5.get(str) == null) {
            vy30 vy30VarW1 = W1();
            cn1.u(str);
            vy30VarW1.S1();
            vy30VarW1.Y1();
            Cursor cursor = null;
            try {
                cursorQuery = vy30VarW1.a2().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (cursorQuery.moveToNext()) {
                                vy30VarW1.j().h.a(qc60.a2(str), "Got multiple records for app config, expected one. appId");
                            }
                            if (blob == null) {
                                cursorQuery.close();
                            } else {
                                hysVar = new hys(blob, string, string2, (byte) 24);
                                cursorQuery.close();
                            }
                            j52Var = this.p;
                            j52Var2 = this.o;
                            j52Var3 = this.n;
                            j52Var4 = this.f;
                            if (hysVar == null) {
                                ny50 ny50Var = (ny50) c2(str, (byte[]) hysVar.c).i();
                                g2(str, ny50Var);
                                j52Var4.put(str, b2((oy50) ny50Var.d()));
                                j52Var5.put(str, (oy50) ny50Var.d());
                                h2(str, (oy50) ny50Var.d());
                                j52Var3.put(str, ((oy50) ny50Var.c).x());
                                j52Var2.put(str, (String) hysVar.d);
                                j52Var.put(str, (String) hysVar.e);
                                return;
                            }
                            j52Var4.put(str, null);
                            this.h.put(str, null);
                            this.g.put(str, null);
                            this.i.put(str, null);
                            j52Var5.put(str, null);
                            j52Var3.put(str, null);
                            j52Var2.put(str, null);
                            j52Var.put(str, null);
                            this.k.put(str, null);
                        }
                        cursorQuery.close();
                    } catch (SQLiteException e) {
                        e = e;
                        vy30VarW1.j().h.c("Error querying remote config. appId", qc60.a2(str), e);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
            hysVar = null;
            j52Var = this.p;
            j52Var2 = this.o;
            j52Var3 = this.n;
            j52Var4 = this.f;
            if (hysVar == null) {
                ny50 ny50Var2 = (ny50) c2(str, (byte[]) hysVar.c).i();
                g2(str, ny50Var2);
                j52Var4.put(str, b2((oy50) ny50Var2.d()));
                j52Var5.put(str, (oy50) ny50Var2.d());
                h2(str, (oy50) ny50Var2.d());
                j52Var3.put(str, ((oy50) ny50Var2.c).x());
                j52Var2.put(str, (String) hysVar.d);
                j52Var.put(str, (String) hysVar.e);
                return;
            }
            j52Var4.put(str, null);
            this.h.put(str, null);
            this.g.put(str, null);
            this.i.put(str, null);
            j52Var5.put(str, null);
            j52Var3.put(str, null);
            j52Var2.put(str, null);
            j52Var.put(str, null);
            this.k.put(str, null);
        }
    }

    @Override // defpackage.qw30
    public final String y(String str, String str2) {
        S1();
        r2(str);
        Map map = (Map) this.f.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }
}
