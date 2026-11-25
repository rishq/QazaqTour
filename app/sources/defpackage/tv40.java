package defpackage;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Set;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tv40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;

    public tv40(kdw kdwVar, rl60 rl60Var) {
        this.a = (byte) 27;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        wl60 wl60Var = this.b;
        switch (b) {
            case 0:
                return new qi40(((iu40) wl60Var).a());
            case 1:
                return new ew40(((hu40) wl60Var).g(), (byte) 0);
            case 2:
                return new ew40(((hu40) wl60Var).g(), (byte) 1);
            case 3:
                return new fw40((ec50) wl60Var.g(), (byte) 0);
            case 4:
                return new qw40((ec50) wl60Var.g(), (byte) 0);
            case 5:
                return new sw40(((iu40) wl60Var).a());
            case 6:
                return new pw40((ep50) wl60Var.g(), b2);
            case 7:
                return new qw40(new m330(vl8.a, (io40) ((rl60) ko40.K(((sv40) wl60Var).a.a()).d).g(), (byte) 9), (byte) 1);
            case 8:
                return new fw40((ec50) wl60Var.g(), (byte) 1);
            case 9:
                return new ji40(((fi40) wl60Var.g()).a);
            case 10:
                return new i450(new fy40((c250) ((zy40) wl60Var).a.c, b3), qp40.g);
            case 11:
                return new i450((sz40) wl60Var.g(), qp40.g);
            case 12:
                i450 i450Var = new i450((uz40) wl60Var.g(), qp40.g);
                int i = t160.d;
                return new r260(i450Var);
            case 13:
                return new i450((xz40) wl60Var.g(), qp40.g);
            case 14:
                return new i450((xz40) wl60Var.g(), qp40.g);
            case 15:
                return ((by40) wl60Var).g();
            case 16:
                VersionInfoParcel versionInfoParcelA = ((su40) wl60Var).a();
                m170 m170Var = g470.A.c;
                return new q540(UUID.randomUUID().toString(), versionInfoParcelA, "native", new JSONObject(), true);
            case 17:
                v950 v950Var = (v950) wl60Var.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new i450(v950Var, pp40Var);
            case 18:
                v950 v950Var2 = (v950) wl60Var.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new i450(v950Var2, pp40Var2);
            case 19:
                v950 v950Var3 = (v950) wl60Var.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new i450(v950Var3, pp40Var3);
            case 20:
                v950 v950Var4 = (v950) wl60Var.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(v950Var4, pp40Var4);
            case 21:
                v950 v950Var5 = (v950) wl60Var.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new i450(v950Var5, pp40Var5);
            case 22:
                ea50 ea50Var = (ea50) wl60Var.g();
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                return new i450(ea50Var, pp40Var6);
            case 23:
                ea50 ea50Var2 = (ea50) wl60Var.g();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                return new i450(ea50Var2, pp40Var7);
            case 24:
                za50 za50Var = (za50) wl60Var.g();
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                Set setO = kdw.o(za50Var, pp40Var8);
                av50.b(setO);
                return setO;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                za50 za50Var2 = (za50) wl60Var.g();
                pp40 pp40Var9 = qp40.a;
                av50.b(pp40Var9);
                Set setO2 = kdw.o(za50Var2, pp40Var9);
                av50.b(setO2);
                return setO2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                za50 za50Var3 = (za50) wl60Var.g();
                pp40 pp40Var10 = qp40.a;
                av50.b(pp40Var10);
                Set setO3 = kdw.o(za50Var3, pp40Var10);
                av50.b(setO3);
                return setO3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                za50 za50Var4 = (za50) wl60Var.g();
                pp40 pp40Var11 = qp40.a;
                av50.b(pp40Var11);
                Set setO4 = kdw.o(za50Var4, pp40Var11);
                av50.b(setO4);
                return setO4;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                za50 za50Var5 = (za50) wl60Var.g();
                pp40 pp40Var12 = qp40.a;
                av50.b(pp40Var12);
                Set setO5 = kdw.o(za50Var5, pp40Var12);
                av50.b(setO5);
                return setO5;
            default:
                za50 za50Var6 = (za50) wl60Var.g();
                pp40 pp40Var13 = qp40.a;
                av50.b(pp40Var13);
                Set setO6 = kdw.o(za50Var6, pp40Var13);
                av50.b(setO6);
                return setO6;
        }
    }

    public /* synthetic */ tv40(wl60 wl60Var, byte b) {
        this.a = b;
        this.b = wl60Var;
    }
}
