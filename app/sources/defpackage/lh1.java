package defpackage;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lh1 extends ph1 {
    public qh1 buildClient(Context context, Looper looper, jq4 jq4Var, Object obj, l06 l06Var, s4o s4oVar) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public qh1 buildClient(Context context, Looper looper, jq4 jq4Var, Object obj, l1f l1fVar, m1f m1fVar) {
        return buildClient(context, looper, jq4Var, obj, (l06) l1fVar, (s4o) m1fVar);
    }
}
