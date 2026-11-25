package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xut {
    public boolean a;
    public boolean b;
    public final ia8 c;
    public final mkg d;
    public final List e;
    public final i26 f;
    public final lsx g;
    public q0e h;

    public xut(ia8 ia8Var, mkg mkgVar, mth mthVar) {
        int i;
        m26 m26Var;
        i26 jqpVar;
        this.c = ia8Var;
        this.d = mkgVar;
        List list = ia8Var.e;
        avt avtVar = ia8Var.g;
        ksx ksxVar = ia8Var.c;
        pfu pfuVar = ia8Var.t;
        String str = ia8Var.b;
        this.e = list == null ? y9a.b : list;
        lsx lsxVarC = null;
        if (pfuVar != null) {
            this.g = null;
            if (pfuVar.j()) {
                jqpVar = new jqp(new zk60(this, pfuVar), str == null ? ":memory:" : str, mthVar);
            } else {
                if (str == null) {
                    m26Var = new m26(new zk60(this, pfuVar));
                } else {
                    zk60 zk60Var = new zk60(this, pfuVar);
                    avtVar.getClass();
                    int[] iArr = j63.a;
                    int i2 = iArr[avtVar.ordinal()];
                    if (i2 == 1) {
                        i = 1;
                    } else {
                        if (i2 != 2) {
                            p7t.j(avtVar, "Can't get max number of reader for journal mode '");
                            throw null;
                        }
                        i = 4;
                    }
                    int i3 = iArr[avtVar.ordinal()];
                    if (i3 != 1 && i3 != 2) {
                        p7t.j(avtVar, "Can't get max number of writers for journal mode '");
                        throw null;
                    }
                    m26Var = new m26(zk60Var, str, i);
                }
                jqpVar = m26Var;
            }
            this.f = jqpVar;
        } else {
            if (ksxVar == null) {
                k530.l("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = ia8Var.a;
            context.getClass();
            lsxVarC = ksxVar.c(new tin(context, str, new wut(this, mkgVar.a), false, false));
            this.g = lsxVarC;
            this.f = new jqp(new kvf(lsxVarC), str == null ? ":memory:" : str, mthVar);
        }
        boolean z = avtVar == avt.WRITE_AHEAD_LOGGING;
        if (lsxVarC != null) {
            lsxVarC.setWriteAheadLoggingEnabled(z);
        }
    }

    public static void a(ofu ofuVar) {
        ufu ufuVarI1 = ofuVar.i1("PRAGMA busy_timeout");
        try {
            ufuVarI1.g1();
            long j = ufuVarI1.getLong(0);
            sm30.p(ufuVarI1, null);
            if (j < 3000) {
                p2j.K(ofuVar, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public final void b(ofu ofuVar) throws Throwable {
        Object fctVar;
        a(ofuVar);
        ia8 ia8Var = this.c;
        avt avtVar = ia8Var.g;
        avt avtVar2 = avt.WRITE_AHEAD_LOGGING;
        if (avtVar == avtVar2) {
            p2j.K(ofuVar, "PRAGMA journal_mode = WAL");
        } else {
            p2j.K(ofuVar, "PRAGMA journal_mode = TRUNCATE");
        }
        if (ia8Var.g == avtVar2) {
            p2j.K(ofuVar, "PRAGMA synchronous = NORMAL");
        } else {
            p2j.K(ofuVar, "PRAGMA synchronous = FULL");
        }
        ufu ufuVarI1 = ofuVar.i1("PRAGMA user_version");
        try {
            ufuVarI1.g1();
            int i = (int) ufuVarI1.getLong(0);
            sm30.p(ufuVarI1, null);
            mkg mkgVar = this.d;
            int i2 = mkgVar.a;
            int i3 = mkgVar.a;
            if (i != i2) {
                p2j.K(ofuVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    ect ectVar = gct.c;
                    if (i == 0) {
                        e(ofuVar);
                    } else {
                        f(ofuVar, i, i3);
                    }
                    p2j.K(ofuVar, "PRAGMA user_version = " + i3);
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (!(fctVar instanceof fct)) {
                    p2j.K(ofuVar, "END TRANSACTION");
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    p2j.K(ofuVar, "ROLLBACK TRANSACTION");
                    throw thB;
                }
            }
            g(ofuVar);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                sm30.p(ufuVarI1, th2);
                throw th3;
            }
        }
    }

    public final lsx c() {
        return this.g;
    }

    public final boolean d() {
        q0e q0eVar = this.h;
        if (q0eVar != null) {
            return q0eVar.isOpen();
        }
        return false;
    }

    public final void e(ofu ofuVar) {
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (ufuVarI1.g1() && ufuVarI1.getLong(0) == 0) {
                z = true;
            }
            sm30.p(ufuVarI1, null);
            mkg mkgVar = this.d;
            mkgVar.a(ofuVar);
            if (!z) {
                evt evtVarG = mkgVar.g(ofuVar);
                if (!evtVarG.b) {
                    bwm.v(evtVarG.c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            p2j.K(ofuVar, vzd.l((String) mkgVar.b));
            mkgVar.c(ofuVar);
            for (zut zutVar : this.e) {
                zutVar.getClass();
                if (ofuVar instanceof isx) {
                    zutVar.a(((isx) ofuVar).b);
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                sm30.p(ufuVarI1, th);
                throw th2;
            }
        }
    }

    public final void f(ofu ofuVar, int i, int i2) {
        ofuVar.getClass();
        ia8 ia8Var = this.c;
        List listI = szi.I(ia8Var.d, i, i2);
        mkg mkgVar = this.d;
        if (listI != null) {
            mkgVar.f(ofuVar);
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                ((r3l) it.next()).b(ofuVar);
            }
            evt evtVarG = mkgVar.g(ofuVar);
            if (!evtVarG.b) {
                bwm.v(evtVarG.c, "Migration didn't properly handle: ");
                return;
            }
            mkgVar.e(ofuVar);
            p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            p2j.K(ofuVar, vzd.l((String) mkgVar.b));
            return;
        }
        if (szi.R(ia8Var, i, i2)) {
            throw new IllegalStateException(("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (ia8Var.s) {
            ufu ufuVarI1 = ofuVar.i1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                vei veiVarB = a.b();
                while (ufuVarI1.g1()) {
                    String strQ0 = ufuVarI1.Q0(0);
                    if (!c.t(strQ0, "sqlite_", false) && !strQ0.equals("android_metadata")) {
                        veiVarB.add(new Pair(strQ0, Boolean.valueOf(Intrinsics.f(ufuVarI1.Q0(1), "view"))));
                    }
                }
                vei veiVarA = a.a(veiVarB);
                sm30.p(ufuVarI1, null);
                ListIterator listIterator = veiVarA.listIterator(0);
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) ueiVar.next();
                    String str = (String) pair.b;
                    if (((Boolean) pair.c).booleanValue()) {
                        p2j.K(ofuVar, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        p2j.K(ofuVar, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    sm30.p(ufuVarI1, th);
                    throw th2;
                }
            }
        } else {
            mkgVar.b(ofuVar);
        }
        for (zut zutVar : this.e) {
            zutVar.getClass();
            if (ofuVar instanceof isx) {
                zutVar.b(((isx) ofuVar).b);
            }
        }
        mkgVar.a(ofuVar);
    }

    public final void g(ofu ofuVar) throws Throwable {
        Object fctVar;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = ufuVarI1.g1() && ufuVarI1.getLong(0) != 0;
            sm30.p(ufuVarI1, null);
            mkg mkgVar = this.d;
            if (z) {
                ufu ufuVarI2 = ofuVar.i1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strQ0 = ufuVarI2.g1() ? ufuVarI2.Q0(0) : null;
                    sm30.p(ufuVarI2, null);
                    if (!((String) mkgVar.b).equals(strQ0) && !((String) mkgVar.c).equals(strQ0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((String) mkgVar.b) + ", found: " + strQ0).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        sm30.p(ufuVarI2, th);
                        throw th2;
                    }
                }
            } else {
                p2j.K(ofuVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    ect ectVar = gct.c;
                    evt evtVarG = mkgVar.g(ofuVar);
                    if (!evtVarG.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + evtVarG.c).toString());
                    }
                    mkgVar.e(ofuVar);
                    p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    p2j.K(ofuVar, vzd.l((String) mkgVar.b));
                    fctVar = Unit.a;
                    if (!(fctVar instanceof fct)) {
                        p2j.K(ofuVar, "END TRANSACTION");
                    }
                    Throwable thB = gct.b(fctVar);
                    if (thB != null) {
                        p2j.K(ofuVar, "ROLLBACK TRANSACTION");
                        throw thB;
                    }
                } catch (Throwable th3) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th3);
                }
            }
            mkgVar.d(ofuVar);
            for (zut zutVar : this.e) {
                zutVar.getClass();
                if (ofuVar instanceof isx) {
                    zutVar.c(((isx) ofuVar).b);
                }
            }
            this.a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                sm30.p(ufuVarI1, th4);
                throw th5;
            }
        }
    }

    public final Object h(boolean z, Function2 function2, yk6 yk6Var) {
        return this.f.j0(z, function2, yk6Var);
    }

    public xut(ia8 ia8Var, ucr ucrVar, mth mthVar) {
        avt avtVar = ia8Var.g;
        this.c = ia8Var;
        this.d = new vut(-1, "", "");
        List list = ia8Var.e;
        this.e = list == null ? y9a.b : list;
        ArrayList arrayListT0 = CollectionsKt.t0(list == null ? y9a.b : list, new jd8(new ucr(this, (byte) 26)));
        Context context = ia8Var.a;
        String str = ia8Var.b;
        ksx ksxVar = ia8Var.c;
        pnj pnjVar = ia8Var.d;
        boolean z = ia8Var.f;
        Executor executor = ia8Var.h;
        Executor executor2 = ia8Var.i;
        Intent intent = ia8Var.j;
        boolean z2 = ia8Var.k;
        boolean z3 = ia8Var.l;
        Set set = ia8Var.m;
        String str2 = ia8Var.n;
        File file = ia8Var.o;
        Callable callable = ia8Var.p;
        List list2 = ia8Var.q;
        List list3 = ia8Var.r;
        boolean z4 = ia8Var.s;
        pfu pfuVar = ia8Var.t;
        CoroutineContext coroutineContext = ia8Var.u;
        context.getClass();
        avtVar.getClass();
        executor.getClass();
        executor2.getClass();
        lsx lsxVar = (lsx) ucrVar.invoke(new ia8(context, str, ksxVar, pnjVar, arrayListT0, z, avtVar, executor, executor2, intent, z2, z3, set, str2, file, callable, list2, list3, z4, pfuVar, coroutineContext));
        this.g = lsxVar;
        kvf kvfVar = new kvf(lsxVar);
        String str3 = ia8Var.b;
        this.f = new jqp(kvfVar, str3 == null ? ":memory:" : str3, mthVar);
        boolean z5 = avtVar == avt.WRITE_AHEAD_LOGGING;
        if (lsxVar != null) {
            lsxVar.setWriteAheadLoggingEnabled(z5);
        }
    }
}
