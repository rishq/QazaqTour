package defpackage;

import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yc50 {
    public static final yc50 c = new yc50();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final owm a = new owm((byte) 1);

    public final le50 a(Class cls) {
        le50 le50VarQ;
        Class cls2;
        Charset charset = ly40.a;
        if (cls == null) {
            k530.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        le50 le50Var = (le50) concurrentHashMap.get(cls);
        if (le50Var != null) {
            return le50Var;
        }
        Class cls3 = xf50.a;
        if (!mu40.class.isAssignableFrom(cls) && (cls2 = xf50.a) != null && !cls2.isAssignableFrom(cls)) {
            k530.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        ud50 ud50VarD = ((a550) this.a.c).d(cls);
        if ((ud50VarD.d & 2) == 2) {
            if (mu40.class.isAssignableFrom(cls)) {
                le50VarQ = new wa50(xf50.c, po40.a, ud50VarD.a);
            } else {
                gm50 gm50Var = xf50.b;
                ao40 ao40Var = po40.b;
                if (ao40Var == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                le50VarQ = new wa50(gm50Var, ao40Var, ud50VarD.a);
            }
        } else if (mu40.class.isAssignableFrom(cls)) {
            if (((ud50VarD.d & 1) != 0 ? 1 : 2) - 1 != 1) {
                int i = zb50.a;
                s250 s250Var = y350.b;
                gm50 gm50Var2 = xf50.c;
                ao40 ao40Var2 = po40.a;
                int i2 = j750.a;
                le50VarQ = ma50.q(ud50VarD, s250Var, gm50Var2, ao40Var2);
            } else {
                int i3 = zb50.a;
                s250 s250Var2 = y350.b;
                gm50 gm50Var3 = xf50.c;
                int i4 = j750.a;
                le50VarQ = ma50.q(ud50VarD, s250Var2, gm50Var3, null);
            }
        } else {
            if (((ud50VarD.d & 1) != 0 ? 1 : 2) - 1 != 1) {
                int i5 = zb50.a;
                g250 g250Var = y350.a;
                gm50 gm50Var4 = xf50.b;
                ao40 ao40Var3 = po40.b;
                if (ao40Var3 == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                int i6 = j750.a;
                le50VarQ = ma50.q(ud50VarD, g250Var, gm50Var4, ao40Var3);
            } else {
                int i7 = zb50.a;
                g250 g250Var2 = y350.a;
                gm50 gm50Var5 = xf50.b;
                int i8 = j750.a;
                le50VarQ = ma50.q(ud50VarD, g250Var2, gm50Var5, null);
            }
        }
        le50 le50Var2 = (le50) concurrentHashMap.putIfAbsent(cls, le50VarQ);
        return le50Var2 == null ? le50VarQ : le50Var2;
    }
}
