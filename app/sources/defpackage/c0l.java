package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c0l extends ut9 {
    public final byte n;
    public final byte o;
    public nzk p;
    public ozk q;

    public c0l(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.n = (byte) 21;
            this.o = (byte) 22;
        } else {
            this.n = (byte) 22;
            this.o = (byte) 21;
        }
    }

    @Override // defpackage.ut9, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        azk azkVar;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.p != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                azkVar = (azk) headerViewListAdapter.getWrappedAdapter();
            } else {
                azkVar = (azk) adapter;
                headersCount = 0;
            }
            ozk ozkVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= azkVar.getCount()) ? null : azkVar.getItem(i);
            ozk ozkVar = this.q;
            if (ozkVar != ozkVarB) {
                dzk dzkVar = azkVar.b;
                if (ozkVar != null) {
                    this.p.e(dzkVar, ozkVar);
                }
                this.q = ozkVarB;
                if (ozkVarB != null) {
                    this.p.l(dzkVar, ozkVarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.n) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.o) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (azk) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (azk) adapter).b.c(false);
        return true;
    }

    public void setHoverListener(nzk nzkVar) {
        this.p = nzkVar;
    }

    @Override // defpackage.ut9, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
