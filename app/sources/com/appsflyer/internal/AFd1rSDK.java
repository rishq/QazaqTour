package com.appsflyer.internal;

import defpackage.alk;
import defpackage.w52;
import defpackage.zkk;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class AFd1rSDK {
    public static final Pair<Integer, Integer> AFAdRevenueData(String str) {
        String str2;
        String str3;
        String str4;
        str.getClass();
        alk alkVarE = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").e(str);
        if (alkVarE != null) {
            zkk zkkVar = alkVarE.c;
            MatchGroup matchGroupF = zkkVar.f(1);
            Integer intOrNull = (matchGroupF == null || (str4 = matchGroupF.a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupF2 = zkkVar.f(3);
            Integer intOrNull2 = (matchGroupF2 == null || (str3 = matchGroupF2.a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupF3 = zkkVar.f(4);
            Integer intOrNull3 = (matchGroupF3 == null || (str2 = matchGroupF3.a) == null) ? null : StringsKt.toIntOrNull(str2);
            if (intOrNull != null) {
                return new Pair<>(Integer.valueOf(intOrNull.intValue() * 1000000), Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return new Pair<>(Integer.valueOf((intOrNull3.intValue() * 1000) + (intOrNull2.intValue() * 1000000)), Integer.valueOf((((intOrNull3.intValue() + 1) * 1000) + (intOrNull2.intValue() * 1000000)) - 1));
            }
        }
        return null;
    }

    public static final String getCurrencyIso4217Code(String str) {
        str.getClass();
        return "[Exception Manager]: " + str;
    }

    public static final Pair<Integer, Integer> getMonetizationNetwork(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        str.getClass();
        alk alkVarE = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").e(str);
        if (alkVarE != null) {
            zkk zkkVar = alkVarE.c;
            MatchGroup matchGroupF = zkkVar.f(1);
            Integer intOrNull = (matchGroupF == null || (str7 = matchGroupF.a) == null) ? null : StringsKt.toIntOrNull(str7);
            MatchGroup matchGroupF2 = zkkVar.f(2);
            Integer intOrNull2 = (matchGroupF2 == null || (str6 = matchGroupF2.a) == null) ? null : StringsKt.toIntOrNull(str6);
            MatchGroup matchGroupF3 = zkkVar.f(3);
            Integer intOrNull3 = (matchGroupF3 == null || (str5 = matchGroupF3.a) == null) ? null : StringsKt.toIntOrNull(str5);
            MatchGroup matchGroupF4 = zkkVar.f(4);
            Integer intOrNull4 = (matchGroupF4 == null || (str4 = matchGroupF4.a) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupF5 = zkkVar.f(5);
            Integer intOrNull5 = (matchGroupF5 == null || (str3 = matchGroupF5.a) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupF6 = zkkVar.f(6);
            Integer intOrNull6 = (matchGroupF6 == null || (str2 = matchGroupF6.a) == null) ? null : StringsKt.toIntOrNull(str2);
            Integer num = intOrNull6;
            if (AFAdRevenueData(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                intOrNull.getClass();
                int iIntValue = intOrNull.intValue() * 1000000;
                intOrNull2.getClass();
                int iIntValue2 = (intOrNull2.intValue() * 1000) + iIntValue;
                intOrNull3.getClass();
                Integer numValueOf = Integer.valueOf(intOrNull3.intValue() + iIntValue2);
                intOrNull4.getClass();
                int iIntValue3 = intOrNull4.intValue() * 1000000;
                intOrNull5.getClass();
                int iIntValue4 = (intOrNull5.intValue() * 1000) + iIntValue3;
                num.getClass();
                return new Pair<>(numValueOf, Integer.valueOf(num.intValue() + iIntValue4));
            }
        }
        return null;
    }

    public static final String AFAdRevenueData(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String strConcat = "";
        for (byte b : bArrDigest) {
            strConcat = strConcat.concat(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        return strConcat;
    }

    private static boolean AFAdRevenueData(Object... objArr) {
        objArr.getClass();
        return !w52.t(null, objArr);
    }
}
