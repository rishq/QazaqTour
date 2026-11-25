package support.ada.embed.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import defpackage.aaa;
import defpackage.auv;
import defpackage.cwr;
import defpackage.euv;
import defpackage.hp;
import defpackage.jp;
import defpackage.kp;
import defpackage.lp;
import defpackage.mp;
import defpackage.qp;
import defpackage.sp;
import defpackage.tsi;
import defpackage.u;
import defpackage.v39;
import defpackage.vb;
import defpackage.vtv;
import defpackage.xtv;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AdaEmbedView extends WebView {
    public static final /* synthetic */ int r = 0;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Map g;
    public Map h;
    public final Handler i;
    public final LinkedHashMap j;
    public boolean k;
    public boolean l;
    public final HashMap m;
    public int n;
    public Function1 o;
    public Function0 p;
    public Function0 q;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lsupport/ada/embed/widget/AdaEmbedView$Settings;", "Landroid/os/Parcelable;", "ada-embed_release"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class Settings implements Parcelable {
        public static final Parcelable.Creator CREATOR = new a();
        public final String b;
        public final String c;
        public final String d;
        public final String e;
        public final String f;
        public final LinkedHashMap g;
        public final LinkedHashMap h;
        public final boolean i;
        public final int j;
        public final String k;

        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
        public static class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                parcel.getClass();
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                int i = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i);
                while (i != 0) {
                    linkedHashMap.put(parcel.readString(), parcel.readValue(Object.class.getClassLoader()));
                    i--;
                }
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(i2);
                while (i2 != 0) {
                    linkedHashMap2.put(parcel.readString(), parcel.readValue(Object.class.getClassLoader()));
                    i2--;
                }
                return new Settings(string, string2, string3, string4, string5, linkedHashMap, linkedHashMap2, parcel.readInt() != 0, parcel.readInt(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new Settings[i];
            }
        }

        public Settings(String str, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, boolean z, int i, String str6) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            str4.getClass();
            str5.getClass();
            str6.getClass();
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = str4;
            this.f = str5;
            this.g = linkedHashMap;
            this.h = linkedHashMap2;
            this.i = z;
            this.j = i;
            this.k = str6;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Settings)) {
                return false;
            }
            Settings settings = (Settings) obj;
            return Intrinsics.f(this.b, settings.b) && Intrinsics.f(this.c, settings.c) && Intrinsics.f(this.d, settings.d) && Intrinsics.f(this.e, settings.e) && Intrinsics.f(this.f, settings.f) && this.g.equals(settings.g) && this.h.equals(settings.h) && this.i == settings.i && this.j == settings.j && Intrinsics.f(this.k, settings.k);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v17, types: [int] */
        /* JADX WARN: Type inference failed for: r2v19 */
        /* JADX WARN: Type inference failed for: r2v24 */
        public final int hashCode() {
            String str = this.b;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.c;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.d;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.e;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.f;
            int iHashCode5 = (this.h.hashCode() + ((this.g.hashCode() + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31)) * 31)) * 31;
            boolean z = this.i;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            int i = (((iHashCode5 + r2) * 31) + this.j) * 31;
            String str6 = this.k;
            return i + (str6 != null ? str6.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Settings(handle=");
            sb.append(this.b);
            sb.append(", cluster=");
            sb.append(this.c);
            sb.append(", greetings=");
            sb.append(this.d);
            sb.append(", styles=");
            sb.append(this.e);
            sb.append(", language=");
            sb.append(this.f);
            sb.append(", metaFields=");
            sb.append(this.g);
            sb.append(", sensitiveMetaFields=");
            sb.append(this.h);
            sb.append(", acceptThirdPartyCookies=");
            sb.append(this.i);
            sb.append(", loadTimeoutMillis=");
            sb.append(this.j);
            sb.append(", deviceToken=");
            return u.p(sb, this.k, ")");
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map$Entry] */
        /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map$Entry] */
        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            LinkedHashMap linkedHashMap = this.g;
            parcel.writeInt(linkedHashMap.size());
            for (?? r0 : linkedHashMap.entrySet()) {
                parcel.writeString((String) r0.getKey());
                parcel.writeValue(r0.getValue());
            }
            LinkedHashMap linkedHashMap2 = this.h;
            parcel.writeInt(linkedHashMap2.size());
            for (?? r1 : linkedHashMap2.entrySet()) {
                parcel.writeString((String) r1.getKey());
                parcel.writeValue(r1.getValue());
            }
            parcel.writeInt(this.i ? 1 : 0);
            parcel.writeInt(this.j);
            parcel.writeString(this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaEmbedView(Context context, AttributeSet attributeSet) {
        Map mapD;
        Map mapD2;
        super(context, attributeSet);
        context.getClass();
        this.i = new Handler(Looper.getMainLooper());
        this.j = new LinkedHashMap();
        jp jpVar = new jp(this);
        this.m = new HashMap();
        this.n = 30000;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, cwr.a, 0, 0);
            try {
                typedArrayObtainStyledAttributes.getClass();
                String string = typedArrayObtainStyledAttributes.getString(4);
                this.b = string == null ? "" : string;
                String string2 = typedArrayObtainStyledAttributes.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                this.c = string2;
                String string3 = typedArrayObtainStyledAttributes.getString(3);
                if (string3 == null) {
                    string3 = "";
                }
                this.d = string3;
                String string4 = typedArrayObtainStyledAttributes.getString(9);
                if (string4 == null) {
                    string4 = "";
                }
                this.e = string4;
                String string5 = typedArrayObtainStyledAttributes.getString(5);
                this.f = string5 != null ? string5 : "";
                this.n = typedArrayObtainStyledAttributes.getInteger(6, 30000);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, -1);
                if (resourceId != -1) {
                    InputStream inputStreamOpenRawResource = context.getResources().openRawResource(resourceId);
                    inputStreamOpenRawResource.getClass();
                    mapD = tsi.D(inputStreamOpenRawResource);
                } else {
                    mapD = aaa.b;
                    mapD.getClass();
                }
                this.g = mapD;
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(8, -1);
                if (resourceId2 != -1) {
                    InputStream inputStreamOpenRawResource2 = context.getResources().openRawResource(resourceId2);
                    inputStreamOpenRawResource2.getClass();
                    mapD2 = tsi.D(inputStreamOpenRawResource2);
                } else {
                    mapD2 = aaa.b;
                    mapD2.getClass();
                }
                this.h = mapD2;
                setAcceptThirdPartyCookies(typedArrayObtainStyledAttributes.getBoolean(0, false));
                String string6 = typedArrayObtainStyledAttributes.getString(2);
                if (string6 != null) {
                    setDeviceToken(string6);
                }
                typedArrayObtainStyledAttributes.recycle();
                String str = this.b;
                if (str == null) {
                    Intrinsics.l("handle");
                    throw null;
                }
                this.k = str.length() > 0;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        WebSettings settings = getSettings();
        settings.getClass();
        settings.setAllowUniversalAccessFromFileURLs(true);
        WebSettings settings2 = getSettings();
        settings2.getClass();
        settings2.setJavaScriptEnabled(true);
        WebSettings settings3 = getSettings();
        settings3.getClass();
        settings3.setDomStorageEnabled(true);
        setDownloadListener(new hp(context));
        addJavascriptInterface(jpVar, "AdaAndroid");
        Function0 function0 = this.q;
        if (function0 == null) {
            int i = sp.e;
            function0 = qp.i;
        }
        setWebViewClient(new sp(function0, this.n));
        setWebChromeClient(new mp(this));
    }

    private final void setAcceptThirdPartyCookies(boolean z) {
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, z);
    }

    public final void a(vb vbVar) {
        if (this.l) {
            vbVar.a();
            return;
        }
        String strKey = vbVar.key();
        LinkedHashMap linkedHashMap = this.j;
        linkedHashMap.remove(strKey);
        linkedHashMap.put(vbVar.key(), vbVar);
    }

    public final void b(Settings settings) {
        this.b = settings.b;
        this.c = settings.c;
        this.d = settings.d;
        this.e = settings.e;
        this.f = settings.f;
        this.n = settings.j;
        this.g = settings.g;
        this.h = settings.h;
        setDeviceToken(settings.k);
        setAcceptThirdPartyCookies(settings.i);
        Function0 function0 = this.q;
        if (function0 == null) {
            int i = sp.e;
            function0 = qp.i;
        }
        setWebViewClient(new sp(function0, this.n));
        setWebChromeClient(new mp(this));
        if (isAttachedToWindow()) {
            loadUrl("file:///android_asset/embed.html");
        } else {
            this.k = true;
            this.l = false;
        }
    }

    public final Function1<kp, Boolean> getFilePickerCallback() {
        return this.o;
    }

    public final Function0<Unit> getWebViewLoadingErrorCallback() {
        return this.q;
    }

    public final Function0<String> getZdChatterAuthCallback() {
        return this.p;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.k || this.l) {
            return;
        }
        loadUrl("file:///android_asset/embed.html");
    }

    public final void setDeviceToken(String str) {
        str.getClass();
        a(new vtv(this, str));
    }

    public final void setFilePickerCallback(Function1<? super kp, Boolean> function1) {
        this.o = function1;
    }

    public final void setLanguage(String str) {
        str.getClass();
        if (this.l) {
            a(new xtv(this, str));
        } else {
            Log.w("AdaWebView", "setLanguage failed, webView needs to be initialized.");
        }
    }

    @v39
    public final void setMetaFields(Map<String, String> map) {
        map.getClass();
        a(new auv(this, map));
    }

    @v39
    public final void setSensitiveMetaFields(Map<String, String> map) {
        map.getClass();
        a(new euv(this, map));
    }

    public final void setWebViewLoadingErrorCallback(Function0<Unit> function0) {
        this.q = function0;
    }

    public final void setZdChatterAuthCallback(Function0<String> function0) {
        this.p = function0;
    }

    public final void setMetaFields(lp lpVar) {
        throw null;
    }

    public final void setSensitiveMetaFields(lp lpVar) {
        throw null;
    }

    public AdaEmbedView(Context context) {
        this(context, null);
    }
}
