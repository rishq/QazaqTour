package co.datadome.sdk;

import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.q;
import ch.qos.logback.core.CoreConstants;
import co.datadome.sdk.DataDomeWebView;
import defpackage.i78;
import defpackage.ik30;
import defpackage.k78;
import defpackage.l78;
import defpackage.md4;
import defpackage.od4;
import defpackage.swd;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001:\u0001;B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ+\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010H\u0016¢\u0006\u0004\b\u000f\u0010\u0012J?\u0010\u0018\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\u000eJ'\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#H\u0002¢\u0006\u0004\b&\u0010'R \u0010*\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010+R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002070(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010+R\u0018\u00109\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lco/datadome/sdk/DataDomeWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", RtspHeaders.Values.URL, "", "setupUrlFragmentLifecycleCallback", "(Ljava/lang/String;)V", "loadUrl", "", "additionalHttpHeaders", "(Ljava/lang/String;Ljava/util/Map;)V", "baseUrl", "data", "mimeType", "encoding", "historyUrl", "loadDataWithBaseURL", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "postData", "postUrl", "(Ljava/lang/String;[B)V", "Landroid/webkit/WebViewClient;", "client", "setWebViewClient", "(Landroid/webkit/WebViewClient;)V", "syncCookieFromWebView", "Landroid/webkit/ValueCallback;", "", "callback", "syncCookieToWebView", "(Ljava/lang/String;Landroid/webkit/ValueCallback;)V", "", "Landroid/app/FragmentManager$FragmentLifecycleCallbacks;", "legacyFragmentLifecycleCallbacks", "Ljava/util/List;", "getLegacyFragmentLifecycleCallbacks$annotations", "()V", "Lswd;", "androidXFragmentLifecycleCallbacks", "Lkotlin/text/Regex;", "domainAttrPattern", "Lkotlin/text/Regex;", "fromShouldOverrideUrlLoading", "Z", "initialUrl", "Ljava/lang/String;", "Landroid/app/FragmentManager$OnBackStackChangedListener;", "legacyBackStackListeners", "userWebViewClient", "Landroid/webkit/WebViewClient;", "CompositeWebViewClient", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class DataDomeWebView extends WebView {
    public final Regex b;
    public WebViewClient c;
    public boolean d;
    public String e;
    public final ArrayList f;
    public final ArrayList g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataDomeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.b = new Regex("(?i)\\bDomain\\b\\s*=\\s*[^;]+");
        this.f = new ArrayList();
        this.g = new ArrayList();
        new ArrayList();
        super.setWebViewClient(new od4(this, (byte) 1));
        CookieManager.getInstance().setAcceptCookie(true);
        getSettings().setJavaScriptEnabled(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public static final void a(DataDomeWebView dataDomeWebView, String str) {
        str.getClass();
        super.loadUrl(str);
    }

    public static final void b(DataDomeWebView dataDomeWebView, String str, String str2, String str3, String str4, String str5) {
        str2.getClass();
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public static final void c(DataDomeWebView dataDomeWebView, String str, Map map) {
        str.getClass();
        map.getClass();
        super.loadUrl(str, map);
    }

    public static final void d(DataDomeWebView dataDomeWebView, String str, byte[] bArr) {
        str.getClass();
        bArr.getClass();
        super.postUrl(str, bArr);
    }

    private final void setupUrlFragmentLifecycleCallback(String url) {
        ArrayList arrayList;
        Object obj;
        this.e = url;
        Context context = getContext();
        if (context instanceof q) {
            k78 k78Var = new k78(this, (byte) 0);
            Context context2 = getContext();
            context2.getClass();
            ((q) context2).getSupportFragmentManager().c0(k78Var, true);
            arrayList = this.f;
            obj = k78Var;
        } else {
            if (!(context instanceof Activity)) {
                return;
            }
            l78 l78Var = new l78(this);
            Context context3 = getContext();
            context3.getClass();
            ((Activity) context3).getFragmentManager().registerFragmentLifecycleCallbacks(l78Var, true);
            arrayList = this.g;
            obj = l78Var;
        }
        arrayList.add(obj);
    }

    private static final void setupUrlFragmentLifecycleCallback$lambda$11(DataDomeWebView dataDomeWebView) {
        dataDomeWebView.getClass();
        String str = dataDomeWebView.e;
        str.getClass();
        dataDomeWebView.e(str);
    }

    public final void e(String str) {
        String cookie = CookieManager.getInstance().getCookie(str);
        if (cookie != null) {
            Matcher matcher = Pattern.compile("datadome=([^;]*)").matcher(cookie);
            String str2 = "";
            while (matcher.find()) {
                str2 = "datadome=" + matcher.group(1);
            }
            ik30 ik30VarA = ik30.a(getContext(), d.w);
            if (Intrinsics.f(ik30VarA.d(), str2)) {
                return;
            }
            ik30VarA.c(str2);
        }
    }

    public final void f(String str, ValueCallback valueCallback) {
        if (this.d) {
            valueCallback.onReceiveValue(Boolean.FALSE);
            return;
        }
        String strD = ik30.a(getContext(), d.w).d();
        if (strD != null) {
            if (this.b.a(strD)) {
                DataDomeUtils.d(str, kotlin.collections.a.c(strD), valueCallback);
            } else {
                valueCallback.onReceiveValue(Boolean.FALSE);
            }
            if (Unit.a != null) {
                return;
            }
        }
        valueCallback.onReceiveValue(Boolean.FALSE);
        Unit unit = Unit.a;
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(final String baseUrl, final String data, final String mimeType, final String encoding, final String historyUrl) {
        Unit unit;
        data.getClass();
        if (baseUrl != null) {
            setupUrlFragmentLifecycleCallback(baseUrl);
            f(baseUrl, new ValueCallback() { // from class: j78
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    DataDomeWebView.b(this.a, baseUrl, data, mimeType, encoding, historyUrl);
                }
            });
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.loadDataWithBaseURL(baseUrl, data, mimeType, encoding, historyUrl);
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url, Map<String, String> additionalHttpHeaders) {
        url.getClass();
        additionalHttpHeaders.getClass();
        setupUrlFragmentLifecycleCallback(url);
        f(url, new i78(this, url, additionalHttpHeaders, (byte) 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        String str = this.e;
        if (str != null) {
            e(str);
        }
        Context context = getContext();
        if (context instanceof q) {
            for (swd swdVar : this.f) {
                Context context2 = getContext();
                context2.getClass();
                ((q) context2).getSupportFragmentManager().q0(swdVar);
            }
            return;
        }
        if (context instanceof Activity) {
            for (FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks : this.g) {
                Context context3 = getContext();
                context3.getClass();
                ((Activity) context3).getFragmentManager().unregisterFragmentLifecycleCallbacks(fragmentLifecycleCallbacks);
            }
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String url, byte[] postData) {
        url.getClass();
        postData.getClass();
        setupUrlFragmentLifecycleCallback(url);
        f(url, new i78(this, url, postData, (byte) 1));
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient client) {
        client.getClass();
        this.c = client;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String url) {
        url.getClass();
        setupUrlFragmentLifecycleCallback(url);
        f(url, new md4(this, url, (byte) 1));
    }

    private static /* synthetic */ void getLegacyFragmentLifecycleCallbacks$annotations() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DataDomeWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DataDomeWebView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DataDomeWebView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
