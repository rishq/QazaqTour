package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kn60 implements dv50 {
    public static final kn60 b = new kn60(0);
    public static final kn60 c = new kn60(1);
    public static final kn60 d = new kn60(2);
    public static final kn60 e = new kn60(3);
    public static final kn60 f = new kn60(4);
    public static final kn60 g = new kn60(5);
    public static final kn60 h = new kn60(6);
    public final /* synthetic */ byte a;

    public /* synthetic */ kn60(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.dv50
    public final boolean a(int i) {
        ro60 ro60Var;
        switch (this.a) {
            case 0:
                switch (i) {
                    default:
                        switch (i) {
                            case 22:
                            case 23:
                            case 24:
                            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            case 30:
                            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            case 32:
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                                break;
                            default:
                                return false;
                        }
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
                    case 14:
                    case 15:
                        return true;
                }
                break;
            case 1:
                return do60.zzb(i) != null;
            case 2:
                if (i == 0) {
                    ro60Var = ro60.BROADCAST_ACTION_UNSPECIFIED;
                } else if (i == 1) {
                    ro60Var = ro60.PURCHASES_UPDATED_ACTION;
                } else if (i != 2) {
                    ro60Var = i != 3 ? null : ro60.ALTERNATIVE_BILLING_ACTION;
                } else {
                    ro60Var = ro60.LOCAL_PURCHASES_UPDATED_ACTION;
                }
                return ro60Var != null;
            case 3:
                return i == 0 || i == 1 || i == 2 || i == 3;
            case 4:
                switch (i) {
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
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        return true;
                    case 14:
                    case 15:
                    case 16:
                    default:
                        return false;
                }
            case 5:
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    default:
                        return false;
                }
            default:
                return i == 0 || i == 1;
        }
    }
}
