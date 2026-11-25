package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class oa50 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f000 c;

    public /* synthetic */ oa50(f000 f000Var, byte b) {
        this.b = b;
        this.c = f000Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        byte b2 = 1;
        f000 f000Var = this.c;
        switch (b) {
            case 0:
                ((pa50) f000Var.d).a.b((ConcurrentHashMap) f000Var.c, false);
                break;
            case 1:
                ((pa50) f000Var.d).a.b((ConcurrentHashMap) f000Var.c, true);
                break;
            default:
                sa50 sa50Var = ((pa50) f000Var.d).a;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f000Var.c;
                sa50Var.getClass();
                if (!concurrentHashMap.isEmpty()) {
                    sa50Var.a(concurrentHashMap);
                    String strB = sa50Var.f.b(concurrentHashMap);
                    zvz.N(strB);
                    if (((Boolean) qb40.d.c.a(xa40.Jc)).booleanValue() || sa50Var.e) {
                        sa50Var.c.execute(new l650(sa50Var, strB, b2));
                    }
                } else {
                    zvz.R("Empty paramMap.");
                }
                break;
        }
    }
}
