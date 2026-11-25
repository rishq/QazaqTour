package defpackage;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ec60 implements Runnable {
    public final /* synthetic */ byte b = 1;
    public final int c;
    public final String d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public ec60(String str, lg60 lg60Var, int i, IOException iOException, byte[] bArr, Map map) {
        this.e = lg60Var;
        this.c = i;
        this.f = iOException;
        this.g = bArr;
        this.d = str;
        this.h = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                uj60 uj60Var = ((ln60) ((qc60) this.h).c).i;
                ln60.c(uj60Var);
                boolean z = uj60Var.d;
                qc60 qc60Var = (qc60) this.h;
                if (!z) {
                    Log.println(6, qc60Var.e2(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (qc60Var.e == 0) {
                    wu30 wu30Var = ((ln60) qc60Var.c).h;
                    if (wu30Var.g == null) {
                        synchronized (wu30Var) {
                            try {
                                if (wu30Var.g == null) {
                                    ApplicationInfo applicationInfo = ((ln60) wu30Var.c).b.getApplicationInfo();
                                    String processName = isg.i;
                                    if (processName == null) {
                                        processName = Application.getProcessName();
                                        isg.i = processName;
                                    }
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        wu30Var.g = Boolean.valueOf(str != null && str.equals(processName));
                                    }
                                    if (wu30Var.g == null) {
                                        wu30Var.g = Boolean.TRUE;
                                        wu30Var.j().h.b("My process not in the list of running processes");
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    boolean zBooleanValue = wu30Var.g.booleanValue();
                    qc60Var = (qc60) this.h;
                    if (zBooleanValue) {
                        qc60Var.e = 'C';
                    } else {
                        qc60Var.e = 'c';
                    }
                    break;
                }
                if (qc60Var.f < 0) {
                    qc60Var.f = 106000L;
                }
                char cCharAt = "01VDIWEA?".charAt(this.c);
                qc60 qc60Var2 = (qc60) this.h;
                char c = qc60Var2.e;
                long j = qc60Var2.f;
                String strZ1 = qc60.Z1(true, this.d, this.e, this.f, this.g);
                StringBuilder sb = new StringBuilder("2");
                sb.append(cCharAt);
                sb.append(c);
                sb.append(j);
                String strP = u.p(sb, ServerSentEventKt.COLON, strZ1);
                if (strP.length() > 1024) {
                    strP = this.d.substring(0, 1024);
                }
                n35 n35Var = uj60Var.h;
                if (n35Var != null) {
                    String str2 = (String) n35Var.b;
                    String str3 = (String) n35Var.e;
                    uj60 uj60Var2 = (uj60) n35Var.f;
                    uj60Var2.S1();
                    if (((uj60) n35Var.f).c2().getLong((String) n35Var.d, 0L) == 0) {
                        n35Var.c();
                    }
                    long j2 = uj60Var2.c2().getLong(str3, 0L);
                    if (j2 <= 0) {
                        SharedPreferences.Editor editorEdit = uj60Var2.c2().edit();
                        editorEdit.putString(str2, strP);
                        editorEdit.putLong(str3, 1L);
                        editorEdit.apply();
                        return;
                    }
                    long j3 = j2 + 1;
                    boolean z2 = (uj60Var2.Q1().h3().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j3;
                    SharedPreferences.Editor editorEdit2 = uj60Var2.c2().edit();
                    if (z2) {
                        editorEdit2.putString(str2, strP);
                    }
                    editorEdit2.putLong(str3, j3);
                    editorEdit2.apply();
                    return;
                }
                return;
            default:
                ((lg60) this.e).i(this.d, this.c, (Throwable) this.f, (byte[]) this.g, (Map) this.h);
                return;
        }
    }

    public ec60(qc60 qc60Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.c = i;
        this.d = str;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = qc60Var;
    }
}
