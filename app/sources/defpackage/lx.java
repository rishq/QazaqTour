package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lx implements AdapterView.OnItemClickListener {
    public final /* synthetic */ qx b;
    public final /* synthetic */ nx c;

    public lx(nx nxVar, qx qxVar) {
        this.c = nxVar;
        this.b = qxVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        nx nxVar = this.c;
        DialogInterface.OnClickListener onClickListener = nxVar.q;
        qx qxVar = this.b;
        onClickListener.onClick(qxVar.b, i);
        if (nxVar.u) {
            return;
        }
        qxVar.b.dismiss();
    }
}
