package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l430 extends WindowInsetsAnimation$Callback {
    public final bi4 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public l430(bi4 bi4Var) {
        super(bi4Var.c);
        this.d = new HashMap();
        this.a = bi4Var;
    }

    public final o430 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        o430 o430Var = (o430) map.get(windowInsetsAnimation);
        if (o430Var != null) {
            return o430Var;
        }
        o430 o430Var2 = new o430(0, null, 0L);
        o430Var2.a = new m430(windowInsetsAnimation);
        map.put(windowInsetsAnimation, o430Var2);
        return o430Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.f(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.g(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            o430 o430VarA = a(windowInsetsAnimation);
            o430VarA.a.e(windowInsetsAnimation.getFraction());
            this.c.add(o430VarA);
        }
        return this.a.h(i530.h(windowInsets, null), this.b).g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        z930 z930VarI = this.a.i(a(windowInsetsAnimation), new z930(bounds));
        z930VarI.getClass();
        k430.c();
        return k430.a(((zng) z930VarI.c).e(), ((zng) z930VarI.d).e());
    }
}
