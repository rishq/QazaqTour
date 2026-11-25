package defpackage;

import android.app.Activity;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.alltrails.alltrails.R;
import com.userleap.internal.ui.SprigNestedScrollView;
import java.lang.ref.WeakReference;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oi30 {
    public final WeakReference a;
    public boolean b;
    public ai3 c;
    public ViewGroup d;
    public View e;
    public SprigNestedScrollView f;
    public ph30 g;
    public View h;
    public Rect i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public WeakReference n;
    public qh30 o;
    public final Handler p = new Handler(Looper.getMainLooper());
    public int q;
    public int r;
    public int s;
    public View t;

    public oi30(Activity activity) {
        this.a = new WeakReference(activity);
    }

    public static void d(Integer num) {
        String strH = num != null ? d6e.h(num.intValue() + 1, "document.body.style.setProperty('min-height','", "px','important');(function(){\n    var bg = 'white';\n    var el = document.querySelector('.ul-card__container--mobile');\n    if(el){\n        var computed = getComputedStyle(el).background;\n        if(computed && computed !== 'none'){\n            bg = computed;\n        }\n    }\n    document.body.style.setProperty('background', bg, 'important');\n})();") : "document.body.style.removeProperty('min-height');(function(){\n    var bg = 'white';\n    var el = document.querySelector('.ul-card__container--mobile');\n    if(el){\n        var computed = getComputedStyle(el).background;\n        if(computed && computed !== 'none'){\n            bg = computed;\n        }\n    }\n    document.body.style.setProperty('background', bg, 'important');\n})();";
        zk30.b.getClass();
        zk30.u().a(strH, null);
    }

    public final void a(float f) {
        WeakReference weakReference = this.n;
        FrameLayout frameLayout = weakReference != null ? (FrameLayout) weakReference.get() : null;
        zk30.b.getClass();
        if (zk30.c == null) {
            if (frameLayout == null) {
                return;
            }
            frameLayout.setTranslationY(f);
            return;
        }
        ViewParent parent = frameLayout != null ? frameLayout.getParent() : null;
        CoordinatorLayout coordinatorLayout = parent instanceof CoordinatorLayout ? (CoordinatorLayout) parent : null;
        if (coordinatorLayout != null) {
            coordinatorLayout.setTranslationY(f);
            si30 si30Var = si30.a;
            si30.c("Applied translation to CoordinatorLayout: " + f, ezw.DEBUG, 0, 4);
            return;
        }
        if (frameLayout != null) {
            frameLayout.setTranslationY(f);
        }
        si30 si30Var2 = si30.a;
        si30.c("Applied translation to BottomSheet (no CoordinatorLayout): " + f, ezw.DEBUG, 0, 4);
    }

    public final void b(int i) {
        Activity activityH = h();
        if (activityH == null) {
            return;
        }
        String strE = fbu.e((int) (i / activityH.getResources().getDisplayMetrics().density), this.q, "if(window.updateCloseButtonPosition){window.updateCloseButtonPosition(", ",", ");}");
        zk30.b.getClass();
        zk30.u().a(strE, null);
    }

    public final void c(FrameLayout frameLayout, Rect rect, SprigNestedScrollView sprigNestedScrollView, Activity activity, int i, int i2, int i3) {
        int i4;
        int i5;
        float f = activity.getResources().getDisplayMetrics().density;
        int height = frameLayout != null ? frameLayout.getHeight() : 0;
        int height2 = sprigNestedScrollView.getHeight();
        si30 si30Var = si30.a;
        StringBuilder sbS = d6e.s(height, height2, "Pre-adjustment state: sheetHeight=", ", scrollViewHeight=", ", textRect=");
        sbS.append(rect);
        sbS.append(", screenHeight=");
        sbS.append(i2);
        sbS.append(", keyboardTop=");
        h18.o(i, i3, ", keyboardHeight=", ", density=", sbS);
        sbS.append(f);
        String string = sbS.toString();
        ezw ezwVar = ezw.DEBUG;
        si30.c(string, ezwVar, 0, 4);
        if (height < 100) {
            si30.c(d6e.h(height, "Skipping adjustment - bottom sheet not yet laid out (sheetHeight=", " < 100)"), ezwVar, 0, 4);
            return;
        }
        int i6 = rect.bottom;
        if (i6 <= 0 || i6 > 10000) {
            si30.c(fbu.f(i6, "Skipping adjustment - textRect.bottom out of bounds: "), ezw.ERROR, 0, 4);
            return;
        }
        int i7 = (int) (i6 * f);
        int scrollY = sprigNestedScrollView.getScrollY();
        int i8 = i7 - scrollY;
        View view = sprigNestedScrollView;
        int top = 0;
        while (view != null && !view.equals(frameLayout)) {
            top = view.getTop() + top;
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        int i9 = top + i8;
        int iG = g();
        int i10 = (i2 - height) - iG;
        int i11 = i10 + i9;
        si30 si30Var2 = si30.a;
        StringBuilder sbS2 = d6e.s(i7, scrollY, "Calculation values: textFieldBottomInWebViewPx=", ", scrollOffset=", ", textFieldBottomInScrollView=");
        h18.o(i8, top, ", scrollViewOffsetFromSheetTop=", ", textFieldBottomFromSheetTop=", sbS2);
        h18.o(i9, iG, ", defaultTranslation=", ", sheetTopAtDefault=", sbS2);
        sbS2.append(i10);
        sbS2.append(", textFieldBottomOnScreenAtDefault=");
        sbS2.append(i11);
        String string2 = sbS2.toString();
        ezw ezwVar2 = ezw.DEBUG;
        si30.c(string2, ezwVar2, 0, 4);
        boolean z = i11 > i;
        StringBuilder sbS3 = d6e.s(i11, i, "Keyboard adjustment calculation: textFieldBottomOnScreenAtDefault=", ", keyboardTop=", ", sheetHeight=");
        h18.o(height, i2, ", screenHeight=", ", defaultTranslation=", sbS3);
        sbS3.append(iG);
        sbS3.append(", needsAdjustment=");
        sbS3.append(z);
        si30.c(sbS3.toString(), ezwVar2, 0, 4);
        if (i11 <= i) {
            si30.c("No adjustment needed - text field visible above keyboard", ezwVar2, 0, 4);
            zk30.b.getClass();
            if (zk30.c != null) {
                a(0.0f);
            } else if (frameLayout != null) {
                frameLayout.setTranslationY(-iG);
            }
            this.q = 0;
            SprigNestedScrollView sprigNestedScrollView2 = this.f;
            if (sprigNestedScrollView2 != null) {
                b(sprigNestedScrollView2.getScrollY());
                return;
            }
            return;
        }
        int i12 = (int) (24.0f * f);
        int i13 = (i11 - i) + i12;
        int iH = tsi.H(activity);
        int i14 = (i2 - i3) - iH;
        int i15 = i13 > i14 ? i14 : i13;
        if (i15 < 0) {
            i15 = 0;
        }
        boolean z2 = i13 > i14;
        StringBuilder sbS4 = d6e.s(i12, i13, "Adjustment calculation: padding=", ", neededAdjustment=", ", statusBarHeight=");
        h18.o(iH, i14, ", maxAdjustment=", ", cappedAdjustment=", sbS4);
        sbS4.append(i15);
        sbS4.append(", wasCapped=");
        sbS4.append(z2);
        si30.c(sbS4.toString(), ezwVar2, 0, 4);
        if (i15 > i2) {
            si30.c(fbu.e(i15, i2, "cappedAdjustment (", ") > screenHeight (", "). Something is wrong with the calculation. Skipping adjustment."), ezw.ERROR, 0, 4);
            return;
        }
        int i16 = i3;
        if (i15 > i16) {
            si30.c(fbu.e(i15, i16, "cappedAdjustment (", ") > keyboardHeight (", "). Clamping to keyboardHeight."), ezwVar2, 0, 4);
        } else {
            i16 = i15;
        }
        Configuration configuration = activity.getResources().getConfiguration();
        configuration.getClass();
        float f2 = (configuration.orientation != 2 || configuration.smallestScreenWidthDp >= 600) ? 0.85f : 1.0f;
        int i17 = (int) (i2 * f2);
        if (i16 > i17) {
            String strQ = d6e.q(d6e.s(i16, (int) (f2 * 100.0f), "cappedAdjustment (", ") > ", "% of screen ("), "). Clamping to maxReasonableAdjustment.", i17);
            i4 = 4;
            i5 = 0;
            si30.c(strQ, ezwVar2, 0, 4);
            i16 = i17;
        } else {
            i4 = 4;
            i5 = 0;
        }
        StringBuilder sbS5 = d6e.s(i13, i14, "Keyboard adjustment applied: neededAdjustment=", ", maxAdjustment=", ", finalAdjustment=");
        sbS5.append(i16);
        sbS5.append(", statusBarHeight=");
        sbS5.append(iH);
        si30.c(sbS5.toString(), ezwVar2, i5, i4);
        float f3 = i16;
        a(-f3);
        this.q = (int) (f3 / f);
        SprigNestedScrollView sprigNestedScrollView3 = this.f;
        if (sprigNestedScrollView3 != null) {
            b(sprigNestedScrollView3.getScrollY());
        }
    }

    public final void e() {
        SprigNestedScrollView sprigNestedScrollView;
        WeakReference weakReference;
        Activity activity;
        int i;
        Activity activity2;
        Activity activityH = h();
        if (activityH == null) {
            return;
        }
        zk30.b.getClass();
        boolean zQ = zk30.q(activityH);
        lzw lzwVar = zk30.f;
        if (lzwVar != null) {
            if (lzwVar == lzw.UNSPECIFIED) {
                WeakReference weakReference2 = zk30.k;
                if (weakReference2 != null && (activity2 = (Activity) weakReference2.get()) != null) {
                    MutableContextWrapper mutableContextWrapper = zk30.i;
                    if (mutableContextWrapper == null) {
                        Intrinsics.l("webViewContextWrapper");
                        throw null;
                    }
                    mutableContextWrapper.setBaseContext(activity2);
                }
            } else if (zk30.i != null && (weakReference = zk30.k) != null && (activity = (Activity) weakReference.get()) != null) {
                int i2 = uk30.b[lzwVar.ordinal()];
                if (i2 == 1) {
                    i = 32;
                } else if (i2 == 2) {
                    i = 16;
                } else if (i2 != 3) {
                    k530.a();
                    return;
                }
                Configuration configuration = new Configuration(activity.getResources().getConfiguration());
                configuration.uiMode = i | (configuration.uiMode & (-49));
                MutableContextWrapper mutableContextWrapper2 = zk30.i;
                if (mutableContextWrapper2 == null) {
                    Intrinsics.l("webViewContextWrapper");
                    throw null;
                }
                mutableContextWrapper2.setBaseContext(activity.createConfigurationContext(configuration));
            }
        }
        zk30.u().a(ndx.c("\n        (function(){\n            document.documentElement.style.setProperty('color-scheme', '" + (zQ ? "dark" : "light") + "', 'important');\n            var tag = document.getElementById('sprig-dark-overrides');\n            if (!tag) {\n                tag = document.createElement('style');\n                tag.id = 'sprig-dark-overrides';\n                document.head.appendChild(tag);\n            }\n            tag.media = '" + (zQ ? "all" : "not all") + "';\n            // Every dark block, not just the first: the themes arrive across several sheets, and\n            // more can be injected after the survey is shown. Order is preserved so the cascade\n            // still resolves the way it did in place.\n            var moved = '';\n            for (var i = 0; i < document.styleSheets.length; i++) {\n                try {\n                    var rules = document.styleSheets[i].cssRules;\n                    if (!rules) continue;\n                    var sheetCss = '';\n                    for (var j = rules.length - 1; j >= 0; j--) {\n                        if (rules[j].type === 4 && rules[j].media &&\n                            rules[j].media.mediaText.indexOf('prefers-color-scheme') !== -1 &&\n                            rules[j].media.mediaText.indexOf('dark') !== -1) {\n                            var css = '';\n                            var inner = rules[j].cssRules;\n                            for (var k = 0; k < inner.length; k++) { css += inner[k].cssText + '\\n'; }\n                            document.styleSheets[i].deleteRule(j);\n                            sheetCss = css + sheetCss;\n                        }\n                    }\n                    moved += sheetCss;\n                } catch(e) {}\n            }\n            if (moved) { tag.textContent += moved; }\n        })();\n        "), null);
        Integer num = zk30.s;
        if (num == null || !Intrinsics.f(zk30.r.get(num), "conversational") || (sprigNestedScrollView = this.f) == null) {
            return;
        }
        sprigNestedScrollView.setBackgroundColor(zQ ? -16777216 : -1);
    }

    public final void f() {
        qh30 qh30Var = this.o;
        if (qh30Var != null) {
            this.p.removeCallbacks(qh30Var);
            this.o = null;
        }
    }

    public final int g() {
        Activity activityH = h();
        if (activityH == null) {
            zk30.b.getClass();
            return zk30.t();
        }
        Configuration configuration = activityH.getResources().getConfiguration();
        configuration.getClass();
        if (configuration.orientation == 2 && configuration.smallestScreenWidthDp < 600) {
            return 0;
        }
        zk30.b.getClass();
        return Math.max(zk30.t(), this.s);
    }

    public final Activity h() {
        return (Activity) this.a.get();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002d  */
    public final void i() {
        View viewFindViewWithTag;
        Unit unit;
        Window window;
        Activity activityH = h();
        View decorView = (activityH == null || (window = activityH.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        View view = this.t;
        if (view != null) {
            if (viewGroup != null) {
                try {
                    viewGroup.removeView(view);
                    unit = Unit.a;
                } catch (Exception unused) {
                    unit = Unit.a;
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                if (viewGroup != null) {
                    viewGroup.removeView(viewFindViewWithTag);
                    Unit unit2 = Unit.a;
                }
            }
        } else if (viewGroup != null && (viewFindViewWithTag = viewGroup.findViewWithTag("sprig_manual_scrim")) != null) {
            try {
                viewGroup.removeView(viewFindViewWithTag);
            } catch (Exception unused2) {
            }
            Unit unit3 = Unit.a;
        }
        this.t = null;
        si30 si30Var = si30.a;
        si30.c("Manual scrim removed from DecorView", ezw.DEBUG, 0, 4);
    }

    public final boolean j() {
        ai3 ai3Var = this.c;
        return ai3Var != null && ai3Var.isShowing();
    }

    public final void k(Rect rect) {
        FrameLayout frameLayout;
        Window window;
        if (!Intrinsics.f(Looper.myLooper(), Looper.getMainLooper())) {
            this.p.post(new w0v(this, rect, (byte) 28));
            return;
        }
        si30 si30Var = si30.a;
        si30.c("onTextFieldFocused called with rect=" + rect + " (on main thread)", ezw.DEBUG, 0, 4);
        this.i = rect;
        si30.c("Text field focused: " + rect, null, 0, 6);
        zk30.b.getClass();
        Integer num = zk30.c;
        if (num == null) {
            if (this.j) {
                WeakReference weakReference = this.n;
                FrameLayout frameLayout2 = weakReference != null ? (FrameLayout) weakReference.get() : null;
                SprigNestedScrollView sprigNestedScrollView = this.f;
                Activity activityH = h();
                if (frameLayout2 == null || sprigNestedScrollView == null || activityH == null) {
                    return;
                }
                f();
                si30.c("Re-triggering keyboard adjustment with new textFieldRect", null, 0, 6);
                c(frameLayout2, rect, sprigNestedScrollView, activityH, this.k, this.l, this.m);
                return;
            }
            return;
        }
        Activity activityH2 = h();
        if (activityH2 == null) {
            return;
        }
        WeakReference weakReference2 = this.n;
        if (weakReference2 == null || (frameLayout = (FrameLayout) weakReference2.get()) == null) {
            ai3 ai3Var = this.c;
            View viewFindViewById = (ai3Var == null || (window = ai3Var.getWindow()) == null) ? null : window.findViewById(R.id.design_bottom_sheet);
            FrameLayout frameLayout3 = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
            if (frameLayout3 == null) {
                return;
            } else {
                frameLayout = frameLayout3;
            }
        }
        SprigNestedScrollView sprigNestedScrollView2 = this.f;
        if (sprigNestedScrollView2 == null) {
            return;
        }
        float f = activityH2.getResources().getDisplayMetrics().density;
        int i = activityH2.getResources().getDisplayMetrics().heightPixels;
        int iIntValue = (int) (num.intValue() * f);
        int i2 = i - iIntValue;
        this.j = true;
        this.k = i2;
        this.l = i;
        this.m = iIntValue;
        si30.c("Using keyboard height override: " + num + " (" + iIntValue + "px)", ezw.INFO, 0, 4);
        c(frameLayout, rect, sprigNestedScrollView2, activityH2, i2, i, iIntValue);
    }

    public final void l() {
        SprigNestedScrollView sprigNestedScrollView;
        Window window;
        Window window2;
        Activity activityH = h();
        if (activityH == null) {
            return;
        }
        ai3 ai3Var = this.c;
        if (ai3Var == null || !ai3Var.isShowing()) {
            zk30.b.getClass();
            zk30.i(activityH);
            e();
            d(null);
            try {
                DisplayMetrics displayMetrics = activityH.getResources().getDisplayMetrics();
                int iE = (int) (((int) ((k.m(activityH) ? k.e(activityH) : (displayMetrics.heightPixels - tsi.H(activityH)) - g()) * (k.m(activityH) ? 1.0f : 0.95f))) / displayMetrics.density);
                this.r = iE;
                zk30.u().c(iE);
            } catch (UninitializedPropertyAccessException unused) {
            }
            byte b = 0;
            try {
                try {
                    zk30.b.getClass();
                    zk30.u();
                    nl30 nl30VarU = zk30.u();
                    si30 si30Var = si30.a;
                    int contentHeight = nl30VarU.getContentHeight();
                    int height = nl30VarU.getHeight();
                    ViewParent parent = nl30VarU.getParent();
                    String simpleName = parent != null ? parent.getClass().getSimpleName() : null;
                    si30.c("Showing survey sheet - webView.contentHeight=" + contentHeight + ", webView.height=" + height + ", webView.parent=" + simpleName + ", activeSurveyId=" + zk30.s, null, 0, 6);
                } catch (UninitializedPropertyAccessException unused2) {
                    si30 si30Var2 = si30.a;
                    si30.c("Showing survey sheet but webView not initialized!", ezw.ERROR, 0, 4);
                }
            } catch (Exception e) {
                si30 si30Var3 = si30.a;
                si30.c(rr4.l("Error checking webView state: ", e.getMessage()), ezw.ERROR, 0, 4);
            }
            qj6 qj6Var = new qj6(activityH, R.style.userleap_theme);
            View viewInflate = LayoutInflater.from(qj6Var).inflate(R.layout.userleap_fragment_webview, (ViewGroup) null, false);
            this.e = viewInflate;
            this.f = viewInflate instanceof SprigNestedScrollView ? (SprigNestedScrollView) viewInflate : null;
            this.d = (ViewGroup) viewInflate.findViewById(R.id.survey_web_view);
            Activity activityH2 = h();
            if (activityH2 != null) {
                int iE2 = k.e(activityH2) - ((int) (20.0f * activityH2.getResources().getDisplayMetrics().density));
                if (!k.m(activityH2)) {
                    zk30.b.getClass();
                    iE2 -= zk30.t();
                }
                boolean z = viewInflate instanceof SprigNestedScrollView;
                SprigNestedScrollView sprigNestedScrollView2 = z ? (SprigNestedScrollView) viewInflate : null;
                if (sprigNestedScrollView2 != null) {
                    sprigNestedScrollView2.setMaxHeight(iE2);
                }
                float f = activityH2.getResources().getDisplayMetrics().density * 6.0f;
                viewInflate.setClipToOutline(true);
                viewInflate.setOutlineProvider(new ii30(f));
                SprigNestedScrollView sprigNestedScrollView3 = z ? (SprigNestedScrollView) viewInflate : null;
                if (sprigNestedScrollView3 != null) {
                    sprigNestedScrollView3.setOnScrollChangeListener(new oh30(this));
                }
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    zk30 zk30Var = zk30.b;
                    zb10 zb10Var = new zb10(this, (byte) 11);
                    zk30Var.getClass();
                    if (zk30.h != null) {
                        zk30.s().removeCallbacks(zk30.N);
                        boolean z2 = zk30.u().getParent() != null;
                        ViewParent parent2 = zk30.u().getParent();
                        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                        if (viewGroup2 != null) {
                            si30.c(d6e.B("Removing ", tos.a.b(nl30.class).A(), " from old parent during view recreation"), null, 0, 6);
                            viewGroup2.removeView(zk30.u());
                        }
                        zk30.u().setLayoutParams(new RelativeLayout.LayoutParams(-1, 1));
                        zk30.u().setFilterTouchesWhenObscured(true);
                        viewGroup.setFilterTouchesWhenObscured(true);
                        viewGroup.addView(zk30.u());
                        viewGroup.postDelayed(new ovx(viewGroup, (byte) 12), 50L);
                        if (z2) {
                            zk30.u().post(new n((byte) 23));
                        }
                    } else {
                        si30.c("WebView not initialized when onViewCreated called - dismissing dialog", ezw.ERROR, 0, 4);
                        zb10Var.invoke();
                    }
                    viewGroup.post(new w0v(viewInflate, this, (byte) 26));
                }
            }
            ai3 ai3Var2 = new ai3(qj6Var, R.style.userleap_bottom_sheet_dialog_theme);
            ai3Var2.setContentView(viewInflate);
            zk30.b.getClass();
            if (zk30.c != null && (window2 = ai3Var2.getWindow()) != null) {
                window2.setSoftInputMode(48);
            }
            ai3Var2.setOnShowListener(new kh30(ai3Var2, this, b));
            ai3Var2.setOnDismissListener(new nh30(this, b));
            ai3Var2.show();
            this.c = ai3Var2;
            Activity activityH3 = h();
            if (activityH3 != null) {
                View decorView = activityH3.getWindow().getDecorView();
                ViewGroup viewGroup3 = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                if (viewGroup3 != null) {
                    i();
                    View view = new View(activityH3);
                    view.setTag("sprig_manual_scrim");
                    view.setBackgroundColor(1711276032);
                    view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    view.setClickable(false);
                    view.setFocusable(false);
                    viewGroup3.addView(view);
                    this.t = view;
                    si30.c(d6e.h(Build.VERSION.SDK_INT, "Manual scrim added to DecorView (API ", ")"), ezw.DEBUG, 0, 4);
                }
            }
            ai3 ai3Var3 = this.c;
            if (ai3Var3 != null && (window = ai3Var3.getWindow()) != null) {
                pi30 pi30Var = pi30.b;
                pi30.d(window);
                pi30.h.add(new WeakReference(window));
            }
            if (this.r <= 0 || (sprigNestedScrollView = this.f) == null) {
                return;
            }
            sprigNestedScrollView.postDelayed(new w0v(activityH, this, (byte) 27), 500L);
        }
    }
}
