package defpackage;

import android.content.Context;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fg10 implements nvg {
    public final Context a;
    public final far b;
    public boolean c;

    public fg10(Context context, far farVar) {
        this.a = context;
        this.b = farVar;
    }

    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) {
        mvgVar.getClass();
        kbt kbtVarA = far.a(this.b, mvgVar, ((w1s) mvgVar).e);
        if (kbtVarA.e == 426 && !this.c) {
            int i = UpgradeRequiredActivity.d;
            Context context = this.a;
            context.startActivity(bti.K(context));
            this.c = true;
        }
        return kbtVarA;
    }
}
