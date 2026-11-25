package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fvt extends jsx {
    public ia8 b;
    public final List c;
    public final fe20 d;

    public fvt(ia8 ia8Var, fe20 fe20Var) {
        super(20);
        this.c = ia8Var.e;
        this.b = ia8Var;
        this.d = fe20Var;
    }

    @Override // defpackage.jsx
    public final void c(q0e q0eVar) throws IOException {
        Cursor cursorO = q0eVar.o(new fzq("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'", (byte) 20));
        try {
            boolean z = false;
            if (cursorO.moveToFirst() && cursorO.getInt(0) == 0) {
                z = true;
            }
            cursorO.close();
            fe20.a(q0eVar);
            if (!z) {
                evt evtVarD = fe20.d(q0eVar);
                if (!evtVarD.b) {
                    bwm.w(evtVarD.c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = q0eVar.b;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL(vzd.l("7d73d21f1bd82c9e5268b6dcf9fde2cb"));
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zut) it.next()).a(q0eVar);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(cursorO, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.jsx
    public final void d(q0e q0eVar, int i, int i2) throws IOException {
        f(q0eVar, i, i2);
    }

    @Override // defpackage.jsx
    public final void e(q0e q0eVar) throws IOException {
        SQLiteDatabase sQLiteDatabase = q0eVar.b;
        Cursor cursorO = q0eVar.o(new fzq("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'", (byte) 20));
        try {
            boolean z = cursorO.moveToFirst() && cursorO.getInt(0) != 0;
            cursorO.close();
            if (z) {
                Cursor cursorO2 = q0eVar.o(new fzq("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", null, (byte) 20));
                try {
                    String string = cursorO2.moveToFirst() ? cursorO2.getString(0) : null;
                    cursorO2.close();
                    if (!"7d73d21f1bd82c9e5268b6dcf9fde2cb".equals(string) && !"3071c8717539de5d5353f4c8cd59a032".equals(string)) {
                        k530.f(rr4.l("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 7d73d21f1bd82c9e5268b6dcf9fde2cb, found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(cursorO2, th);
                        throw th2;
                    }
                }
            } else {
                evt evtVarD = fe20.d(q0eVar);
                if (!evtVarD.b) {
                    bwm.w(evtVarD.c, "Pre-packaged database has an invalid schema: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL(vzd.l("7d73d21f1bd82c9e5268b6dcf9fde2cb"));
                }
            }
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.d.c;
            sQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
            workDatabase_Impl.u(new isx(q0eVar));
            List list = this.c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zut) it.next()).c(q0eVar);
                }
            }
            this.b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                vbh.o(cursorO, th3);
                throw th4;
            }
        }
    }

    @Override // defpackage.jsx
    public final void f(q0e q0eVar, int i, int i2) throws IOException {
        List listI;
        SQLiteDatabase sQLiteDatabase = q0eVar.b;
        ia8 ia8Var = this.b;
        if (ia8Var != null && (listI = szi.I(ia8Var.d, i, i2)) != null) {
            khg.f0(q0eVar);
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                ((r3l) it.next()).b(new isx(q0eVar));
            }
            evt evtVarD = fe20.d(q0eVar);
            if (!evtVarD.b) {
                bwm.w(evtVarD.c, "Migration didn't properly handle: ");
                return;
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                sQLiteDatabase.execSQL(vzd.l("7d73d21f1bd82c9e5268b6dcf9fde2cb"));
                return;
            }
        }
        ia8 ia8Var2 = this.b;
        if (ia8Var2 == null || szi.R(ia8Var2, i, i2)) {
            k530.f(fbu.e(i, i2, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
            return;
        }
        if (ia8Var2.s) {
            Cursor cursorO = q0eVar.o(new fzq("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'", (byte) 20));
            try {
                vei veiVarB = a.b();
                while (cursorO.moveToNext()) {
                    String string = cursorO.getString(0);
                    string.getClass();
                    if (!c.t(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        veiVarB.add(new Pair(string, Boolean.valueOf(Intrinsics.f(cursorO.getString(1), "view"))));
                    }
                }
                vei veiVarA = a.a(veiVarB);
                cursorO.close();
                ListIterator listIterator = veiVarA.listIterator(0);
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) ueiVar.next();
                    String str = (String) pair.b;
                    if (((Boolean) pair.c).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    vbh.o(cursorO, th);
                    throw th2;
                }
            }
        } else {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        }
        List list = this.c;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ((zut) it2.next()).b(q0eVar);
            }
        }
        fe20.a(q0eVar);
    }

    @Override // defpackage.jsx
    public final void b(q0e q0eVar) {
    }
}
