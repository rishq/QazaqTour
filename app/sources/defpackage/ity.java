package defpackage;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ity implements ifw, x3e {
    public final /* synthetic */ qty b;

    public /* synthetic */ ity(qty qtyVar) {
        this.b = qtyVar;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        Map mapE;
        Throwable th = (Throwable) obj;
        th.getClass();
        qty qtyVar = this.b;
        tfj tfjVarA = qtyVar.c.a();
        qfj qfjVar = qfj.ERROR;
        String str = qtyVar.d;
        String str2 = qtyVar.b;
        try {
            File file = new File(str2);
            Pair pair = new Pair("db_path", str2);
            Pair pair2 = new Pair("db_exists", Boolean.valueOf(file.exists()));
            Pair pair3 = new Pair("db_size_bytes", Long.valueOf(file.length()));
            Pair pair4 = new Pair("db_is_readable", Boolean.valueOf(file.canRead()));
            Pair pair5 = new Pair("db_is_writeable", Boolean.valueOf(file.canWrite()));
            xut xutVar = qtyVar.d().e;
            if (xutVar == null) {
                Intrinsics.l("connectionManager");
                throw null;
            }
            mapE = sjk.e(pair, pair2, pair3, pair4, pair5, new Pair("db_is_open", Boolean.valueOf(xutVar.d())));
            tfjVarA.m(qfjVar, str, "MapLayerDownload DB error", th, mapE, luv.b(pfj.a));
            return y9a.b;
        } catch (Throwable th2) {
            y.b(qtyVar.d, "Problem building DB error properties map for Embrace", th2);
            mapE = aaa.b;
            mapE.getClass();
        }
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        qty qtyVar = this.b;
        if (!uq50.p(qtyVar.e)) {
            qewVar.a(new q2((byte) 10));
            return;
        }
        String str = qtyVar.d;
        str.getClass();
        new s5d((byte) 2);
        gvp gvpVar = new gvp(str, "getMapLayerDownloadTotalSize");
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        lgj lgjVar = new lgj(new anc(new z(aaaVar), qfj.INFO), (byte) 0);
        lgjVar.f(gvpVar);
        Iterator it = ((List) khg.x0(qtyVar.d().z().a, true, false, new tt7((byte) 18))).iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((j58) it.next()).b;
        }
        l58 l58VarA = qtyVar.d().A();
        Iterator it2 = ((List) khg.x0(l58VarA.a, true, false, new tt7(l58VarA, (byte) 17))).iterator();
        long jLongValue = 0;
        while (it2.hasNext()) {
            Long l = ((u0k) it2.next()).f;
            jLongValue += l != null ? l.longValue() : 0L;
        }
        qewVar.b(Long.valueOf(j + jLongValue));
        String str2 = StringsKt.T("") ? null : "";
        if (str2 != null) {
            ((ykg) lgjVar.o()).g(gvpVar, new ruw(str2, gvpVar.asSpanRoot()), hvw.a(str2));
        }
        lgjVar.c(gvpVar);
    }
}
