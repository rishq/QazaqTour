package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.MaterialCalendar;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class glk extends LinearLayoutManager {
    public final /* synthetic */ int F;
    public final /* synthetic */ MaterialCalendar G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glk(MaterialCalendar materialCalendar, Context context, int i, int i2) {
        super(context, i, false);
        this.G = materialCalendar;
        this.F = i2;
    }

    @Override // androidx.recyclerview.widget.e
    public final void I0(RecyclerView recyclerView, int i) {
        nnw nnwVar = new nnw(recyclerView.getContext());
        nnwVar.a = i;
        J0(nnwVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void L0(fks fksVar, int[] iArr) {
        MaterialCalendar materialCalendar = this.G;
        RecyclerView recyclerView = materialCalendar.j;
        if (this.F == 0) {
            iArr[0] = recyclerView.getWidth();
            iArr[1] = materialCalendar.j.getWidth();
        } else {
            iArr[0] = recyclerView.getHeight();
            iArr[1] = materialCalendar.j.getHeight();
        }
    }
}
