package defpackage;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qc40 extends lh1 {
    public final /* synthetic */ byte a;

    @Override // defpackage.lh1
    public final qh1 buildClient(Context context, Looper looper, jq4 jq4Var, Object obj, l06 l06Var, s4o s4oVar) {
        switch (this.a) {
            case 0:
                return new zg50(context, looper, jq4Var, l06Var, s4oVar);
            default:
                return new h350(context, looper, 300, jq4Var, l06Var, s4oVar);
        }
    }
}
