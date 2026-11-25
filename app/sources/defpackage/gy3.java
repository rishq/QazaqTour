package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import androidx.viewpager2.widget.ViewPager2;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gy3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gy3(ViewPager2 viewPager2, w5z w5zVar, int i) {
        this.b = (byte) 5;
        this.c = viewPager2;
        this.e = w5zVar;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        int i = this.d;
        Object obj = this.e;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((p14) obj2).c(i, (kx50) obj);
                break;
            case 1:
                ((p14) obj2).b(i, (b24) obj);
                break;
            case 2:
                kg5 kg5Var = (kg5) obj2;
                Object obj3 = ((n030) obj).b;
                String str = (String) kg5Var.a.get(Integer.valueOf(i));
                if (str != null) {
                    ck ckVar = (ck) kg5Var.e.get(str);
                    if ((ckVar != null ? ckVar.a : null) == null) {
                        kg5Var.g.remove(str);
                        kg5Var.f.put(str, obj3);
                    } else {
                        uj ujVar = ckVar.a;
                        ujVar.getClass();
                        if (kg5Var.d.remove(str)) {
                            ujVar.a(obj3);
                        }
                    }
                    break;
                }
                break;
            case 3:
                ((kg5) obj2).a(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 4:
                vpi vpiVar = (vpi) obj;
                for (xpi xpiVar : (CopyOnWriteArraySet) obj2) {
                    if (!xpiVar.d) {
                        if (i != -1) {
                            xpiVar.b.a(i);
                        }
                        xpiVar.c = true;
                        vpiVar.invoke(xpiVar.a);
                    }
                }
                break;
            default:
                s2j.e0((ViewPager2) obj2, (w5z) obj, i);
                break;
        }
    }

    public /* synthetic */ gy3(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }
}
