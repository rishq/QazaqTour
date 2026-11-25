package defpackage;

import com.google.android.gms.ads.internal.client.zzt;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z150 extends x0 implements g150, x150 {
    public final fp50 d;
    public final AtomicBoolean e;

    public z150(Set set, fp50 fp50Var) {
        super(set);
        this.e = new AtomicBoolean();
        this.d = fp50Var;
    }

    @Override // defpackage.g150
    public final void L() {
        int i = this.d.b;
        if (i == 2 || i == 5 || i == 4 || i == 6 || i == 7) {
            V1();
        }
    }

    public final void V1() {
        zzt zztVar;
        if (((Boolean) qb40.d.c.a(xa40.z7)).booleanValue() && this.e.compareAndSet(false, true) && (zztVar = this.d.e0) != null && zztVar.b == 3) {
            R1(new vp40(zztVar, (byte) 3));
        }
    }

    @Override // defpackage.x150
    public final void f() {
        if (this.d.b == 1) {
            V1();
        }
    }
}
