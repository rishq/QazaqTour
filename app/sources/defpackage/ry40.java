package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import io.ktor.http.ContentType;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ry40 extends FrameLayout implements ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnGlobalLayoutListener {
    public final Context b;
    public View c;

    public ry40(Context context) {
        super(context);
        this.b = context;
    }

    public static ry40 a(Context context, View view, fp50 fp50Var) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        Resources resources;
        DisplayMetrics displayMetrics;
        ry40 ry40Var = new ry40(context);
        List list = fp50Var.u;
        boolean zIsEmpty = list.isEmpty();
        Context context2 = ry40Var.b;
        if (!zIsEmpty && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            gp50 gp50Var = (gp50) list.get(0);
            float f = gp50Var.a;
            float f2 = displayMetrics.density;
            ry40Var.setLayoutParams(new FrameLayout.LayoutParams((int) (f * f2), (int) (gp50Var.b * f2)));
        }
        ry40Var.c = view;
        ry40Var.addView(view);
        w5u w5uVar = g470.A.z;
        bq40 bq40Var = new bq40(ry40Var, ry40Var);
        View view2 = (View) ((WeakReference) bq40Var.c).get();
        ViewTreeObserver viewTreeObserver3 = null;
        if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            viewTreeObserver = null;
        }
        if (viewTreeObserver != null) {
            bq40Var.V1(viewTreeObserver);
        }
        aq40 aq40Var = new aq40(ry40Var, ry40Var);
        View view3 = (View) ((WeakReference) aq40Var.c).get();
        if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
            viewTreeObserver3 = viewTreeObserver2;
        }
        if (viewTreeObserver3 != null) {
            aq40Var.V1(viewTreeObserver3);
        }
        JSONObject jSONObject = fp50Var.h0;
        RelativeLayout relativeLayout = new RelativeLayout(context2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject != null) {
            ry40Var.b(jSONObjectOptJSONObject, relativeLayout, 10);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("footer");
        if (jSONObjectOptJSONObject2 != null) {
            ry40Var.b(jSONObjectOptJSONObject2, relativeLayout, 12);
        }
        ry40Var.addView(relativeLayout);
        return ry40Var;
    }

    public final void b(JSONObject jSONObject, RelativeLayout relativeLayout, int i) {
        Context context = this.b;
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        textView.setBackgroundColor(-16777216);
        textView.setGravity(17);
        textView.setText(jSONObject.optString(ContentType.Text.TYPE, ""));
        textView.setTextSize((float) jSONObject.optDouble("text_size", 11.0d));
        double dOptDouble = jSONObject.optDouble("padding", 0.0d);
        ua40 ua40Var = ua40.f;
        sp50 sp50Var = ua40Var.a;
        int iN = sp50.n((int) dOptDouble, context);
        textView.setPadding(0, iN, 0, iN);
        double dOptDouble2 = jSONObject.optDouble("height", 15.0d);
        sp50 sp50Var2 = ua40Var.a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, sp50.n((int) dOptDouble2, context));
        layoutParams.addRule(i);
        relativeLayout.addView(textView, layoutParams);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.c.setY(-iArr[1]);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        this.c.setY(-iArr[1]);
    }
}
