package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dhz extends ek20 {
    public final ComposeView s;
    public long t;

    public dhz(y68 y68Var, View view, ComposeView composeView) {
        super(y68Var, view, 0);
        this.s = composeView;
    }

    public static dhz u(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        return (dhz) ek20.c(null, view, R.layout.trail_card_composable_layout);
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
