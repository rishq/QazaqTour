package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alltrails.alltrails.R;
import com.mapbox.maps.MapView;
import com.mapbox.maps.geofencing.MapGeofencingConsent;
import com.mapbox.maps.plugin.attribution.generated.AttributionSettings;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.OnClickBytecodeEntrypoint;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hc2 implements View.OnClickListener, mm20, n8i {
    public final Function1 b = ja1.l;
    public kc2 c;
    public uoj d;
    public cc2 e;
    public AttributionSettings f;

    public hc2() {
        ic2 ic2Var = new ic2();
        ic2Var.a = true;
        ic2Var.b = Color.parseColor("#FF1E8CAB");
        ic2Var.c = 8388691;
        ic2Var.d = 92.0f;
        ic2Var.e = 4.0f;
        ic2Var.f = 4.0f;
        ic2Var.g = 4.0f;
        ic2Var.h = true;
        Unit unit = Unit.a;
        this.f = new AttributionSettings(ic2Var.a, ic2Var.b, ic2Var.c, ic2Var.d, ic2Var.e, ic2Var.f, ic2Var.g, ic2Var.h);
    }

    @Override // defpackage.mm20
    public final void b(View view) {
        view.getClass();
        kc2 kc2Var = view instanceof kc2 ? (kc2) view : null;
        if (kc2Var == null) {
            k530.l("The provided view needs to implement AttributionView");
        } else {
            this.c = kc2Var;
            kc2Var.setViewOnClickListener(this);
        }
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.d = (uoj) ((v2y) xs2Var.f).getValue();
    }

    @Override // defpackage.mm20
    public final View i(MapView mapView, AttributeSet attributeSet, float f) {
        Context context = mapView.getContext();
        context.getClass();
        byte b = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            AttributionSettings attributionSettingsB = jq6.b(new xb2(typedArrayObtainStyledAttributes, f, b));
            typedArrayObtainStyledAttributes.recycle();
            this.f = attributionSettingsB;
            Context context2 = mapView.getContext();
            context2.getClass();
            this.e = new cc2(context2);
            Context context3 = mapView.getContext();
            context3.getClass();
            return (View) this.b.invoke(context3);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.d9k
    public final void initialize() {
        kc2 kc2Var = this.c;
        if (kc2Var == null) {
            Intrinsics.l("attributionView");
            throw null;
        }
        kc2Var.setGravity(this.f.d);
        kc2 kc2Var2 = this.c;
        if (kc2Var2 == null) {
            Intrinsics.l("attributionView");
            throw null;
        }
        kc2Var2.setEnable(this.f.b);
        kc2 kc2Var3 = this.c;
        if (kc2Var3 == null) {
            Intrinsics.l("attributionView");
            throw null;
        }
        kc2Var3.setIconColor(this.f.c);
        kc2 kc2Var4 = this.c;
        if (kc2Var4 == null) {
            Intrinsics.l("attributionView");
            throw null;
        }
        AttributionSettings attributionSettings = this.f;
        int i = (int) attributionSettings.e;
        int i2 = (int) attributionSettings.f;
        int i3 = (int) attributionSettings.g;
        int i4 = (int) attributionSettings.h;
        ViewGroup.LayoutParams layoutParams = kc2Var4.getLayoutParams();
        layoutParams.getClass();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(i, i2, i3, i4);
        layoutParams2.setMarginStart(i);
        layoutParams2.setMarginEnd(i3);
        kc2 kc2Var5 = this.c;
        if (kc2Var5 != null) {
            kc2Var5.requestLayout();
        } else {
            Intrinsics.l("attributionView");
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OnClickBytecodeEntrypoint.onClick(view);
        if (this.f.i) {
            cc2 cc2Var = this.e;
            if (cc2Var == null) {
                Intrinsics.l("dialogManager");
                throw null;
            }
            uoj uojVar = this.d;
            if (uojVar == null) {
                Intrinsics.l("mapAttributionDelegate");
                throw null;
            }
            Context context = cc2Var.b;
            cc2Var.g = uojVar;
            cc2Var.h = uojVar.b;
            MapGeofencingConsent mapGeofencingConsent = uojVar.c;
            cc2Var.i = mapGeofencingConsent;
            cc2Var.c = uojVar.b(context, new gc2(mapGeofencingConsent != null ? mapGeofencingConsent.shouldShowConsent() : false, 31));
            if (context instanceof Activity ? ((Activity) context).isFinishing() : false) {
                return;
            }
            List list = cc2Var.c;
            if (list == null) {
                Intrinsics.l("attributionList");
                throw null;
            }
            rx rxVarA = cc2Var.a();
            rxVarA.i(R.string.mapbox_attributionsDialogTitle);
            rxVarA.a(new bc2(context, list), cc2Var);
            cc2Var.d = rxVarA.j();
        }
    }

    @Override // defpackage.n8i
    public final void onStop() {
        cc2 cc2Var = this.e;
        if (cc2Var == null) {
            Intrinsics.l("dialogManager");
            throw null;
        }
        sx sxVar = cc2Var.d;
        if (sxVar != null) {
            if (!sxVar.isShowing()) {
                sxVar = null;
            }
            if (sxVar != null) {
                sxVar.dismiss();
            }
        }
        sx sxVar2 = cc2Var.e;
        if (sxVar2 != null) {
            if (!sxVar2.isShowing()) {
                sxVar2 = null;
            }
            if (sxVar2 != null) {
                sxVar2.dismiss();
            }
        }
        sx sxVar3 = cc2Var.f;
        if (sxVar3 != null) {
            sx sxVar4 = sxVar3.isShowing() ? sxVar3 : null;
            if (sxVar4 != null) {
                sxVar4.dismiss();
            }
        }
    }

    @Override // defpackage.d9k
    public final void c() {
    }

    @Override // defpackage.n8i
    public final void onStart() {
    }
}
