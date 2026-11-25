package com.google.android.gms.wearable;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import defpackage.cn1;
import defpackage.jq6;
import defpackage.k530;
import defpackage.kt60;
import java.security.SecureRandom;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class PutDataRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PutDataRequest> CREATOR = new kt60();
    public static final int f = 1800000;
    public final Uri b;
    public final Bundle c;
    public byte[] d;
    public long e;

    static {
        new SecureRandom();
    }

    public PutDataRequest(Uri uri, Bundle bundle, byte[] bArr, long j) {
        this.b = uri;
        this.c = bundle;
        ClassLoader classLoader = DataItemAssetParcelable.class.getClassLoader();
        cn1.x(classLoader);
        bundle.setClassLoader(classLoader);
        this.d = bArr;
        this.e = j;
    }

    public static PutDataRequest Z(String str) {
        cn1.y(str, "path must not be null");
        if (TextUtils.isEmpty(str)) {
            k530.l("An empty path was supplied.");
            return null;
        }
        if (!str.startsWith("/")) {
            k530.l("A path must start with a single / .");
            return null;
        }
        if (str.startsWith("//")) {
            k530.l("A path must start with a single / .");
            return null;
        }
        Uri uriBuild = new Uri.Builder().scheme("wear").path(str).build();
        cn1.y(uriBuild, "uri must not be null");
        return new PutDataRequest(uriBuild, new Bundle(), null, f);
    }

    public final Map e0() {
        HashMap map = new HashMap();
        Bundle bundle = this.c;
        for (String str : bundle.keySet()) {
            map.put(str, (Asset) bundle.getParcelable(str));
        }
        return Collections.unmodifiableMap(map);
    }

    public final void n0(String str, Asset asset) {
        cn1.x(str);
        this.c.putParcelable(str, asset);
    }

    public final String toString() {
        boolean zIsLoggable = Log.isLoggable("DataMap", 3);
        StringBuilder sb = new StringBuilder("PutDataRequest[");
        byte[] bArr = this.d;
        sb.append("dataSz=".concat((bArr == null ? "null" : Integer.valueOf(bArr.length)).toString()));
        Bundle bundle = this.c;
        sb.append(", numAssets=" + bundle.size());
        sb.append(", uri=".concat(String.valueOf(this.b)));
        sb.append(", syncDeadline=" + this.e);
        if (!zIsLoggable) {
            sb.append("]");
            return sb.toString();
        }
        sb.append("]\n  assets: ");
        for (String str : bundle.keySet()) {
            sb.append("\n    " + str + ": " + String.valueOf(bundle.getParcelable(str)));
        }
        sb.append("\n  ]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        cn1.y(parcel, "dest must not be null");
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 2, this.b, i);
        jq6.t0(parcel, 4, this.c);
        jq6.u0(parcel, 5, this.d);
        long j = this.e;
        jq6.D0(parcel, 6, 8);
        parcel.writeLong(j);
        jq6.F0(iE0, parcel);
    }
}
