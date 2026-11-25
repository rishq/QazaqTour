package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n8a extends uq50 {
    public final /* synthetic */ vc0 g;

    public n8a(vc0 vc0Var) {
        this.g = vc0Var;
    }

    @Override // defpackage.uq50
    public final void S(Throwable th) {
        ((r8a) this.g.b).f(th);
    }

    @Override // defpackage.uq50
    public final void U(opv opvVar) {
        vc0 vc0Var = this.g;
        vc0Var.c = opvVar;
        opv opvVar2 = (opv) vc0Var.c;
        r8a r8aVar = (r8a) vc0Var.b;
        c66 c66Var = r8aVar.g;
        en8 en8Var = r8aVar.i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? x8a.a() : p45.M();
        rt60 rt60Var = new rt60();
        rt60Var.b = c66Var;
        rt60Var.c = opvVar2;
        rt60Var.d = en8Var;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                rt60Var.y(str, 0, str.length(), 1, true, new tx9(str, (byte) 2));
            }
        }
        vc0Var.a = rt60Var;
        r8a r8aVar2 = (r8a) vc0Var.b;
        ArrayList arrayList = new ArrayList();
        r8aVar2.a.writeLock().lock();
        try {
            r8aVar2.c = (byte) 1;
            arrayList.addAll(r8aVar2.b);
            r8aVar2.b.clear();
            r8aVar2.a.writeLock().unlock();
            r8aVar2.d.post(new p8a(arrayList, r8aVar2.c, null));
        } catch (Throwable th) {
            r8aVar2.a.writeLock().unlock();
            throw th;
        }
    }
}
