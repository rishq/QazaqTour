package defpackage;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n47 extends Filter {
    public j47 a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return this.a.f((Cursor) obj);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    @Override // android.widget.Filter
    public final Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorK;
        spx spxVar = (spx) this.a;
        SearchView searchView = spxVar.l;
        String string = charSequence == null ? "" : charSequence.toString();
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                cursorK = spxVar.k(spxVar.m, string);
                if (cursorK != null) {
                    cursorK.getCount();
                } else {
                    cursorK = null;
                }
            } catch (RuntimeException e) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e);
            }
        } else {
            cursorK = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorK != null) {
            filterResults.count = cursorK.getCount();
            filterResults.values = cursorK;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        j47 j47Var = this.a;
        Cursor cursor = j47Var.d;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        j47Var.c((Cursor) obj);
    }
}
