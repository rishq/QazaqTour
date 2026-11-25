package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.trail.recordings.TrailDetailsRecordingListFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rgz extends zyd implements nz9 {
    public final z340 k;
    public final List l;
    public final boolean m;
    public final ArrayList n;
    public t60 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rgz(z340 z340Var, List list) {
        super((Fragment) ((Function0) z340Var.c).invoke());
        list.getClass();
        this.k = z340Var;
        this.l = list;
        this.m = true;
        this.n = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.n.size();
    }

    @Override // defpackage.zyd
    public final Fragment i(int i) {
        if (qgz.a[((pgz) this.n.get(i)).ordinal()] != 1) {
            k530.a();
            return null;
        }
        t60 t60Var = this.o;
        v30 v30Var = t60Var != null ? new v30(t60Var.f.b) : null;
        this.k.getClass();
        dbu dbuVar = TrailDetailsRecordingListFragment.H;
        long j = v30Var != null ? v30Var.a : 0L;
        ezz ezzVar = ezz.TrailDetailsActivitiesTab;
        dbuVar.getClass();
        return dbu.g(j, 10, ezzVar, this.m);
    }
}
