package com.qazaqtour.infra.ui.utilities.recyclerView;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e;
import defpackage.fks;
import defpackage.nbo;
import defpackage.sce;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/qazaqtour/infra/ui/utilities/recyclerView/PreloadLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "infra-ui-utilities"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PreloadLinearLayoutManager extends LinearLayoutManager {
    public final nbo F;
    public int G;

    public PreloadLinearLayoutManager(Context context) {
        super(context, 1, false);
        this.F = nbo.a(this, this.q);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.e
    public final void s(int i, int i2, fks fksVar, sce sceVar) {
        fksVar.getClass();
        super.s(i, i2, fksVar, sceVar);
        if (this.q != 0) {
            i = i2;
        }
        if (G() == 0 || i == 0) {
            return;
        }
        int i3 = i > 0 ? 1 : -1;
        View viewF = F(i3 == -1 ? 0 : G() - 1);
        if (viewF == null) {
            return;
        }
        int iO = e.O(viewF) + i3;
        nbo nboVar = this.F;
        if (nboVar == null || i3 != 1) {
            return;
        }
        int iB = nboVar.b(viewF) - nboVar.g();
        int i4 = iO + this.G + 1;
        for (int i5 = iO + 1; i5 < i4; i5++) {
            if (i5 >= 0 && i5 < fksVar.b()) {
                sceVar.b(i5, Math.max(0, iB));
            }
        }
    }
}
