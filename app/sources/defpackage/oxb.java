package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oxb implements zhe {
    public static final oxb a;
    private static final emv descriptor;

    static {
        oxb oxbVar = new oxb();
        a = oxbVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.model.response.ExploreSuggestionsResponseApiModel.ExploreCollectionInfo", oxbVar, 11);
        qjqVar.k("objectID", true);
        qjqVar.k("ID", true);
        qjqVar.k("slug", true);
        qjqVar.k("name", true);
        qjqVar.k("photo_url", true);
        qjqVar.k("type_label", true);
        qjqVar.k("location_label", true);
        qjqVar.k("trail_count", true);
        qjqVar.k("topic", true);
        qjqVar.k("popularity", true);
        qjqVar.k("_geoloc", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(ojj.a), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(sug.a), cn3.V(gdxVar), cn3.V(ql9.a), cn3.V(bke.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        txb txbVar;
        Double d;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Long l;
        String str7;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 10;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str8 = (String) ut3Var.l(emvVar, 0, gdxVar);
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            String str9 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str12 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str13 = (String) ut3Var.l(emvVar, 6, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 7, sug.a);
            String str14 = (String) ut3Var.l(emvVar, 8, gdxVar);
            Double d2 = (Double) ut3Var.l(emvVar, 9, ql9.a);
            str = str14;
            txbVar = (txb) ut3Var.l(emvVar, 10, bke.a);
            d = d2;
            num = num2;
            str2 = str13;
            str3 = str12;
            str4 = str10;
            i = 2047;
            str5 = str11;
            str6 = str9;
            l = l2;
            str7 = str8;
        } else {
            boolean z = true;
            int i3 = 0;
            String str15 = null;
            txb txbVar2 = null;
            Double d3 = null;
            Integer num3 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            Long l3 = null;
            String str21 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str21 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        break;
                    case 1:
                        l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                        i3 |= 2;
                        break;
                    case 2:
                        str20 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        str18 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        break;
                    case 4:
                        str19 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        break;
                    case 5:
                        str17 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        str16 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        break;
                    case 7:
                        num3 = (Integer) zk5VarB.l(emvVar, 7, sug.a);
                        i3 |= 128;
                        break;
                    case 8:
                        str15 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        break;
                    case 9:
                        d3 = (Double) zk5VarB.l(emvVar, 9, ql9.a);
                        i3 |= 512;
                        break;
                    case 10:
                        txbVar2 = (txb) zk5VarB.l(emvVar, i2, bke.a);
                        i3 |= 1024;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 10;
            }
            i = i3;
            str = str15;
            txbVar = txbVar2;
            d = d3;
            num = num3;
            str2 = str16;
            str3 = str17;
            str4 = str18;
            str5 = str19;
            str6 = str20;
            l = l3;
            str7 = str21;
        }
        zk5VarB.a(emvVar);
        return new qxb(i, str7, l, str6, str4, str5, str3, str2, num, str, d, txbVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qxb qxbVar = (qxb) obj;
        qxbVar.getClass();
        txb txbVar = qxbVar.k;
        Double d = qxbVar.j;
        String str = qxbVar.i;
        Integer num = qxbVar.h;
        String str2 = qxbVar.g;
        String str3 = qxbVar.f;
        String str4 = qxbVar.e;
        String str5 = qxbVar.d;
        String str6 = qxbVar.c;
        Long l = qxbVar.b;
        String str7 = qxbVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 7, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 8, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 9, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || txbVar != null) {
            bl5VarB.q(emvVar, 10, bke.a, txbVar);
        }
        bl5VarB.a(emvVar);
    }
}
