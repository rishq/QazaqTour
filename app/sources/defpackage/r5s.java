package defpackage;

import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r5s extends vb3 {
    public final int e;
    public final mnc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5s(long j, int i, mnc mncVar) {
        super(j);
        mncVar.getClass();
        this.e = i;
        this.f = mncVar;
    }

    @Override // defpackage.ub3
    public final void b(dj20 dj20Var, int i) {
        ((qii) dj20Var).getClass();
    }

    @Override // defpackage.ub3
    public final int j() {
        return R.layout.list_item_community_recommended_photos;
    }

    @Override // defpackage.ub3
    public final dj20 l(View view) {
        view.getClass();
        int i = qii.s;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        qii qiiVar = (qii) ek20.c(null, view, R.layout.list_item_community_recommended_photos);
        qiiVar.getClass();
        return qiiVar;
    }

    @Override // defpackage.ub3
    public final void n(o8f o8fVar) {
        this.f.i.a.b(new f95(this.e));
    }
}
