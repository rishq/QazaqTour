package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.model.filter.Filter;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ye9 extends kw2 {
    public final byte g;

    public ye9() {
        super("difficulty_rating", R.string.difficulty);
        this.g = (byte) 4;
    }

    @Override // defpackage.kw2
    public final Filter a(Filter filter, vzc vzcVar) {
        filter.getClass();
        vzcVar.getClass();
        ArrayList arrayListO0 = CollectionsKt.O0(filter.getDifficulties());
        hj30.G(Filter.Difficulty.valueOf(vzcVar.b()), arrayListO0);
        j(Filter.copy$default(filter, null, null, false, null, null, null, null, null, arrayListO0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554175, null));
        return this.c;
    }

    @Override // defpackage.kw2
    public final Filter b(Filter filter) {
        filter.getClass();
        return Filter.copy$default(filter, null, null, false, null, null, null, null, null, y9a.b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33554175, null);
    }

    @Override // defpackage.kw2
    public final List d() {
        return iz4.j(new of9("Easy", R.string.easy), new of9("Moderate", R.string.moderate), new of9("Hard", R.string.hard), new of9("Strenuous", R.string.trail_difficulty_strenuous));
    }

    @Override // defpackage.kw2
    public final boolean f() {
        return false;
    }

    @Override // defpackage.kw2
    public final int g() {
        return this.g;
    }

    @Override // defpackage.kw2
    public final qzc h() {
        return qzc.MULTI_SELECT;
    }

    @Override // defpackage.kw2
    public final g1d i() {
        return g1d.DIFFICULTY;
    }
}
