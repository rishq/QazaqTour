package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mv60 extends p040 {
    public final hys c;

    public mv60(hys hysVar) {
        this.c = hysVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.p040, defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        byte b = -1;
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    b = 0;
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    b = 1;
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    b = 2;
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    b = 3;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    b = 4;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    b = 5;
                }
                break;
        }
        hys hysVar = this.c;
        switch (b) {
            case 0:
                y450.e(0, "getEventName", arrayList);
                return new j240(((ms30) hysVar.d).a);
            case 1:
                y450.e(0, "getTimestamp", arrayList);
                return new ow30(Double.valueOf(((ms30) hysVar.d).b));
            case 2:
                y450.e(1, "getParamValue", arrayList);
                String strD = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d();
                HashMap map = ((ms30) hysVar.d).c;
                return lz50.a(map.containsKey(strD) ? map.get(strD) : null);
            case 3:
                y450.e(0, "getParams", arrayList);
                HashMap map2 = ((ms30) hysVar.d).c;
                p040 p040Var = new p040();
                for (String str2 : map2.keySet()) {
                    p040Var.u(str2, lz50.a(map2.get(str2)));
                }
                return p040Var;
            case 4:
                y450.e(2, "setParamValue", arrayList);
                String strD2 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).d();
                b140 b140VarP = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                ms30 ms30Var = (ms30) hysVar.d;
                Object objB = y450.b(b140VarP);
                HashMap map3 = ms30Var.c;
                if (objB == null) {
                    map3.remove(strD2);
                    return b140VarP;
                }
                map3.put(strD2, ms30.a(strD2, map3.get(strD2), objB));
                return b140VarP;
            case 5:
                y450.e(1, "setEventName", arrayList);
                b140 b140VarP2 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                if (b140.p1.equals(b140VarP2) || b140.q1.equals(b140VarP2)) {
                    k530.l("Illegal event name");
                    return null;
                }
                ((ms30) hysVar.d).a = b140VarP2.d();
                return new j240(b140VarP2.d());
            default:
                return super.f(str, gi40Var, arrayList);
        }
    }
}
