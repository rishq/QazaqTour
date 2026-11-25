package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class er20 extends fi3 {
    public final li3 b;
    public final rgw c;
    public final v2y d;

    public er20(mi3 mi3Var, ViewGroup viewGroup, l8i l8iVar) {
        super(viewGroup);
        mi3Var.getClass();
        this.b = (li3) mi3Var;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i = rgw.A;
        rgw rgwVar = (rgw) z68.c(layoutInflaterFrom, R.layout.single_waypoint_bottom_sheet, viewGroup, false);
        rgwVar.s(l8iVar);
        rgwVar.u.setOnClickListener(new edq(this, (byte) 25));
        this.c = rgwVar;
        this.d = myh.b(new xp10(viewGroup, this, (byte) 6));
    }

    @Override // defpackage.fi3
    public final muu a() {
        return (muu) this.d.getValue();
    }
}
