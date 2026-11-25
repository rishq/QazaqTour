package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hkf extends kf8 {
    public final jk1 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final mpd g;
    public final swf h;
    public final p37 i;
    public final String j;
    public final w8g k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hkf(jk1 jk1Var, String str, String str2, String str3, String str4, mpd mpdVar, swf swfVar, p37 p37Var, Context context, fav favVar) {
        super(favVar);
        jk1Var.getClass();
        str.getClass();
        str2.getClass();
        context.getClass();
        favVar.getClass();
        this.b = jk1Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = mpdVar;
        this.h = swfVar;
        this.i = p37Var;
        String string = context.getString(R.string.app_name);
        string.getClass();
        this.j = string;
        this.k = new w8g(R.drawable.ic_denali_mobile);
    }

    @Override // defpackage.kf8
    public final x8g a() {
        return this.k;
    }

    @Override // defpackage.kf8
    public final String b() {
        return this.j;
    }

    @Override // defpackage.kf8
    public final ycd c(wce wceVar, int i) {
        wceVar.F0(-108910961);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        uq4 uq4Var = (uq4) wceVar.n(lm5.e);
        boolean z = (((i & 14) ^ 6) > 4 && wceVar.j(this)) || (i & 6) == 4;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (z || objO0 == pk5Var) {
            objO0 = new z1c(this, null, (byte) 18);
            wceVar.R0(objO0);
        }
        uhl uhlVarP = oo3.P(wceVar, "loading…", (Function2) objO0);
        boolean zH = wceVar.h((String) uhlVarP.getValue());
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            String str = (String) uhlVarP.getValue();
            this.b.getClass();
            List listJ = iz4.j("com.alltrails.alltrails", "flavor: production", "variant: release", "versionName: 26.11.30", "versionCode: (60564)", fbu.f(Build.VERSION.SDK_INT, "androidVersionCode: "), rr4.l("installation id: ", str), rr4.l("current user id: ", this.c), rr4.l("amplitude session id: ", this.d), rr4.l("amplitude device id: ", this.e), rr4.l("amplitude user id: ", this.f), "git hash: 7eae5d80");
            d9v d9vVar = new d9v(isg.H(new c9v("Copy debugging info", new ijd(listJ, uq4Var, context, (byte) 5)), new c9v("Send Bug Report", new y2e((Object) this, (Object) context, (byte) 12)), new c9v("Logout", this.i)));
            List list = listJ;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new e9v((String) it.next(), uiy.Size50));
            }
            objO1 = isg.c0(CollectionsKt.t0(arrayList, d9vVar));
            wceVar.R0(objO1);
        }
        gv6 gv6Var = new gv6((tfg) objO1, (byte) 2);
        wceVar.w(false);
        return gv6Var;
    }
}
