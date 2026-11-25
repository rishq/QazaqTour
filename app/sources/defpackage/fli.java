package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fli extends BaseAdapter {
    public int b = -1;
    public final /* synthetic */ gli c;

    public fli(gli gliVar) {
        this.c = gliVar;
        a();
    }

    public final void a() {
        dzk dzkVar = this.c.d;
        ozk ozkVar = dzkVar.v;
        if (ozkVar != null) {
            dzkVar.k();
            ArrayList arrayList = dzkVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ozk) arrayList.get(i)) == ozkVar) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ozk getItem(int i) {
        dzk dzkVar = this.c.d;
        dzkVar.k();
        ArrayList arrayList = dzkVar.j;
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ozk) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        dzk dzkVar = this.c.d;
        dzkVar.k();
        int size = dzkVar.j.size();
        return this.b < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.c.c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((m0l) view).b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
