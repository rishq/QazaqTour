package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l6r extends vb3 {
    public static final long h;
    public final k6r e;
    public final l8i f;
    public final xyp g;

    static {
        byte[] bytes = "privacy-preference-action".getBytes(Charsets.UTF_8);
        bytes.getClass();
        h = UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits();
    }

    public l6r(k6r k6rVar, l8i l8iVar, xyp xypVar) {
        super(h);
        this.e = k6rVar;
        this.f = l8iVar;
        this.g = xypVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        j6r j6rVar = (j6r) dj20Var;
        j6rVar.getClass();
        j6rVar.t = this.e;
        synchronized (j6rVar) {
            j6rVar.u |= 1;
        }
        j6rVar.m(21);
        j6rVar.p();
        j6rVar.s.setOnClickListener(new edq(this, (byte) 7));
        j6rVar.s.setClickable(this.e.b);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_preference_action;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof l6r;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = j6r.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        j6r j6rVar = (j6r) ek20.c(null, view, R.layout.privacy_preference_action);
        s7j.U(j6rVar, this.f);
        return j6rVar;
    }
}
