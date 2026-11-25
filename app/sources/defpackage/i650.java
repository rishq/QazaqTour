package defpackage;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i650 implements sl60 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i650(byte b) {
        this.a = b;
    }

    @Override // defpackage.wl60
    public final Object g() {
        switch (this.a) {
            case 0:
                return new nj50();
            case 1:
            case 2:
            case 3:
                return null;
            case 4:
                return new y850();
            case 5:
                return new l950();
            case 6:
                return new n950();
            case 7:
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new s950(pp40Var);
            case 8:
                return new aa50(11, 12, 1007);
            case 9:
                return new aa50(19, 20, 1008);
            case 10:
                return new aa50(13, 14, 1004);
            case 11:
                return new aa50(1001, 1002, 1003);
            case 12:
                return new aa50(15, 16, 1005);
            case 13:
                return new aa50(17, 18, 1006);
            case 14:
                return new qa50("ttc", ur50.SIGNALS, ur50.RENDERER);
            case 15:
                return new qa50("t_load_as", ur50.PRELOADED_LOADER, ur50.RENDERER);
            case 16:
                return new qb50();
            case 17:
                m170 m170Var = g470.A.c;
                String string = UUID.randomUUID().toString();
                av50.b(string);
                return string;
            case 18:
                return new te50();
            case 19:
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new cj50(pp40Var2);
            case 20:
                return new oj50();
            case 21:
                return new lk50();
            case 22:
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new el50(pp40Var3, (byte) 0);
            case 23:
                List arrayList = new ArrayList();
                qa40 qa40Var = xa40.rb;
                qb40 qb40Var = qb40.d;
                if (!((String) qb40Var.c.a(qa40Var)).isEmpty()) {
                    arrayList = Arrays.asList(((String) qb40Var.c.a(qa40Var)).split(","));
                }
                av50.b(arrayList);
                return arrayList;
            case 24:
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new el50(pp40Var4, (byte) 1);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new el50(pp40Var5, (byte) 2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new el50(pp40Var6, (byte) 5);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new bq50();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new aq50();
            default:
                jq50 jq50Var = new jq50();
                try {
                    p760.a();
                    break;
                } catch (GeneralSecurityException e) {
                    zvz.N("Failed to Configure Aead. ".concat(e.toString()));
                    g470.A.g.h("CryptoUtils.registerAead", e);
                }
                return jq50Var;
        }
    }
}
