package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sy3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bz3 c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ sy3(bz3 bz3Var, ArrayList arrayList, byte b) {
        this.b = b;
        this.c = bz3Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ko40 ko40Var;
        switch (this.b) {
            case 0:
                bz3 bz3Var = this.c;
                ArrayList arrayList = this.d;
                ky3 ky3Var = bz3Var.i;
                try {
                    bz3Var.H(arrayList);
                    return;
                } finally {
                    ky3Var.l();
                }
            default:
                bz3 bz3Var2 = this.c;
                ArrayList<xq2> arrayList2 = this.d;
                ArrayList arrayList3 = new ArrayList();
                boolean z = false;
                boolean z2 = false;
                for (xq2 xq2Var : arrayList2) {
                    if (bz3Var2.b.v(xq2Var.a)) {
                        ((LinkedHashMap) bz3Var2.b.d).remove(xq2Var.a);
                        arrayList3.add(xq2Var.a);
                        if (xq2Var.b == h4r.class) {
                            z2 = true;
                        }
                    }
                }
                if (arrayList3.isEmpty()) {
                    return;
                }
                bz3Var2.u("Use cases [" + TextUtils.join(", ", arrayList3) + "] now DETACHED for camera", null);
                if (z2) {
                    bz3Var2.i.h.e = null;
                }
                bz3Var2.q();
                if (bz3Var2.b.t().isEmpty()) {
                    ky3 ky3Var2 = bz3Var2.i;
                    tf30 tf30Var = ky3Var2.m;
                    boolean z3 = tf30Var.d;
                    tf30Var.d = false;
                    ky3Var2.u(false);
                } else {
                    bz3Var2.M();
                    bz3Var2.L();
                }
                if (!bz3Var2.b.q().isEmpty()) {
                    bz3Var2.K();
                    bz3Var2.D();
                    if (bz3Var2.f == xy3.OPENED) {
                        bz3Var2.C();
                        return;
                    }
                    return;
                }
                bz3Var2.i.l();
                bz3Var2.D();
                bz3Var2.i.t(false);
                bz3Var2.n = bz3Var2.A();
                bz3Var2.u("Closing camera.", null);
                switch (bz3Var2.f.ordinal()) {
                    case 3:
                    case 4:
                        oo3.D(null, bz3Var2.l == null);
                        bz3Var2.E(xy3.INITIALIZED);
                        return;
                    case 5:
                    default:
                        bz3Var2.u("close() ignored due to being in state: " + bz3Var2.f, null);
                        return;
                    case 6:
                    case 7:
                    case 8:
                        if (bz3Var2.j.a() || ((ko40Var = (ko40) bz3Var2.M.c) != null && !((AtomicBoolean) ko40Var.d).get())) {
                            z = true;
                        }
                        bz3Var2.M.e();
                        bz3Var2.E(xy3.CLOSING);
                        if (z) {
                            oo3.D(null, bz3Var2.r.isEmpty());
                            bz3Var2.s();
                            return;
                        }
                        return;
                    case 9:
                    case 10:
                        bz3Var2.E(xy3.CLOSING);
                        bz3Var2.r();
                        return;
                }
        }
    }
}
