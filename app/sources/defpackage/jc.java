package defpackage;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.a;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jc extends zzk {
    public final /* synthetic */ byte l = 1;
    public final /* synthetic */ a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(a aVar, Context context, sgx sgxVar, View view) {
        super(context, sgxVar, view, false, R.attr.actionOverflowMenuStyle, 0);
        this.m = aVar;
        if ((sgxVar.A.x & 32) != 32) {
            View view2 = aVar.k;
            this.e = view2 == null ? (View) aVar.i : view2;
        }
        s0f s0fVar = aVar.y;
        this.h = s0fVar;
        xzk xzkVar = this.i;
        if (xzkVar != null) {
            xzkVar.g(s0fVar);
        }
    }

    @Override // defpackage.zzk
    public final void d() {
        byte b = this.l;
        a aVar = this.m;
        switch (b) {
            case 0:
                aVar.v = null;
                aVar.z = 0;
                super.d();
                break;
            default:
                dzk dzkVar = aVar.d;
                if (dzkVar != null) {
                    dzkVar.c(true);
                }
                aVar.u = null;
                super.d();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc(a aVar, Context context, dzk dzkVar, View view) {
        super(context, dzkVar, view, true, R.attr.actionOverflowMenuStyle, 0);
        this.m = aVar;
        this.f = 8388613;
        s0f s0fVar = aVar.y;
        this.h = s0fVar;
        xzk xzkVar = this.i;
        if (xzkVar != null) {
            xzkVar.g(s0fVar);
        }
    }
}
