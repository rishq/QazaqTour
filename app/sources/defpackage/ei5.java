package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ei5 extends unh implements y3e {
    public static final ei5 i;
    public static final ei5 j;
    public static final ei5 k;
    public static final ei5 l;
    public static final ei5 m;
    public final /* synthetic */ byte h;

    static {
        int i2 = 3;
        i = new ei5(i2, (byte) 0);
        j = new ei5(i2, (byte) 1);
        k = new ei5(i2, (byte) 2);
        l = new ei5(i2, (byte) 3);
        m = new ei5(i2, (byte) 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ei5(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0144  */
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.h) {
            case 0:
                psj psjVar = (psj) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Number) obj3).intValue();
                psjVar.getClass();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= ((wce) rk5Var).h(psjVar) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18) {
                    wce wceVar = (wce) rk5Var;
                    if (wceVar.W()) {
                        wceVar.w0();
                    } else {
                        psjVar.a(null, null, null, false, false, null, rk5Var, (iIntValue << 18) & 3670016);
                    }
                } else {
                    psjVar.a(null, null, null, false, false, null, rk5Var, (iIntValue << 18) & 3670016);
                }
                return Unit.a;
            case 1:
                x9k x9kVar = (x9k) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                x9kVar.getClass();
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(x9kVar) ? 4 : 2;
                }
                if ((iIntValue2 & 91) == 18) {
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.W()) {
                        wceVar2.w0();
                    } else {
                        x9kVar.a(null, null, null, 0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0L, false, 0L, false, 0.0f, rk5Var2, 0, (iIntValue2 << 18) & 3670016, 65535);
                    }
                } else {
                    x9kVar.a(null, null, null, 0L, 0L, 0L, 0.0f, 0.0f, 0.0f, 0.0f, 0L, false, 0L, false, 0.0f, rk5Var2, 0, (iIntValue2 << 18) & 3670016, 65535);
                }
                return Unit.a;
            case 2:
                l5k l5kVar = (l5k) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                l5kVar.getClass();
                if ((iIntValue3 & 14) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(l5kVar) ? 4 : 2;
                }
                if ((iIntValue3 & 91) == 18) {
                    wce wceVar3 = (wce) rk5Var3;
                    if (wceVar3.W()) {
                        wceVar3.w0();
                    } else {
                        l5kVar.a(null, null, null, rk5Var3, (iIntValue3 << 9) & 7168, 7);
                    }
                } else {
                    l5kVar.a(null, null, null, rk5Var3, (iIntValue3 << 9) & 7168, 7);
                }
                return Unit.a;
            case 3:
                npj npjVar = (npj) obj;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                npjVar.getClass();
                if ((iIntValue4 & 14) == 0) {
                    iIntValue4 |= ((wce) rk5Var4).h(npjVar) ? 4 : 2;
                }
                if ((iIntValue4 & 91) == 18) {
                    wce wceVar4 = (wce) rk5Var4;
                    if (wceVar4.W()) {
                        wceVar4.w0();
                    } else {
                        npjVar.a(null, null, null, 0L, null, null, rk5Var4, (iIntValue4 << 18) & 3670016, 63);
                    }
                } else {
                    npjVar.a(null, null, null, 0L, null, null, rk5Var4, (iIntValue4 << 18) & 3670016, 63);
                }
                return Unit.a;
            default:
                ((Number) obj2).intValue();
                int iIntValue5 = ((Number) obj3).intValue();
                ((x0i) obj).getClass();
                return Integer.valueOf(iIntValue5);
        }
    }
}
