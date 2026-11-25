package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class th5 implements y3e {
    public static final th5 c = new th5(0);
    public static final th5 d = new th5(1);
    public static final th5 e = new th5(2);
    public static final th5 f = new th5(3);
    public final /* synthetic */ byte b;

    public /* synthetic */ th5(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.b) {
            case 0:
                ((Number) obj3).intValue();
                return Unit.a;
            case 1:
                f2s f2sVar = (f2s) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= ((wce) rk5Var).h(f2sVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        aij.m(f2sVar, null, null, null, null, null, 0.0f, false, rk5Var, iIntValue & 14, 255);
                    }
                } else {
                    aij.m(f2sVar, null, null, null, null, null, 0.0f, false, rk5Var, iIntValue & 14, 255);
                }
                return Unit.a;
            case 2:
                return Unit.a;
            default:
                o7l o7lVar = (o7l) obj;
                ((Number) obj3).intValue();
                o7lVar.getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(1790006203);
                mx8 mx8Var = zfx.a;
                o7l o7lVarM = uq50.m(o7lVar, 2.0f, my8.d.d(wceVar2), pwt.b(12.0f));
                wceVar2.w(false);
                return o7lVarM;
        }
    }
}
