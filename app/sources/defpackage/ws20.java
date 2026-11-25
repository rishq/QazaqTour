package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ws20 extends ek20 {
    public final RecyclerView s;

    public ws20(y68 y68Var, View view, RecyclerView recyclerView) {
        super(y68Var, view, 0);
        this.s = recyclerView;
    }

    public static ws20 u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return (ws20) z68.c(layoutInflater, R.layout.waypoint_list_bottom_sheet, viewGroup, false);
    }
}
