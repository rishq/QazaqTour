package defpackage;

import com.google.android.gms.internal.measurement.zzc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l740 {
    public final gi40 a;
    public gi40 b;
    public final hys c;
    public final ne20 d;

    public l740() {
        gi40 gi40Var = new gi40((byte) 14);
        this.a = gi40Var;
        this.b = ((gi40) gi40Var.d).j();
        hys hysVar = new hys((byte) 21);
        hysVar.c = new ms30("", 0L, null);
        hysVar.d = new ms30("", 0L, null);
        hysVar.e = new ArrayList();
        this.c = hysVar;
        this.d = new ne20((byte) 4);
        hq30 hq30Var = new hq30((byte) 0);
        hq30Var.c = this;
        j0f j0fVar = (j0f) gi40Var.f;
        j0fVar.a.put("internal.registerCallback", hq30Var);
        hq30 hq30Var2 = new hq30((byte) 1);
        hq30Var2.c = this;
        j0fVar.a.put("internal.eventLogger", hq30Var2);
    }

    public final void a(l760 l760Var) throws zzc {
        sy30 sy30Var;
        gi40 gi40Var = this.a;
        try {
            this.b = ((gi40) gi40Var.d).j();
            if (gi40Var.i(this.b, (n760[]) l760Var.n().toArray(new n760[0])) instanceof gx30) {
                throw new IllegalStateException("Program loading failed");
            }
            for (k760 k760Var : l760Var.m().o()) {
                ks60 ks60VarN = k760Var.n();
                String strM = k760Var.m();
                Iterator it = ks60VarN.iterator();
                while (it.hasNext()) {
                    b140 b140VarI = gi40Var.i(this.b, (n760) it.next());
                    if (!(b140VarI instanceof p040)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    gi40 gi40Var2 = this.b;
                    if (gi40Var2.v(strM)) {
                        b140 b140VarE = gi40Var2.e(strM);
                        if (!(b140VarE instanceof sy30)) {
                            throw new IllegalStateException("Invalid function name: " + strM);
                        }
                        sy30Var = (sy30) b140VarE;
                    } else {
                        sy30Var = null;
                    }
                    if (sy30Var == null) {
                        throw new IllegalStateException("Rule function is undefined: " + strM);
                    }
                    sy30Var.a(this.b, Collections.singletonList(b140VarI));
                }
            }
        } catch (Throwable th) {
            throw new zzc(th);
        }
    }

    public final boolean b(ms30 ms30Var) {
        hys hysVar = this.c;
        try {
            hysVar.c = ms30Var;
            hysVar.d = (ms30) ms30Var.clone();
            ((ArrayList) hysVar.e).clear();
            ((gi40) this.a.e).z("runtime.counter", new ow30(Double.valueOf(0.0d)));
            this.d.v(this.b.j(), hysVar);
            return (((ms30) hysVar.d).equals((ms30) hysVar.c) && ((ArrayList) hysVar.e).isEmpty()) ? false : true;
        } catch (Throwable th) {
            throw new zzc(th);
        }
    }
}
