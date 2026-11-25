package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w440 extends d540 {
    public final Map i;
    public final View j;
    public final Context k;

    public w440(k440 k440Var, z140 z140Var, int i, HashMap map, View view, Context context) {
        super(k440Var, "W0Fet8GxcnKamBNZPK56yKE5tlEUkRkhJrfykhnxCthEGE3dgE5YcOONa3GOhJDD", "RFqgxDe56AlBv7LhYOQj7p8AeiYxusgi8LK0zEO/OSM=", z140Var, i, 85);
        this.i = map;
        this.j = view;
        this.k = context;
    }

    @Override // defpackage.d540
    public final void a() {
        Map map = this.i;
        long jLongValue = map.containsKey(1) ? ((Long) map.get(1)).longValue() : Long.MIN_VALUE;
        Map map2 = this.i;
        long[] jArr = {jLongValue, map2.containsKey(2) ? ((Long) map2.get(2)).longValue() : Long.MIN_VALUE};
        Context context = this.k;
        if (context == null) {
            context = this.b.a;
        }
        long[] jArr2 = (long[]) this.f.invoke(null, jArr, context, this.j);
        long j = jArr2[0];
        this.i.put(1, Long.valueOf(jArr2[1]));
        long j2 = jArr2[2];
        this.i.put(2, Long.valueOf(jArr2[3]));
        synchronized (this.e) {
            z140 z140Var = this.e;
            z140Var.d();
            m240.z((m240) z140Var.c, j);
            z140 z140Var2 = this.e;
            z140Var2.d();
            m240.K0((m240) z140Var2.c, j2);
        }
    }
}
