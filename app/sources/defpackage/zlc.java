package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.service.feed.models.a;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zlc extends vb3 {
    public final zoc e;
    public final l8i f;
    public final sb60 g;
    public final a h;
    public final int i;
    public final wic j;
    public final af0 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlc(long j, zoc zocVar, l8i l8iVar, sb60 sb60Var, a aVar, int i, wic wicVar, af0 af0Var) {
        super(j);
        l8iVar.getClass();
        wicVar.getClass();
        af0Var.getClass();
        this.e = zocVar;
        this.f = l8iVar;
        this.g = sb60Var;
        this.h = aVar;
        this.i = i;
        this.j = wicVar;
        this.k = af0Var;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ylc ylcVar = (ylc) dj20Var;
        ylcVar.getClass();
        ylcVar.w = this.e;
        synchronized (ylcVar) {
            ylcVar.x |= 1;
        }
        ylcVar.m(21);
        ylcVar.p();
        ArrayList arrayList = this.e.c;
        int i2 = 0;
        for (Object obj : iz4.j(ylcVar.s, ylcVar.v, ylcVar.u)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            ImageView imageView = (ImageView) obj;
            yoc yocVar = (yoc) CollectionsKt.W(i2, arrayList);
            if (yocVar != null) {
                imageView.getClass();
                oy2.R(imageView, new String[]{yocVar.a}, null, null, null, null, null, null, null, null, null, 4094);
            } else {
                imageView.setImageDrawable(null);
            }
            i2 = i3;
        }
        ylcVar.t.setOnClickListener(new go(this, (byte) 16));
    }

    @Override // defpackage.ub3
    public final Object f(ub3 ub3Var) {
        ub3Var.getClass();
        return Unit.a;
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.feed_multi_photo;
    }

    @Override // defpackage.ub3
    public final boolean k(ub3 ub3Var) {
        ub3Var.getClass();
        zlc zlcVar = ub3Var instanceof zlc ? (zlc) ub3Var : null;
        return Intrinsics.f(zlcVar != null ? zlcVar.e : null, this.e);
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = ylc.y;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        ylc ylcVar = (ylc) ek20.c(null, view, R.layout.feed_multi_photo);
        s7j.U(ylcVar, this.f);
        return ylcVar;
    }
}
