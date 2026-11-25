package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b3y extends View {
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ e3y c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3y(e3y e3yVar, Context context, ViewGroup viewGroup) {
        super(context);
        this.c = e3yVar;
        this.b = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        e3y e3yVar = this.c;
        ArrayList arrayList = e3yVar.b;
        Drawable background = this.b.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (e3yVar.e != color) {
            e3yVar.e = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ukr) arrayList.get(size)).b(color);
            }
        }
    }
}
