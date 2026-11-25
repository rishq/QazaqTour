package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j47 extends BaseAdapter implements Filterable {
    public boolean b;
    public boolean c;
    public Cursor d;
    public int e;
    public h47 f;
    public i47 g;
    public n47 h;

    public abstract void b(View view, Cursor cursor);

    public void c(Cursor cursor) {
        Cursor cursor2 = this.d;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                h47 h47Var = this.f;
                if (h47Var != null) {
                    cursor2.unregisterContentObserver(h47Var);
                }
                i47 i47Var = this.g;
                if (i47Var != null) {
                    cursor2.unregisterDataSetObserver(i47Var);
                }
            }
            this.d = cursor;
            if (cursor != null) {
                h47 h47Var2 = this.f;
                if (h47Var2 != null) {
                    cursor.registerContentObserver(h47Var2);
                }
                i47 i47Var2 = this.g;
                if (i47Var2 != null) {
                    cursor.registerDataSetObserver(i47Var2);
                }
                this.e = cursor.getColumnIndexOrThrow("_id");
                this.b = true;
                notifyDataSetChanged();
            } else {
                this.e = -1;
                this.b = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String f(Cursor cursor);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.b || (cursor = this.d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.b) {
            return null;
        }
        this.d.moveToPosition(i);
        if (view == null) {
            spx spxVar = (spx) this;
            view = spxVar.k.inflate(spxVar.j, viewGroup, false);
        }
        b(view, this.d);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        n47 n47Var = this.h;
        if (n47Var != null) {
            return n47Var;
        }
        n47 n47Var2 = new n47();
        n47Var2.a = this;
        this.h = n47Var2;
        return n47Var2;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.b || (cursor = this.d) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.d;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.b && (cursor = this.d) != null && cursor.moveToPosition(i)) {
            return this.d.getLong(this.e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.b) {
            k530.f("this should only be called when the cursor is valid");
            return null;
        }
        if (!this.d.moveToPosition(i)) {
            k530.f(fbu.f(i, "couldn't move cursor to position "));
            return null;
        }
        if (view == null) {
            spx spxVar = (spx) this;
            view = spxVar.k.inflate(spxVar.i, viewGroup, false);
            view.setTag(new rpx(view));
            ((ImageView) view.findViewById(R.id.edit_query)).setImageResource(spxVar.p);
        }
        b(view, this.d);
        return view;
    }
}
