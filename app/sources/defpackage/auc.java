package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class auc implements zhe {
    public static final auc a;
    private static final emv descriptor;

    static {
        auc aucVar = new auc();
        a = aucVar;
        qjq qjqVar = new qjq("com.alltrails.feature.pets.data.retrofit.FetchTaggedPetsResponse.ProfilePhotoResponse", aucVar, 11);
        qjqVar.k("id", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("description", true);
        qjqVar.k("likeCount", true);
        qjqVar.k("photoHash", true);
        qjqVar.k("dataUid", true);
        qjqVar.k("trailId", true);
        qjqVar.k("trailIds", true);
        qjqVar.k("location", true);
        qjqVar.k("user", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = cuc.l;
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(ojjVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(sug.a), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojjVar), xvhVarArr[7].getValue(), cn3.V(xtc.a), cn3.V(juc.a), cn3.V(rtc.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Long l;
        ttc ttcVar;
        int i;
        String str;
        ztc ztcVar;
        luc lucVar;
        Integer num;
        String str2;
        String str3;
        String str4;
        Long l2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = cuc.l;
        int i2 = 6;
        boolean z = false;
        if (zk5VarB instanceof q78) {
            ojj ojjVar = ojj.a;
            ut3 ut3Var = (ut3) zk5VarB;
            Long l3 = (Long) ut3Var.l(emvVar, 0, ojjVar);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 3, sug.a);
            String str7 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 5, gdxVar);
            Long l4 = (Long) ut3Var.l(emvVar, 6, ojjVar);
            List list2 = (List) ut3Var.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), null);
            ztc ztcVar2 = (ztc) ut3Var.l(emvVar, 8, xtc.a);
            luc lucVar2 = (luc) ut3Var.l(emvVar, 9, juc.a);
            list = list2;
            l = l4;
            ttcVar = (ttc) ut3Var.l(emvVar, 10, rtc.a);
            str = str8;
            ztcVar = ztcVar2;
            lucVar = lucVar2;
            num = num2;
            str2 = str7;
            i = 2047;
            str3 = str6;
            str4 = str5;
            l2 = l3;
        } else {
            int i3 = 10;
            boolean z2 = true;
            List list3 = null;
            Long l5 = null;
            ttc ttcVar2 = null;
            String str9 = null;
            ztc ztcVar3 = null;
            luc lucVar3 = null;
            Integer num3 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            Long l6 = null;
            int i4 = 0;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z;
                        z2 = z;
                        i2 = 6;
                        break;
                    case 0:
                        l6 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                        i4 |= 1;
                        z = false;
                        i3 = 10;
                        i2 = 6;
                        break;
                    case 1:
                        str12 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i4 |= 2;
                        i3 = 10;
                        z = false;
                        break;
                    case 2:
                        str11 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i4 |= 4;
                        i3 = 10;
                        z = false;
                        break;
                    case 3:
                        num3 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i4 |= 8;
                        i3 = 10;
                        z = false;
                        break;
                    case 4:
                        str10 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i4 |= 16;
                        i3 = 10;
                        z = false;
                        break;
                    case 5:
                        str9 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i4 |= 32;
                        i3 = 10;
                        z = false;
                        break;
                    case 6:
                        l5 = (Long) zk5VarB.l(emvVar, i2, ojj.a);
                        i4 |= 64;
                        i3 = 10;
                        z = false;
                        break;
                    case 7:
                        list3 = (List) zk5VarB.A(emvVar, 7, (egh) xvhVarArr[7].getValue(), list3);
                        i4 |= 128;
                        i3 = 10;
                        z = false;
                        break;
                    case 8:
                        ztcVar3 = (ztc) zk5VarB.l(emvVar, 8, xtc.a);
                        i4 |= 256;
                        i3 = 10;
                        z = false;
                        break;
                    case 9:
                        lucVar3 = (luc) zk5VarB.l(emvVar, 9, juc.a);
                        i4 |= 512;
                        i3 = 10;
                        z = false;
                        break;
                    case 10:
                        ttcVar2 = (ttc) zk5VarB.l(emvVar, i3, rtc.a);
                        i4 |= 1024;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            list = list3;
            l = l5;
            ttcVar = ttcVar2;
            i = i4;
            str = str9;
            ztcVar = ztcVar3;
            lucVar = lucVar3;
            num = num3;
            str2 = str10;
            str3 = str11;
            str4 = str12;
            l2 = l6;
        }
        zk5VarB.a(emvVar);
        return new cuc(i, l2, str4, str3, num, str2, str, l, list, ztcVar, lucVar, ttcVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cuc cucVar = (cuc) obj;
        cucVar.getClass();
        ttc ttcVar = cucVar.k;
        luc lucVar = cucVar.j;
        ztc ztcVar = cucVar.i;
        List list = cucVar.h;
        Long l = cucVar.g;
        String str = cucVar.f;
        String str2 = cucVar.e;
        Integer num = cucVar.d;
        String str3 = cucVar.c;
        String str4 = cucVar.b;
        Long l2 = cucVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = cuc.l;
        if (bl5VarB.e(emvVar) || l2 != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l2);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 3, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 6, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 7, (egh) xvhVarArr[7].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || ztcVar != null) {
            bl5VarB.q(emvVar, 8, xtc.a, ztcVar);
        }
        if (bl5VarB.e(emvVar) || lucVar != null) {
            bl5VarB.q(emvVar, 9, juc.a, lucVar);
        }
        if (bl5VarB.e(emvVar) || ttcVar != null) {
            bl5VarB.q(emvVar, 10, rtc.a, ttcVar);
        }
        bl5VarB.a(emvVar);
    }
}
