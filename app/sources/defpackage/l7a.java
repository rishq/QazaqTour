package defpackage;

import io.embrace.android.embracesdk.network.EmbraceNetworkRequest;
import io.embrace.android.embracesdk.network.http.HttpMethod;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class l7a {
    public static EmbraceNetworkRequest c(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2, String str3) {
        str.getClass();
        httpMethod.getClass();
        String strName = httpMethod.name();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = strName.toUpperCase(locale);
        upperCase.getClass();
        return new EmbraceNetworkRequest(str, upperCase, j, j2, Long.valueOf(j3), Long.valueOf(j4), Integer.valueOf(i), null, null, str2, str3, null, null);
    }

    public static /* synthetic */ EmbraceNetworkRequest e(l7a l7aVar, String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2, String str3, int i2) {
        String str4 = (i2 & 128) != 0 ? null : str2;
        String str5 = (i2 & 256) != 0 ? null : str3;
        l7aVar.getClass();
        return c(str, httpMethod, j, j2, j3, j4, i, str4, str5);
    }

    public static EmbraceNetworkRequest f(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3) {
        str.getClass();
        httpMethod.getClass();
        str2.getClass();
        str3.getClass();
        return j(str, httpMethod, j, j2, str2, str3, null, null, 448);
    }

    public static EmbraceNetworkRequest g(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4) {
        str.getClass();
        httpMethod.getClass();
        str2.getClass();
        str3.getClass();
        return j(str, httpMethod, j, j2, str2, str3, str4, null, 384);
    }

    public static EmbraceNetworkRequest h(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4, String str5) {
        str.getClass();
        httpMethod.getClass();
        str2.getClass();
        str3.getClass();
        String strName = httpMethod.name();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = strName.toUpperCase(locale);
        upperCase.getClass();
        return new EmbraceNetworkRequest(str, upperCase, j, j2, null, null, null, str2, str3, str4, str5, null, null);
    }

    public static EmbraceNetworkRequest i(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4, String str5) {
        str.getClass();
        httpMethod.getClass();
        str2.getClass();
        str3.getClass();
        return j(str, httpMethod, j, j2, str2, str3, str4, str5, 256);
    }

    public static /* synthetic */ EmbraceNetworkRequest j(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4, String str5, int i) {
        if ((i & 64) != 0) {
            str4 = null;
        }
        if ((i & 128) != 0) {
            str5 = null;
        }
        return h(str, httpMethod, j, j2, str2, str3, str4, str5);
    }

    public final EmbraceNetworkRequest a(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i) {
        str.getClass();
        httpMethod.getClass();
        return e(this, str, httpMethod, j, j2, j3, j4, i, null, null, 896);
    }

    public final EmbraceNetworkRequest b(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2) {
        str.getClass();
        httpMethod.getClass();
        return e(this, str, httpMethod, j, j2, j3, j4, i, str2, null, 768);
    }

    public final EmbraceNetworkRequest d(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2, String str3) {
        str.getClass();
        httpMethod.getClass();
        return e(this, str, httpMethod, j, j2, j3, j4, i, str2, str3, 512);
    }
}
