package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ie4 implements zhe {
    public static final ie4 a;
    private static final emv descriptor;

    static {
        ie4 ie4Var = new ie4();
        a = ie4Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.challenges.data.responses.ChallengeMetadataApiResponse.SocialProof", ie4Var, 3);
        qjqVar.k("avatarURLs", true);
        qjqVar.k("description", true);
        qjqVar.k("participantCount", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) ke4.d[0].getValue()), cn3.V(gdx.a), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Integer num;
        int i;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ke4.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            str = (String) ut3Var.l(emvVar, 1, gdx.a);
            num = (Integer) ut3Var.l(emvVar, 2, sug.a);
            i = 7;
        } else {
            List list2 = null;
            Integer num2 = null;
            String str2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    str2 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    num2 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                }
            }
            list = list2;
            num = num2;
            i = i2;
            str = str2;
        }
        zk5VarB.a(emvVar);
        return new ke4(i, list, str, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ke4 ke4Var = (ke4) obj;
        ke4Var.getClass();
        Integer num = ke4Var.c;
        String str = ke4Var.b;
        List list = ke4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ke4.d;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 2, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
