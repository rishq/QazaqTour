package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonDefaultSmall;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bkf extends vb3 {
    public final hkc e;
    public final l8i f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bkf(hkc hkcVar, l8i l8iVar) {
        super(hkcVar.a);
        l8iVar.getClass();
        this.e = hkcVar;
        this.f = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        cjc cjcVar = (cjc) dj20Var;
        cjcVar.getClass();
        TextView textView = cjcVar.x;
        hkc hkcVar = this.e;
        textView.setText(hkcVar.b);
        TextView textView2 = cjcVar.w;
        textView2.setText(hkcVar.c);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        fkc fkcVar = hkcVar.d;
        Function0 function0 = hkcVar.f;
        boolean z = fkcVar instanceof dkc;
        DenaliButtonDefaultSmall denaliButtonDefaultSmall = cjcVar.t;
        ComposeView composeView = cjcVar.u;
        denaliButtonDefaultSmall.setVisibility(8);
        ComposeView composeView2 = cjcVar.s;
        composeView2.setVisibility(doy.c(z));
        if (z) {
            composeView2.setContent(new gh5(true, 836397897, new zw(function0, HttpConstants.CR)));
        } else {
            composeView2.setContent(yqk.c);
        }
        boolean z2 = fkcVar instanceof ekc;
        composeView.setVisibility(doy.c(z2));
        if (z2) {
            composeView.setContent(new gh5(true, 171697320, new pbf(this, (byte) 2)));
        }
        if (z) {
            denaliButtonDefaultSmall.setOnClickListener(new go(this, (byte) 21));
        } else {
            if (z2) {
                return;
            }
            k530.a();
        }
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_cta_header;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        bkf bkfVar = ub3Var instanceof bkf ? (bkf) ub3Var : null;
        return Intrinsics.f(bkfVar != null ? bkfVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = cjc.y;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        cjc cjcVar = (cjc) ek20.c(null, view, R.layout.feed_cta_header);
        s7j.U(cjcVar, this.f);
        return cjcVar;
    }
}
