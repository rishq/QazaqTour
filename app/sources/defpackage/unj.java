package defpackage;

import android.view.View;
import com.qazaqtour.magicimagepager.MagicImagePager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class unj implements View.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ unj(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.b;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Function1<Integer, Unit> onItemClickedListener = ((MagicImagePager) obj).getOnItemClickedListener();
                if (onItemClickedListener != null) {
                    onItemClickedListener.invoke(Integer.valueOf(i));
                }
                break;
            case 1:
                diq diqVar = (diq) obj;
                kiq kiqVar = diqVar.e;
                if (i != diqVar.d) {
                    kiqVar.setPlaybackSpeed(diqVar.c[i]);
                }
                kiqVar.s.dismiss();
                break;
            default:
                mk00 mk00Var = (mk00) obj;
                mk00Var.c.invoke(ik00.a);
                xhs xhsVar = mk00Var.d;
                if (xhsVar != null) {
                    xhsVar.invoke(Integer.valueOf(i));
                }
                break;
        }
    }
}
