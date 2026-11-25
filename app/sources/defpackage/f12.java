package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.alltrails.infra.map.area.download.AreaDownloadWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f12 implements q73 {
    public final i02 a;
    public final ofy b;
    public final eor c;
    public final to6 d;
    public final io6 e;
    public final m700 f;
    public final mu6 g;
    public final ov9 h;
    public final b3x i;
    public final tz1 j;
    public final eor k;
    public final mgm l;

    public f12(i02 i02Var, ofy ofyVar, o28 o28Var, to6 to6Var, io6 io6Var, m700 m700Var, mu6 mu6Var, ov9 ov9Var, b3x b3xVar, tz1 tz1Var, eor eorVar, mgm mgmVar) {
        o28Var.getClass();
        eorVar.getClass();
        this.a = i02Var;
        this.b = ofyVar;
        this.c = o28Var;
        this.d = to6Var;
        this.e = io6Var;
        this.f = m700Var;
        this.g = mu6Var;
        this.h = ov9Var;
        this.i = b3xVar;
        this.j = tz1Var;
        this.k = eorVar;
        this.l = mgmVar;
    }

    @Override // defpackage.q73
    public final String a() {
        return "AreaDownloadWorker";
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        context.getClass();
        workerParameters.getClass();
        Object obj = this.c.get();
        obj.getClass();
        g3x g3xVar = (g3x) obj;
        Object obj2 = this.k.get();
        obj2.getClass();
        mgm mgmVar = this.l;
        return new AreaDownloadWorker(context, workerParameters, g3xVar, this.a, this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j, (es00) obj2, mgmVar, null);
    }
}
