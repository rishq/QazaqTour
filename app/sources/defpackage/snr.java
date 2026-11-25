package defpackage;

import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.g;
import androidx.datastore.preferences.protobuf.h;
import androidx.datastore.preferences.protobuf.i;
import androidx.datastore.preferences.protobuf.j;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class snr {
    public static final snr c = new snr();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final s0f a = new s0f((byte) 2);

    public final kwu a(Class cls) {
        d6c d6cVar;
        kwu kwuVarW;
        Class cls2;
        fwg.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        kwu kwuVar = (kwu) concurrentHashMap.get(cls);
        if (kwuVar != null) {
            return kwuVar;
        }
        Class cls3 = i.a;
        if (!e.class.isAssignableFrom(cls) && (cls2 = i.a) != null && !cls2.isAssignableFrom(cls)) {
            k530.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
            return null;
        }
        izr izrVarA = ((loj) this.a.c).a(cls);
        if ((izrVarA.d & 2) == 2) {
            if (e.class.isAssignableFrom(cls)) {
                kwuVarW = h.j(i.c, g6c.a, izrVarA.a);
            } else {
                j jVar = i.b;
                d6c d6cVar2 = g6c.b;
                if (d6cVar2 == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                kwuVarW = h.j(jVar, d6cVar2, izrVarA.a);
            }
        } else if (e.class.isAssignableFrom(cls)) {
            kwuVarW = g.w(izrVarA, y0n.b, vgi.b(), i.c, ioj.a[izrVarA.a().ordinal()] != 1 ? g6c.a : null, d0k.b);
        } else {
            v0n v0nVar = y0n.a;
            tgi tgiVarA = vgi.a();
            j jVar2 = i.b;
            if (ioj.a[izrVarA.a().ordinal()] != 1) {
                d6c d6cVar3 = g6c.b;
                if (d6cVar3 == null) {
                    k530.f("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                d6cVar = d6cVar3;
            } else {
                d6cVar = null;
            }
            kwuVarW = g.w(izrVarA, v0nVar, tgiVarA, jVar2, d6cVar, d0k.a);
        }
        kwu kwuVar2 = (kwu) concurrentHashMap.putIfAbsent(cls, kwuVarW);
        return kwuVar2 != null ? kwuVar2 : kwuVarW;
    }
}
