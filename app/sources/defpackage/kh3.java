package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kh3 {
    public int a;
    public boolean b;
    public final v31 c = new v31(this, (byte) 3);
    public final /* synthetic */ BottomSheetBehavior d;

    public kh3(BottomSheetBehavior bottomSheetBehavior) {
        this.d = bottomSheetBehavior;
    }

    public final void a(int i) {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        WeakReference weakReference = bottomSheetBehavior.R;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.a = i;
        if (this.b) {
            return;
        }
        View view = (View) bottomSheetBehavior.R.get();
        WeakHashMap weakHashMap = tj20.a;
        view.postOnAnimation(this.c);
        this.b = true;
    }
}
