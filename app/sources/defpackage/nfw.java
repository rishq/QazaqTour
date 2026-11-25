package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nfw extends vb3 {
    public static final /* synthetic */ int i = 0;
    public final int e;
    public final ipc f;
    public final mnc g;
    public final a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfw(int i2, ipc ipcVar, mnc mncVar, a aVar) {
        super(ipcVar.b);
        mncVar.getClass();
        this.e = i2;
        this.f = ipcVar;
        this.g = mncVar;
        this.h = aVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i2) {
        String str;
        tmc tmcVar = (tmc) dj20Var;
        tmcVar.getClass();
        umc umcVar = (umc) tmcVar;
        umcVar.u = new u16(this, (byte) 1);
        synchronized (umcVar) {
            umcVar.x |= 1;
        }
        umcVar.m(7);
        umcVar.p();
        hpc hpcVar = (hpc) CollectionsKt.W(0, this.f.c);
        if (hpcVar == null || (str = hpcVar.f) == null) {
            str = "";
        }
        ImageView imageView = tmcVar.s;
        imageView.getClass();
        oy2.R(imageView, new String[]{str}, null, null, null, null, null, null, null, null, null, 4094);
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_photo_item;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        nfw nfwVar = ub3Var instanceof nfw ? (nfw) ub3Var : null;
        return Intrinsics.f(nfwVar != null ? nfwVar.f : null, this.f);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i2 = tmc.v;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        tmc tmcVar = (tmc) ek20.c(null, view, R.layout.feed_photo_item);
        tmcVar.getClass();
        return tmcVar;
    }
}
