package defpackage;

import android.content.Context;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cg20 extends vb3 {
    public float e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public cg20(Context context, int i) {
        this(context.getResources().getDimension(i));
        context.getClass();
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        dg20 dg20Var = (dg20) dj20Var;
        dg20Var.getClass();
        dg20Var.t = Float.valueOf(this.e);
        synchronized (dg20Var) {
            dg20Var.u |= 1;
        }
        dg20Var.m(18);
        dg20Var.p();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.vertical_spacing_item;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = dg20.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        dg20 dg20Var = (dg20) ek20.c(null, view, R.layout.vertical_spacing_item);
        dg20Var.getClass();
        return dg20Var;
    }

    public cg20(float f) {
        super(UUID.randomUUID().getLeastSignificantBits());
        this.e = f;
    }
}
