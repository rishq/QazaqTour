package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cq6 implements bq6 {
    public static final pk5 c = new pk5((byte) 2);
    public final abo a;
    public final AtomicReference b = new AtomicReference(null);

    public cq6(abo aboVar) {
        this.a = aboVar;
        aboVar.a(new e42(this, (byte) 7));
    }

    @Override // defpackage.bq6
    public final eml a(String str) {
        bq6 bq6Var = (bq6) this.b.get();
        return bq6Var == null ? c : bq6Var.a(str);
    }

    @Override // defpackage.bq6
    public final boolean b() {
        bq6 bq6Var = (bq6) this.b.get();
        return bq6Var != null && bq6Var.b();
    }

    @Override // defpackage.bq6
    public final void c(String str, long j, av2 av2Var) {
        String strL = rr4.l("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", strL, null);
        }
        this.a.a(new zq5(str, j, av2Var));
    }

    @Override // defpackage.bq6
    public final boolean d(String str) {
        bq6 bq6Var = (bq6) this.b.get();
        return bq6Var != null && bq6Var.d(str);
    }
}
