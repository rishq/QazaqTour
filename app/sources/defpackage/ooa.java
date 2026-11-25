package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ooa implements hg1 {
    public static final ooa a = new ooa();

    @Override // defpackage.hg1
    public final ysw c() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // defpackage.hg1
    public final Map d() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // defpackage.hg1
    public final evd e() {
        x9l x9lVarD = y69.d(this);
        if (x9lVarD != null) {
            if (oua.f(x9lVarD)) {
                x9lVarD = null;
            }
            if (x9lVarD != null) {
                return y69.c(x9lVarD);
            }
        }
        return null;
    }

    @Override // defpackage.hg1
    public final vmh getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
