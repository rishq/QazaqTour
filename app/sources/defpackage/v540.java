package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.a;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class v540 implements sl60 {
    public final /* synthetic */ byte a;

    public v540(b350 b350Var) {
        this.a = (byte) 18;
    }

    @Override // defpackage.wl60
    public final Object g() {
        switch (this.a) {
            case 0:
                return new u540();
            case 1:
                return g470.A.g;
            case 2:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage(a.GOOGLE_PLAY_STORE_PACKAGE);
                intent.setData(Uri.parse("https://play.google.com/d"));
                return intent;
            case 3:
                String str = ua40.f.c;
                av50.b(str);
                return str;
            case 4:
                return new ArrayDeque();
            case 5:
                return new usu(HttpConstants.CR);
            case 6:
                return new xpu((byte) 15);
            case 7:
                return new sju((byte) 16);
            case 8:
                return g470.A.w;
            case 9:
                return new rw40();
            case 10:
                j840 j840Var = j840.APP_OPEN;
                av50.b(j840Var);
                return j840Var;
            case 11:
                return "app_open_ad";
            case 12:
                j840 j840Var2 = j840.BANNER;
                av50.b(j840Var2);
                return j840Var2;
            case 13:
                return "banner";
            case 14:
                return new wz40();
            case 15:
                return new m250();
            case 16:
                u250 u250Var = new u250();
                qa40 qa40Var = xa40.g1;
                qb40 qb40Var = qb40.d;
                u250Var.b = ((Integer) qb40Var.c.a(qa40Var)).intValue();
                u250Var.c = ((Integer) qb40Var.c.a(xa40.uc)).intValue();
                return u250Var;
            case 17:
                Set set = Collections.EMPTY_SET;
                av50.b(set);
                return set;
            case 18:
                Set set2 = Collections.EMPTY_SET;
                av50.b(set2);
                return set2;
            case 19:
                Set set3 = Collections.EMPTY_SET;
                av50.b(set3);
                return set3;
            case 20:
                Set set4 = Collections.EMPTY_SET;
                av50.b(set4);
                return set4;
            case 21:
                Set set5 = Collections.EMPTY_SET;
                av50.b(set5);
                return set5;
            case 22:
                Set set6 = Collections.EMPTY_SET;
                av50.b(set6);
                return set6;
            case 23:
                Set set7 = Collections.EMPTY_SET;
                av50.b(set7);
                return set7;
            case 24:
                return new d450();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                j840 j840Var3 = j840.INTERSTITIAL;
                av50.b(j840Var3);
                return j840Var3;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return "interstitial";
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                j840 j840Var4 = j840.AD_LOADER;
                av50.b(j840Var4);
                return j840Var4;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return "native";
            default:
                return null;
        }
    }

    public /* synthetic */ v540(byte b) {
        this.a = b;
    }
}
