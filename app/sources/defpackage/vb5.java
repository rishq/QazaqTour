package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class vb5 {
    public static final b5c a;
    public static final b5c b;
    public static final b5c c;

    static {
        xi4 xi4Var = new xi4((byte) 23);
        y4c y4cVar = new y4c("match");
        xi4Var.invoke(y4cVar);
        a = y4cVar.c();
        y4c y4cVar2 = new y4c("case");
        y4cVar2.b(new xi4((byte) 24));
        y4cVar2.f(1.8d);
        y4cVar2.f(1.0d);
        Unit unit = Unit.a;
        b = y4cVar2.c();
        y4c y4cVar3 = new y4c("case");
        y4cVar3.b(new xi4((byte) 25));
        xi4 xi4Var2 = new xi4((byte) 26);
        y4c y4cVar4 = new y4c("to-string");
        xi4Var2.invoke(y4cVar4);
        y4cVar3.b.add(y4cVar4.c());
        y4cVar3.h("");
        Unit unit2 = Unit.a;
        c = y4cVar3.c();
    }

    public static String a(uu20 uu20Var) {
        uu20Var.getClass();
        switch (ub5.a[uu20Var.ordinal()]) {
            case 1:
                return "waypoint-default";
            case 2:
                return "waypoint-other";
            case 3:
                return "waypoint-overnight-spot";
            case 4:
                return "waypoint-water-source";
            case 5:
                return "waypoint-navigation";
            case 6:
                return "waypoint-landmark";
            case 7:
                return "waypoint-event-marker";
            default:
                k530.a();
                return null;
        }
    }
}
