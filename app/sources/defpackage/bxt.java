package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bxt implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;

    public /* synthetic */ bxt(cpy cpyVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = cpyVar;
        this.d = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                c8j.l(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            case 1:
                c8j.j(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            case 2:
                fti.e(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            case 3:
                fti.F(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
            default:
                joz.a(this.c, this.d, rk5Var, p45.i0(this.e | 1));
                break;
        }
        return Unit.a;
    }
}
