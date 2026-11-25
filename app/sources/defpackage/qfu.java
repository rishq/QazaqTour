package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;
import com.alltrails.alltrails.StartActivity;
import com.google.android.gms.tasks.Task;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qfu implements rfu, wk6, nyq, x3e, cr00, sg5 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qfu(lxc lxcVar) {
        this.b = (byte) 4;
    }

    public static /* synthetic */ void e() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void f(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void g(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void i(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new UnsupportedOperationException(str + obj);
    }

    @Override // defpackage.rfu
    public Object apply(Object obj) {
        switch (this.b) {
            case 0:
                Cursor cursorRawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        rt60 rt60VarA = qv2.a();
                        rt60VarA.F(cursorRawQuery.getString(1));
                        rt60VarA.d = q5r.b(cursorRawQuery.getInt(2));
                        String string = cursorRawQuery.getString(3);
                        rt60VarA.c = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(rt60VarA.b());
                        break;
                    }
                    return arrayList;
                } finally {
                    cursorRawQuery.close();
                }
            default:
                return Boolean.TRUE;
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        switch (this.b) {
            case 24:
                return TransportRegistrar.lambda$getComponents$0(lxcVar);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return TransportRegistrar.lambda$getComponents$1(lxcVar);
            default:
                return TransportRegistrar.lambda$getComponents$2(lxcVar);
        }
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        boolean z;
        if (task.isSuccessful()) {
            hr2 hr2Var = (hr2) task.getResult();
            hct hctVar = hct.l;
            hctVar.l("Crashlytics report successfully enqueued to DataTransport: " + hr2Var.b);
            File file = hr2Var.c;
            if (file.delete()) {
                hctVar.l("Deleted report file: " + file.getPath());
            } else {
                hctVar.D("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", task.getException());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public boolean m() {
        switch (this.b) {
            case 12:
                return false;
            default:
                int i = StartActivity.K1;
                return true;
        }
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        ((dpi) obj).getClass();
        return true;
    }

    public /* synthetic */ qfu(byte b) {
        this.b = b;
    }

    @Override // defpackage.cr00
    public void a(Exception exc) {
    }
}
