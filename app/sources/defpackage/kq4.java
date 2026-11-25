package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kq4 implements zhe {
    public static final kq4 a;
    private static final emv descriptor;

    static {
        kq4 kq4Var = new kq4();
        a = kq4Var;
        qjq qjqVar = new qjq("client-upsell-banner", kq4Var, 6);
        qjqVar.k("standard", true);
        qjqVar.k("trialEligible", true);
        qjqVar.k("promo", true);
        qjqVar.k("promoFallback", true);
        qjqVar.k("sectionId", true);
        qjqVar.k("eventProperties", true);
        qjqVar.l(new kb0((byte) 2));
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        zi10 zi10Var = zi10.a;
        return new egh[]{cn3.V(zi10Var), cn3.V(zi10Var), cn3.V(zi10Var), cn3.V(zi10Var), cn3.V(gdx.a), cn3.V(v8v.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bj10 bj10Var;
        x8v x8vVar;
        String str;
        int i;
        bj10 bj10Var2;
        bj10 bj10Var3;
        bj10 bj10Var4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            zi10 zi10Var = zi10.a;
            ut3 ut3Var = (ut3) zk5VarB;
            bj10 bj10Var5 = (bj10) ut3Var.l(emvVar, 0, zi10Var);
            bj10 bj10Var6 = (bj10) ut3Var.l(emvVar, 1, zi10Var);
            bj10 bj10Var7 = (bj10) ut3Var.l(emvVar, 2, zi10Var);
            bj10 bj10Var8 = (bj10) ut3Var.l(emvVar, 3, zi10Var);
            String str2 = (String) ut3Var.l(emvVar, 4, gdx.a);
            bj10Var = bj10Var8;
            x8vVar = (x8v) ut3Var.l(emvVar, 5, v8v.a);
            str = str2;
            i = 63;
            bj10Var2 = bj10Var7;
            bj10Var3 = bj10Var6;
            bj10Var4 = bj10Var5;
        } else {
            bj10 bj10Var9 = null;
            x8v x8vVar2 = null;
            String str3 = null;
            bj10 bj10Var10 = null;
            bj10 bj10Var11 = null;
            bj10 bj10Var12 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        bj10Var12 = (bj10) zk5VarB.l(emvVar, 0, zi10.a);
                        i2 |= 1;
                        break;
                    case 1:
                        bj10Var11 = (bj10) zk5VarB.l(emvVar, 1, zi10.a);
                        i2 |= 2;
                        break;
                    case 2:
                        bj10Var10 = (bj10) zk5VarB.l(emvVar, 2, zi10.a);
                        i2 |= 4;
                        break;
                    case 3:
                        bj10Var9 = (bj10) zk5VarB.l(emvVar, 3, zi10.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str3 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        x8vVar2 = (x8v) zk5VarB.l(emvVar, 5, v8v.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            bj10Var = bj10Var9;
            x8vVar = x8vVar2;
            str = str3;
            i = i2;
            bj10Var2 = bj10Var10;
            bj10Var3 = bj10Var11;
            bj10Var4 = bj10Var12;
        }
        zk5VarB.a(emvVar);
        return new mq4(i, bj10Var4, bj10Var3, bj10Var2, bj10Var, str, x8vVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mq4 mq4Var = (mq4) obj;
        mq4Var.getClass();
        x8v x8vVar = mq4Var.f;
        String str = mq4Var.e;
        bj10 bj10Var = mq4Var.d;
        bj10 bj10Var2 = mq4Var.c;
        bj10 bj10Var3 = mq4Var.b;
        bj10 bj10Var4 = mq4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || bj10Var4 != null) {
            bl5VarB.q(emvVar, 0, zi10.a, bj10Var4);
        }
        if (bl5VarB.e(emvVar) || bj10Var3 != null) {
            bl5VarB.q(emvVar, 1, zi10.a, bj10Var3);
        }
        if (bl5VarB.e(emvVar) || bj10Var2 != null) {
            bl5VarB.q(emvVar, 2, zi10.a, bj10Var2);
        }
        if (bl5VarB.e(emvVar) || bj10Var != null) {
            bl5VarB.q(emvVar, 3, zi10.a, bj10Var);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || x8vVar != null) {
            bl5VarB.q(emvVar, 5, v8v.a, x8vVar);
        }
        bl5VarB.a(emvVar);
    }
}
