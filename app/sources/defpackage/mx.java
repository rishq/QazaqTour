package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mx implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView b;
    public final /* synthetic */ qx c;
    public final /* synthetic */ nx d;

    public mx(nx nxVar, AlertController$RecycleListView alertController$RecycleListView, qx qxVar) {
        this.d = nxVar;
        this.b = alertController$RecycleListView;
        this.c = qxVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        nx nxVar = this.d;
        boolean[] zArr = nxVar.s;
        AlertController$RecycleListView alertController$RecycleListView = this.b;
        if (zArr != null) {
            zArr[i] = alertController$RecycleListView.isItemChecked(i);
        }
        nxVar.w.onClick(this.c.b, i, alertController$RecycleListView.isItemChecked(i));
    }
}
