package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jn8 implements cwf {
    public final /* synthetic */ mn8 b;

    public jn8(mn8 mn8Var) {
        this.b = mn8Var;
    }

    @Override // defpackage.cwf
    public final boolean b(Uri uri, kz2 kz2Var, boolean z) {
        mn8 mn8Var = this.b;
        HashMap map = mn8Var.e;
        if (mn8Var.t == null) {
            ivf ivfVar = mn8Var.n;
            boolean z2 = ivfVar != null && ivfVar.c;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ln8 ln8Var = (ln8) map.get(uri);
            ln8Var.getClass();
            ewf ewfVar = ln8Var.a;
            int size = ewfVar.b.size();
            oc10 it = cgg.t(ewfVar.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (mn8Var.h((Uri) it.next(), jElapsedRealtime)) {
                    i++;
                }
            }
            int size2 = mn8Var.o.size();
            ofg ofgVarListIterator = mn8Var.o.listIterator(0);
            int i2 = 0;
            while (ofgVarListIterator.hasNext()) {
                ewf ewfVar2 = (ewf) ofgVarListIterator.next();
                if (z2 ? mn8Var.h(ewfVar2.b(), jElapsedRealtime) : mn8Var.f(ewfVar2, jElapsedRealtime)) {
                    i2++;
                }
            }
            vzi vziVar = new vzi(size, i, size2, i2, z2);
            mn8Var.d.getClass();
            wzi wziVarF = pv5.f(vziVar, kz2Var);
            if (wziVarF != null) {
                long j = wziVarF.b;
                if (z2 && wziVarF.a == 1) {
                    ivf ivfVar2 = mn8Var.n;
                    ivfVar2.getClass();
                    return ivfVar2.a(j);
                }
                ln8 ln8Var2 = (ln8) map.get(uri);
                if (ln8Var2 != null) {
                    return ln8Var2.a(uri, j, null);
                }
            }
        }
        return false;
    }

    @Override // defpackage.cwf
    public final void g() {
        this.b.f.remove(this);
    }
}
