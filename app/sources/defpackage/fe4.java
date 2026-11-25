package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fe4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ String d;

    public /* synthetic */ fe4(o7l o7lVar, String str, int i, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.c;
        String str = this.d;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wv7.c(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 1:
                p510.h(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 2:
                u2j.h(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 3:
                al6.Q(p45.i0(385), rk5Var, o7lVar, str);
                break;
            case 4:
                d8j.l(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 5:
                qej.l(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 6:
                fti.w(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 7:
                f9j.a(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 8:
                r9j.w(p45.i0(1), rk5Var, o7lVar, str);
                break;
            case 9:
                x9j.t(p45.i0(1), rk5Var, o7lVar, str);
                break;
            default:
                mbj.W(p45.i0(1), rk5Var, o7lVar, str);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ fe4(String str, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.d = str;
        this.c = o7lVar;
    }
}
