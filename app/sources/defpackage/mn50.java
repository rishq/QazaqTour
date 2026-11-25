package defpackage;

import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mn50 implements sl60 {
    public final /* synthetic */ byte a;
    public final kz2 b;

    public /* synthetic */ mn50(kz2 kz2Var, byte b) {
        this.a = b;
        this.b = kz2Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Integer a() {
        Bundle bundle = ((zzbud) this.b.d).b;
        int i = -1;
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("query_info_type", "");
            switch (string.hashCode()) {
                case 1743582862:
                    if (string.equals("requester_type_0")) {
                        i = 0;
                    }
                    break;
                case 1743582863:
                    if (string.equals("requester_type_1")) {
                        i = 1;
                    }
                    break;
                case 1743582864:
                    if (string.equals("requester_type_2")) {
                        i = 2;
                    }
                    break;
                case 1743582865:
                    if (string.equals("requester_type_3")) {
                        i = 3;
                    }
                    break;
                case 1743582866:
                    if (string.equals("requester_type_4")) {
                        i = 4;
                    }
                    break;
                case 1743582867:
                    if (string.equals("requester_type_5")) {
                        i = 5;
                    }
                    break;
                case 1743582868:
                    if (string.equals("requester_type_6")) {
                        i = 6;
                    }
                    break;
                case 1743582869:
                    if (string.equals("requester_type_7")) {
                        i = 7;
                    }
                    break;
                case 1743582870:
                    if (string.equals("requester_type_8")) {
                        i = 8;
                    }
                    break;
            }
        }
        return Integer.valueOf(i);
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        kz2 kz2Var = this.b;
        switch (b) {
            case 0:
                String str = ((zzbud) kz2Var.d).e;
                av50.b(str);
                return str;
            case 1:
                return Integer.valueOf(kz2Var.c);
            case 2:
                return Boolean.valueOf(((zzbud) kz2Var.d).m);
            case 3:
                return Boolean.valueOf(((zzbud) kz2Var.d).b.getBoolean("is_gbid"));
            case 4:
                return Boolean.valueOf(((zzbud) kz2Var.d).l);
            case 5:
                String str2 = ((zzbud) kz2Var.d).i;
                av50.b(str2);
                return str2;
            default:
                return a();
        }
    }
}
