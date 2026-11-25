package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bc2 extends ArrayAdapter {
    public final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc2(Context context, List list) {
        super(context, R.layout.mapbox_attribution_list_item, list);
        this.b = list;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        viewGroup.getClass();
        View view2 = super.getView(i, view, viewGroup);
        view2.getClass();
        wb2 wb2Var = (wb2) this.b.get(i);
        TextView textView = (TextView) view2.findViewById(android.R.id.text1);
        textView.setTextColor(wb2Var.b.length() == 0 ? -7829368 : textView.getContext().getColor(R.color.mapbox_blue));
        textView.setText(wb2Var.a);
        return view2;
    }
}
