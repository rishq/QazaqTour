package defpackage;

import com.google.android.gms.internal.ads.zzfcj;
import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ir50 {
    public final xq50 a;
    public final vp40 b;
    public gu50 d;
    public byte e = 1;
    public final ArrayDeque c = new ArrayDeque();

    public ir50(xq50 xq50Var, sq50 sq50Var, vp40 vp40Var) {
        this.a = xq50Var;
        this.b = vp40Var;
        sq50Var.a = new w030((Object) this, (byte) 19);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void a() {
        bo50 bo50Var;
        if (((Boolean) qb40.d.c.a(xa40.T5)).booleanValue() && !g470.A.g.d().n().j) {
            this.c.clear();
            return;
        }
        synchronized (this) {
            boolean z = false;
            Object[] objArr = 0;
            if (this.d == null) {
                while (true) {
                    if (!this.c.isEmpty()) {
                        bo50Var = (bo50) this.c.pollFirst();
                        if (bo50Var == null) {
                            break;
                        }
                        cr50 cr50Var = bo50Var.g;
                        if (cr50Var != null) {
                            xq50 xq50Var = this.a;
                            synchronized (xq50Var) {
                                wq50 wq50Var = (wq50) ((ConcurrentHashMap) xq50Var.c).get(cr50Var);
                                if (wq50Var != null) {
                                    zzfcj zzfcjVar = (zzfcj) xq50Var.d;
                                    wq50Var.a();
                                    if (wq50Var.a.size() < zzfcjVar.f) {
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
                gu50 gu50Var = new gu50(this.a, this.b, bo50Var);
                this.d = gu50Var;
                m330 m330Var = new m330(this, bo50Var, z, (byte) 21);
                synchronized (gu50Var) {
                    y460 y460VarH = ha50.h((k460) gu50Var.d, new ry30((byte) 15), bo50Var.e);
                    y460VarH.k(new d660(y460VarH, m330Var, objArr == true ? 1 : 0), bo50Var.e);
                }
            }
        }
    }
}
