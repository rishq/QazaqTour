package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n7r extends vb3 {
    public static final long f;
    public final l8i e;

    static {
        byte[] bytes = "privacy-preference-loading".getBytes(Charsets.UTF_8);
        bytes.getClass();
        f = UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits();
    }

    public n7r(l8i l8iVar) {
        super(f);
        this.e = l8iVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((m7r) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.privacy_preference_loading;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        return ub3Var instanceof n7r;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = m7r.t;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        m7r m7rVar = (m7r) ek20.c(null, view, R.layout.privacy_preference_loading);
        s7j.U(m7rVar, this.e);
        return m7rVar;
    }
}
