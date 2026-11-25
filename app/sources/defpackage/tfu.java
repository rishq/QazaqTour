package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import ch.qos.logback.core.CoreConstants;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tfu implements Closeable {
    public static final zaa g = new zaa("proto");
    public final mwu b;
    public final qyx c;
    public final qyx d;
    public final zs2 e;
    public final eor f;

    public tfu(qyx qyxVar, qyx qyxVar2, zs2 zs2Var, mwu mwuVar, eor eorVar) {
        this.b = mwuVar;
        this.c = qyxVar;
        this.d = qyxVar2;
        this.e = zs2Var;
        this.f = eorVar;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, qv2 qv2Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(qv2Var.a, String.valueOf(q5r.a(qv2Var.c))));
        byte[] bArr = qv2Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static String h(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((iu2) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }

    public static Object i(Cursor cursor, rfu rfuVar) {
        try {
            return rfuVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        mwu mwuVar = this.b;
        Objects.requireNonNull(mwuVar);
        qyx qyxVar = this.d;
        long jA = qyxVar.a();
        while (true) {
            try {
                return mwuVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (qyxVar.a() >= ((long) this.e.c) + jA) {
                    throw new SynchronizationException("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(rfu rfuVar) {
        SQLiteDatabase sQLiteDatabaseA = a();
        sQLiteDatabaseA.beginTransaction();
        try {
            Object objApply = rfuVar.apply(sQLiteDatabaseA);
            sQLiteDatabaseA.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, qv2 qv2Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long lB = b(sQLiteDatabase, qv2Var);
        if (lB == null) {
            return arrayList;
        }
        i(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lB.toString()}, null, null, null, String.valueOf(i)), new f4d(this, arrayList, qv2Var, (byte) 3));
        return arrayList;
    }

    public final void f(long j, fdj fdjVar, String str) {
        c(new z5e((Object) str, (Object) fdjVar, j, (byte) 8));
    }

    public final Object g(q2y q2yVar) {
        SQLiteDatabase sQLiteDatabaseA = a();
        qyx qyxVar = this.d;
        long jA = qyxVar.a();
        while (true) {
            try {
                sQLiteDatabaseA.beginTransaction();
                try {
                    Object objA = q2yVar.a();
                    sQLiteDatabaseA.setTransactionSuccessful();
                    return objA;
                } finally {
                    sQLiteDatabaseA.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (qyxVar.a() >= ((long) this.e.c) + jA) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
