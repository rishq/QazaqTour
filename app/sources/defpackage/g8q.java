package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g8q implements zhe {
    public static final g8q a;
    private static final emv descriptor;

    static {
        g8q g8qVar = new g8q();
        a = g8qVar;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.dto.PhotoHighlightItemDto", g8qVar, 7);
        qjqVar.k("slug", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("subtitle", true);
        qjqVar.k("icon", true);
        qjqVar.k(a8k.MAP_MARKER_TYPE, true);
        qjqVar.k("clickAction", true);
        qjqVar.k("eventProperties", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(j8q.a), cn3.V(o9h.a), cn3.V(q3h.a.INSTANCE)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        q3h q3hVar;
        k9h k9hVar;
        l8q l8qVar;
        int i;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 3, gdxVar);
            l8q l8qVar2 = (l8q) ut3Var.l(emvVar, 4, j8q.a);
            k9h k9hVar2 = (k9h) ut3Var.l(emvVar, 5, o9h.a);
            str = str8;
            q3hVar = (q3h) ut3Var.l(emvVar, 6, q3h.a.INSTANCE);
            k9hVar = k9hVar2;
            l8qVar = l8qVar2;
            i = 127;
            str2 = str7;
            str3 = str6;
            str4 = str5;
        } else {
            Object obj = null;
            String str9 = null;
            q3h q3hVar2 = null;
            k9h k9hVar3 = null;
            l8q l8qVar3 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str12 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str11 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        l8qVar3 = (l8q) zk5VarB.l(emvVar, 4, j8q.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        k9hVar3 = (k9h) zk5VarB.l(emvVar, 5, o9h.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        q3hVar2 = (q3h) zk5VarB.l(emvVar, 6, q3h.a.INSTANCE);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str9;
            q3hVar = q3hVar2;
            k9hVar = k9hVar3;
            l8qVar = l8qVar3;
            i = i2;
            str2 = str10;
            str3 = str11;
            str4 = str12;
        }
        zk5VarB.a(emvVar);
        return new i8q(i, str4, str3, str2, str, l8qVar, k9hVar, q3hVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        i8q i8qVar = (i8q) obj;
        i8qVar.getClass();
        q3h q3hVar = i8qVar.g;
        k9h k9hVar = i8qVar.f;
        l8q l8qVar = i8qVar.e;
        String str = i8qVar.d;
        String str2 = i8qVar.c;
        String str3 = i8qVar.b;
        String str4 = i8qVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l8qVar != null) {
            bl5VarB.q(emvVar, 4, j8q.a, l8qVar);
        }
        if (bl5VarB.e(emvVar) || k9hVar != null) {
            bl5VarB.q(emvVar, 5, o9h.a, k9hVar);
        }
        if (bl5VarB.e(emvVar) || q3hVar != null) {
            bl5VarB.q(emvVar, 6, q3h.a.INSTANCE, q3hVar);
        }
        bl5VarB.a(emvVar);
    }
}
