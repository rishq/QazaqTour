package defpackage;

import com.google.protobuf.d;
import com.google.protobuf.f;
import com.google.protobuf.g;
import com.google.protobuf.h;
import com.google.protobuf.i;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rnr {
    public static final rnr c = new rnr();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final s0f a = new s0f((byte) 1);

    public final jwu a(Class cls) {
        jwu jwuVarB;
        Class cls2;
        dwg.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        jwu jwuVar = (jwu) concurrentHashMap.get(cls);
        if (jwuVar != null) {
            return jwuVar;
        }
        Class cls3 = h.a;
        if (!d.class.isAssignableFrom(cls) && (cls2 = h.a) != null && !cls2.isAssignableFrom(cls)) {
            k530.l("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            return null;
        }
        hzr hzrVarA = ((koj) this.a.c).a(cls);
        if ((hzrVarA.d & 2) == 2) {
            if (d.class.isAssignableFrom(cls)) {
                jwuVarB = g.k(h.c, f6c.a, hzrVarA.a);
            } else {
                i iVar = h.b;
                c6c c6cVar = f6c.b;
                if (c6cVar == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                jwuVarB = g.k(iVar, c6cVar, hzrVarA.a);
            }
        } else if (d.class.isAssignableFrom(cls)) {
            jwuVarB = hoj.a[hzrVarA.a().ordinal()] != 1 ? f.B(hzrVarA, x0n.b, sgi.b, h.c, f6c.a, c0k.b) : f.B(hzrVarA, x0n.b, sgi.b, h.c, null, c0k.b);
        } else if (hoj.a[hzrVarA.a().ordinal()] != 1) {
            u0n u0nVar = x0n.a;
            ngi ngiVar = sgi.a;
            i iVar2 = h.b;
            c6c c6cVar2 = f6c.b;
            if (c6cVar2 == null) {
                k530.f("Protobuf runtime is not correctly loaded.");
                return null;
            }
            jwuVarB = f.B(hzrVarA, u0nVar, ngiVar, iVar2, c6cVar2, c0k.a);
        } else {
            jwuVarB = f.B(hzrVarA, x0n.a, sgi.a, h.b, null, c0k.a);
        }
        jwu jwuVar2 = (jwu) concurrentHashMap.putIfAbsent(cls, jwuVarB);
        return jwuVar2 != null ? jwuVar2 : jwuVarB;
    }
}
