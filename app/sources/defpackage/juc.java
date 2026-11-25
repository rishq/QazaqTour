package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class juc implements zhe {
    public static final juc a;
    private static final emv descriptor;

    static {
        juc jucVar = new juc();
        a = jucVar;
        qjq qjqVar = new qjq("com.alltrails.feature.pets.data.retrofit.FetchTaggedPetsResponse.UserResponse", jucVar, 17);
        qjqVar.k("id", true);
        qjqVar.k("private", true);
        qjqVar.k("username", true);
        qjqVar.k("firstName", true);
        qjqVar.k("lastName", true);
        qjqVar.k("slug", true);
        qjqVar.k("admin", true);
        qjqVar.k("metric", true);
        qjqVar.k("displaySpeed", true);
        qjqVar.k("profilePhoto", true);
        qjqVar.k("pro", true);
        qjqVar.k("isPromoEligible", true);
        qjqVar.k("marketingLangPreference", true);
        qjqVar.k("location", true);
        qjqVar.k("email_none", true);
        qjqVar.k("created", true);
        qjqVar.k("uuid", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        ig3 ig3Var = ig3.a;
        egh eghVarV2 = cn3.V(ig3Var);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, eghVarV2, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ig3Var), cn3.V(ig3Var), cn3.V(ig3Var), cn3.V(auc.a), cn3.V(ig3Var), cn3.V(ig3Var), cn3.V(gdxVar), cn3.V(guc.a), cn3.V(ig3Var), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        Long l;
        Boolean bool;
        String str;
        iuc iucVar;
        String str2;
        String str3;
        Boolean bool2;
        Boolean bool3;
        String str4;
        cuc cucVar;
        Boolean bool4;
        Boolean bool5;
        Boolean bool6;
        String str5;
        String str6;
        String str7;
        Boolean bool7;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i3 = 2;
        boolean z = true;
        boolean z2 = false;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            ig3 ig3Var = ig3.a;
            Boolean bool8 = (Boolean) ut3Var.l(emvVar, 1, ig3Var);
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 5, gdxVar);
            Boolean bool9 = (Boolean) ut3Var.l(emvVar, 6, ig3Var);
            Boolean bool10 = (Boolean) ut3Var.l(emvVar, 7, ig3Var);
            Boolean bool11 = (Boolean) ut3Var.l(emvVar, 8, ig3Var);
            cuc cucVar2 = (cuc) ut3Var.l(emvVar, 9, auc.a);
            Boolean bool12 = (Boolean) ut3Var.l(emvVar, 10, ig3Var);
            Boolean bool13 = (Boolean) ut3Var.l(emvVar, 11, ig3Var);
            String str12 = (String) ut3Var.l(emvVar, 12, gdxVar);
            iuc iucVar2 = (iuc) ut3Var.l(emvVar, 13, guc.a);
            Boolean bool14 = (Boolean) ut3Var.l(emvVar, 14, ig3Var);
            String str13 = (String) ut3Var.l(emvVar, 15, gdxVar);
            iucVar = iucVar2;
            str2 = (String) ut3Var.l(emvVar, 16, gdxVar);
            bool2 = bool14;
            bool3 = bool8;
            str4 = str13;
            i = 131071;
            cucVar = cucVar2;
            bool4 = bool12;
            bool5 = bool10;
            bool6 = bool9;
            str5 = str11;
            str6 = str9;
            str7 = str10;
            bool7 = bool11;
            str = str12;
            bool = bool13;
            l = l2;
            str3 = str8;
        } else {
            boolean z3 = true;
            int i4 = 0;
            Long l3 = null;
            Boolean bool15 = null;
            String str14 = null;
            iuc iucVar3 = null;
            String str15 = null;
            String str16 = null;
            Boolean bool16 = null;
            Boolean bool17 = null;
            String str17 = null;
            cuc cucVar3 = null;
            Boolean bool18 = null;
            Boolean bool19 = null;
            Boolean bool20 = null;
            String str18 = null;
            String str19 = null;
            String str20 = null;
            Boolean bool21 = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z;
                        z3 = z2;
                        i3 = 2;
                        break;
                    case 0:
                        i4 |= 1;
                        l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        z2 = false;
                        z = z;
                        i3 = 2;
                        break;
                    case 1:
                        bool17 = (Boolean) zk5VarB.l(emvVar, 1, ig3.a);
                        i4 |= 2;
                        z = true;
                        i3 = 2;
                        z2 = false;
                        break;
                    case 2:
                        str16 = (String) zk5VarB.l(emvVar, i3, gdx.a);
                        i4 |= 4;
                        z = true;
                        z2 = false;
                        break;
                    case 3:
                        str19 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i4 |= 8;
                        z = true;
                        z2 = false;
                        break;
                    case 4:
                        str20 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i4 |= 16;
                        z = true;
                        z2 = false;
                        break;
                    case 5:
                        str18 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i4 |= 32;
                        z = true;
                        z2 = false;
                        break;
                    case 6:
                        bool20 = (Boolean) zk5VarB.l(emvVar, 6, ig3.a);
                        i4 |= 64;
                        z = true;
                        z2 = false;
                        break;
                    case 7:
                        bool19 = (Boolean) zk5VarB.l(emvVar, 7, ig3.a);
                        i4 |= 128;
                        z = true;
                        z2 = false;
                        break;
                    case 8:
                        bool21 = (Boolean) zk5VarB.l(emvVar, 8, ig3.a);
                        i4 |= 256;
                        z = true;
                        z2 = false;
                        break;
                    case 9:
                        cucVar3 = (cuc) zk5VarB.l(emvVar, 9, auc.a);
                        i4 |= 512;
                        z = true;
                        z2 = false;
                        break;
                    case 10:
                        bool18 = (Boolean) zk5VarB.l(emvVar, 10, ig3.a);
                        i4 |= 1024;
                        z = true;
                        z2 = false;
                        break;
                    case 11:
                        i4 |= 2048;
                        bool15 = (Boolean) zk5VarB.l(emvVar, 11, ig3.a);
                        z = true;
                        z2 = false;
                        break;
                    case 12:
                        i4 |= 4096;
                        str14 = (String) zk5VarB.l(emvVar, 12, gdx.a);
                        z = true;
                        z2 = false;
                        break;
                    case 13:
                        iucVar3 = (iuc) zk5VarB.l(emvVar, 13, guc.a);
                        i4 |= 8192;
                        z = true;
                        z2 = false;
                        break;
                    case 14:
                        bool16 = (Boolean) zk5VarB.l(emvVar, 14, ig3.a);
                        i4 |= 16384;
                        z = true;
                        z2 = false;
                        break;
                    case 15:
                        str17 = (String) zk5VarB.l(emvVar, 15, gdx.a);
                        i2 = 32768;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    case 16:
                        str15 = (String) zk5VarB.l(emvVar, 16, gdx.a);
                        i2 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        i4 |= i2;
                        z = true;
                        z2 = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i4;
            l = l3;
            bool = bool15;
            str = str14;
            iucVar = iucVar3;
            str2 = str15;
            str3 = str16;
            bool2 = bool16;
            bool3 = bool17;
            str4 = str17;
            cucVar = cucVar3;
            bool4 = bool18;
            bool5 = bool19;
            bool6 = bool20;
            str5 = str18;
            str6 = str19;
            str7 = str20;
            bool7 = bool21;
        }
        zk5VarB.a(emvVar);
        return new luc(i, l, bool3, str3, str6, str7, str5, bool6, bool5, bool7, cucVar, bool4, bool, str, iucVar, bool2, str4, str2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        luc lucVar = (luc) obj;
        lucVar.getClass();
        String str = lucVar.q;
        String str2 = lucVar.p;
        Boolean bool = lucVar.o;
        iuc iucVar = lucVar.n;
        String str3 = lucVar.m;
        Boolean bool2 = lucVar.l;
        Boolean bool3 = lucVar.k;
        cuc cucVar = lucVar.j;
        Boolean bool4 = lucVar.i;
        Boolean bool5 = lucVar.h;
        Boolean bool6 = lucVar.g;
        String str4 = lucVar.f;
        String str5 = lucVar.e;
        String str6 = lucVar.d;
        String str7 = lucVar.c;
        Boolean bool7 = lucVar.b;
        Long l = lucVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || bool7 != null) {
            bl5VarB.q(emvVar, 1, ig3.a, bool7);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || bool6 != null) {
            bl5VarB.q(emvVar, 6, ig3.a, bool6);
        }
        if (bl5VarB.e(emvVar) || bool5 != null) {
            bl5VarB.q(emvVar, 7, ig3.a, bool5);
        }
        if (bl5VarB.e(emvVar) || bool4 != null) {
            bl5VarB.q(emvVar, 8, ig3.a, bool4);
        }
        if (bl5VarB.e(emvVar) || cucVar != null) {
            bl5VarB.q(emvVar, 9, auc.a, cucVar);
        }
        if (bl5VarB.e(emvVar) || bool3 != null) {
            bl5VarB.q(emvVar, 10, ig3.a, bool3);
        }
        if (bl5VarB.e(emvVar) || bool2 != null) {
            bl5VarB.q(emvVar, 11, ig3.a, bool2);
        }
        if (bl5VarB.e(emvVar) || str3 != 0) {
            bl5VarB.q(emvVar, 12, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || iucVar != 0) {
            bl5VarB.q(emvVar, 13, guc.a, iucVar);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 14, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 15, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 16, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
