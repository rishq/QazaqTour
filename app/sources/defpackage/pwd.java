package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pwd extends r {
    public final /* synthetic */ y b;

    public pwd(y yVar) {
        this.b = yVar;
    }

    @Override // androidx.fragment.app.r
    public final Fragment a(String str) {
        return Fragment.instantiate(this.b.x.c, str, null);
    }
}
