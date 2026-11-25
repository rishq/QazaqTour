package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kq implements c4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kq(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj6 = this.e;
        Object obj7 = this.d;
        Object obj8 = this.c;
        switch (b) {
            case 0:
                pp00 pp00Var = (pp00) obj8;
                ipa ipaVar = (ipa) obj7;
                w1b w1bVar = (w1b) obj6;
                o7l o7lVar = (o7l) obj2;
                Function2 function2 = (Function2) obj3;
                int iIntValue = ((Integer) obj5).intValue();
                o7lVar.getClass();
                function2.getClass();
                wce wceVar = (wce) ((rk5) obj4);
                boolean zJ = wceVar.j(obj);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new mq(obj, (byte) 0);
                    wceVar.R0(objO0);
                }
                j740.e(pp00Var, (Function1) objO0, o7lVar, ipaVar, w1bVar, szr.K(-1853834843, wceVar, new nq(function2, (byte) 0)), wceVar, ((iIntValue << 3) & 896) | 196608);
                break;
            default:
                w9v w9vVar = (w9v) obj8;
                Function1 function1 = (Function1) obj7;
                Function1 function3 = (Function1) obj6;
                ek3 ek3Var = (ek3) obj;
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                rk5 rk5Var = (rk5) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                ek3Var.getClass();
                ((w9v) obj2).getClass();
                if ((iIntValue2 & 6) == 0) {
                    i = (((wce) rk5Var).h(ek3Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 384) == 0) {
                    i |= ((wce) rk5Var).i(zBooleanValue) ? 256 : 128;
                }
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(i & 1, (i & 1155) != 1154)) {
                    String str = ((u7e) wceVar2.n(q5j.a)).a;
                    u9v u9vVar = (u9v) w9vVar;
                    xfx xfxVar = zBooleanValue ? f29.d : l29.d;
                    boolean zH = wceVar2.h(function1) | wceVar2.h(str) | wceVar2.h(w9vVar) | wceVar2.h(function3);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        f32 f32Var = new f32(function1, str, w9vVar, function3, (byte) 20);
                        wceVar2.R0(f32Var);
                        objO1 = f32Var;
                    }
                    uhj.j(ek3Var, u9vVar, xfxVar, (Function0) objO1, wceVar2, i & 14);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
