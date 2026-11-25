package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.JsonReader;
import com.appsflyer.AdRevenueScheme;
import com.google.android.gms.ads.internal.client.zzm;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cb50 extends l540 {
    public final gv40 b;
    public final qvy c;
    public final HashMap d;

    public cb50(gv40 gv40Var, qvy qvyVar) {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
        this.d = new HashMap();
        this.b = gv40Var;
        this.c = qvyVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zzm b4(HashMap map) {
        int i;
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = new Bundle();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int value = x6t.DEFAULT.getValue();
        String str = (String) map.get("ad_request");
        boolean zNextBoolean = false;
        int i2 = -1;
        String str2 = null;
        int iNextInt = 60000;
        if (str == null) {
            return new zzm(8, -1L, bundle, -1, arrayList, false, -1, false, null, null, null, null, bundle2, bundle3, arrayList2, null, null, false, null, -1, null, arrayList3, 60000, null, value, 0L);
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            i = -1;
            while (jsonReader.hasNext()) {
                try {
                    String strNextName = jsonReader.nextName();
                    switch (strNextName.hashCode()) {
                        case -1289032093:
                            if (!strNextName.equals("extras")) {
                                jsonReader.skipValue();
                            } else {
                                jsonReader.beginObject();
                                Bundle bundle4 = new Bundle();
                                while (jsonReader.hasNext()) {
                                    bundle4.putString(jsonReader.nextName(), jsonReader.nextString());
                                }
                                jsonReader.endObject();
                                bundle = bundle4;
                            }
                            break;
                        case -839117230:
                            if (!strNextName.equals("isTestDevice")) {
                                jsonReader.skipValue();
                            } else {
                                zNextBoolean = jsonReader.nextBoolean();
                            }
                            break;
                        case -733436947:
                            if (!strNextName.equals("tagForUnderAgeOfConsent")) {
                                jsonReader.skipValue();
                            } else if (!jsonReader.nextBoolean()) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            break;
                        case -99890337:
                            if (!strNextName.equals("httpTimeoutMillis")) {
                                jsonReader.skipValue();
                            } else {
                                iNextInt = jsonReader.nextInt();
                            }
                            break;
                        case 523149226:
                            if (!strNextName.equals("keywords")) {
                                jsonReader.skipValue();
                            } else {
                                jsonReader.beginArray();
                                ArrayList arrayList4 = new ArrayList();
                                while (jsonReader.hasNext()) {
                                    arrayList4.add(jsonReader.nextString());
                                }
                                jsonReader.endArray();
                                arrayList = arrayList4;
                            }
                            break;
                        case 597632527:
                            if (!strNextName.equals("maxAdContentRating")) {
                                jsonReader.skipValue();
                            } else {
                                String strNextString = jsonReader.nextString();
                                if (y6t.c.contains(strNextString)) {
                                    str2 = strNextString;
                                }
                            }
                            break;
                        case 1411582723:
                            if (!strNextName.equals("tagForChildDirectedTreatment")) {
                                jsonReader.skipValue();
                            } else if (!jsonReader.nextBoolean()) {
                                i2 = 0;
                            } else {
                                i2 = 1;
                            }
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                } catch (IOException unused) {
                    zvz.R("Ad Request json was malformed, parsing ended early.");
                }
            }
            jsonReader.endObject();
        } catch (IOException unused2) {
            i = -1;
        }
        zzm zzmVar = new zzm(8, -1L, bundle, -1, arrayList, zNextBoolean, i2, false, null, null, null, null, bundle2, bundle3, arrayList2, null, null, false, null, i, str2, arrayList3, iNextInt, null, value, 0L);
        Bundle bundle5 = zzmVar.n;
        Bundle bundle6 = bundle5.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle6 == null) {
            bundle6 = zzmVar.d;
            bundle5.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle6);
        }
        return new zzm(8, -1L, bundle6, zzmVar.e, zzmVar.f, zzmVar.g, zzmVar.h, zzmVar.i, zzmVar.j, zzmVar.k, zzmVar.l, zzmVar.m, bundle5, zzmVar.o, zzmVar.p, zzmVar.q, zzmVar.r, zzmVar.s, zzmVar.t, zzmVar.u, zzmVar.v, zzmVar.w, zzmVar.x, zzmVar.y, zzmVar.z, zzmVar.A);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:46:0x011d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x0192  */
    /* JADX WARN: Code duplicated, block: B:50:0x019a  */
    /* JADX WARN: Code duplicated, block: B:52:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x01da  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:60:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:62:0x0203  */
    /* JADX WARN: Code duplicated, block: B:64:0x0215  */
    /* JADX WARN: Code duplicated, block: B:65:0x021d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0227  */
    /* JADX WARN: Code duplicated, block: B:68:0x022f  */
    /* JADX WARN: Code duplicated, block: B:70:0x023b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0243  */
    /* JADX WARN: Code duplicated, block: B:72:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x0310  */
    /* JADX WARN: Code duplicated, block: B:84:0x0314  */
    /* JADX WARN: Code duplicated, block: B:86:0x031c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0328  */
    /* JADX WARN: Code duplicated, block: B:89:0x033f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0343  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0125, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x01ad, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0243, please report this as an issue */
    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        String str;
        boolean z;
        long j;
        int iHashCode;
        String str2;
        String str3;
        String str4;
        gv40 gv40Var;
        ab50 ab50Var;
        ab50 ab50Var2;
        ab50 ab50Var3;
        Long lValueOf;
        String str5;
        ab50 ab50Var4;
        Long lValueOf2;
        ab50 ab50Var5;
        Long lValueOf3;
        String str6;
        HashMap map = this.d;
        if (i == 1) {
            String string = parcel.readString();
            m540.b(parcel);
            qa40 qa40Var = xa40.C9;
            wa40 wa40Var = qb40.d.c;
            if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
                zvz.N("Received H5 gmsg: ".concat(String.valueOf(string)));
                Uri uri = Uri.parse(string);
                m170 m170Var = g470.A.c;
                HashMap mapL = m170.l(uri);
                String str7 = (String) mapL.get("action");
                if (!TextUtils.isEmpty(str7)) {
                    int iHashCode2 = str7.hashCode();
                    qvy qvyVar = this.c;
                    if (iHashCode2 != 579053441) {
                        if (iHashCode2 == 871091088) {
                            String str8 = "initialize";
                            if (str7.equals("initialize")) {
                                map.clear();
                                qvyVar.getClass();
                                qvyVar.w(new ftg(str8));
                            }
                        }
                        str = (String) mapL.get("obj_id");
                        try {
                            Objects.requireNonNull(str);
                            j = Long.parseLong(str);
                            iHashCode = str7.hashCode();
                            str2 = "rewarded";
                            str3 = "interstitial";
                            str4 = "creation";
                            z = true;
                            gv40Var = this.b;
                            switch (iHashCode) {
                                case -1790951212:
                                    if (str7.equals("show_interstitial_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else {
                                        ab50Var = (ab50) map.get(Long.valueOf(j));
                                        if (ab50Var == null) {
                                            ab50Var.i();
                                        } else {
                                            zvz.R("Could not show H5 ad, object ID does not exist");
                                            qvyVar.getClass();
                                            ftg ftgVar = new ftg(str3);
                                            ftgVar.f = Long.valueOf(j);
                                            ftgVar.d = "onNativeAdObjectNotAvailable";
                                            qvyVar.w(ftgVar);
                                        }
                                    }
                                    break;
                                case -1266374734:
                                    if (str7.equals("show_rewarded_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else {
                                        ab50Var2 = (ab50) map.get(Long.valueOf(j));
                                        if (ab50Var2 == null) {
                                            ab50Var2.i();
                                        } else {
                                            zvz.R("Could not show H5 ad, object ID does not exist");
                                            qvyVar.getClass();
                                            ftg ftgVar2 = new ftg(str2);
                                            ftgVar2.f = Long.valueOf(j);
                                            ftgVar2.d = "onNativeAdObjectNotAvailable";
                                            qvyVar.w(ftgVar2);
                                        }
                                    }
                                    break;
                                case -257098725:
                                    if (str7.equals("load_rewarded_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else {
                                        ab50Var3 = (ab50) map.get(Long.valueOf(j));
                                        if (ab50Var3 == null) {
                                            ab50Var3.a(b4(mapL));
                                        } else {
                                            zvz.R("Could not load H5 ad, object ID does not exist");
                                            qvyVar.getClass();
                                            ftg ftgVar3 = new ftg(str2);
                                            ftgVar3.f = Long.valueOf(j);
                                            ftgVar3.d = "onNativeAdObjectNotAvailable";
                                            qvyVar.w(ftgVar3);
                                        }
                                    }
                                    break;
                                case 393881811:
                                    if (str7.equals("create_interstitial_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else if (map.size() >= ((Integer) wa40Var.a(xa40.D9)).intValue()) {
                                        lValueOf = Long.valueOf(j);
                                        if (map.containsKey(lValueOf)) {
                                            str5 = (String) mapL.get(AdRevenueScheme.AD_UNIT);
                                            if (TextUtils.isEmpty(str5)) {
                                                av40 av40Var = gv40Var.c;
                                                gv40 gv40Var2 = gv40Var.d;
                                                Long lValueOf4 = Long.valueOf(j);
                                                str5.getClass();
                                                gi40 gi40Var = new gi40(av40Var, gv40Var2, lValueOf4, str5);
                                                gv40 gv40Var3 = (gv40) gi40Var.f;
                                                map.put(lValueOf, new eb50(((Long) gi40Var.c).longValue(), gv40Var3.a, new qvy((Object) gv40Var3.b, (byte) 22), (av40) gi40Var.e, (String) gi40Var.d));
                                                qvyVar.getClass();
                                                ftg ftgVar4 = new ftg(str4);
                                                ftgVar4.f = Long.valueOf(j);
                                                ftgVar4.d = "nativeObjectCreated";
                                                qvyVar.w(ftgVar4);
                                                zvz.N("Created H5 interstitial #" + j + " with ad unit " + str5);
                                            } else {
                                                zvz.W("Could not create H5 ad, missing ad unit id");
                                                qvyVar.v(j);
                                            }
                                        } else {
                                            zvz.R("Could not create H5 ad, object ID already exists");
                                            qvyVar.v(j);
                                        }
                                    } else {
                                        zvz.W("Could not create H5 ad, too many existing objects");
                                        qvyVar.v(j);
                                    }
                                    break;
                                case 585513149:
                                    if (str7.equals("load_interstitial_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else {
                                        ab50Var4 = (ab50) map.get(Long.valueOf(j));
                                        if (ab50Var4 == null) {
                                            ab50Var4.a(b4(mapL));
                                        } else {
                                            zvz.R("Could not load H5 ad, object ID does not exist");
                                            qvyVar.getClass();
                                            ftg ftgVar5 = new ftg(str3);
                                            ftgVar5.f = Long.valueOf(j);
                                            ftgVar5.d = "onNativeAdObjectNotAvailable";
                                            qvyVar.w(ftgVar5);
                                        }
                                    }
                                    break;
                                case 1671767583:
                                    if (str7.equals("dispose")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else {
                                        lValueOf2 = Long.valueOf(j);
                                        ab50Var5 = (ab50) map.get(lValueOf2);
                                        if (ab50Var5 == null) {
                                            ab50Var5.b();
                                            map.remove(lValueOf2);
                                            zvz.N("Disposed H5 ad #" + j);
                                        } else {
                                            zvz.R("Could not dispose H5 ad, object ID does not exist");
                                        }
                                    }
                                    break;
                                case 2109237041:
                                    if (str7.equals("create_rewarded_ad")) {
                                        zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    } else if (map.size() >= ((Integer) wa40Var.a(xa40.D9)).intValue()) {
                                        lValueOf3 = Long.valueOf(j);
                                        if (map.containsKey(lValueOf3)) {
                                            str6 = (String) mapL.get(AdRevenueScheme.AD_UNIT);
                                            if (TextUtils.isEmpty(str6)) {
                                                av40 av40Var2 = gv40Var.c;
                                                gv40 gv40Var4 = gv40Var.d;
                                                Long lValueOf5 = Long.valueOf(j);
                                                str6.getClass();
                                                gi40 gi40Var2 = new gi40(av40Var2, gv40Var4, lValueOf5, str6);
                                                gv40 gv40Var5 = (gv40) gi40Var2.f;
                                                map.put(lValueOf3, new hb50(((Long) gi40Var2.c).longValue(), gv40Var5.a, new qvy((Object) gv40Var5.b, (byte) 22), (av40) gi40Var2.e, (String) gi40Var2.d));
                                                qvyVar.getClass();
                                                ftg ftgVar6 = new ftg(str4);
                                                ftgVar6.f = Long.valueOf(j);
                                                ftgVar6.d = "nativeObjectCreated";
                                                qvyVar.w(ftgVar6);
                                                zvz.N("Created H5 rewarded #" + j + " with ad unit " + str6);
                                            } else {
                                                zvz.W("Could not create H5 ad, missing ad unit id");
                                                qvyVar.v(j);
                                            }
                                        } else {
                                            zvz.R("Could not create H5 ad, object ID already exists");
                                            qvyVar.v(j);
                                        }
                                    } else {
                                        zvz.W("Could not create H5 ad, too many existing objects");
                                        qvyVar.v(j);
                                    }
                                    break;
                                default:
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                    break;
                            }
                        } catch (NullPointerException | NumberFormatException unused) {
                            z = true;
                            zvz.R("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str)));
                        }
                    } else if (!str7.equals("dispose_all")) {
                        str = (String) mapL.get("obj_id");
                        Objects.requireNonNull(str);
                        j = Long.parseLong(str);
                        iHashCode = str7.hashCode();
                        str2 = "rewarded";
                        str3 = "interstitial";
                        str4 = "creation";
                        z = true;
                        gv40Var = this.b;
                        switch (iHashCode) {
                            case -1790951212:
                                if (str7.equals("show_interstitial_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else {
                                    ab50Var = (ab50) map.get(Long.valueOf(j));
                                    if (ab50Var == null) {
                                        ab50Var.i();
                                    } else {
                                        zvz.R("Could not show H5 ad, object ID does not exist");
                                        qvyVar.getClass();
                                        ftg ftgVar7 = new ftg(str3);
                                        ftgVar7.f = Long.valueOf(j);
                                        ftgVar7.d = "onNativeAdObjectNotAvailable";
                                        qvyVar.w(ftgVar7);
                                    }
                                }
                                break;
                            case -1266374734:
                                if (str7.equals("show_rewarded_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else {
                                    ab50Var2 = (ab50) map.get(Long.valueOf(j));
                                    if (ab50Var2 == null) {
                                        ab50Var2.i();
                                    } else {
                                        zvz.R("Could not show H5 ad, object ID does not exist");
                                        qvyVar.getClass();
                                        ftg ftgVar8 = new ftg(str2);
                                        ftgVar8.f = Long.valueOf(j);
                                        ftgVar8.d = "onNativeAdObjectNotAvailable";
                                        qvyVar.w(ftgVar8);
                                    }
                                }
                                break;
                            case -257098725:
                                if (str7.equals("load_rewarded_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else {
                                    ab50Var3 = (ab50) map.get(Long.valueOf(j));
                                    if (ab50Var3 == null) {
                                        ab50Var3.a(b4(mapL));
                                    } else {
                                        zvz.R("Could not load H5 ad, object ID does not exist");
                                        qvyVar.getClass();
                                        ftg ftgVar9 = new ftg(str2);
                                        ftgVar9.f = Long.valueOf(j);
                                        ftgVar9.d = "onNativeAdObjectNotAvailable";
                                        qvyVar.w(ftgVar9);
                                    }
                                }
                                break;
                            case 393881811:
                                if (str7.equals("create_interstitial_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else if (map.size() >= ((Integer) wa40Var.a(xa40.D9)).intValue()) {
                                    lValueOf = Long.valueOf(j);
                                    if (map.containsKey(lValueOf)) {
                                        str5 = (String) mapL.get(AdRevenueScheme.AD_UNIT);
                                        if (TextUtils.isEmpty(str5)) {
                                            av40 av40Var3 = gv40Var.c;
                                            gv40 gv40Var6 = gv40Var.d;
                                            Long lValueOf6 = Long.valueOf(j);
                                            str5.getClass();
                                            gi40 gi40Var3 = new gi40(av40Var3, gv40Var6, lValueOf6, str5);
                                            gv40 gv40Var7 = (gv40) gi40Var3.f;
                                            map.put(lValueOf, new eb50(((Long) gi40Var3.c).longValue(), gv40Var7.a, new qvy((Object) gv40Var7.b, (byte) 22), (av40) gi40Var3.e, (String) gi40Var3.d));
                                            qvyVar.getClass();
                                            ftg ftgVar10 = new ftg(str4);
                                            ftgVar10.f = Long.valueOf(j);
                                            ftgVar10.d = "nativeObjectCreated";
                                            qvyVar.w(ftgVar10);
                                            zvz.N("Created H5 interstitial #" + j + " with ad unit " + str5);
                                        } else {
                                            zvz.W("Could not create H5 ad, missing ad unit id");
                                            qvyVar.v(j);
                                        }
                                    } else {
                                        zvz.R("Could not create H5 ad, object ID already exists");
                                        qvyVar.v(j);
                                    }
                                } else {
                                    zvz.W("Could not create H5 ad, too many existing objects");
                                    qvyVar.v(j);
                                }
                                break;
                            case 585513149:
                                if (str7.equals("load_interstitial_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else {
                                    ab50Var4 = (ab50) map.get(Long.valueOf(j));
                                    if (ab50Var4 == null) {
                                        ab50Var4.a(b4(mapL));
                                    } else {
                                        zvz.R("Could not load H5 ad, object ID does not exist");
                                        qvyVar.getClass();
                                        ftg ftgVar11 = new ftg(str3);
                                        ftgVar11.f = Long.valueOf(j);
                                        ftgVar11.d = "onNativeAdObjectNotAvailable";
                                        qvyVar.w(ftgVar11);
                                    }
                                }
                                break;
                            case 1671767583:
                                if (str7.equals("dispose")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else {
                                    lValueOf2 = Long.valueOf(j);
                                    ab50Var5 = (ab50) map.get(lValueOf2);
                                    if (ab50Var5 == null) {
                                        ab50Var5.b();
                                        map.remove(lValueOf2);
                                        zvz.N("Disposed H5 ad #" + j);
                                    } else {
                                        zvz.R("Could not dispose H5 ad, object ID does not exist");
                                    }
                                }
                                break;
                            case 2109237041:
                                if (str7.equals("create_rewarded_ad")) {
                                    zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                } else if (map.size() >= ((Integer) wa40Var.a(xa40.D9)).intValue()) {
                                    lValueOf3 = Long.valueOf(j);
                                    if (map.containsKey(lValueOf3)) {
                                        str6 = (String) mapL.get(AdRevenueScheme.AD_UNIT);
                                        if (TextUtils.isEmpty(str6)) {
                                            av40 av40Var4 = gv40Var.c;
                                            gv40 gv40Var8 = gv40Var.d;
                                            Long lValueOf7 = Long.valueOf(j);
                                            str6.getClass();
                                            gi40 gi40Var4 = new gi40(av40Var4, gv40Var8, lValueOf7, str6);
                                            gv40 gv40Var9 = (gv40) gi40Var4.f;
                                            map.put(lValueOf3, new hb50(((Long) gi40Var4.c).longValue(), gv40Var9.a, new qvy((Object) gv40Var9.b, (byte) 22), (av40) gi40Var4.e, (String) gi40Var4.d));
                                            qvyVar.getClass();
                                            ftg ftgVar12 = new ftg(str4);
                                            ftgVar12.f = Long.valueOf(j);
                                            ftgVar12.d = "nativeObjectCreated";
                                            qvyVar.w(ftgVar12);
                                            zvz.N("Created H5 rewarded #" + j + " with ad unit " + str6);
                                        } else {
                                            zvz.W("Could not create H5 ad, missing ad unit id");
                                            qvyVar.v(j);
                                        }
                                    } else {
                                        zvz.R("Could not create H5 ad, object ID already exists");
                                        qvyVar.v(j);
                                    }
                                } else {
                                    zvz.W("Could not create H5 ad, too many existing objects");
                                    qvyVar.v(j);
                                }
                                break;
                            default:
                                zvz.R("H5 gmsg contained invalid action: ".concat(str7));
                                break;
                        }
                    } else {
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            ((ab50) it.next()).b();
                        }
                        map.clear();
                    }
                } else {
                    zvz.R("H5 gmsg did not contain an action");
                }
            }
            parcel2.writeNoException();
            return z;
        }
        if (i != 2) {
            return false;
        }
        map.clear();
        z = true;
        parcel2.writeNoException();
        return z;
    }
}
