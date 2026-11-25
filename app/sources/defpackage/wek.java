package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wek implements uin, pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sfk c;
    public final /* synthetic */ long d;

    public /* synthetic */ wek(sfk sfkVar, long j, byte b) {
        this.b = b;
        this.c = sfkVar;
        this.d = j;
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        byte b = this.b;
        long j = this.d;
        sfk sfkVar = this.c;
        switch (b) {
            case 2:
                b40 b40VarS = ((v78) sfkVar.s).s(j, false);
                if (b40VarS != null && !b40VarS.getDoNotDelete() && !b40VarS.getNavigatorDoNotDelete()) {
                    ((v78) sfkVar.s).h(j);
                }
                ee5Var.a();
                break;
            default:
                b40 b40Var = (b40) sfkVar.c0(j).d();
                b40Var.setDoNotDelete(false);
                sfkVar.n0(b40Var).f();
                ee5Var.a();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005d  */
    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        b40 b40Var;
        byte b = this.b;
        Continuation continuation = null;
        long j = this.d;
        sfk sfkVar = this.c;
        byte b2 = 2;
        switch (b) {
            case 0:
                byte b3 = 1;
                b40 b40VarT = ((v78) sfkVar.s).t(j, true);
                if (b40VarT != null) {
                    ihnVar.c(b40VarT);
                }
                if (b40VarT == null || b40VarT.getDetailLevel() < 100) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(j));
                    b40Var = (b40) new qin(sfkVar.l0(arrayList, false), new api(new bek(b3), (byte) 20), (byte) 2).e(null);
                    if (b40Var != null && !b40Var.equals(b40.NONE)) {
                        ihnVar.c(b40Var);
                    }
                } else {
                    if (((Boolean) gn1.U(h.b, new lfk(sfkVar, b40VarT, continuation, b2))).booleanValue()) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Long.valueOf(j));
                        b40Var = (b40) new qin(sfkVar.l0(arrayList2, false), new api(new bek(b3), (byte) 20), (byte) 2).e(null);
                        if (b40Var != null) {
                            ihnVar.c(b40Var);
                        }
                    }
                }
                ihnVar.a();
                break;
            default:
                tfj.b(sfkVar.F, "MapWorker", d6e.i(j, "Requesting regeneration of static map for map "), null, 12);
                ln1.C0(sfkVar.u.regenerateStaticMap(j, "default").k(tvu.b), "MapWorker", new cfk(ihnVar, (byte) 0), 2);
                break;
        }
    }
}
