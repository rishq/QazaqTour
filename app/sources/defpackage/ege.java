package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ege implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;

    public /* synthetic */ ege(List list, byte b) {
        this.b = b;
        this.c = list;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        List list = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    wceVar.A0(-330172452, list);
                    z0v.d(0, wceVar, null, list);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(1519623387);
                o7l o7lVarC = c4z.c(o7lVar, this.c, new d4z(), null, false, 12);
                wceVar2.w(false);
                return o7lVarC;
            case 2:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        tor.a((joh) it.next(), null, wceVar3, 0);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            default:
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar4 = (wce) ((rk5) obj2);
                wceVar4.F0(289730307);
                o7l o7lVarC2 = c4z.c(o7lVar2, this.c, null, null, false, 14);
                wceVar4.w(false);
                return o7lVarC2;
        }
    }
}
