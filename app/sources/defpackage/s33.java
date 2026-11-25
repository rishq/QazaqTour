package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s33 implements q33 {
    public final iih b;
    public float c = -1.0f;

    public s33(List list) {
        this.b = (iih) list.get(0);
    }

    @Override // defpackage.q33
    public final boolean g(float f) {
        if (this.c == f) {
            return true;
        }
        this.c = f;
        return false;
    }

    @Override // defpackage.q33
    public final iih h() {
        return this.b;
    }

    @Override // defpackage.q33
    public final boolean i(float f) {
        return !this.b.c();
    }

    @Override // defpackage.q33
    public final boolean isEmpty() {
        return false;
    }

    @Override // defpackage.q33
    public final float k() {
        return this.b.b();
    }

    @Override // defpackage.q33
    public final float q() {
        return this.b.a();
    }
}
