package defpackage;

import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o6c implements ho8 {
    public boolean b;
    public final /* synthetic */ zjs c;
    public final /* synthetic */ RecyclerView d;
    public final /* synthetic */ l8i e;

    public o6c(l8i l8iVar, zjs zjsVar, RecyclerView recyclerView) {
        this.c = zjsVar;
        this.d = recyclerView;
        this.e = l8iVar;
    }

    @Override // defpackage.ho8
    public final void onStart(l8i l8iVar) {
        l8iVar.getClass();
        if (this.b) {
            return;
        }
        StringBuilder sb = new StringBuilder("onStart: adding scroll listener ");
        zjs zjsVar = this.c;
        sb.append(zjsVar);
        Log.d("setOnScrollListener", sb.toString());
        this.d.j(zjsVar);
        this.b = true;
    }

    @Override // defpackage.ho8
    public final void onStop(l8i l8iVar) {
        Log.d("setOnScrollListener", "onStop: removing scroll listener and unregistering lifecycle observer");
        this.d.h0(this.c);
        this.e.getLifecycle().c(this);
    }
}
