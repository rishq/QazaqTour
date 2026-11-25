package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.WebSettings;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import io.ktor.http.LinkHeader;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class m030 extends Dialog {
    public static volatile int n;
    public String b;
    public String c;
    public h030 d;
    public l030 e;
    public ProgressDialog f;
    public ImageView g;
    public FrameLayout h;
    public final j030 i;
    public boolean j;
    public boolean k;
    public boolean l;
    public WindowManager.LayoutParams m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m030(q qVar, String str, Bundle bundle, eij eijVar, h030 h030Var) {
        Uri uriK;
        super(qVar, n);
        roy.m();
        this.c = "fbconnect://success";
        bundle = bundle == null ? new Bundle() : bundle;
        qVar.getClass();
        String str2 = qVar.getPackageManager().hasSystemFeature("android.hardware.type.pc") ? "fbconnect://chrome_os_success" : "fbconnect://success";
        this.c = str2;
        bundle.putString("redirect_uri", str2);
        bundle.putString("display", "touch");
        bundle.putString("client_id", y8c.b());
        bundle.putString("sdk", String.format(Locale.ROOT, "android-%s", Arrays.copyOf(new Object[]{"15.0.2"}, 1)));
        this.d = h030Var;
        if (str.equals("share") && bundle.containsKey(LinkHeader.Parameters.Media)) {
            this.i = new j030(this, str, bundle);
            return;
        }
        if (k030.a[eijVar.ordinal()] == 1) {
            uriK = bb20.k(e78.B(), "oauth/authorize", bundle);
        } else {
            uriK = bb20.k(e78.z(), y8c.d() + "/dialog/" + ((Object) str), bundle);
        }
        this.b = uriK.toString();
    }

    public static int a(int i, int i2, int i3, float f) {
        double d;
        int i4 = (int) (i / f);
        if (i4 <= i2) {
            d = 1.0d;
        } else {
            d = i4 >= i3 ? 0.5d : ((((double) (i3 - i4)) / ((double) (i3 - i2))) * 0.5d) + 0.5d;
        }
        return (int) (((double) i) * d);
    }

    public static final void b(q qVar) {
        if (qVar == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = qVar.getPackageManager().getApplicationInfo(qVar.getPackageName(), 128);
            if ((applicationInfo == null ? null : applicationInfo.metaData) != null && n == 0) {
                int i = applicationInfo.metaData.getInt("com.facebook.sdk.WebDialogTheme");
                if (i == 0) {
                    i = R.style.com_facebook_activity_theme;
                }
                n = i;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public Bundle c(String str) {
        Uri uri = Uri.parse(str);
        Bundle bundleR0 = bb20.r0(uri.getQuery());
        bundleR0.putAll(bb20.r0(uri.getFragment()));
        return bundleR0;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.d == null || this.j) {
            return;
        }
        e(new FacebookOperationCanceledException());
    }

    public final void d() {
        Object systemService = getContext().getSystemService("window");
        if (systemService == null) {
            k530.j("null cannot be cast to non-null type android.view.WindowManager");
            return;
        }
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        int i3 = i < i2 ? i : i2;
        if (i < i2) {
            i = i2;
        }
        int iMin = Math.min(a(i3, 480, 800, displayMetrics.density), displayMetrics.widthPixels);
        int iMin2 = Math.min(a(i, 800, 1280, displayMetrics.density), displayMetrics.heightPixels);
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setLayout(iMin, iMin2);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ProgressDialog progressDialog;
        l030 l030Var = this.e;
        if (l030Var != null) {
            l030Var.stopLoading();
        }
        if (!this.k && (progressDialog = this.f) != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        super.dismiss();
    }

    public final void e(Exception exc) {
        if (this.d == null || this.j) {
            return;
        }
        this.j = true;
        FacebookException facebookException = exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc);
        h030 h030Var = this.d;
        if (h030Var != null) {
            h030Var.h(null, facebookException);
        }
        dismiss();
    }

    public final void f(int i) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        l030 l030Var = new l030(getContext());
        this.e = l030Var;
        l030Var.setVerticalScrollBarEnabled(false);
        l030 l030Var2 = this.e;
        if (l030Var2 != null) {
            l030Var2.setHorizontalScrollBarEnabled(false);
        }
        l030 l030Var3 = this.e;
        if (l030Var3 != null) {
            l030Var3.setWebViewClient(new od4(this, (byte) 2));
        }
        l030 l030Var4 = this.e;
        WebSettings settings = l030Var4 == null ? null : l030Var4.getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
        }
        l030 l030Var5 = this.e;
        if (l030Var5 != null) {
            String str = this.b;
            if (str == null) {
                k530.f("Required value was null.");
                return;
            }
            l030Var5.loadUrl(str);
        }
        l030 l030Var6 = this.e;
        if (l030Var6 != null) {
            l030Var6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        l030 l030Var7 = this.e;
        if (l030Var7 != null) {
            l030Var7.setVisibility(4);
        }
        l030 l030Var8 = this.e;
        WebSettings settings2 = l030Var8 == null ? null : l030Var8.getSettings();
        if (settings2 != null) {
            settings2.setSavePassword(false);
        }
        l030 l030Var9 = this.e;
        WebSettings settings3 = l030Var9 != null ? l030Var9.getSettings() : null;
        if (settings3 != null) {
            settings3.setSaveFormData(false);
        }
        l030 l030Var10 = this.e;
        if (l030Var10 != null) {
            l030Var10.setFocusable(true);
        }
        l030 l030Var11 = this.e;
        if (l030Var11 != null) {
            l030Var11.setFocusableInTouchMode(true);
        }
        l030 l030Var12 = this.e;
        if (l030Var12 != null) {
            l030Var12.setOnTouchListener(new nk3((byte) 2));
        }
        linearLayout.setPadding(i, i, i, i);
        linearLayout.addView(this.e);
        linearLayout.setBackgroundColor(-872415232);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            return;
        }
        frameLayout.addView(linearLayout);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams attributes;
        this.k = false;
        Context context = getContext();
        context.getClass();
        context.getClass();
        AutofillManager autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class);
        if (autofillManager != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled() && (layoutParams = this.m) != null) {
            if ((layoutParams == null ? null : layoutParams.token) == null) {
                if (layoutParams != null) {
                    Activity ownerActivity = getOwnerActivity();
                    Window window = ownerActivity == null ? null : ownerActivity.getWindow();
                    layoutParams.token = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                }
                WindowManager.LayoutParams layoutParams2 = this.m;
                Intrinsics.j(layoutParams2 != null ? layoutParams2.token : null, "Set token on onAttachedToWindow(): ");
                y8c y8cVar = y8c.a;
            }
        }
        super.onAttachedToWindow();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ProgressDialog progressDialog = new ProgressDialog(getContext());
        this.f = progressDialog;
        progressDialog.requestWindowFeature(1);
        ProgressDialog progressDialog2 = this.f;
        if (progressDialog2 != null) {
            progressDialog2.setMessage(getContext().getString(R.string.com_facebook_loading));
        }
        ProgressDialog progressDialog3 = this.f;
        if (progressDialog3 != null) {
            progressDialog3.setCanceledOnTouchOutside(false);
        }
        ProgressDialog progressDialog4 = this.f;
        if (progressDialog4 != null) {
            progressDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: g030
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    this.b.cancel();
                }
            });
        }
        requestWindowFeature(1);
        this.h = new FrameLayout(getContext());
        d();
        Window window = getWindow();
        if (window != null) {
            window.setGravity(17);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(16);
        }
        ImageView imageView = new ImageView(getContext());
        this.g = imageView;
        imageView.setOnClickListener(new edq(this, (byte) 26));
        Drawable drawable = getContext().getResources().getDrawable(2131231020);
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        if (this.b != null) {
            ImageView imageView4 = this.g;
            if (imageView4 == null) {
                k530.f("Required value was null.");
                return;
            }
            f((imageView4.getDrawable().getIntrinsicWidth() / 2) + 1);
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            frameLayout.addView(this.g, new ViewGroup.LayoutParams(-2, -2));
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            setContentView(frameLayout2);
        } else {
            k530.f("Required value was null.");
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.k = true;
        super.onDetachedFromWindow();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        keyEvent.getClass();
        if (i == 4) {
            l030 l030Var = this.e;
            if (l030Var != null && Intrinsics.f(Boolean.valueOf(l030Var.canGoBack()), Boolean.TRUE)) {
                l030 l030Var2 = this.e;
                if (l030Var2 == null) {
                    return true;
                }
                l030Var2.goBack();
                return true;
            }
            cancel();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        j030 j030Var = this.i;
        if (j030Var != null) {
            if ((j030Var == null ? null : j030Var.getStatus()) == AsyncTask.Status.PENDING) {
                if (j030Var != null) {
                    j030Var.execute(new Void[0]);
                }
                ProgressDialog progressDialog = this.f;
                if (progressDialog == null) {
                    return;
                }
                progressDialog.show();
                return;
            }
        }
        d();
    }

    @Override // android.app.Dialog
    public final void onStop() {
        j030 j030Var = this.i;
        if (j030Var != null) {
            j030Var.cancel(true);
            ProgressDialog progressDialog = this.f;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
        }
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        layoutParams.getClass();
        if (layoutParams.token == null) {
            this.m = layoutParams;
        }
        super.onWindowAttributesChanged(layoutParams);
    }
}
