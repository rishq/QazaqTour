package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.a740;
import defpackage.jq6;
import defpackage.zvz;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzazw extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzazw> CREATOR = new a740();
    public final String b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final Bundle g;
    public final boolean h;
    public long i;
    public String j;
    public int k;

    public zzazw(String str, long j, String str2, String str3, String str4, Bundle bundle, boolean z, long j2, String str5, int i) {
        this.b = str;
        this.c = j;
        this.d = str2 == null ? "" : str2;
        this.e = str3 == null ? "" : str3;
        this.f = str4 == null ? "" : str4;
        this.g = bundle == null ? new Bundle() : bundle;
        this.h = z;
        this.i = j2;
        this.j = str5;
        this.k = i;
    }

    public static zzazw Z(Uri uri) {
        try {
            if (!"gcache".equals(uri.getScheme())) {
                return null;
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() != 2) {
                zvz.W("Expected 2 path parts for namespace and id, found :" + pathSegments.size());
                return null;
            }
            String str = pathSegments.get(0);
            String str2 = pathSegments.get(1);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter(RtspHeaders.Values.URL);
            boolean zEquals = "1".equals(uri.getQueryParameter("read_only"));
            String queryParameter2 = uri.getQueryParameter("expiration");
            long j = queryParameter2 == null ? 0L : Long.parseLong(queryParameter2);
            Bundle bundle = new Bundle();
            for (String str3 : uri.getQueryParameterNames()) {
                if (str3.startsWith("tag.")) {
                    bundle.putString(str3.substring(4), uri.getQueryParameter(str3));
                }
            }
            return new zzazw(queryParameter, j, host, str, str2, bundle, zEquals, 0L, "", 0);
        } catch (NullPointerException e) {
            e = e;
            zvz.X("Unable to parse Uri into cache offering.", e);
            return null;
        } catch (NumberFormatException e2) {
            e = e2;
            zvz.X("Unable to parse Uri into cache offering.", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.D0(parcel, 3, 8);
        parcel.writeLong(this.c);
        jq6.y0(parcel, 4, this.d);
        jq6.y0(parcel, 5, this.e);
        jq6.y0(parcel, 6, this.f);
        jq6.t0(parcel, 7, this.g);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        long j = this.i;
        jq6.D0(parcel, 9, 8);
        parcel.writeLong(j);
        jq6.y0(parcel, 10, this.j);
        int i2 = this.k;
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(i2);
        jq6.F0(iE0, parcel);
    }
}
