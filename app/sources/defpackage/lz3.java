package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lz3 implements oz3 {
    public final /* synthetic */ nz3 a;

    public lz3(nz3 nz3Var) {
        this.a = nz3Var;
    }

    @Override // defpackage.oz3
    public final lpi a(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((oz3) it.next()).a(totalCaptureResult));
        }
        wgi wgiVar = new wgi(new ArrayList(arrayList), true, pg9.b());
        gz3 gz3Var = new gz3((byte) 3);
        return k4q.c0(wgiVar, new ox50((Object) gz3Var, (byte) 26), pg9.b());
    }

    @Override // defpackage.oz3
    public final boolean b() {
        Iterator it = this.a.a.iterator();
        while (it.hasNext()) {
            if (((oz3) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oz3
    public final void c() {
        Iterator it = this.a.a.iterator();
        while (it.hasNext()) {
            ((oz3) it.next()).c();
        }
    }
}
