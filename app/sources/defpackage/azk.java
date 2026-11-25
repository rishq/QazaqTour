package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class azk extends BaseAdapter {
    public final dzk b;
    public int c = -1;
    public boolean d;
    public final boolean e;
    public final LayoutInflater f;
    public final int g;

    public azk(dzk dzkVar, LayoutInflater layoutInflater, boolean z, int i) {
        this.e = z;
        this.f = layoutInflater;
        this.b = dzkVar;
        this.g = i;
        a();
    }

    public final void a() {
        dzk dzkVar = this.b;
        ozk ozkVar = dzkVar.v;
        if (ozkVar != null) {
            dzkVar.k();
            ArrayList arrayList = dzkVar.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ozk) arrayList.get(i)) == ozkVar) {
                    this.c = i;
                    return;
                }
            }
        }
        this.c = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ozk getItem(int i) {
        ArrayList arrayListN;
        boolean z = this.e;
        dzk dzkVar = this.b;
        if (z) {
            dzkVar.k();
            arrayListN = dzkVar.j;
        } else {
            arrayListN = dzkVar.n();
        }
        int i2 = this.c;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ozk) arrayListN.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListN;
        boolean z = this.e;
        dzk dzkVar = this.b;
        if (z) {
            dzkVar.k();
            arrayListN = dzkVar.j;
        } else {
            arrayListN = dzkVar.n();
        }
        return this.c < 0 ? arrayListN.size() : arrayListN.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f.inflate(this.g, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.b.o() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        m0l m0lVar = (m0l) view;
        if (this.d) {
            listMenuItemView.setForceShowIcon(true);
        }
        m0lVar.b(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
