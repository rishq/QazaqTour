package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.c9j;
import defpackage.czk;
import defpackage.dzk;
import defpackage.n0l;
import defpackage.ozk;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ExpandedMenuView extends ListView implements czk, n0l, AdapterView.OnItemClickListener {
    public static final int[] c = {R.attr.background, R.attr.divider};
    public dzk b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        c9j c9jVarQ = c9j.q(context, attributeSet, c, R.attr.listViewStyle);
        TypedArray typedArray = (TypedArray) c9jVarQ.d;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c9jVarQ.m(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c9jVarQ.m(1));
        }
        c9jVarQ.u();
    }

    @Override // defpackage.n0l
    public final void a(dzk dzkVar) {
        this.b = dzkVar;
    }

    @Override // defpackage.czk
    public final boolean c(ozk ozkVar) {
        return this.b.s(ozkVar, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        c((ozk) getAdapter().getItem(i));
    }
}
