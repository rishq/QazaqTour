package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gj30 {
    public String D;
    public ge E;
    public final Activity a;
    public final String b;
    public ai3 c;
    public WebView d;
    public View e;
    public ImageButton f;
    public ImageButton g;
    public TextView h;
    public ImageButton i;
    public ImageButton j;
    public ImageButton k;
    public ImageButton l;
    public ProgressBar m;
    public View n;
    public View o;
    public View p;
    public View q;
    public boolean s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public int y;
    public int z;
    public boolean r = true;
    public final ArrayList A = new ArrayList();
    public final v2y B = myh.b(new dj30(this, (byte) 1));
    public final v2y C = myh.b(new dj30(this, (byte) 0));
    public final zjg F = new zjg(this, 2);

    public gj30(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public final ValueAnimator a(View view, int i, Function1 function1) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getLayoutParams().height, i);
        valueAnimatorOfInt.setDuration(((Number) this.C.getValue()).longValue());
        valueAnimatorOfInt.addUpdateListener(new ywx(view, function1, (byte) 2));
        this.A.add(valueAnimatorOfInt);
        valueAnimatorOfInt.start();
        return valueAnimatorOfInt;
    }

    public final void b(FrameLayout frameLayout) {
        WebView webView = new WebView(new qj6(this.a, R.style.userleap_browser_theme));
        webView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setSupportMultipleWindows(true);
        settings.setMixedContentMode(2);
        webView.setWebViewClient(new bj30(this, (byte) 1));
        webView.setWebChromeClient(new cj30(this));
        frameLayout.addView(webView, 0);
        this.d = webView;
    }

    public final void c(String str) {
        Object fctVar;
        si30 si30Var = si30.a;
        si30.c(d6e.B("Internal browser is handing ", str, " to the device browser: cleartext is not permitted."), null, 0, 6);
        Uri uri = Uri.parse(str);
        uri.getClass();
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
        intentAddFlags.getClass();
        try {
            ect ectVar = gct.c;
            this.a.startActivity(intentAddFlags);
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            d("hand " + str + " to the device browser,", thB);
        }
    }

    public final void d(String str, Throwable th) {
        si30 si30Var = si30.a;
        String strH = h();
        String message = th.getMessage();
        StringBuilder sbW = rr4.w("Internal browser could not ", str, ServerSentEventKt.SPACE, strH, ": ");
        sbW.append(message);
        si30.c(sbW.toString(), ezw.WARNING, 0, 4);
    }

    public final void e(boolean z) {
        View view;
        View view2;
        int iD;
        Resources resources;
        if (z) {
            Object systemService = this.a.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                return;
            }
        }
        if (this.s == z || (view = this.q) == null || (view2 = this.e) == null) {
            return;
        }
        int i = this.t;
        if (i == 0) {
            i = view2.getLayoutParams().height;
            this.t = i;
        }
        if (i <= 0 || this.u <= 0) {
            return;
        }
        this.s = z;
        this.z = 0;
        ArrayList arrayList = this.A;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).cancel();
        }
        arrayList.clear();
        if (z) {
            iD = this.w;
            if (iD == 0) {
                TextView textView = this.h;
                if (textView == null) {
                    iD = this.t;
                } else {
                    if (this.x == 0.0f) {
                        this.x = textView.getTextSize();
                    }
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    textView.setTextSize(0, this.x * 0.75f);
                    textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredHeight = textView.getMeasuredHeight();
                    textView.setTextSize(0, this.x);
                    ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    View view3 = this.p;
                    iD = ixr.d(view2.getPaddingBottom() + view2.getPaddingTop() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0) + (marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0) + (2 * ((view3 == null || (resources = view3.getResources()) == null) ? 0 : resources.getDimensionPixelSize(R.dimen.userleap_browser_bar_padding))) + measuredHeight, 1, this.t);
                    this.w = iD;
                }
            }
        } else {
            iD = this.t;
        }
        a(view2, iD, new mng(this, (byte) 24));
        if (!z) {
            view.setVisibility(0);
        }
        a(view, z ? 0 : this.u + this.v, vxr.u).addListener(new vs8(this, z, view));
        boolean z2 = !z;
        for (ImageButton imageButton : w52.v(new ImageButton[]{this.f, this.g})) {
            imageButton.animate().cancel();
            if (!z) {
                imageButton.setVisibility(0);
            }
            imageButton.animate().alpha(!z ? 1.0f : 0.0f).setDuration(((Number) this.C.getValue()).longValue()).withEndAction(new pd2(z2, (KeyEvent.Callback) imageButton, (byte) 6)).start();
        }
    }

    public final void f(int i) {
        ProgressBar progressBar = this.m;
        if (progressBar == null) {
            return;
        }
        progressBar.setVisibility(i < 100 ? 0 : 4);
        if (i > 0) {
            progressBar.setProgress(i, true);
        } else {
            progressBar.setProgress(i);
        }
    }

    public final void g(String str, String str2) {
        if (str == null) {
            str = h();
        }
        this.D = str;
        if (!hj30.N(str)) {
            c(str);
            return;
        }
        si30 si30Var = si30.a;
        si30.c(u.j("Internal browser could not load ", str, ": ", str2), ezw.WARNING, 0, 4);
        View view = this.n;
        if (view != null) {
            view.setVisibility(0);
        }
        i();
    }

    public final String h() {
        WebView webView = this.d;
        String url = webView != null ? webView.getUrl() : null;
        return url == null ? this.b : url;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public final void i() {
        Uri uri = Uri.parse(h());
        uri.getClass();
        String host = uri.getHost();
        if (host == null) {
            host = h();
        } else {
            if (host.length() <= 0) {
                host = null;
            }
            if (host == null) {
                host = h();
            }
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(host);
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            textView2.setContentDescription(this.a.getString(R.string.userleap_browser_current_page, host));
        }
        ImageButton imageButton = this.i;
        WebView webView = this.d;
        boolean z = false;
        boolean z2 = webView != null && webView.canGoBack();
        if (imageButton != null) {
            imageButton.setEnabled(z2);
        }
        ImageButton imageButton2 = this.j;
        WebView webView2 = this.d;
        if (webView2 != null && webView2.canGoForward()) {
            z = true;
        }
        if (imageButton2 != null) {
            imageButton2.setEnabled(z);
        }
        ImageButton imageButton3 = this.l;
        boolean z3 = !this.r;
        if (imageButton3 == null) {
            return;
        }
        imageButton3.setEnabled(z3);
    }

    public final void j() {
        boolean z;
        ViewTreeObserver viewTreeObserver;
        ai3 ai3Var = this.c;
        final byte b = 1;
        if (ai3Var == null || !ai3Var.isShowing()) {
            zk30.b.getClass();
            lzw lzwVar = zk30.f;
            Activity activity = this.a;
            boolean z2 = (activity.getResources().getConfiguration().uiMode & 48) == 32;
            int i = lzwVar == null ? -1 : aj30.a[lzwVar.ordinal()];
            final byte b2 = 2;
            if (i != 1) {
                z = i != 2 ? z2 : false;
            } else {
                z = true;
            }
            si30 si30Var = si30.a;
            String simpleName = activity.getClass().getSimpleName();
            String hexString = Integer.toHexString(System.identityHashCode(activity));
            StringBuilder sb = new StringBuilder("Internal browser theme: dark=");
            sb.append(z);
            sb.append(" (SDK override=");
            sb.append(lzwVar);
            sb.append(", device night=");
            jg3.n(", activity=", simpleName, "@", sb, z2);
            String strP = u.p(sb, hexString, ")");
            final byte b3 = 6;
            si30.c(strP, null, 0, 6);
            int i2 = z ? 32 : 16;
            Configuration configuration = new Configuration(activity.getResources().getConfiguration());
            configuration.uiMode = i2 | (configuration.uiMode & (-49));
            qj6 qj6Var = new qj6(activity.createConfigurationContext(configuration), R.style.userleap_browser_theme);
            qj6 qj6Var2 = new qj6(activity, R.style.userleap_browser_theme);
            View viewInflate = LayoutInflater.from(qj6Var).inflate(R.layout.userleap_web_browser_bottom_sheet, (ViewGroup) null, false);
            this.p = viewInflate;
            viewInflate.getClass();
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.e = viewInflate.findViewById(R.id.browser_toolbar);
            this.f = (ImageButton) viewInflate.findViewById(R.id.button_close);
            this.g = (ImageButton) viewInflate.findViewById(R.id.button_open_in_browser);
            this.h = (TextView) viewInflate.findViewById(R.id.browser_address);
            View viewFindViewById = viewInflate.findViewById(R.id.browser_content);
            viewFindViewById.getClass();
            b((FrameLayout) viewFindViewById);
            this.i = (ImageButton) viewInflate.findViewById(R.id.button_back);
            this.j = (ImageButton) viewInflate.findViewById(R.id.button_forward);
            this.k = (ImageButton) viewInflate.findViewById(R.id.button_share);
            this.l = (ImageButton) viewInflate.findViewById(R.id.button_refresh);
            this.m = (ProgressBar) viewInflate.findViewById(R.id.browser_progress);
            this.n = viewInflate.findViewById(R.id.browser_error);
            this.o = viewInflate.findViewById(R.id.browser_error_action);
            View viewFindViewById2 = viewInflate.findViewById(R.id.browser_error_title);
            WeakHashMap weakHashMap = tj20.a;
            new hj20(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 3).a(viewFindViewById2, Boolean.TRUE);
            View viewFindViewById3 = viewInflate.findViewById(R.id.browser_bottom_bar);
            this.q = viewFindViewById3;
            if (viewFindViewById3 != null) {
                this.u = viewFindViewById3.getLayoutParams().height;
                lj20.c(viewFindViewById3, new w920(this));
                viewFindViewById3.requestApplyInsets();
            }
            ImageButton imageButton = this.f;
            if (imageButton != null) {
                final byte b4 = 3;
                imageButton.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b5 = b4;
                        gj30 gj30Var = this.c;
                        switch (b5) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            ImageButton imageButton2 = this.g;
            if (imageButton2 != null) {
                final byte b5 = 4;
                imageButton2.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b6 = b5;
                        gj30 gj30Var = this.c;
                        switch (b6) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            ImageButton imageButton3 = this.i;
            if (imageButton3 != null) {
                final byte b6 = 5;
                imageButton3.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b7 = b6;
                        gj30 gj30Var = this.c;
                        switch (b7) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            ImageButton imageButton4 = this.j;
            if (imageButton4 != null) {
                imageButton4.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b7 = b3;
                        gj30 gj30Var = this.c;
                        switch (b7) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            ImageButton imageButton5 = this.k;
            if (imageButton5 != null) {
                final byte b7 = 0;
                imageButton5.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b8 = b7;
                        gj30 gj30Var = this.c;
                        switch (b8) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            ImageButton imageButton6 = this.l;
            if (imageButton6 != null) {
                imageButton6.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Object fctVar;
                        Object fctVar2;
                        byte b8 = b;
                        gj30 gj30Var = this.c;
                        switch (b8) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view2 = gj30Var.n;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            View view = this.o;
            if (view != null) {
                view.setOnClickListener(new View.OnClickListener(this) { // from class: vi30
                    public final /* synthetic */ gj30 c;

                    {
                        this.c = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        Object fctVar;
                        Object fctVar2;
                        byte b8 = b2;
                        gj30 gj30Var = this.c;
                        switch (b8) {
                            case 0:
                                Intent intent = new Intent("android.intent.action.SEND");
                                intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
                                intent.putExtra("android.intent.extra.TEXT", gj30Var.h());
                                Activity activity2 = gj30Var.a;
                                Intent intentCreateChooser = Intent.createChooser(intent, activity2.getString(R.string.userleap_browser_share));
                                try {
                                    ect ectVar = gct.c;
                                    activity2.startActivity(intentCreateChooser);
                                    fctVar = Unit.a;
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                Throwable thB = gct.b(fctVar);
                                if (thB != null) {
                                    gj30Var.d("share", thB);
                                }
                                break;
                            case 1:
                                WebView webView = gj30Var.d;
                                if (webView != null) {
                                    webView.reload();
                                }
                                break;
                            case 2:
                                View view3 = gj30Var.n;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                                WebView webView2 = gj30Var.d;
                                if (webView2 != null) {
                                    String str = gj30Var.D;
                                    if (str == null) {
                                        str = gj30Var.b;
                                    }
                                    webView2.loadUrl(str);
                                }
                                break;
                            case 3:
                                ai3 ai3Var2 = gj30Var.c;
                                if (ai3Var2 != null) {
                                    ai3Var2.dismiss();
                                }
                                break;
                            case 4:
                                Uri uri = Uri.parse(gj30Var.h());
                                uri.getClass();
                                Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
                                intentAddFlags.getClass();
                                try {
                                    ect ectVar3 = gct.c;
                                    gj30Var.a.startActivity(intentAddFlags);
                                    fctVar2 = Unit.a;
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                Throwable thB2 = gct.b(fctVar2);
                                if (thB2 != null) {
                                    gj30Var.d("open in browser", thB2);
                                }
                                break;
                            case 5:
                                WebView webView3 = gj30Var.d;
                                if (webView3 != null) {
                                    webView3.goBack();
                                }
                                break;
                            default:
                                WebView webView4 = gj30Var.d;
                                if (webView4 != null) {
                                    webView4.goForward();
                                }
                                break;
                        }
                    }
                });
            }
            i();
            ai3 ai3Var2 = new ai3(qj6Var2, R.style.userleap_bottom_sheet_dialog_theme);
            ai3Var2.setContentView(viewInflate);
            ai3Var2.setOnKeyListener(new nw6(this, (byte) 1));
            ai3Var2.setOnShowListener(new kh30(ai3Var2, this, b));
            ai3Var2.setOnDismissListener(new nh30(this, b));
            ai3Var2.show();
            this.c = ai3Var2;
            WebView webView = this.d;
            if (webView != null && (viewTreeObserver = webView.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnScrollChangedListener(this.F);
            }
            WebView webView2 = this.d;
            String str = this.b;
            if (webView2 != null) {
                webView2.loadUrl(str);
            }
            si30.c("Opening internal browser for: ".concat(str), null, 0, 6);
        }
    }
}
