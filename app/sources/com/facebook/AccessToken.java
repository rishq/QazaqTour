package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.i7;
import defpackage.ohj;
import defpackage.roy;
import defpackage.w6;
import defpackage.y8c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AccessToken;", "Landroid/os/Parcelable;", "hzg", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AccessToken implements Parcelable {
    public final Date b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final String f;
    public final i7 g;
    public final Date h;
    public final String i;
    public final String j;
    public final Date k;
    public final String l;
    public static final Date m = new Date(Long.MAX_VALUE);
    public static final Date n = new Date();
    public static final i7 o = i7.FACEBOOK_APPLICATION_WEB;
    public static final Parcelable.Creator<AccessToken> CREATOR = new a();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/AccessToken$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/AccessToken;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<AccessToken> {
        @Override // android.os.Parcelable.Creator
        public final AccessToken createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AccessToken(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final AccessToken[] newArray(int i) {
            return new AccessToken[i];
        }
    }

    public AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, i7 i7Var, Date date, Date date2, Date date3, String str4) {
        d6e.y(str, str2, str3);
        roy.i(str, "accessToken");
        roy.i(str2, "applicationId");
        roy.i(str3, "userId");
        Date date4 = m;
        this.b = date == null ? date4 : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        setUnmodifiableSet.getClass();
        this.c = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        setUnmodifiableSet2.getClass();
        this.d = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        setUnmodifiableSet3.getClass();
        this.e = setUnmodifiableSet3;
        this.f = str;
        i7Var = i7Var == null ? o : i7Var;
        if (str4 != null && str4.equals("instagram")) {
            int i = w6.a[i7Var.ordinal()];
            if (i == 1) {
                i7Var = i7.INSTAGRAM_APPLICATION_WEB;
            } else if (i == 2) {
                i7Var = i7.INSTAGRAM_CUSTOM_CHROME_TAB;
            } else if (i == 3) {
                i7Var = i7.INSTAGRAM_WEB_VIEW;
            }
        }
        this.g = i7Var;
        this.h = date2 == null ? n : date2;
        this.i = str2;
        this.j = str3;
        this.k = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.l = str4 == null ? "facebook" : str4;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("token", this.f);
        jSONObject.put("expires_at", this.b.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.c));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.d));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.e));
        jSONObject.put("last_refresh", this.h.getTime());
        jSONObject.put("source", this.g.name());
        jSONObject.put("application_id", this.i);
        jSONObject.put("user_id", this.j);
        jSONObject.put("data_access_expiration_time", this.k.getTime());
        String str = this.l;
        if (str != null) {
            jSONObject.put("graph_domain", str);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        boolean zF;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccessToken)) {
            return false;
        }
        AccessToken accessToken = (AccessToken) obj;
        if (Intrinsics.f(this.b, accessToken.b) && Intrinsics.f(this.c, accessToken.c) && Intrinsics.f(this.d, accessToken.d) && Intrinsics.f(this.e, accessToken.e) && Intrinsics.f(this.f, accessToken.f) && this.g == accessToken.g && Intrinsics.f(this.h, accessToken.h) && Intrinsics.f(this.i, accessToken.i) && Intrinsics.f(this.j, accessToken.j) && Intrinsics.f(this.k, accessToken.k)) {
            String str = accessToken.l;
            String str2 = this.l;
            if (str2 == null) {
                zF = str == null;
            } else {
                zF = Intrinsics.f(str2, str);
            }
            if (zF) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.k.hashCode() + fbu.a(fbu.a((this.h.hashCode() + ((this.g.hashCode() + fbu.a(fbu.c(this.e, fbu.c(this.d, fbu.c(this.c, (this.b.hashCode() + 527) * 31, 31), 31), 31), 31, this.f)) * 31)) * 31, 31, this.i), 31, this.j)) * 31;
        String str = this.l;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        y8c y8cVar = y8c.a;
        y8c.h(ohj.INCLUDE_ACCESS_TOKENS);
        sb.append(TextUtils.join(", ", this.c));
        sb.append("]}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.b.getTime());
        parcel.writeStringList(new ArrayList(this.c));
        parcel.writeStringList(new ArrayList(this.d));
        parcel.writeStringList(new ArrayList(this.e));
        parcel.writeString(this.f);
        parcel.writeString(this.g.name());
        parcel.writeLong(this.h.getTime());
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeLong(this.k.getTime());
        parcel.writeString(this.l);
    }

    public /* synthetic */ AccessToken(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, i7 i7Var, Date date, Date date2, Date date3) {
        this(str, str2, str3, collection, collection2, collection3, i7Var, date, date2, date3, "facebook");
    }

    public AccessToken(Parcel parcel) {
        i7 i7VarValueOf;
        this.b = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet.getClass();
        this.c = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet2.getClass();
        this.d = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        setUnmodifiableSet3.getClass();
        this.e = setUnmodifiableSet3;
        String string = parcel.readString();
        roy.k(string, "token");
        this.f = string;
        String string2 = parcel.readString();
        if (string2 != null) {
            i7VarValueOf = i7.valueOf(string2);
        } else {
            i7VarValueOf = o;
        }
        this.g = i7VarValueOf;
        this.h = new Date(parcel.readLong());
        String string3 = parcel.readString();
        roy.k(string3, "applicationId");
        this.i = string3;
        String string4 = parcel.readString();
        roy.k(string4, "userId");
        this.j = string4;
        this.k = new Date(parcel.readLong());
        this.l = parcel.readString();
    }
}
