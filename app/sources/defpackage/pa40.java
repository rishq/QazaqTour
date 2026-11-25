package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pa40 implements Callable {
    public final /* synthetic */ byte b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        Object[] objArr = 0;
        String str2 = null;
        switch (this.b) {
            case 0:
                return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
            case 1:
                or30 or30Var = new or30("internal.platform", (byte) 4);
                or30Var.c.put("getVersion", new or30("getVersion", objArr == true ? 1 : 0));
                return or30Var;
            case 2:
                g470 g470Var = g470.A;
                g470Var.getClass();
                return new fl50(System.currentTimeMillis() - g470Var.g.d().n().f);
            case 3:
                g470 g470Var2 = g470.A;
                ay3 ay3Var = g470Var2.m;
                synchronized (ay3Var.e) {
                    str = (String) ay3Var.d;
                    break;
                }
                return new pk50(str, g470Var2.m.h(), (byte) 1);
            case 4:
                Bundle bundle = new Bundle();
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free", runtime.freeMemory());
                bundle.putLong("runtime_max", runtime.maxMemory());
                bundle.putLong("runtime_total", runtime.totalMemory());
                bundle.putInt("web_view_count", g470.A.g.j.get());
                return new kk50(bundle, (byte) 1);
            case 5:
                qa40 qa40Var = xa40.U4;
                qb40 qb40Var = qb40.d;
                byte b = 3;
                if (!((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    return new gk50(str2, b);
                }
                if (!((Boolean) qb40Var.c.a(xa40.d5)).booleanValue()) {
                    u4u u4uVar = g470.A.v;
                    return new gk50(u4u.i(), b);
                }
                String strI = el50.c;
                if (strI == null) {
                    u4u u4uVar2 = g470.A.v;
                    strI = u4u.i();
                    el50.c = strI;
                }
                return new gk50(strI, b);
            case 6:
                return new ql50(new JSONObject(), (byte) 2);
            case 7:
                HashMap map = new HashMap();
                qa40 qa40Var2 = xa40.N;
                qb40 qb40Var2 = qb40.d;
                String str3 = (String) qb40Var2.c.a(qa40Var2);
                if (str3 != null && !str3.isEmpty()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) qb40Var2.c.a(xa40.O)).intValue()) {
                        for (String str4 : str3.split(",", -1)) {
                            map.put(str4, aw40.a(str4));
                        }
                    }
                }
                return new ql50(map, (byte) 5);
            default:
                return null;
        }
    }

    public /* synthetic */ pa40(byte b) {
        this.b = b;
    }
}
