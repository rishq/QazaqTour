package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class r33 implements q33 {
    public final List b;
    public iih d = null;
    public float e = -1.0f;
    public iih c = a(0.0f);

    public r33(List list) {
        this.b = list;
    }

    public final iih a(float f) {
        List list = this.b;
        iih iihVar = (iih) list.get(list.size() - 1);
        if (f >= iihVar.b()) {
            return iihVar;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            iih iihVar2 = (iih) list.get(size);
            if (this.c != iihVar2 && f >= iihVar2.b() && f < iihVar2.a()) {
                return iihVar2;
            }
        }
        return (iih) list.get(0);
    }

    @Override // defpackage.q33
    public final boolean g(float f) {
        iih iihVar = this.d;
        iih iihVar2 = this.c;
        if (iihVar == iihVar2 && this.e == f) {
            return true;
        }
        this.d = iihVar2;
        this.e = f;
        return false;
    }

    @Override // defpackage.q33
    public final iih h() {
        return this.c;
    }

    @Override // defpackage.q33
    public final boolean i(float f) {
        iih iihVar = this.c;
        if (f >= iihVar.b() && f < iihVar.a()) {
            return !this.c.c();
        }
        this.c = a(f);
        return true;
    }

    @Override // defpackage.q33
    public final boolean isEmpty() {
        return false;
    }

    @Override // defpackage.q33
    public final float k() {
        return ((iih) this.b.get(0)).b();
    }

    @Override // defpackage.q33
    public final float q() {
        List list = this.b;
        return ((iih) list.get(list.size() - 1)).a();
    }
}
