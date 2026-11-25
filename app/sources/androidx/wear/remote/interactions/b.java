package androidx.wear.remote.interactions;

import android.content.Intent;
import android.content.res.Resources;
import com.google.android.gms.common.Feature;
import com.google.android.gms.wearable.internal.zzhg;
import defpackage.c860;
import defpackage.dgn;
import defpackage.fey;
import defpackage.gey;
import defpackage.gp30;
import defpackage.hys;
import defpackage.kp60;
import defpackage.kvf;
import defpackage.l7o;
import defpackage.tw3;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements l7o {
    public final /* synthetic */ dgn b;
    public final /* synthetic */ tw3 c;
    public final /* synthetic */ gp30 d;
    public final /* synthetic */ hys e;
    public final /* synthetic */ Intent f;

    public b(dgn dgnVar, tw3 tw3Var, gp30 gp30Var, hys hysVar, Intent intent) {
        this.b = dgnVar;
        this.c = tw3Var;
        this.d = gp30Var;
        this.e = hysVar;
        this.f = intent;
    }

    @Override // defpackage.l7o
    public final void onSuccess(Object obj) {
        hys hysVar = this.e;
        Executor executor = (Executor) hysVar.d;
        List<zzhg> list = (List) obj;
        int size = list.size();
        dgn dgnVar = this.b;
        if (size == 0) {
            ((tw3) dgnVar.d).b(new Resources.NotFoundException("No devices connected"));
            return;
        }
        RemoteActivityHelper$RemoteIntentResultReceiver remoteActivityHelper$RemoteIntentResultReceiver = new RemoteActivityHelper$RemoteIntentResultReceiver(this.c, list.size());
        for (zzhg zzhgVar : list) {
            String str = zzhgVar.b;
            fey feyVarBuilder = gey.builder();
            gp30 gp30Var = this.d;
            feyVarBuilder.a = new c860(gp30Var, str);
            feyVarBuilder.c = new Feature[]{kp60.a};
            feyVarBuilder.d = (short) 24023;
            gp30Var.doRead(feyVarBuilder.a()).addOnSuccessListener(executor, new a(dgnVar, hysVar, this.f, remoteActivityHelper$RemoteIntentResultReceiver, zzhgVar)).addOnFailureListener(executor, new kvf(dgnVar));
        }
    }
}
