package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q440 extends d540 {
    public final /* synthetic */ byte i = 1;
    public Object j;
    public final Object k;

    public q440(k440 k440Var, z140 z140Var, int i, Context context) {
        super(k440Var, "bG+XqwiSuuiSQqDJYzFySEsAbIA1H8uMEv4Fq5XreeaHTwzYlb/A5xSXvgG7+Sns", "APVOkq0Gz4B2bIz+C2PxrsnZ7/n2oTnYdV7sM1bdTS4=", z140Var, i, 31);
        this.j = null;
        this.k = context;
    }

    @Override // defpackage.d540
    public final void a() {
        switch (this.i) {
            case 0:
                if (((View) this.k) == null) {
                    return;
                }
                Boolean bool = (Boolean) qb40.d.c.a(xa40.A2);
                boolean zBooleanValue = bool.booleanValue();
                Object[] objArr = (Object[]) this.f.invoke(null, (View) this.k, (Activity) this.j, bool);
                synchronized (this.e) {
                    try {
                        z140 z140Var = this.e;
                        long jLongValue = ((Long) objArr[0]).longValue();
                        z140Var.d();
                        m240.u0((m240) z140Var.c, jLongValue);
                        z140 z140Var2 = this.e;
                        long jLongValue2 = ((Long) objArr[1]).longValue();
                        z140Var2.d();
                        m240.w0((m240) z140Var2.c, jLongValue2);
                        if (zBooleanValue) {
                            z140 z140Var3 = this.e;
                            String str = (String) objArr[2];
                            z140Var3.d();
                            m240.v0((m240) z140Var3.c, str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                z140 z140Var4 = this.e;
                z140Var4.d();
                m240.b0((m240) z140Var4.c, -1L);
                z140 z140Var5 = this.e;
                z140Var5.d();
                m240.W((m240) z140Var5.c, -1L);
                Context context = (Context) this.k;
                if (context == null) {
                    context = this.b.a;
                }
                List list = (List) this.j;
                if (list == null) {
                    list = (List) this.f.invoke(null, context);
                    this.j = list;
                }
                if (list == null || list.size() != 2) {
                    return;
                }
                synchronized (this.e) {
                    z140 z140Var6 = this.e;
                    long jLongValue3 = ((Long) ((List) this.j).get(0)).longValue();
                    z140Var6.d();
                    m240.b0((m240) z140Var6.c, jLongValue3);
                    z140 z140Var7 = this.e;
                    long jLongValue4 = ((Long) ((List) this.j).get(1)).longValue();
                    z140Var7.d();
                    m240.W((m240) z140Var7.c, jLongValue4);
                    break;
                }
                return;
        }
    }

    public q440(k440 k440Var, z140 z140Var, int i, View view, Activity activity) {
        super(k440Var, "rbM1+IJKml7pK+8stsIEoLVWU08Pr9FbdEoZJlCacgPQDaiImdRY7YZ1yR+usDwp", "qIQ8RScVvIrhv3pJZgjHxMU1QEZI7Qp5PW5iOiVriA8=", z140Var, i, 62);
        this.k = view;
        this.j = activity;
    }
}
