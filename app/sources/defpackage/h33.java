package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class h33 {
    public final Context a;
    public final WindowManager b;
    public final dr5 c;
    public MotionEvent d;
    public MotionEvent e;
    public long f;
    public boolean g = true;
    public Object h;

    public h33(Context context, dr5 dr5Var) {
        this.a = context;
        this.b = (WindowManager) context.getSystemService("window");
        this.c = dr5Var;
    }

    public abstract boolean a(MotionEvent motionEvent);

    public boolean b(int i) {
        if (this.h == null || !this.g) {
            return false;
        }
        dr5 dr5Var = this.c;
        for (Set<Integer> set : (ArrayList) dr5Var.a) {
            if (set.contains(Integer.valueOf(i))) {
                for (Integer num : set) {
                    num.getClass();
                    for (h33 h33Var : (CopyOnWriteArrayList) dr5Var.b) {
                        if (h33Var instanceof mir) {
                            mir mirVar = (mir) h33Var;
                            if (mirVar.p.contains(num) && mirVar.q) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
