package defpackage;

import com.google.android.gms.tasks.Task;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zq5 implements wk6, ct8, uin, ifw, q2y {
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zq5(long j, fy10.b bVar, jpi jpiVar) {
        this.b = j;
        this.c = bVar;
        this.d = jpiVar;
    }

    @Override // defpackage.q2y
    public Object a() {
        iu iuVar = (iu) this.c;
        qv2 qv2Var = (qv2) this.d;
        tfu tfuVar = (tfu) iuVar.c;
        long jA = ((qyx) iuVar.g).a() + this.b;
        tfuVar.getClass();
        tfuVar.c(new n63(jA, (Object) qv2Var, (byte) 3));
        return null;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        String str = (String) this.c;
        sfk sfkVar = (sfk) this.d;
        long j = this.b;
        try {
            String strConcat = "getMapsForUserLocalId - ".concat(str);
            new s5d((byte) 2);
            gvp gvpVar = new gvp("MapWorker", strConcat);
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
            lgjVar.f(gvpVar);
            ArrayList arrayListO = ((v78) sfkVar.s).o(j, str, false);
            String str2 = "Fetched " + arrayListO.size() + " maps";
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
            qewVar.b(arrayListO);
            String str3 = "";
            if (StringsKt.T("")) {
                str3 = null;
            }
            if (str3 != null) {
                ((ykg) lgjVar.o()).g(gvpVar, new ruw(str3, gvpVar.asSpanRoot()), hvw.a(str3));
            }
            lgjVar.c(gvpVar);
        } catch (Exception e) {
            tfj.k(sfkVar.F, "MapWorker", "Error retrieving maps of type ".concat(str), e, null, null, 24);
            qewVar.a(e);
        }
    }

    @Override // defpackage.ct8
    public void e(Cfor cfor) {
        ((bq6) cfor.get()).c((String) this.c, this.b, (av2) this.d);
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        fy10.b bVar = (fy10.b) this.c;
        jpi jpiVar = (jpi) this.d;
        StringBuilder sb = new StringBuilder("getListsForUser - ");
        long j = this.b;
        sb.append(j);
        sb.append(ServerSentEventKt.SPACE);
        sb.append(bVar);
        hvp hvpVar = new hvp("ListWorker", sb.toString());
        ArrayList arrayListB = jpiVar.s.m.b(j, bVar);
        hvpVar.e("Data retrieved");
        Object objD = qgn.t(arrayListB).q(new qni(new y5i((byte) 21), (byte) 22)).I().d();
        objD.getClass();
        hvpVar.e("Items counted");
        ihnVar.c((List) objD);
        ihnVar.a();
        hvpVar.b("");
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        return ((dr5) this.c).d(task, this.b, (HashMap) this.d);
    }

    public /* synthetic */ zq5(Object obj, long j, Object obj2) {
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    public /* synthetic */ zq5(Object obj, Object obj2, long j) {
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
