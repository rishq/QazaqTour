package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hu10 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ UserDetailsFragment c;

    public /* synthetic */ hu10(UserDetailsFragment userDetailsFragment, byte b) {
        this.b = b;
        this.c = userDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Resources.Theme theme;
        byte b = this.b;
        UserDetailsFragment userDetailsFragment = this.c;
        switch (b) {
            case 0:
                wvh wvhVar = userDetailsFragment.h;
                if (wvhVar != null) {
                    return (ldr) wvhVar.get();
                }
                Intrinsics.l("lazyProfileNavigator");
                throw null;
            case 1:
                e6x e6xVar = userDetailsFragment.r;
                Boolean bool = Boolean.FALSE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                return Unit.a;
            case 2:
                el20 el20Var = userDetailsFragment.b;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                kmu kmuVar = UserDetailsFragment.z;
                jx10 jx10VarB0 = userDetailsFragment.b0();
                jx10VarB0.H.b(new kv10(jx10VarB0.d.i, (byte) 0));
                return Unit.a;
            case 4:
                kmu kmuVar2 = UserDetailsFragment.z;
                jx10 jx10VarB1 = userDetailsFragment.b0();
                cl20 cl20Var = jx10VarB1.H;
                jx10VarB1.d.getClass();
                cl20Var.b(new lw5((byte) 6));
                return Unit.a;
            default:
                kmu kmuVar3 = UserDetailsFragment.z;
                TypedValue typedValue = new TypedValue();
                Context context = userDetailsFragment.getContext();
                if (context != null && (theme = context.getTheme()) != null) {
                    theme.resolveAttribute(R.attr.denaliColorBackgroundPrimary, typedValue, true);
                }
                return Integer.valueOf(typedValue.data);
        }
    }
}
