package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mv1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ mv1(float f, float f2, byte b) {
        this.b = b;
        this.c = f;
        this.d = f2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        final float f = this.d;
        final float f2 = this.c;
        switch (b) {
            case 0:
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                final jdq jdqVarS = znkVar.S(((b96) obj3).a);
                return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new Function1() { // from class: nv1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        idq idqVar = (idq) obj4;
                        idqVar.getClass();
                        int i = (int) f2;
                        jdq jdqVar = jdqVarS;
                        int i2 = jdqVar.c / 2;
                        idqVar.h(jdqVar, i - i2, ((int) f) - i2, 0.0f);
                        return Unit.a;
                    }
                });
            default:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(1387891140);
                int iO = u84.O(f2, wceVar);
                int iO2 = u84.O(f, wceVar);
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                boolean zF = wceVar.f(iO) | wceVar.f(iO2);
                Object objO0 = wceVar.o0();
                byte b2 = 0;
                if (zF || objO0 == qk5.a) {
                    objO0 = new h0g(iO, iO2, b2);
                    wceVar.R0(objO0);
                }
                o7l o7lVarS = vbh.S(o7lVarE, (y3e) objO0);
                wceVar.w(false);
                return o7lVarS;
        }
    }
}
