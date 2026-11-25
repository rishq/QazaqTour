package defpackage;

import android.content.res.Resources;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class rpp {
    public final qpp a;
    public final long b;
    public final nz2 c;
    public final ArrayList d;

    public rpp(qpp qppVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        float f = Resources.getSystem().getDisplayMetrics().density;
        qppVar.getClass();
        this.a = qppVar;
        this.b = jCurrentTimeMillis;
        this.c = new nz2(qppVar.f, f);
        this.d = new ArrayList();
    }
}
