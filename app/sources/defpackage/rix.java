package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rix implements zhe {
    public static final rix a;
    private static final emv descriptor;

    static {
        rix rixVar = new rix();
        a = rixVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.dto.SubscriptionBenefitsVariantDto", rixVar, 2);
        qjqVar.k("header", true);
        qjqVar.k("footer", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(oix.a), cn3.V(krd.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        qix qixVar;
        mrd mrdVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            qixVar = (qix) ut3Var.l(emvVar, 0, oix.a);
            mrdVar = (mrd) ut3Var.l(emvVar, 1, krd.a);
            i = 3;
        } else {
            qix qixVar2 = null;
            mrd mrdVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    qixVar2 = (qix) zk5VarB.l(emvVar, 0, oix.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    mrdVar2 = (mrd) zk5VarB.l(emvVar, 1, krd.a);
                    i2 |= 2;
                }
            }
            qixVar = qixVar2;
            mrdVar = mrdVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new tix(i, qixVar, mrdVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tix tixVar = (tix) obj;
        tixVar.getClass();
        mrd mrdVar = tixVar.b;
        qix qixVar = tixVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || qixVar != null) {
            bl5VarB.q(emvVar, 0, oix.a, qixVar);
        }
        if (bl5VarB.e(emvVar) || mrdVar != null) {
            bl5VarB.q(emvVar, 1, krd.a, mrdVar);
        }
        bl5VarB.a(emvVar);
    }
}
