package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xoi implements ifw, uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jpi c;

    public /* synthetic */ xoi(jpi jpiVar, byte b) {
        this.b = b;
        this.c = jpiVar;
    }

    @Override // defpackage.ifw
    public void c(qew qewVar) {
        byte b = this.b;
        jpi jpiVar = this.c;
        switch (b) {
            case 0:
                cn1.j0(jpiVar.h0(jpiVar.w.k.p(), fy10.b.USER_BUILT_IN), new yoi(qewVar, (byte) 0), new rog(qewVar, (byte) 19), new nwh(jpiVar, qewVar, (byte) 15));
                break;
            default:
                v78 v78Var = jpiVar.s;
                hm2 hm2Var = jpiVar.w;
                ArrayList arrayListB = v78Var.m.b(hm2Var.k.p(), fy10.b.USER_CUSTOM);
                ArrayList arrayList = new ArrayList();
                for (Object obj : arrayListB) {
                    if (!((fy10) obj).getMarkedForDeletion()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(((fy10) it.next()).getLocalId()));
                }
                fy10 fy10VarC = v78Var.m.c(hm2Var.k.p(), 1000L);
                if (fy10VarC != null) {
                    arrayList2 = CollectionsKt.t0(arrayList2, Long.valueOf(fy10VarC.getLocalId()));
                }
                a120 a120Var = (a120) v78Var.d.U();
                a120Var.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM UserListItem2 WHERE listLocalId IN (");
                p45.l(arrayList2.size(), sb);
                sb.append(") AND markedForDeletion = 0");
                List list = (List) khg.x0(a120Var.a, true, false, new um2(sb.toString(), arrayList2, (byte) 27));
                ArrayList arrayList3 = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new eji((r020) it2.next()));
                }
                qewVar.b(arrayList3);
                break;
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        byte b = this.b;
        jpi jpiVar = this.c;
        switch (b) {
            case 2:
                py10 py10Var = jpiVar.s.m.a;
                List list = (List) khg.x0(py10Var.a, true, false, new f3v(py10Var, (byte) 11));
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((m020) it.next()).c());
                }
                ihnVar.c(arrayList);
                ihnVar.a();
                break;
            default:
                ihnVar.c((List) khg.x0(((a120) jpiVar.s.d.U()).a, true, false, new w020((byte) 0)));
                ihnVar.a();
                break;
        }
    }
}
