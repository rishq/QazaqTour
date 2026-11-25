package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wst extends w1p {
    public final xst b;
    public final htt c;
    public final ux4 d;
    public final wco e;

    public wst(xst xstVar, htt httVar, ux4 ux4Var, wco wcoVar) {
        xstVar.getClass();
        this.b = xstVar;
        this.c = httVar;
        this.d = ux4Var;
        this.e = wcoVar;
    }

    @Override // defpackage.w1p
    public final Object a(x1p x1pVar) {
        x1pVar.getClass();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.w1p
    public final Object c(r1p r1pVar, yk6 yk6Var) {
        vst vstVar;
        if (yk6Var instanceof vst) {
            vstVar = (vst) yk6Var;
            int i = vstVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vstVar.j = i - Level.ALL_INT;
            } else {
                vstVar = new vst(this, yk6Var);
            }
        } else {
            vstVar = new vst(this, yk6Var);
        }
        Object objE = vstVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vstVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            String str = (String) r1pVar.a();
            int i3 = r1pVar.a;
            htt httVar = this.c;
            long j = httVar.a;
            String str2 = httVar.b;
            List list = httVar.e;
            List list2 = httVar.f;
            List list3 = httVar.g;
            String str3 = httVar.h;
            str2.getClass();
            htt httVar2 = new htt(j, str2, str, i3, list, list2, list3, str3);
            vstVar.j = 1;
            objE = ((gtt) this.b).e(httVar2, vstVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        pyi pyiVar = (pyi) objE;
        if (pyiVar != null) {
            if (pyiVar instanceof oyi) {
                Object obj = ((oyi) pyiVar).a;
                sst sstVar = (sst) obj;
                u1p u1pVar = new u1p(null, sstVar.a.a, sstVar.b);
                this.d.invoke(new Integer(((sst) obj).c));
                return u1pVar;
            }
            if (pyiVar instanceof lyi) {
                Throwable th = ((lyi) pyiVar).a;
                return new s1p(((s0o) ((ecf) this.e.c).c).isConnected() ? new tst(th) : new ust(th));
            }
        }
        k530.a();
        return null;
    }
}
