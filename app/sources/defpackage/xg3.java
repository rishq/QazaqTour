package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xg3 implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public xg3(egc egcVar, uyd uydVar) {
        this.b = (byte) 1;
        this.c = uydVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                throw null;
            case 1:
                view.removeOnLayoutChangeListener(this);
                egc.E((uyd) obj);
                return;
            case 2:
                TextView textView = (TextView) obj;
                if (textView.getHeight() != 0) {
                    textView.setMaxLines(textView.getHeight() / textView.getLineHeight());
                    textView.removeOnLayoutChangeListener(this);
                    return;
                }
                return;
            case 3:
                SearchView searchView = (SearchView) obj;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.q;
                View view2 = searchView.y;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.s.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean z = searchView.getLayoutDirection() == 1;
                    int dimensionPixelSize = searchView.O ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    int i9 = rect.left;
                    searchAutoComplete.setDropDownHorizontalOffset(z ? -i9 : paddingLeft - (i9 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
                    return;
                }
                return;
            default:
                RecyclerView recyclerView = ((jew) obj).b.w;
                e layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    boolean z2 = recyclerView.computeVerticalScrollRange() > linearLayoutManager.p;
                    if (linearLayoutManager.w != z2) {
                        recyclerView.post(new m62(linearLayoutManager, z2, (byte) 1));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ xg3(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
