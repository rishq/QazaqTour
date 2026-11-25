package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wr60 extends sy30 {
    public final /* synthetic */ byte d = 1;
    public Object e;

    public wr60(ym60 ym60Var) {
        super("internal.logger");
        this.e = ym60Var;
        this.c.put("log", new b370(this, false, true));
        this.c.put("silent", new or30("silent", (byte) 2));
        ((sy30) this.c.get("silent")).u("log", new b370(this, true, true));
        this.c.put("unmonitored", new or30("unmonitored", (byte) 3));
        ((sy30) this.c.get("unmonitored")).u("log", new b370(this, false, false));
    }

    @Override // defpackage.sy30
    public final b140 a(gi40 gi40Var, List list) {
        TreeMap treeMap;
        byte b = this.d;
        String str = this.b;
        g540 g540Var = b140.p1;
        String str2 = null;
        switch (b) {
            case 0:
                y450.e(3, str, list);
                String strD = ((g620) gi40Var.d).p(gi40Var, (b140) list.get(0)).d();
                b140 b140Var = (b140) list.get(1);
                g620 g620Var = (g620) gi40Var.d;
                long jA = (long) y450.a(g620Var.p(gi40Var, b140Var).c().doubleValue());
                b140 b140VarP = g620Var.p(gi40Var, (b140) list.get(2));
                HashMap mapC = b140VarP instanceof p040 ? y450.c((p040) b140VarP) : new HashMap();
                hys hysVar = (hys) this.e;
                hysVar.getClass();
                HashMap map = new HashMap();
                for (String str3 : mapC.keySet()) {
                    HashMap map2 = ((ms30) hysVar.c).c;
                    map.put(str3, ms30.a(str3, map2.containsKey(str3) ? map2.get(str3) : null, mapC.get(str3)));
                }
                ((ArrayList) hysVar.e).add(new ms30(strD, jA, map));
                return g540Var;
            case 1:
                y450.e(2, "getValue", list);
                b140 b140VarP2 = ((g620) gi40Var.d).p(gi40Var, (b140) list.get(0));
                b140 b140VarP3 = ((g620) gi40Var.d).p(gi40Var, (b140) list.get(1));
                String strD2 = b140VarP2.d();
                g620 g620Var2 = (g620) this.e;
                Map map3 = (Map) ((mm60) g620Var2.d).f.get((String) g620Var2.c);
                if (map3 != null && map3.containsKey(strD2)) {
                    str2 = (String) map3.get(strD2);
                }
                return str2 != null ? new j240(str2) : b140VarP3;
            case 2:
                return g540Var;
            case 3:
                y450.e(3, str, list);
                ((g620) gi40Var.d).p(gi40Var, (b140) list.get(0)).d();
                b140 b140Var2 = (b140) list.get(1);
                g620 g620Var3 = (g620) gi40Var.d;
                b140 b140VarP4 = g620Var3.p(gi40Var, b140Var2);
                if (b140VarP4 instanceof t140) {
                    b140 b140VarP5 = g620Var3.p(gi40Var, (b140) list.get(2));
                    if (b140VarP5 instanceof p040) {
                        p040 p040Var = (p040) b140VarP5;
                        HashMap map4 = p040Var.b;
                        if (map4.containsKey(LinkHeader.Parameters.Type)) {
                            String strD3 = p040Var.l(LinkHeader.Parameters.Type).d();
                            int iJ = map4.containsKey("priority") ? y450.j(p040Var.l("priority").c().doubleValue()) : 1000;
                            ne20 ne20Var = (ne20) this.e;
                            t140 t140Var = (t140) b140VarP4;
                            ne20Var.getClass();
                            if ("create".equals(strD3)) {
                                treeMap = (TreeMap) ne20Var.d;
                            } else if ("edit".equals(strD3)) {
                                treeMap = (TreeMap) ne20Var.c;
                            } else {
                                k530.f(rr4.l("Unknown callback type: ", strD3));
                            }
                            if (treeMap.containsKey(Integer.valueOf(iJ))) {
                                iJ = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(iJ), t140Var);
                            return g540Var;
                        }
                        k530.l("Undefined rule type");
                    } else {
                        k530.l("Invalid callback params");
                    }
                } else {
                    k530.l("Invalid callback type");
                }
                return null;
            default:
                try {
                    return lz50.a(((jm60) this.e).call());
                } catch (Exception unused) {
                    return g540Var;
                }
        }
    }

    public /* synthetic */ wr60(String str) {
        super(str);
    }

    public wr60(jm60 jm60Var) {
        super("internal.appMetadata");
        this.e = jm60Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wr60(g620 g620Var) {
        super("getValue");
        this.e = g620Var;
    }

    public wr60(hys hysVar) {
        super("internal.eventLogger");
        this.e = hysVar;
    }
}
