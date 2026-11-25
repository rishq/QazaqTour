package defpackage;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z4h extends hos {
    public final y4h b;
    public final Method c;
    public final int d;
    public final xvh e = myh.a(f2i.PUBLICATION, new e6(this, (byte) 28));

    public z4h(y4h y4hVar, Method method, int i) {
        this.b = y4hVar;
        this.c = method;
        this.d = i;
    }

    @Override // defpackage.vfh
    public final boolean D() {
        return Intrinsics.f(getName(), "value") && this.c.getReturnType().isArray();
    }

    @Override // defpackage.vfh
    public final boolean G() {
        return this.c.getDefaultValue() != null;
    }

    @Override // defpackage.vfh
    public final ufh b() {
        return ufh.VALUE;
    }

    @Override // defpackage.hos
    public final dos d() {
        return this.b;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        throw null;
    }

    @Override // defpackage.vfh
    public final int getIndex() {
        return this.d;
    }

    @Override // defpackage.vfh
    public final String getName() {
        String name = this.c.getName();
        name.getClass();
        return name;
    }

    @Override // defpackage.vfh
    public final fgh getType() {
        return (fgh) this.e.getValue();
    }

    @Override // defpackage.hos
    public final boolean n() {
        return G();
    }
}
