package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a8 {
    public final Object a;

    public /* synthetic */ a8(Object obj) {
        this.a = obj;
    }

    public static a8 a(int i, int i2, int i3) {
        return new a8(AccessibilityNodeInfo.CollectionInfo.obtain(i, i2, false, i3));
    }

    public static a8 b(int i, int i2, int i3, int i4, boolean z) {
        return new a8(AccessibilityNodeInfo.CollectionItemInfo.obtain(i, i2, i3, i4, false, z));
    }
}
