package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class eo60 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ zn60 c;
    public /* synthetic */ Bundle d;
    public /* synthetic */ String e;

    public /* synthetic */ eo60(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.b) {
            case 0:
                zn60 zn60Var = this.c;
                Bundle bundle = this.d;
                String str = this.e;
                boolean zIsEmpty = bundle.isEmpty();
                ax60 ax60Var = zn60Var.b;
                if (zIsEmpty) {
                    vy30 vy30Var = ax60Var.d;
                    ax60.A(vy30Var);
                    vy30Var.b3(str);
                    return;
                } else {
                    vy30 vy30Var2 = ax60Var.d;
                    ax60.A(vy30Var2);
                    vy30Var2.K2(bundle, str);
                    vy30 vy30Var3 = ax60Var.d;
                    ax60.A(vy30Var3);
                    vy30Var3.E0(bundle, str);
                    return;
                }
            default:
                zn60 zn60Var2 = this.c;
                Bundle bundle2 = this.d;
                String str2 = this.e;
                ax60 ax60Var2 = zn60Var2.b;
                Cursor cursorRawQuery = null;
                boolean zE2 = ax60Var2.T().e2(null, se40.d1);
                boolean zE3 = ax60Var2.T().e2(null, se40.f1);
                if (bundle2.isEmpty() && zE2 && zE3) {
                    vy30 vy30Var4 = ax60Var2.d;
                    ax60.A(vy30Var4);
                    vy30Var4.b3(str2);
                    return;
                }
                vy30 vy30Var5 = ax60Var2.d;
                ax60.A(vy30Var5);
                vy30Var5.K2(bundle2, str2);
                if (zE3) {
                    vy30 vy30Var6 = ax60Var2.d;
                    ax60.A(vy30Var6);
                    boolean z2 = false;
                    try {
                        try {
                            cursorRawQuery = vy30Var6.a2().rawQuery("select timestamp from raw_events where app_id=? and name = '_f' limit 1;", new String[]{str2});
                            if (cursorRawQuery.moveToFirst()) {
                                long j = cursorRawQuery.getLong(0);
                                try {
                                    try {
                                        ((ln60) vy30Var6.c).o.getClass();
                                        z = System.currentTimeMillis() < j + AbstractTrafficShapingHandler.DEFAULT_MAX_TIME;
                                        try {
                                            z2 = vy30Var6.d2("select count(*) from raw_events where app_id=? and name not like '!_%' escape '!' limit 1;", new String[]{str2}, 0L) > 0;
                                            cursorRawQuery.close();
                                        } catch (SQLiteException e) {
                                            e = e;
                                            vy30Var6.j().h.a(e, "Error checking backfill conditions");
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                        }
                                    } catch (SQLiteException e2) {
                                        e = e2;
                                        e = e;
                                        z = false;
                                        vy30Var6.j().h.a(e, "Error checking backfill conditions");
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (z) {
                                            vy30 vy30Var7 = ax60Var2.d;
                                            ax60.A(vy30Var7);
                                            vy30Var7.E0(bundle2, str2);
                                        }
                                        return;
                                    }
                                } catch (SQLiteException e3) {
                                    e = e3;
                                }
                                if (z && !z2) {
                                    vy30 vy30Var8 = ax60Var2.d;
                                    ax60.A(vy30Var8);
                                    vy30Var8.E0(bundle2, str2);
                                }
                            } else {
                                cursorRawQuery.close();
                            }
                        } catch (Throwable th) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e4) {
                        e = e4;
                    }
                    return;
                }
                return;
        }
    }
}
