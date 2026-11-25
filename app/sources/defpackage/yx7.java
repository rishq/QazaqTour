package defpackage;

import androidx.core.app.NotificationManagerCompat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yx7 implements dor {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ yx7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.eor
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p28 p28Var = (p28) obj;
                return new hhf((dti) p28Var.ub.get(), (hz0) p28Var.T2.get(), (NotificationManagerCompat) p28Var.g5.get(), (to6) p28Var.L2.get());
            case 1:
                p28 p28Var2 = (p28) obj;
                pk5 pk5Var = p28Var2.S;
                r7s r7sVar = (r7s) p28Var2.d7.get();
                r7sVar.getClass();
                return r7sVar;
            case 2:
                p28 p28Var3 = (p28) obj;
                return new yge(new wge(), (g0r) p28Var3.A2.get(), (hm2) p28Var3.k3.get(), (ba20) p28Var3.U3.get(), (vyx) p28Var3.W3.get(), (io6) p28Var3.M2.get());
            case 3:
                p28 p28Var4 = (p28) obj;
                vo5 vo5Var = p28Var4.g0;
                q9w q9wVar = (q9w) p28Var4.m4.get();
                aa aaVarW0 = p28Var4.W0();
                q9wVar.getClass();
                return new zup(q9wVar, aaVarW0);
            case 4:
                return new ivv((g0r) ((p28) obj).A2.get(), new vs5());
            case 5:
                return new eyv((ozq) ((p28) obj).u3.get());
            case 6:
                p28 p28Var5 = (p28) obj;
                g0r g0rVar = (g0r) p28Var5.A2.get();
                ba20 ba20Var = (ba20) p28Var5.U3.get();
                us5 us5Var = new us5((byte) 8, false);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new ac10(g0rVar, ba20Var, us5Var, q0bVar, gifVar);
            case 7:
                return new o46((wic) ((p28) obj).Ia.get());
            case 8:
                return new o46((wic) ((p28) obj).Ia.get());
            default:
                return new cv1(new zu1((f18) ((j18) ((ko40) obj).d).Y.get()));
        }
    }
}
