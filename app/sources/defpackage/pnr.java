package defpackage;

import androidx.health.platform.client.proto.l;
import androidx.health.platform.client.proto.n;
import androidx.health.platform.client.proto.o;
import androidx.health.platform.client.proto.t;
import androidx.health.platform.client.proto.u;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pnr {
    public static final pnr c = new pnr();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final pxm a = new pxm((byte) 1);

    public final iwu a(Class cls) {
        iwu iwuVarX;
        Class cls2;
        Charset charset = cwg.a;
        if (cls == null) {
            k530.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        iwu iwuVar = (iwu) concurrentHashMap.get(cls);
        if (iwuVar != null) {
            return iwuVar;
        }
        Class cls3 = t.a;
        if (!l.class.isAssignableFrom(cls) && (cls2 = t.a) != null && !cls2.isAssignableFrom(cls)) {
            k530.l("Message classes must extend GeneratedMessageV3 or GeneratedMessageLite");
            return null;
        }
        gzr gzrVarA = ((joj) this.a.b).a(cls);
        if ((gzrVarA.d & 2) == 2) {
            if (l.class.isAssignableFrom(cls)) {
                iwuVarX = new o(t.d, e6c.a, gzrVarA.a);
            } else {
                u uVar = t.b;
                b6c b6cVar = e6c.b;
                if (b6cVar == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                iwuVarX = new o(uVar, b6cVar, gzrVarA.a);
            }
        } else if (l.class.isAssignableFrom(cls)) {
            iwuVarX = ((gzrVarA.d & 1) == 1 ? lnr.PROTO2 : lnr.PROTO3) == lnr.PROTO2 ? n.x(gzrVarA, w0n.b, rgi.b, t.d, e6c.a, b0k.b) : n.x(gzrVarA, w0n.b, rgi.b, t.d, null, b0k.b);
        } else {
            if (((gzrVarA.d & 1) == 1 ? lnr.PROTO2 : lnr.PROTO3) == lnr.PROTO2) {
                t0n t0nVar = w0n.a;
                ogi ogiVar = rgi.a;
                u uVar2 = t.b;
                b6c b6cVar2 = e6c.b;
                if (b6cVar2 == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                iwuVarX = n.x(gzrVarA, t0nVar, ogiVar, uVar2, b6cVar2, b0k.a);
            } else {
                iwuVarX = n.x(gzrVarA, w0n.a, rgi.a, t.c, null, b0k.a);
            }
        }
        iwu iwuVar2 = (iwu) concurrentHashMap.putIfAbsent(cls, iwuVarX);
        return iwuVar2 != null ? iwuVar2 : iwuVarX;
    }
}
