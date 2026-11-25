package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.ListFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bm1 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bm1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        View selectedView;
        int selectedItemPosition;
        long selectedItemId;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                dm1 dm1Var = (dm1) obj;
                AppCompatSpinner appCompatSpinner = dm1Var.G;
                appCompatSpinner.setSelection(i);
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i, dm1Var.D.getItemId(i));
                }
                dm1Var.dismiss();
                break;
            case 1:
                ((ListFragment) obj).onListItemClick((ListView) adapterView, view, i, j);
                break;
            case 2:
                clk clkVar = (clk) obj;
                tmi tmiVar = clkVar.f;
                if (i < 0) {
                    item = !tmiVar.z.isShowing() ? null : tmiVar.d.getSelectedItem();
                } else {
                    item = clkVar.getAdapter().getItem(i);
                }
                clkVar.b(item);
                AdapterView.OnItemClickListener onItemClickListener = clkVar.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        selectedView = tmiVar.z.isShowing() ? tmiVar.d.getSelectedView() : null;
                        selectedItemPosition = !tmiVar.z.isShowing() ? -1 : tmiVar.d.getSelectedItemPosition();
                        selectedItemId = !tmiVar.z.isShowing() ? Long.MIN_VALUE : tmiVar.d.getSelectedItemId();
                    } else {
                        selectedView = view;
                        selectedItemPosition = i;
                        selectedItemId = j;
                    }
                    onItemClickListener.onItemClick(tmiVar.d, selectedView, selectedItemPosition, selectedItemId);
                }
                tmiVar.dismiss();
                break;
            default:
                ((SearchView) obj).n(i);
                break;
        }
    }
}
