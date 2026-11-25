package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xyj implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zyj c;

    public /* synthetic */ xyj(zyj zyjVar, byte b) {
        this.b = b;
        this.c = zyjVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        zyj zyjVar = this.c;
        switch (b) {
            case 0:
                hm2 hm2Var = zyjVar.a;
                y.e("MapDownloadStateMonitor", "update - " + zyjVar);
                try {
                    if (hm2Var.k.t()) {
                        rew rewVarR = zyjVar.f.r();
                        sfk sfkVar = zyjVar.b;
                        long jN = hm2Var.k.n();
                        String str = b40.PRESENTATION_TYPE_MAP;
                        sfkVar.getClass();
                        zq5 zq5Var = new zq5(str, sfkVar, jN);
                        byte b2 = 0;
                        rew rewVar = new rew(zq5Var, b2);
                        cgn cgnVar = zyjVar.c;
                        cgnVar.getClass();
                        byte b3 = 1;
                        yd5 yd5VarB0 = ln1.B0(ln1.S(new ljn(new lgw[]{rewVarR, rewVar, new rew(new e42(cgnVar, (byte) 25), b2)}, new un8((Object) new e42(new vh5((byte) 6), (byte) 17), (byte) 16), b3)), "MapDownloadStateMonitor", null, new xyj(zyjVar, b3), 2);
                        al5 al5Var = zyjVar.d;
                        al5Var.getClass();
                        al5Var.a(yd5VarB0);
                        break;
                    }
                } catch (Exception e) {
                    y.b("MapDownloadStateMonitor", "Failure updating data - " + zyjVar + " - " + hm2Var.k.n(), e);
                }
                break;
            default:
                tz00 tz00Var = (tz00) obj;
                List list = (List) tz00Var.b;
                List list2 = (List) tz00Var.c;
                List<s0k> list3 = (List) tz00Var.d;
                yyj yyjVar = zyjVar.e;
                List list4 = list;
                zyjVar.o = sjk.l(list4);
                ArrayList<Pair> arrayList = new ArrayList();
                for (Object obj2 : list4) {
                    if (((Number) ((Pair) obj2).c).longValue() > 0) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (Pair pair : arrayList) {
                    arrayList2.add(new Pair(Long.valueOf(((Number) pair.c).longValue()), Long.valueOf(((Number) pair.b).longValue())));
                }
                zyjVar.p = sjk.l(arrayList2);
                if (yyjVar != null) {
                    yyjVar.f();
                }
                ArrayList arrayList3 = zyjVar.n;
                arrayList3.clear();
                arrayList3.addAll(list2);
                if (yyjVar != null) {
                    yyjVar.c();
                }
                y.e("MapDownloadStateMonitor", "handleMapLayerDownloads - " + list3.size());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (s0k s0kVar : list3) {
                    List arrayList4 = (List) linkedHashMap.get(Long.valueOf(s0kVar.i()));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(Long.valueOf(s0kVar.i()), arrayList4);
                    }
                    arrayList4.add(s0kVar);
                }
                zyjVar.q = linkedHashMap;
                if (yyjVar != null) {
                    yyjVar.b();
                }
                zyjVar.c();
                break;
        }
        return Unit.a;
    }
}
