package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.alltrails.alltrails.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hut extends ViewGroup {
    public final byte b;
    public final ArrayList c;
    public final ArrayList d;
    public final k930 e;
    public int f;

    public hut(Context context) {
        super(context);
        this.b = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.d = arrayList2;
        this.e = new k930((byte) 18);
        setClipChildren(false);
        iut iutVar = new iut(context);
        addView(iutVar);
        arrayList.add(iutVar);
        arrayList2.add(iutVar);
        this.f = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
