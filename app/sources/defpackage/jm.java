package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jm extends bl20 {
    public final phm c;
    public final a5j d;
    public final spu e;
    public final e6x f;
    public final g1s g;
    public final m4w h;
    public final e1s i;

    public jm(phm phmVar, a5j a5jVar, spu spuVar) {
        a5jVar.getClass();
        this.c = phmVar;
        this.d = a5jVar;
        this.e = spuVar;
        e6x e6xVarO = al6.O(im.c);
        this.f = e6xVarO;
        this.g = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 1, null, 5);
        this.h = m4wVarC;
        this.i = oo3.r(m4wVarC);
        ln1.f0(a930.G(this), null, null, new l0(this, null, (byte) 3), 3);
    }

    public static al B6(spu spuVar, String str) {
        String str2 = (String) spuVar.b.h(str);
        Object obj = null;
        if (str2 == null) {
            return null;
        }
        for (Object obj2 : al.getEntries()) {
            if (Intrinsics.f(((al) obj2).name(), str2)) {
                obj = obj2;
                break;
            }
        }
        return (al) obj;
    }
}
