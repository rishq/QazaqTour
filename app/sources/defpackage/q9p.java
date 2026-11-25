package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q9p implements q73 {
    public final ebp a;
    public final ofy b;
    public final eor c;
    public final eor d;
    public final eor e;
    public final eor f;
    public final eor g;
    public final eor h;
    public final c6t i;
    public final eor j;
    public final to6 k;
    public final io6 l;
    public final g4y m;
    public final eor n;
    public final wpq o;
    public final eor p;

    public q9p(ebp ebpVar, ofy ofyVar, o28 o28Var, o28 o28Var2, o28 o28Var3, o28 o28Var4, o28 o28Var5, o28 o28Var6, c6t c6tVar, eor eorVar, to6 to6Var, io6 io6Var, g4y g4yVar, eor eorVar2, wpq wpqVar, eor eorVar3) {
        o28Var.getClass();
        o28Var2.getClass();
        o28Var3.getClass();
        o28Var4.getClass();
        o28Var5.getClass();
        o28Var6.getClass();
        eorVar.getClass();
        eorVar2.getClass();
        eorVar3.getClass();
        this.a = ebpVar;
        this.b = ofyVar;
        this.c = o28Var;
        this.d = o28Var2;
        this.e = o28Var3;
        this.f = o28Var4;
        this.g = o28Var5;
        this.h = o28Var6;
        this.i = c6tVar;
        this.j = eorVar;
        this.k = to6Var;
        this.l = io6Var;
        this.m = g4yVar;
        this.n = eorVar2;
        this.o = wpqVar;
        this.p = eorVar3;
    }

    @Override // defpackage.q73
    public final String a() {
        return "ParkDownloadContentWorker";
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        context.getClass();
        workerParameters.getClass();
        Object obj = this.c.get();
        obj.getClass();
        au3 au3Var = (au3) obj;
        Object obj2 = this.e.get();
        obj2.getClass();
        h4x h4xVar = (h4x) obj2;
        Object obj3 = this.f.get();
        obj3.getClass();
        j64 j64Var = (j64) obj3;
        Object obj4 = this.g.get();
        obj4.getClass();
        nv8 nv8Var = (nv8) obj4;
        Object obj5 = this.h.get();
        obj5.getClass();
        bmg bmgVar = (bmg) obj5;
        Object obj6 = this.d.get();
        obj6.getClass();
        l700 l700Var = (l700) obj6;
        Object obj7 = this.j.get();
        obj7.getClass();
        ws00 ws00Var = (ws00) obj7;
        Object obj8 = this.n.get();
        obj8.getClass();
        m9p m9pVar = (m9p) obj8;
        ofy ofyVar = this.b;
        swf swfVar = new swf(ofyVar, HttpConstants.CR);
        Object obj9 = this.p.get();
        obj9.getClass();
        return new ParkDownloadContentWorker(context, workerParameters, au3Var, h4xVar, j64Var, nv8Var, bmgVar, this.i, ws00Var, l700Var, this.a, ofyVar, this.k, this.l, this.m, m9pVar, this.o, swfVar, (mgm) obj9, null);
    }
}
