package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yd4 implements zhe {
    public static final yd4 a;
    private static final emv descriptor;

    static {
        yd4 yd4Var = new yd4();
        a = yd4Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.dto.ChallengeCarouselItemDto", yd4Var, 9);
        qjqVar.k("ctaTitle", true);
        qjqVar.k("badgeLabel", true);
        qjqVar.k("backgroundColor", true);
        qjqVar.k("darkModeBackgroundColor", true);
        qjqVar.k("backgroundImageUrl", true);
        qjqVar.k("clickAction", true);
        qjqVar.k("backgroundClickAction", true);
        qjqVar.k("sponsor", true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        o9h o9hVar = o9h.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, cn3.V(o9hVar), cn3.V(o9hVar), cn3.V(myw.a), cn3.V(q3h.a.INSTANCE)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        oyw oywVar;
        k9h k9hVar;
        k9h k9hVar2;
        String str2;
        q3h q3hVar;
        String str3;
        String str4;
        String str5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 7;
        boolean z = false;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str6 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            o9h o9hVar = o9h.a;
            k9h k9hVar3 = (k9h) ut3Var.l(emvVar, 5, o9hVar);
            k9h k9hVar4 = (k9h) ut3Var.l(emvVar, 6, o9hVar);
            str = str10;
            oywVar = (oyw) ut3Var.l(emvVar, 7, myw.a);
            k9hVar = k9hVar4;
            k9hVar2 = k9hVar3;
            str2 = str9;
            q3hVar = (q3h) ut3Var.l(emvVar, 8, q3h.a.INSTANCE);
            i = 511;
            str3 = str8;
            str4 = str7;
            str5 = str6;
        } else {
            boolean z2 = true;
            int i3 = 0;
            String str11 = null;
            oyw oywVar2 = null;
            k9h k9hVar5 = null;
            k9h k9hVar6 = null;
            String str12 = null;
            q3h q3hVar2 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = z;
                        i2 = 7;
                        break;
                    case 0:
                        str15 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        z = false;
                        i2 = 7;
                        break;
                    case 1:
                        str14 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        z = false;
                        break;
                    case 2:
                        str13 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        z = false;
                        break;
                    case 3:
                        str12 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        z = false;
                        break;
                    case 4:
                        str11 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        z = false;
                        break;
                    case 5:
                        k9hVar6 = (k9h) zk5VarB.l(emvVar, 5, o9h.a);
                        i3 |= 32;
                        z = false;
                        break;
                    case 6:
                        k9hVar5 = (k9h) zk5VarB.l(emvVar, 6, o9h.a);
                        i3 |= 64;
                        z = false;
                        break;
                    case 7:
                        oywVar2 = (oyw) zk5VarB.l(emvVar, i2, myw.a);
                        i3 |= 128;
                        z = false;
                        break;
                    case 8:
                        q3hVar2 = (q3h) zk5VarB.l(emvVar, 8, q3h.a.INSTANCE);
                        i3 |= 256;
                        z = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i3;
            str = str11;
            oywVar = oywVar2;
            k9hVar = k9hVar5;
            k9hVar2 = k9hVar6;
            str2 = str12;
            q3hVar = q3hVar2;
            str3 = str13;
            str4 = str14;
            str5 = str15;
        }
        zk5VarB.a(emvVar);
        return new ae4(i, str5, str4, str3, str2, str, k9hVar2, k9hVar, oywVar, q3hVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ae4 ae4Var = (ae4) obj;
        ae4Var.getClass();
        q3h q3hVar = ae4Var.i;
        oyw oywVar = ae4Var.h;
        k9h k9hVar = ae4Var.g;
        k9h k9hVar2 = ae4Var.f;
        String str = ae4Var.e;
        String str2 = ae4Var.d;
        String str3 = ae4Var.c;
        String str4 = ae4Var.b;
        String str5 = ae4Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || k9hVar2 != null) {
            bl5VarB.q(emvVar, 5, o9h.a, k9hVar2);
        }
        if (bl5VarB.e(emvVar) || k9hVar != null) {
            bl5VarB.q(emvVar, 6, o9h.a, k9hVar);
        }
        if (bl5VarB.e(emvVar) || oywVar != null) {
            bl5VarB.q(emvVar, 7, myw.a, oywVar);
        }
        if (bl5VarB.e(emvVar) || q3hVar != null) {
            bl5VarB.q(emvVar, 8, q3h.a.INSTANCE, q3hVar);
        }
        bl5VarB.a(emvVar);
    }
}
