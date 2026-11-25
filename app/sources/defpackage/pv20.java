package defpackage;

import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pv20 implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pv20(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                int iCompare = ((lsw) obj3).compare(obj, obj2);
                return iCompare != 0 ? iCompare : Integer.valueOf(((it20) obj).d).compareTo(Integer.valueOf(((it20) obj2).d));
            case 1:
                ForegroundColorSpan foregroundColorSpan = (ForegroundColorSpan) obj2;
                Spanned spanned = (Spanned) obj3;
                ForegroundColorSpan foregroundColorSpan2 = (ForegroundColorSpan) obj;
                return Integer.valueOf(spanned.getSpanEnd(foregroundColorSpan) - spanned.getSpanStart(foregroundColorSpan)).compareTo(Integer.valueOf(spanned.getSpanEnd(foregroundColorSpan2) - spanned.getSpanStart(foregroundColorSpan2)));
            default:
                HashMap map = u170.a;
                t170 t170Var = (t170) obj3;
                return t170Var.a(obj2) - t170Var.a(obj);
        }
    }
}
