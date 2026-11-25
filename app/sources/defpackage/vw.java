package defpackage;

import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vw implements q24 {
    public final ArrayList a;

    public vw(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.q24
    public final ad2 a(SessionConfiguration sessionConfiguration) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ad2 ad2VarA = ((q24) it.next()).a(sessionConfiguration);
            if (ad2VarA.c != 0) {
                return ad2VarA;
            }
        }
        return new ad2(0, (byte) 1);
    }
}
