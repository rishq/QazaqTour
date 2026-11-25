package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class n140 implements vh60 {
    public final /* synthetic */ byte a;
    public static final n140 b = new n140(0);
    public static final n140 c = new n140(1);
    public static final n140 d = new n140(2);
    public static final n140 e = new n140(3);
    public static final n140 f = new n140(4);
    public static final n140 g = new n140(5);
    public static final n140 h = new n140(6);
    public static final n140 i = new n140(7);
    public static final n140 j = new n140(8);
    public static final n140 k = new n140(9);
    public static final n140 l = new n140(10);
    public static final n140 m = new n140(11);
    public static final n140 n = new n140(12);
    public static final n140 o = new n140(HttpConstants.CR);
    public static final n140 p = new n140(14);
    public static final n140 q = new n140(15);
    public static final n140 r = new n140(16);
    public static final n140 s = new n140(17);
    public static final n140 t = new n140(18);
    public static final n140 u = new n140(19);
    public static final n140 v = new n140(20);
    public static final n140 w = new n140(21);
    public static final n140 x = new n140(22);
    public static final n140 y = new n140(23);
    public static final n140 z = new n140(24);
    public static final n140 A = new n140(25);
    public static final n140 B = new n140(26);
    public static final n140 C = new n140(27);
    public static final n140 D = new n140(28);
    public static final n140 E = new n140(29);

    public /* synthetic */ n140(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.vh60
    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 1:
                return i2 == 0 || i2 == 1 || i2 == 2;
            case 2:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 3:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return true;
                    default:
                        return false;
                }
            case 4:
                return i2 == 0 || i2 == 1;
            case 5:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 6:
                return qej.a0(i2) != 0;
            case 7:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 8:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 1000;
            case 9:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
            case 10:
                return j840.zzb(i2) != null;
            case 11:
                return n840.zzb(i2) != null;
            case 12:
                return o840.zzb(i2) != null;
            case 13:
                return u840.zzb(i2) != null;
            case 14:
                return f940.zzb(i2) != null;
            case 15:
                return l940.zzb(i2) != null;
            case 16:
                return y940.zzb(i2) != null;
            case 17:
                return ga40.zzb(i2) != null;
            case 18:
                return ia40.zzb(i2) != null;
            case 19:
                return i2 == 1 || i2 == 2;
            case 20:
                return i2 == 0 || i2 == 1;
            case 21:
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 1999) {
                    return true;
                }
                switch (i2) {
                    case 1000:
                    case 1001:
                    case 1002:
                    case 1003:
                    case 1004:
                    case 1005:
                    case 1006:
                    case 1007:
                    case 1008:
                    case 1009:
                    case 1010:
                        return true;
                    default:
                        return false;
                }
            case 22:
                return i2 == 0 || i2 == 1;
            case 23:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case 24:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return true;
                    default:
                        return false;
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        return true;
                    default:
                        return false;
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5;
            default:
                return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
        }
    }
}
