package defpackage;

import com.google.android.gms.wearable.internal.zzho;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dp60 extends po60 {
    public final ArrayList d;

    public dp60(vg40 vg40Var, ArrayList arrayList) {
        super(vg40Var);
        this.d = arrayList;
    }

    @Override // defpackage.mq30
    public final void n3(zzho zzhoVar) {
        i4(new v150(wsy.h(zzhoVar.b), zzhoVar.c));
        if (zzhoVar.b != 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((FutureTask) it.next()).cancel(true);
            }
        }
    }
}
