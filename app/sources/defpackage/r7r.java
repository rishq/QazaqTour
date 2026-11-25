package defpackage;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.service.privacy.a;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7r extends vb3 {
    public final q7r e;
    public final l8i f;
    public final wyp g;

    public r7r(q7r q7rVar, l8i l8iVar, wyp wypVar) {
        super(q7rVar.e.getLevelId());
        this.e = q7rVar;
        this.f = l8iVar;
        this.g = wypVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        o7r o7rVar = (o7r) dj20Var;
        o7rVar.getClass();
        AppCompatRadioButton appCompatRadioButton = o7rVar.w;
        q7r q7rVar = this.e;
        appCompatRadioButton.setChecked(q7rVar.c);
        o7rVar.x.setText(q7rVar.a);
        o7rVar.s.setText(q7rVar.b);
        o7rVar.t.setVisibility(doy.c(q7rVar.d));
        o7rVar.u.setOnClickListener(new edq(this, (byte) 8));
        appCompatRadioButton.setOnClickListener(new edq(o7rVar, (byte) 9));
        AppCompatImageView appCompatImageView = o7rVar.v;
        appCompatImageView.getClass();
        a aVar = q7rVar.e;
        Resources resources = o7rVar.d.getResources();
        resources.getClass();
        dqc.a(appCompatImageView, aVar, resources);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_preference_option;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        r7r r7rVar = ub3Var instanceof r7r ? (r7r) ub3Var : null;
        return Intrinsics.f(r7rVar != null ? r7rVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = o7r.y;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        o7r o7rVar = (o7r) ek20.c(null, view, R.layout.privacy_preference_option);
        s7j.U(o7rVar, this.f);
        return o7rVar;
    }
}
