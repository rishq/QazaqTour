package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wns extends yns {
    public final Class a;
    public final y9a b = y9a.b;

    public wns(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.yns
    public final Type b() {
        return this.a;
    }

    public final l5r c() {
        Class cls = Void.TYPE;
        Class cls2 = this.a;
        if (cls2.equals(cls)) {
            return null;
        }
        return vch.get(cls2.getName()).getPrimitiveType();
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return this.b;
    }
}
