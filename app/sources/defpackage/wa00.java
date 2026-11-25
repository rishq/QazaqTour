package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wa00 implements zhe {
    public static final wa00 a;
    private static final emv descriptor;

    static {
        wa00 wa00Var = new wa00();
        a = wa00Var;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.dto.TrailListItemDto", wa00Var, 15);
        qjqVar.k("trailId", true);
        qjqVar.k("verifiedMapId", true);
        qjqVar.k("name", true);
        qjqVar.k("locationLabel", true);
        qjqVar.k("avgRating", true);
        qjqVar.k("difficulty", true);
        qjqVar.k("difficultyRating", true);
        qjqVar.k("length", true);
        qjqVar.k("durationMinutes", true);
        qjqVar.k("estimatedTimeToComplete", true);
        qjqVar.k("slug", true);
        qjqVar.k("profilePhoto", true);
        qjqVar.k("_geoloc", true);
        qjqVar.k("_cluster_geoloc", true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        egh eghVarV = cn3.V(ojjVar);
        egh eghVarV2 = cn3.V(ojjVar);
        gdx gdxVar = gdx.a;
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        egh eghVarV5 = cn3.V(ql9Var);
        egh eghVarV6 = cn3.V(gdxVar);
        sug sugVar = sug.a;
        egh eghVarV7 = cn3.V(sugVar);
        egh eghVarV8 = cn3.V(ql9Var);
        egh eghVarV9 = cn3.V(sugVar);
        egh eghVarV10 = cn3.V(sua.a);
        egh eghVarV11 = cn3.V(gdxVar);
        egh eghVarV12 = cn3.V(sdr.a);
        yje yjeVar = yje.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, eghVarV8, eghVarV9, eghVarV10, eghVarV11, eghVarV12, cn3.V(yjeVar), cn3.V(yjeVar), cn3.V(q3h.a.INSTANCE)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        Long l;
        ake akeVar;
        ake akeVar2;
        q3h q3hVar;
        String str;
        Long l2;
        Double d;
        Integer num;
        uua uuaVar;
        udr udrVar;
        Integer num2;
        String str2;
        String str3;
        Double d2;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        boolean z = true;
        boolean z2 = false;
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l3 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            Long l4 = (Long) ut3Var.l(emvVar, 1, ojjVar);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 3, gdxVar);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 4, ql9Var);
            String str7 = (String) ut3Var.l(emvVar, 5, gdxVar);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 6, sugVar);
            Double d4 = (Double) ut3Var.l(emvVar, 7, ql9Var);
            Integer num4 = (Integer) ut3Var.l(emvVar, 8, sugVar);
            uua uuaVar2 = (uua) ut3Var.l(emvVar, 9, sua.a);
            String str8 = (String) ut3Var.l(emvVar, 10, gdxVar);
            udr udrVar2 = (udr) ut3Var.l(emvVar, 11, sdr.a);
            yje yjeVar = yje.a;
            ake akeVar3 = (ake) ut3Var.l(emvVar, 12, yjeVar);
            akeVar2 = (ake) ut3Var.l(emvVar, 13, yjeVar);
            q3hVar = (q3h) ut3Var.l(emvVar, 14, q3h.a.INSTANCE);
            str = str8;
            l2 = l3;
            i = 32767;
            d = d4;
            num = num4;
            uuaVar = uuaVar2;
            udrVar = udrVar2;
            num2 = num3;
            str2 = str7;
            str3 = str6;
            d2 = d3;
            str4 = str5;
            akeVar = akeVar3;
            l = l4;
        } else {
            boolean z3 = true;
            int i2 = 0;
            Long l5 = null;
            ake akeVar4 = null;
            ake akeVar5 = null;
            q3h q3hVar2 = null;
            String str9 = null;
            Long l6 = null;
            Double d5 = null;
            Integer num5 = null;
            uua uuaVar3 = null;
            udr udrVar3 = null;
            Integer num6 = null;
            String str10 = null;
            String str11 = null;
            Double d6 = null;
            String str12 = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z3 = z2;
                        break;
                    case 0:
                        z2 = false;
                        l6 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i2 |= 1;
                        z = z;
                        break;
                    case 1:
                        i2 |= 2;
                        l5 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        z = true;
                        z2 = false;
                        break;
                    case 2:
                        str12 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        z = true;
                        z2 = false;
                        break;
                    case 3:
                        str11 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        z = true;
                        z2 = false;
                        break;
                    case 4:
                        d6 = (Double) zk5VarB.l(emvVar, 4, ql9.a);
                        i2 |= 16;
                        z = true;
                        z2 = false;
                        break;
                    case 5:
                        str10 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        z = true;
                        z2 = false;
                        break;
                    case 6:
                        num6 = (Integer) zk5VarB.l(emvVar, 6, sug.a);
                        i2 |= 64;
                        z = true;
                        z2 = false;
                        break;
                    case 7:
                        d5 = (Double) zk5VarB.l(emvVar, 7, ql9.a);
                        i2 |= 128;
                        z = true;
                        z2 = false;
                        break;
                    case 8:
                        num5 = (Integer) zk5VarB.l(emvVar, 8, sug.a);
                        i2 |= 256;
                        z = true;
                        z2 = false;
                        break;
                    case 9:
                        uuaVar3 = (uua) zk5VarB.l(emvVar, 9, sua.a);
                        i2 |= 512;
                        z = true;
                        z2 = false;
                        break;
                    case 10:
                        str9 = (String) zk5VarB.l(emvVar, 10, gdx.a);
                        i2 |= 1024;
                        z = true;
                        z2 = false;
                        break;
                    case 11:
                        udrVar3 = (udr) zk5VarB.l(emvVar, 11, sdr.a);
                        i2 |= 2048;
                        z = true;
                        z2 = false;
                        break;
                    case 12:
                        akeVar4 = (ake) zk5VarB.l(emvVar, 12, yje.a);
                        i2 |= 4096;
                        z = true;
                        z2 = false;
                        break;
                    case 13:
                        i2 |= 8192;
                        akeVar5 = (ake) zk5VarB.l(emvVar, 13, yje.a);
                        z = true;
                        z2 = false;
                        break;
                    case 14:
                        q3hVar2 = (q3h) zk5VarB.l(emvVar, 14, q3h.a.INSTANCE);
                        i2 |= 16384;
                        z = true;
                        z2 = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i2;
            l = l5;
            akeVar = akeVar4;
            akeVar2 = akeVar5;
            q3hVar = q3hVar2;
            str = str9;
            l2 = l6;
            d = d5;
            num = num5;
            uuaVar = uuaVar3;
            udrVar = udrVar3;
            num2 = num6;
            str2 = str10;
            str3 = str11;
            d2 = d6;
            str4 = str12;
        }
        zk5VarB.a(emvVar);
        return new ya00(i, l2, l, str4, str3, d2, str2, num2, d, num, uuaVar, str, udrVar, akeVar, akeVar2, q3hVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ya00 ya00Var = (ya00) obj;
        ya00Var.getClass();
        q3h q3hVar = ya00Var.o;
        ake akeVar = ya00Var.n;
        ake akeVar2 = ya00Var.m;
        udr udrVar = ya00Var.l;
        String str = ya00Var.k;
        uua uuaVar = ya00Var.j;
        Integer num = ya00Var.i;
        Double d = ya00Var.h;
        Integer num2 = ya00Var.g;
        String str2 = ya00Var.f;
        Double d2 = ya00Var.e;
        String str3 = ya00Var.d;
        String str4 = ya00Var.c;
        Long l = ya00Var.b;
        Long l2 = ya00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 4, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 6, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 7, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 8, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || uuaVar != null) {
            bl5VarB.q(emvVar, 9, sua.a, uuaVar);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 10, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || udrVar != null) {
            bl5VarB.q(emvVar, 11, sdr.a, udrVar);
        }
        if (bl5VarB.e(emvVar) || akeVar2 != 0) {
            bl5VarB.q(emvVar, 12, yje.a, akeVar2);
        }
        if (bl5VarB.e(emvVar) || akeVar != 0) {
            bl5VarB.q(emvVar, 13, yje.a, akeVar);
        }
        if (bl5VarB.e(emvVar) || q3hVar != null) {
            bl5VarB.q(emvVar, 14, q3h.a.INSTANCE, q3hVar);
        }
        bl5VarB.a(emvVar);
    }
}
