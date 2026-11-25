package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class aku extends kw2 {
    public aku() {
        super("saved_and_completed", R.string.filter_header_label_saved_and_completed);
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getTrailSavedAndCompleted());
        hj30.G(Filter.TrailSavedAndCompleted.valueOf(vzcVar.b()), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, false, false, 33521663, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, false, false, 33521663, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new bku("Saved", R.string.filter_option_label_saved), new bku("NotSaved", R.string.filter_option_label_not_saved), new bku("Completed", R.string.trail_completion_completed), new bku("NotCompleted", R.string.trail_completion_not_completed));
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final int g() {
        return this.d.size();
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.MULTI_SELECT;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.SAVED_AND_COMPLETED;
    }
}
