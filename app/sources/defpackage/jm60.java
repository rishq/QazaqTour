package defpackage;

import java.util.HashMap;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jm60 implements Callable {
    public final /* synthetic */ byte b;
    public /* synthetic */ mm60 c;
    public /* synthetic */ String d;

    public /* synthetic */ jm60(byte b) {
        this.b = b;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = 0;
        switch (this.b) {
            case 0:
                mm60 mm60Var = this.c;
                String str = this.d;
                m560 m560VarR2 = mm60Var.W1().R2(str);
                HashMap map = new HashMap();
                map.put("platform", "android");
                map.put("package_name", str);
                map.put("gmp_version", 106000L);
                if (m560VarR2 != null) {
                    String strH = m560VarR2.h();
                    if (strH != null) {
                        map.put("app_version", strH);
                    }
                    map.put("app_version_int", Long.valueOf(m560VarR2.y()));
                    map.put("dynamite_version", Long.valueOf(m560VarR2.N()));
                }
                return map;
            case 1:
                mm60 mm60Var2 = this.c;
                String str2 = this.d;
                jm60 jm60Var = new jm60(b);
                jm60Var.c = mm60Var2;
                jm60Var.d = str2;
                return new wr60(jm60Var);
            default:
                g620 g620Var = new g620(this.c, this.d, false, (byte) 29);
                or30 or30Var = new or30("internal.remoteConfig", (byte) 1);
                or30Var.c.put("getValue", new wr60(g620Var));
                return or30Var;
        }
    }
}
