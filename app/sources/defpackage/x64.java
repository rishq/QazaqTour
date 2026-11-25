package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x64 extends y64 {
    public final /* synthetic */ y830 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;

    public x64(y830 y830Var, String str, boolean z) {
        this.c = y830Var;
        this.d = str;
        this.e = z;
    }

    @Override // defpackage.y64
    public final void b() {
        y830 y830Var = this.c;
        WorkDatabase workDatabase = y830Var.c;
        workDatabase.c();
        try {
            Iterator it = workDatabase.E().k(this.d).iterator();
            while (it.hasNext()) {
                y64.a(y830Var, (String) it.next());
            }
            workDatabase.x();
            workDatabase.t();
            if (this.e) {
                bwu.b(y830Var.b, y830Var.c, y830Var.e);
            }
        } catch (Throwable th) {
            workDatabase.t();
            throw th;
        }
    }
}
