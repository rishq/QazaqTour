package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class el30 implements b24 {
    public static volatile el30 e;
    public long b;
    public Object c;
    public Object d;

    public el30(byte b) {
        switch (b) {
            case 1:
                this.b = 0L;
                this.c = avy.a;
                this.d = null;
                break;
            case 2:
                he20 he20Var = he20.Lsq2;
                this.c = new je20(false, he20Var);
                this.d = new je20(false, he20Var);
                break;
            default:
                this.d = new AtomicBoolean(false);
                LinkedHashMap linkedHashMap = yl30.a;
                wl30 wl30Var = wl30.b;
                wl30Var.getClass();
                this.b = Intrinsics.f(yl30.a.get(wl30Var), Boolean.TRUE) ? 600000L : 10000L;
                break;
        }
    }

    public static el30 a() {
        if (e == null) {
            synchronized (el30.class) {
                try {
                    if (e == null) {
                        e = new el30((byte) 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    @Override // defpackage.b24
    public long b() {
        b24 b24Var = (b24) this.c;
        if (b24Var != null) {
            return b24Var.b();
        }
        long j = this.b;
        if (j != -1) {
            return j;
        }
        k530.f("No timestamp is available.");
        return 0L;
    }

    @Override // defpackage.b24
    public z14 d() {
        b24 b24Var = (b24) this.c;
        return b24Var != null ? b24Var.d() : z14.UNKNOWN;
    }

    @Override // defpackage.b24
    public f6y e() {
        return (f6y) this.d;
    }

    public void f(long j, ssq ssqVar) {
        boolean zS = a930.s(ssqVar);
        long j2 = ssqVar.b;
        if (zS) {
            j();
        }
        if (!a930.u(ssqVar)) {
            List list = ssqVar.m;
            if (list == null) {
                list = y9a.b;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                uuf uufVar = (uuf) list.get(i);
                g(uufVar.a, z1o.i(uufVar.e, j));
            }
            g(j2, z1o.i(ssqVar.n, j));
        }
        if (a930.u(ssqVar) && j2 - this.b > 40) {
            j();
        }
        this.b = j2;
    }

    public void g(long j, long j2) {
        ((je20) this.c).a(j, Float.intBitsToFloat((int) (j2 >> 32)));
        ((je20) this.d).a(j, Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public md2 h() {
        Object obj;
        if (!((avy) this.c).p() && (obj = this.d) != null) {
            ln1.w(((avy) this.c).b(obj) != -1);
        }
        return new md2(this);
    }

    public long i(long j) {
        if (ge20.d(j) <= 0.0f || ge20.e(j) <= 0.0f) {
            gmg.b("maximumVelocity should be a positive value. You specified=" + ((Object) ge20.i(j)));
        }
        return p2j.D(((je20) this.c).b(ge20.d(j)), ((je20) this.d).b(ge20.e(j)));
    }

    public void j() {
        je20 je20Var = (je20) this.c;
        g88[] g88VarArr = je20Var.d;
        t52.l(0, g88VarArr.length, null, g88VarArr);
        je20Var.e = 0;
        je20 je20Var2 = (je20) this.d;
        g88[] g88VarArr2 = je20Var2.d;
        t52.l(0, g88VarArr2.length, null, g88VarArr2);
        je20Var2.e = 0;
        this.b = 0L;
    }

    public List k() {
        vy30 vy30Var = (vy30) this.d;
        ArrayList arrayList = new ArrayList();
        String str = (String) this.c;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = vy30Var.a2().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.b)}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    List list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                do {
                    long j = cursorQuery.getLong(0);
                    long j2 = cursorQuery.getLong(3);
                    boolean z = cursorQuery.getLong(5) == 1;
                    byte[] blob = cursorQuery.getBlob(4);
                    if (j > this.b) {
                        this.b = j;
                    }
                    try {
                        b360 b360Var = (b360) pe60.o2(c360.z(), blob);
                        String string = cursorQuery.getString(1);
                        if (string == null) {
                            string = "";
                        }
                        b360Var.e();
                        c360.t((c360) b360Var.c, string);
                        long j3 = cursorQuery.getLong(2);
                        b360Var.e();
                        c360.w(j3, (c360) b360Var.c);
                        arrayList.add(new q040(j, j2, z, (c360) b360Var.d()));
                    } catch (IOException e2) {
                        vy30Var.j().h.c("Data loss. Failed to merge raw event. appId", qc60.a2(str), e2);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e3) {
                vy30Var.j().h.c("Data loss. Error querying raw events batch. appId", qc60.a2(str), e3);
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    @Override // defpackage.b24
    public w14 m() {
        b24 b24Var = (b24) this.c;
        return b24Var != null ? b24Var.m() : w14.UNKNOWN;
    }

    @Override // defpackage.b24
    public y14 r() {
        b24 b24Var = (b24) this.c;
        return b24Var != null ? b24Var.r() : y14.UNKNOWN;
    }

    @Override // defpackage.b24
    public u14 w() {
        b24 b24Var = (b24) this.c;
        return b24Var != null ? b24Var.w() : u14.UNKNOWN;
    }

    public el30(b24 b24Var, f6y f6yVar, long j) {
        this.c = b24Var;
        this.d = f6yVar;
        this.b = j;
    }
}
