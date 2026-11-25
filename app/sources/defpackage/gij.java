package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.maps.MapView;
import com.mapbox.maps.plugin.logo.generated.LogoSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gij implements mm20 {
    public final Function1 b = ja1.C;
    public fij c;
    public LogoSettings d;

    public gij() {
        Unit unit = Unit.a;
        this.d = new LogoSettings(4.0f, 4.0f, 4.0f, 4.0f, 8388691, true);
    }

    @Override // defpackage.mm20
    public final void b(View view) {
        view.getClass();
        fij fijVar = view instanceof fij ? (fij) view : null;
        if (fijVar != null) {
            this.c = fijVar;
        } else {
            k530.l("The provided view needs to implement LogoContract.LogoView");
        }
    }

    @Override // defpackage.mm20
    public final View i(MapView mapView, AttributeSet attributeSet, float f) {
        Context context = mapView.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, zvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(97, true);
            int i = typedArrayObtainStyledAttributes.getInt(98, 8388691);
            float f2 = f * 4.0f;
            float dimension = typedArrayObtainStyledAttributes.getDimension(100, f2);
            float dimension2 = typedArrayObtainStyledAttributes.getDimension(102, f2);
            float dimension3 = typedArrayObtainStyledAttributes.getDimension(101, f2);
            float dimension4 = typedArrayObtainStyledAttributes.getDimension(99, f2);
            Unit unit = Unit.a;
            LogoSettings logoSettings = new LogoSettings(dimension, dimension2, dimension3, dimension4, i, z);
            typedArrayObtainStyledAttributes.recycle();
            this.d = logoSettings;
            Context context2 = mapView.getContext();
            context2.getClass();
            Object objInvoke = this.b.invoke(context2);
            ((fij) objInvoke).getClass();
            return (View) objInvoke;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.d9k
    public final void initialize() {
        fij fijVar = this.c;
        if (fijVar == null) {
            Intrinsics.l("logoView");
            throw null;
        }
        LogoSettings logoSettings = this.d;
        int i = (int) logoSettings.d;
        int i2 = (int) logoSettings.e;
        int i3 = (int) logoSettings.f;
        int i4 = (int) logoSettings.g;
        ViewGroup.LayoutParams layoutParams = fijVar.getLayoutParams();
        layoutParams.getClass();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.setMargins(i, i2, i3, i4);
        layoutParams2.setMarginStart(i);
        layoutParams2.setMarginEnd(i3);
        fij fijVar2 = this.c;
        if (fijVar2 == null) {
            Intrinsics.l("logoView");
            throw null;
        }
        fijVar2.setLogoGravity(this.d.c);
        fij fijVar3 = this.c;
        if (fijVar3 == null) {
            Intrinsics.l("logoView");
            throw null;
        }
        fijVar3.setLogoEnabled(this.d.b);
        fij fijVar4 = this.c;
        if (fijVar4 != null) {
            fijVar4.requestLayout();
        } else {
            Intrinsics.l("logoView");
            throw null;
        }
    }

    @Override // defpackage.d9k
    public final void c() {
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
    }
}
