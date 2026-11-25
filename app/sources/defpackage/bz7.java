package defpackage;

import com.alltrails.shared.custom.route.gallery.ui.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bz7 implements y62 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx7 b;

    public /* synthetic */ bz7(rx7 rx7Var, byte b) {
        this.a = b;
        this.b = rx7Var;
    }

    @Override // defpackage.y62
    public final bl20 a(spu spuVar) {
        byte b = this.a;
        rx7 rx7Var = this.b;
        switch (b) {
            case 0:
                cz7 cz7Var = (cz7) rx7Var.d;
                return new b(spuVar, (qbe) ((dor) cz7Var.v).get(), (kr7) ((dor) cz7Var.A).get());
            default:
                cz7 cz7Var2 = (cz7) rx7Var.d;
                qbe qbeVar = (qbe) ((dor) cz7Var2.v).get();
                x8z x8zVar = (x8z) ((dor) cz7Var2.u).get();
                a8z a8zVar = (a8z) ((dor) cz7Var2.t).get();
                m8z m8zVar = (m8z) ((dor) cz7Var2.w).get();
                p28 p28Var = rx7Var.b;
                return new j9z(qbeVar, x8zVar, a8zVar, m8zVar, (ofy) p28Var.c3.get(), (yif) p28Var.y7.get(), (lce) ((dor) cz7Var2.y).get(), spuVar, (kpe) p28Var.kc.get());
        }
    }
}
