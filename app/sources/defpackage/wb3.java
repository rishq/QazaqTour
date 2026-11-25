package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wb3 extends sjs {
    public final Integer a;
    public final Integer b;

    public wb3(Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
    }

    public static wb3 e(wb3 wb3Var, Integer num, Integer num2, int i) {
        if ((i & 1) != 0) {
            num = wb3Var.a;
        }
        if ((i & 2) != 0) {
            num2 = wb3Var.b;
        }
        return new wb3(num, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb3)) {
            return false;
        }
        wb3 wb3Var = (wb3) obj;
        return Intrinsics.f(this.a, wb3Var.a) && Intrinsics.f(this.b, wb3Var.b);
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        rect.getClass();
        view.getClass();
        fksVar.getClass();
        if (RecyclerView.L(view) == 0) {
            Integer num = this.a;
            rect.top = num != null ? num.intValue() : 0;
        }
        c adapter = recyclerView.getAdapter();
        if (RecyclerView.L(view) != (adapter != null ? adapter.getItemCount() : 0) - 1) {
            rect.bottom = 0;
        } else {
            Integer num2 = this.b;
            rect.bottom = num2 != null ? num2.intValue() : 0;
        }
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return Integer.hashCode(0) + ((iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31);
    }

    public final String toString() {
        return "BindableVerticalMarginRecyclerDecorator(startingVerticalMarginSize=" + this.a + ", endingVerticalMarginSize=" + this.b + ", verticalMarginSize=0)";
    }
}
