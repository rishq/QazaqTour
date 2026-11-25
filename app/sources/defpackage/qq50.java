package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.util.zzba;
import com.google.android.gms.internal.ads.zzduh;
import com.google.android.gms.internal.ads.zzebk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qq50 {
    public static zze a(Throwable th) {
        if (th instanceof zzebk) {
            zzebk zzebkVar = (zzebk) th;
            return d(zzebkVar.b, zzebkVar.c);
        }
        if (th instanceof zzduh) {
            return th.getMessage() == null ? e(((zzduh) th).b, null, null) : e(((zzduh) th).b, th.getMessage(), null);
        }
        if (!(th instanceof zzba)) {
            return e(1, null, null);
        }
        zzba zzbaVar = (zzba) th;
        int i = zzbaVar.b;
        String message = zzbaVar.getMessage();
        if (message == null) {
            message = "";
        }
        return new zze(i, message, "com.google.android.gms.ads", null, null);
    }

    public static String b(bh60 bh60Var) {
        StringBuilder sb = new StringBuilder(bh60Var.n());
        for (int i = 0; i < bh60Var.n(); i++) {
            byte bF = bh60Var.f(i);
            if (bF == 34) {
                sb.append("\\\"");
            } else if (bF == 39) {
                sb.append("\\'");
            } else if (bF != 92) {
                switch (bF) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bF < 32 || bF > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bF >>> 6) & 3) + 48));
                            sb.append((char) (((bF >>> 3) & 7) + 48));
                            sb.append((char) ((bF & 7) + 48));
                        } else {
                            sb.append((char) bF);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static zze c(Throwable th, rg50 rg50Var) {
        zze zzeVar;
        zze zzeVarA = a(th);
        int i = zzeVarA.b;
        if ((i == 3 || i == 0) && (zzeVar = zzeVarA.e) != null && !zzeVar.d.equals("com.google.android.gms.ads")) {
            zzeVarA.e = null;
        }
        if (rg50Var != null) {
            zzeVarA.f = new r050(rg50Var.e, "", rg50Var, rg50Var.d, rg50Var.c);
        }
        return zzeVarA;
    }

    public static zze d(int i, zze zzeVar) {
        if (i == 0) {
            throw null;
        }
        if (i == 8) {
            if (((Integer) qb40.d.c.a(xa40.U7)).intValue() > 0) {
                return zzeVar;
            }
            i = 8;
        }
        return e(i, null, zzeVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    public static zze e(int i, String str, zze zzeVar) {
        String str2;
        int i2 = i - 1;
        if (str == null) {
            if (i == 0) {
                throw null;
            }
            str = "No fill.";
            switch (i2) {
                case 1:
                    str = "Invalid request.";
                    break;
                case 2:
                    break;
                case 3:
                    str = "App ID missing.";
                    break;
                case 4:
                    str = "Network error.";
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    break;
                case 8:
                    str = "The ad is not ready.";
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    break;
                case 10:
                    str = "The ad can not be shown when app is not in foreground.";
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    break;
                case 12:
                    if (((Integer) qb40.d.c.a(xa40.X7)).intValue() <= 0) {
                        str = "The mediation adapter did not return an ad.";
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    break;
                case 14:
                    str = "Invalid ad string.";
                    break;
                case 15:
                    str = "Ad inspector had an internal error.";
                    break;
                case 16:
                    str = "Ad inspector failed to load.";
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    break;
                case 18:
                    str = "Ad inspector cannot be opened because it is already open.";
                    break;
            }
        }
        String str3 = str;
        if (i == 0) {
            throw null;
        }
        int i3 = 0;
        int i4 = 2;
        switch (i2) {
            case 0:
            case 11:
            case 15:
                i4 = i3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 16:
                i4 = 1;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 2:
            case 10:
            case 18:
                i4 = 3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 3:
                i3 = 8;
                i4 = i3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 4:
            case 8:
            case 17:
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 7:
                i3 = 4;
                i4 = i3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 12:
                if (((Integer) qb40.d.c.a(xa40.X7)).intValue() <= 0) {
                    i3 = 9;
                    i4 = i3;
                } else {
                    i4 = 3;
                }
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 13:
                i3 = 10;
                i4 = i3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            case 14:
                i3 = 11;
                i4 = i3;
                return new zze(i4, str3, "com.google.android.gms.ads", zzeVar, null);
            default:
                switch (i) {
                    case 1:
                        str2 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str2 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str2 = "NO_FILL";
                        break;
                    case 4:
                        str2 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str2 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str2 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str2 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str2 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str2 = "NOT_READY";
                        break;
                    case 10:
                        str2 = "AD_REUSED";
                        break;
                    case 11:
                        str2 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str2 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str2 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str2 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str2 = "INVALID_AD_STRING";
                        break;
                    case 16:
                        str2 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 17:
                        str2 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 18:
                        str2 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str2 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError("Unknown SdkError: ".concat(str2));
        }
    }
}
