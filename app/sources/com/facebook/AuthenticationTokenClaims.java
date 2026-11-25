package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import defpackage.adx;
import defpackage.bb20;
import defpackage.dug;
import defpackage.fbu;
import defpackage.k530;
import defpackage.roy;
import defpackage.u;
import defpackage.uf30;
import defpackage.y8c;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/AuthenticationTokenClaims;", "Landroid/os/Parcelable;", "uf30", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AuthenticationTokenClaims implements Parcelable {
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final Set o;
    public final String p;
    public final Map q;
    public final Map r;
    public final Map s;
    public final String t;
    public final String u;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/AuthenticationTokenClaims$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/AuthenticationTokenClaims;", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<AuthenticationTokenClaims> {
        @Override // android.os.Parcelable.Creator
        public final AuthenticationTokenClaims createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new AuthenticationTokenClaims(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final AuthenticationTokenClaims[] newArray(int i) {
            return new AuthenticationTokenClaims[i];
        }
    }

    public AuthenticationTokenClaims(String str, String str2) throws JSONException {
        Set setUnmodifiableSet;
        str.getClass();
        str2.getClass();
        roy.i(str, "encodedClaims");
        byte[] bArrDecode = Base64.decode(str, 8);
        bArrDecode.getClass();
        JSONObject jSONObject = new JSONObject(new String(bArrDecode, Charsets.UTF_8));
        String strOptString = jSONObject.optString("jti");
        strOptString.getClass();
        if (strOptString.length() != 0) {
            try {
                String strOptString2 = jSONObject.optString("iss");
                strOptString2.getClass();
                if (strOptString2.length() != 0 && (Intrinsics.f(new URL(strOptString2).getHost(), "facebook.com") || Intrinsics.f(new URL(strOptString2).getHost(), "www.facebook.com"))) {
                    String strOptString3 = jSONObject.optString("aud");
                    strOptString3.getClass();
                    if (strOptString3.length() != 0 && strOptString3.equals(y8c.b())) {
                        if (!new Date().after(new Date(jSONObject.optLong("exp") * 1000))) {
                            if (!new Date().after(new Date((jSONObject.optLong("iat") * 1000) + 600000))) {
                                String strOptString4 = jSONObject.optString("sub");
                                strOptString4.getClass();
                                if (strOptString4.length() != 0) {
                                    String strOptString5 = jSONObject.optString("nonce");
                                    strOptString5.getClass();
                                    if (strOptString5.length() != 0 && strOptString5.equals(str2)) {
                                        String string = jSONObject.getString("jti");
                                        string.getClass();
                                        this.b = string;
                                        String string2 = jSONObject.getString("iss");
                                        string2.getClass();
                                        this.c = string2;
                                        String string3 = jSONObject.getString("aud");
                                        string3.getClass();
                                        this.d = string3;
                                        String string4 = jSONObject.getString("nonce");
                                        string4.getClass();
                                        this.e = string4;
                                        this.f = jSONObject.getLong("exp");
                                        this.g = jSONObject.getLong("iat");
                                        String string5 = jSONObject.getString("sub");
                                        string5.getClass();
                                        this.h = string5;
                                        this.i = uf30.B("name", jSONObject);
                                        this.j = uf30.B("given_name", jSONObject);
                                        this.k = uf30.B("middle_name", jSONObject);
                                        this.l = uf30.B("family_name", jSONObject);
                                        this.m = uf30.B("email", jSONObject);
                                        this.n = uf30.B("picture", jSONObject);
                                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
                                        if (jSONArrayOptJSONArray == null) {
                                            setUnmodifiableSet = null;
                                        } else {
                                            HashSet hashSet = new HashSet();
                                            int length = jSONArrayOptJSONArray.length();
                                            if (length > 0) {
                                                int i = 0;
                                                while (true) {
                                                    int i2 = i + 1;
                                                    String string6 = jSONArrayOptJSONArray.getString(i);
                                                    string6.getClass();
                                                    hashSet.add(string6);
                                                    if (i2 >= length) {
                                                        break;
                                                    } else {
                                                        i = i2;
                                                    }
                                                }
                                            }
                                            setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                                        }
                                        this.o = setUnmodifiableSet;
                                        this.p = uf30.B("user_birthday", jSONObject);
                                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
                                        this.q = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(bb20.x(jSONObjectOptJSONObject));
                                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
                                        this.r = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(bb20.y(jSONObjectOptJSONObject2));
                                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
                                        this.s = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(bb20.y(jSONObjectOptJSONObject3)) : null;
                                        this.t = uf30.B("user_gender", jSONObject);
                                        this.u = uf30.B("user_link", jSONObject);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (MalformedURLException unused) {
            }
        }
        k530.l("Invalid claims");
        throw null;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.b);
        jSONObject.put("iss", this.c);
        jSONObject.put("aud", this.d);
        jSONObject.put("nonce", this.e);
        jSONObject.put("exp", this.f);
        jSONObject.put("iat", this.g);
        String str = this.h;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.i;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.j;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.k;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.l;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.m;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.n;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.o;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.p;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.q;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.r;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.s;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.t;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.u;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return Intrinsics.f(this.b, authenticationTokenClaims.b) && Intrinsics.f(this.c, authenticationTokenClaims.c) && Intrinsics.f(this.d, authenticationTokenClaims.d) && Intrinsics.f(this.e, authenticationTokenClaims.e) && this.f == authenticationTokenClaims.f && this.g == authenticationTokenClaims.g && Intrinsics.f(this.h, authenticationTokenClaims.h) && Intrinsics.f(this.i, authenticationTokenClaims.i) && Intrinsics.f(this.j, authenticationTokenClaims.j) && Intrinsics.f(this.k, authenticationTokenClaims.k) && Intrinsics.f(this.l, authenticationTokenClaims.l) && Intrinsics.f(this.m, authenticationTokenClaims.m) && Intrinsics.f(this.n, authenticationTokenClaims.n) && Intrinsics.f(this.o, authenticationTokenClaims.o) && Intrinsics.f(this.p, authenticationTokenClaims.p) && Intrinsics.f(this.q, authenticationTokenClaims.q) && Intrinsics.f(this.r, authenticationTokenClaims.r) && Intrinsics.f(this.s, authenticationTokenClaims.s) && Intrinsics.f(this.t, authenticationTokenClaims.t) && Intrinsics.f(this.u, authenticationTokenClaims.u);
    }

    public final int hashCode() {
        int iA = fbu.a(u.b(u.b(fbu.a(fbu.a(fbu.a(fbu.a(527, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.l;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.m;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.n;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set set = this.o;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.p;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map map = this.q;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.r;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.s;
        int iHashCode11 = (iHashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str8 = this.t;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.u;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String string = a().toString();
        string.getClass();
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        Set set = this.o;
        if (set == null) {
            parcel.writeStringList(null);
        } else {
            parcel.writeStringList(new ArrayList(set));
        }
        parcel.writeString(this.p);
        parcel.writeMap(this.q);
        parcel.writeMap(this.r);
        parcel.writeMap(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u);
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        String string = parcel.readString();
        roy.k(string, "jti");
        this.b = string;
        String string2 = parcel.readString();
        roy.k(string2, "iss");
        this.c = string2;
        String string3 = parcel.readString();
        roy.k(string3, "aud");
        this.d = string3;
        String string4 = parcel.readString();
        roy.k(string4, "nonce");
        this.e = string4;
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        String string5 = parcel.readString();
        roy.k(string5, "sub");
        this.h = string5;
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        this.n = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.o = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.p = parcel.readString();
        HashMap hashMap = parcel.readHashMap(dug.a.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.q = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        HashMap hashMap2 = parcel.readHashMap(adx.a.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.r = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(adx.class.getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.s = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.t = parcel.readString();
        this.u = parcel.readString();
    }
}
