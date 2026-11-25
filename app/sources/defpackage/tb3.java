package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tb3 extends sjs {
    public final Integer a;
    public final Integer b;
    public final int c;

    public tb3(int i, Integer num, Integer num2) {
        this.a = num;
        this.b = num2;
        this.c = i;
    }

    public static tb3 e(tb3 tb3Var, Integer num, Integer num2, int i, int i2) {
        if ((i2 & 1) != 0) {
            num = tb3Var.a;
        }
        if ((i2 & 2) != 0) {
            num2 = tb3Var.b;
        }
        if ((i2 & 4) != 0) {
            i = tb3Var.c;
        }
        return new tb3(i, num, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb3)) {
            return false;
        }
        tb3 tb3Var = (tb3) obj;
        return Intrinsics.f(this.a, tb3Var.a) && Intrinsics.f(this.b, tb3Var.b) && this.c == tb3Var.c;
    }

    @Override // defpackage.sjs
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, fks fksVar) {
        rect.getClass();
        view.getClass();
        fksVar.getClass();
        int iL = RecyclerView.L(view);
        int iIntValue = this.c;
        if (iL == 0) {
            Integer num = this.a;
            rect.left = num != null ? num.intValue() : iIntValue;
        }
        c adapter = recyclerView.getAdapter();
        if (RecyclerView.L(view) != (adapter != null ? adapter.getItemCount() : 0) - 1) {
            rect.right = iIntValue;
            return;
        }
        Integer num2 = this.b;
        if (num2 != null) {
            iIntValue = num2.intValue();
        }
        rect.right = iIntValue;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BindableHorizontalMarginRecyclerDecorator(startingHorizontalMarginSize=");
        sb.append(this.a);
        sb.append(", endingHorizontalMarginSize=");
        sb.append(this.b);
        sb.append(", horizontalMarginSize=");
        return d6e.q(sb, ")", this.c);
    }
}
