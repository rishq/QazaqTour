package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class z650 implements jf40 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ b750 c;
    public final /* synthetic */ View d;
    public final /* synthetic */ WindowManager e;

    public /* synthetic */ z650(b750 b750Var, View view, WindowManager windowManager) {
        this.c = b750Var;
        this.d = view;
        this.e = windowManager;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [a750] */
    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        byte b = this.b;
        b750 b750Var = this.c;
        switch (b) {
            case 0:
                gt40 gt40Var = (gt40) obj;
                zvz.R("Hide native ad policy validator overlay.");
                gt40Var.K().setVisibility(8);
                if (gt40Var.K().getWindowToken() != null) {
                    this.e.removeView(gt40Var.K());
                }
                gt40Var.destroy();
                ViewTreeObserver viewTreeObserver = this.d.getViewTreeObserver();
                if (b750Var.c != null && viewTreeObserver != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnScrollChangedListener(b750Var.c);
                    break;
                }
                break;
            default:
                final gt40 gt40Var2 = (gt40) obj;
                gt40Var2.W().h = new ne20(b750Var, map, (byte) 16);
                if (map != null) {
                    final View view = this.d;
                    Context context = view.getContext();
                    String str = (String) map.get("validator_width");
                    qa40 qa40Var = xa40.K7;
                    wa40 wa40Var = qb40.d.c;
                    int iB = b750.b(context, ((Integer) wa40Var.a(qa40Var)).intValue(), str);
                    int iB2 = b750.b(context, ((Integer) wa40Var.a(xa40.L7)).intValue(), (String) map.get("validator_height"));
                    int iB3 = b750.b(context, 0, (String) map.get("validator_x"));
                    int iB4 = b750.b(context, 0, (String) map.get("validator_y"));
                    gt40Var2.u0(new cu40(1, iB, iB2));
                    try {
                        gt40Var2.u().getSettings().setUseWideViewPort(((Boolean) wa40Var.a(xa40.M7)).booleanValue());
                        gt40Var2.u().getSettings().setLoadWithOverviewMode(((Boolean) wa40Var.a(xa40.N7)).booleanValue());
                        break;
                    } catch (NullPointerException unused) {
                    }
                    final WindowManager.LayoutParams layoutParamsB = ym40.b();
                    layoutParamsB.x = iB3;
                    layoutParamsB.y = iB4;
                    View viewK = gt40Var2.K();
                    final WindowManager windowManager = this.e;
                    windowManager.updateViewLayout(viewK, layoutParamsB);
                    final String str2 = (String) map.get("orientation");
                    Rect rect = new Rect();
                    if (view.getGlobalVisibleRect(rect)) {
                        final int i = (("1".equals(str2) || "2".equals(str2)) ? rect.bottom : rect.top) - iB4;
                        b750Var.c = new ViewTreeObserver.OnScrollChangedListener() { // from class: a750
                            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                            public final void onScrollChanged() {
                                Rect rect2 = new Rect();
                                if (view.getGlobalVisibleRect(rect2)) {
                                    gt40 gt40Var3 = gt40Var2;
                                    if (gt40Var3.K().getWindowToken() == null) {
                                        return;
                                    }
                                    String str3 = str2;
                                    boolean zEquals = "1".equals(str3);
                                    int i2 = i;
                                    WindowManager.LayoutParams layoutParams = layoutParamsB;
                                    if (zEquals || "2".equals(str3)) {
                                        layoutParams.y = rect2.bottom - i2;
                                    } else {
                                        layoutParams.y = rect2.top - i2;
                                    }
                                    windowManager.updateViewLayout(gt40Var3.K(), layoutParams);
                                }
                            }
                        };
                        ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                        if (viewTreeObserver2 != null && viewTreeObserver2.isAlive()) {
                            viewTreeObserver2.addOnScrollChangedListener(b750Var.c);
                        }
                    }
                    String str3 = (String) map.get("overlay_url");
                    if (!TextUtils.isEmpty(str3)) {
                        gt40Var2.loadUrl(str3);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z650(b750 b750Var, WindowManager windowManager, View view) {
        this.c = b750Var;
        this.e = windowManager;
        this.d = view;
    }
}
