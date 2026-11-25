package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f4d implements wk6, l7o, rfu {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ f4d(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
        this.e = obj3;
    }

    @Override // defpackage.rfu
    public Object apply(Object obj) throws Throwable {
        long jInsert;
        Cursor cursor;
        tfu tfuVar;
        byte b = this.b;
        int i = 0;
        int i2 = 1;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 2:
                tfu tfuVar2 = (tfu) obj4;
                ys2 ys2Var = (ys2) obj3;
                paa paaVar = ys2Var.c;
                String str = ys2Var.a;
                qv2 qv2Var = (qv2) obj2;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                long jSimpleQueryForLong = tfuVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * tfuVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong();
                zs2 zs2Var = tfuVar2.e;
                if (jSimpleQueryForLong >= zs2Var.a) {
                    tfuVar2.f(1L, fdj.CACHE_FULL, str);
                    return -1L;
                }
                Long lB = tfu.b(sQLiteDatabase, qv2Var);
                if (lB != null) {
                    jInsert = lB.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", qv2Var.a);
                    contentValues.put("priority", Integer.valueOf(q5r.a(qv2Var.c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = qv2Var.b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    jInsert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                int i3 = zs2Var.e;
                byte[] bArr2 = paaVar.b;
                boolean z = bArr2.length <= i3;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(jInsert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(ys2Var.d));
                contentValues2.put("uptime_ms", Long.valueOf(ys2Var.e));
                contentValues2.put("payload_encoding", paaVar.a.a);
                contentValues2.put("code", ys2Var.b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z));
                contentValues2.put("payload", z ? bArr2 : new byte[0]);
                contentValues2.put("product_id", ys2Var.g);
                contentValues2.put("pseudonymous_id", ys2Var.h);
                contentValues2.put("experiment_ids_clear_blob", ys2Var.i);
                contentValues2.put("experiment_ids_encrypted_blob", ys2Var.j);
                long jInsert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z) {
                    int iCeil = (int) Math.ceil(((double) bArr2.length) / ((double) i3));
                    for (int i4 = 1; i4 <= iCeil; i4++) {
                        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, (i4 - 1) * i3, Math.min(i4 * i3, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(jInsert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i4));
                        contentValues3.put("bytes", bArrCopyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(ys2Var.f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(jInsert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(jInsert2);
            default:
                tfu tfuVar3 = (tfu) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                qv2 qv2Var2 = (qv2) obj2;
                Cursor cursor2 = (Cursor) obj;
                while (cursor2.moveToNext()) {
                    long j = cursor2.getLong(i);
                    int i5 = cursor2.getInt(7) != 0 ? i2 : i;
                    xs2 xs2Var = new xs2();
                    xs2Var.i = new HashMap();
                    String string = cursor2.getString(i2);
                    if (string == null) {
                        k530.j("Null transportName");
                        return null;
                    }
                    xs2Var.b = string;
                    xs2Var.g = Long.valueOf(cursor2.getLong(2));
                    xs2Var.h = Long.valueOf(cursor2.getLong(3));
                    if (i5 != 0) {
                        String string2 = cursor2.getString(4);
                        xs2Var.f = new paa(string2 == null ? tfu.g : new zaa(string2), cursor2.getBlob(5));
                        tfuVar = tfuVar3;
                    } else {
                        String string3 = cursor2.getString(4);
                        zaa zaaVar = string3 == null ? tfu.g : new zaa(string3);
                        Cursor cursorQuery = tfuVar3.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            int length = i;
                            while (cursorQuery.moveToNext()) {
                                byte[] blob = cursorQuery.getBlob(i);
                                arrayList2.add(blob);
                                length += blob.length;
                            }
                            byte[] bArr3 = new byte[length];
                            int length2 = i;
                            int i6 = length2;
                            while (i6 < arrayList2.size()) {
                                byte[] bArr4 = (byte[]) arrayList2.get(i6);
                                tfu tfuVar4 = tfuVar3;
                                cursor = cursorQuery;
                                try {
                                    System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
                                    length2 += bArr4.length;
                                    i6++;
                                    cursorQuery = cursor;
                                    tfuVar3 = tfuVar4;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            tfuVar = tfuVar3;
                            cursorQuery.close();
                            xs2Var.f = new paa(zaaVar, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = cursorQuery;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        xs2Var.d = Integer.valueOf(cursor2.getInt(6));
                    }
                    if (!cursor2.isNull(8)) {
                        xs2Var.e = Integer.valueOf(cursor2.getInt(8));
                    }
                    if (!cursor2.isNull(9)) {
                        xs2Var.c = cursor2.getString(9);
                    }
                    if (!cursor2.isNull(10)) {
                        xs2Var.j = cursor2.getBlob(10);
                    }
                    if (!cursor2.isNull(11)) {
                        xs2Var.k = cursor2.getBlob(11);
                    }
                    arrayList.add(new iu2(j, qv2Var2, xs2Var.b()));
                    tfuVar3 = tfuVar;
                    i = 0;
                    i2 = 1;
                }
                return null;
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        uq5 uq5Var;
        g4d g4dVar = (g4d) this.d;
        Task task2 = (Task) this.c;
        Task task3 = (Task) this.e;
        if (!task2.isSuccessful() || task2.getResult() == null) {
            return Tasks.d(Boolean.FALSE);
        }
        uq5 uq5Var2 = (uq5) task2.getResult();
        return (task3.isSuccessful() && (uq5Var = (uq5) task3.getResult()) != null && uq5Var2.c.equals(uq5Var.c)) ? Tasks.d(Boolean.FALSE) : g4dVar.d.d(uq5Var2).continueWith(g4dVar.b, new e4d(g4dVar));
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        opv opvVar = (opv) this.d;
        Task task = (Task) this.c;
        dq6 dq6Var = (dq6) this.e;
        try {
            uq5 uq5Var = (uq5) task.getResult();
            if (uq5Var != null) {
                ((Executor) opvVar.d).execute(new tut(dq6Var, ((z930) opvVar.c).j(uq5Var), (byte) 1));
            }
        } catch (FirebaseRemoteConfigException e) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e);
        }
    }
}
